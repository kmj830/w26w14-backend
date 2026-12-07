package kr.ac.kumoh.s20230176.w26w14_backend.domain.player.controller

import kr.ac.kumoh.s20230176.w26w14_backend.domain.player.dto.PlayerResponse
import kr.ac.kumoh.s20230176.w26w14_backend.domain.player.service.PlayerService
import kr.ac.kumoh.s20230176.w26w14_backend.global.config.SecurityConfig
import kr.ac.kumoh.s20230176.w26w14_backend.global.exception.GlobalExceptionHandler
import org.junit.jupiter.api.Test
import org.mockito.Mockito.`when`
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest
import org.springframework.context.annotation.Import
import org.springframework.http.MediaType
import org.springframework.security.oauth2.jwt.JwtDecoder
import org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt
import org.springframework.test.context.ActiveProfiles
import org.springframework.test.context.TestPropertySource
import org.springframework.test.context.bean.override.mockito.MockitoBean
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status
import java.time.OffsetDateTime
import java.util.UUID

/**
 * PlayerController + SecurityConfig + GlobalExceptionHandler 웹 계층 슬라이스 테스트.
 */
@WebMvcTest(PlayerController::class)
@Import(SecurityConfig::class, GlobalExceptionHandler::class)
@ActiveProfiles("test")
@TestPropertySource(properties = ["cors.origin=http://localhost:5173"])
class PlayerControllerTest {

    @Autowired
    private lateinit var mockMvc: MockMvc

    @MockitoBean
    private lateinit var playerService: PlayerService

    @MockitoBean
    private lateinit var jwtDecoder: JwtDecoder

    private val userId = UUID.fromString("11111111-1111-1111-1111-111111111111")
    private val playerId = UUID.fromString("22222222-2222-2222-2222-222222222222")

    @Test
    fun `JWT 없이 선수 목록 조회 시 401 Unauthorized를 반환한다`() {
        mockMvc.perform(get("/api/v1/players"))
            .andExpect(status().isUnauthorized)
    }

    @Test
    fun `유효한 JWT로 선수 목록 조회 시 200 OK와 목록을 반환한다`() {
        val sample = PlayerResponse(
            id = playerId,
            createdAt = OffsetDateTime.now(),
            userId = userId,
            spid = 864200104,
            name = "손흥민",
            season = "TK",
            position = "LW",
            positionGroup = "FW",
            ovr = 117,
            salary = 28,
            grade = 5,
            nationality = "대한민국",
            club = "대한민국 국가대표",
            preferredFoot = "양발 (5/5)",
            rating = 5,
            imageUrl = "https://fco.dn.nexoncdn.co.kr/live/externalAssets/common/playersAction/p864200104.png",
            seasonImageUrl = "https://ssl.nexon.com/s2/game/fc/online/obt/externalAssets/new/season/tk.png",
            review = "양발 감아차기 우수"
        )
        `when`(playerService.getAllPlayers(userId, null, null)).thenReturn(listOf(sample))

        mockMvc.perform(
            get("/api/v1/players")
                .with(jwt().jwt { it.subject(userId.toString()) })
        )
            .andExpect(status().isOk)
            .andExpect(jsonPath("$[0].name").value("손흥민"))
            .andExpect(jsonPath("$[0].positionGroup").value("FW"))
    }

    @Test
    fun `허용되지 않은 이미지 URL 스킴(javascript)은 400 Bad Request를 반환한다`() {
        val invalidPayload = """
            {
              "name": "손흥민",
              "season": "TK",
              "position": "LW",
              "ovr": 117,
              "salary": 28,
              "grade": 5,
              "nationality": "대한민국",
              "club": "대한민국",
              "preferredFoot": "양발 (5/5)",
              "rating": 5,
              "imageUrl": "javascript:alert(1)",
              "review": "테스트"
            }
        """.trimIndent()

        mockMvc.perform(
            post("/api/v1/players")
                .with(jwt().jwt { it.subject(userId.toString()) })
                .contentType(MediaType.APPLICATION_JSON)
                .content(invalidPayload)
        )
            .andExpect(status().isBadRequest)
            .andExpect(jsonPath("$.status").value(400))
    }

    @Test
    fun `존재하지 않는 선수 조회 시 404 Not Found를 반환한다`() {
        `when`(playerService.getPlayer(userId, playerId))
            .thenThrow(NoSuchElementException("해당 ID의 선수를 찾을 수 없습니다: $playerId"))

        mockMvc.perform(
            get("/api/v1/players/$playerId")
                .with(jwt().jwt { it.subject(userId.toString()) })
        )
            .andExpect(status().isNotFound)
            .andExpect(jsonPath("$.error").value("Not Found"))
    }

    @Test
    fun `유효한 JWT로 선수 삭제 시 204 No Content를 반환한다`() {
        mockMvc.perform(
            delete("/api/v1/players/$playerId")
                .with(jwt().jwt { it.subject(userId.toString()) })
        )
            .andExpect(status().isNoContent)
    }
}
