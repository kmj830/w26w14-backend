package kr.ac.kumoh.s20230176.w26w14_backend.domain.auth.controller

import kr.ac.kumoh.s20230176.w26w14_backend.domain.auth.dto.AuthRequest
import kr.ac.kumoh.s20230176.w26w14_backend.domain.auth.dto.SupabaseTokenResponse
import kr.ac.kumoh.s20230176.w26w14_backend.domain.auth.service.AuthService
import kr.ac.kumoh.s20230176.w26w14_backend.global.config.SecurityConfig
import kr.ac.kumoh.s20230176.w26w14_backend.global.exception.GlobalExceptionHandler
import org.junit.jupiter.api.Test
import org.mockito.Mockito.`when`
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest
import org.springframework.context.annotation.Import
import org.springframework.http.HttpHeaders
import org.springframework.http.MediaType
import org.springframework.security.oauth2.jwt.JwtDecoder
import org.springframework.test.context.ActiveProfiles
import org.springframework.test.context.TestPropertySource
import org.springframework.test.context.bean.override.mockito.MockitoBean
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status
import org.springframework.web.client.RestClientResponseException
import java.nio.charset.StandardCharsets

/**
 * AuthController 웹 계층 슬라이스 테스트.
 */
@WebMvcTest(AuthController::class)
@Import(SecurityConfig::class, GlobalExceptionHandler::class)
@ActiveProfiles("test")
@TestPropertySource(properties = ["cors.origin=http://localhost:5173"])
class AuthControllerTest {

    @Autowired
    private lateinit var mockMvc: MockMvc

    @MockitoBean
    private lateinit var authService: AuthService

    @MockitoBean
    private lateinit var jwtDecoder: JwtDecoder

    @Test
    fun `로그인 성공 시 snake_case 토큰 JSON을 반환한다`() {
        val req = AuthRequest("test@fconline.com", "pass123")
        val token = SupabaseTokenResponse(
            accessToken = "mock-access-token",
            refreshToken = "mock-refresh-token",
            expiresIn = 3600L,
            tokenType = "bearer"
        )
        `when`(authService.login(req)).thenReturn(token)

        mockMvc.perform(
            post("/api/v1/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""{"email":"test@fconline.com","password":"pass123"}""")
        )
            .andExpect(status().isOk)
            .andExpect(jsonPath("$.access_token").value("mock-access-token"))
            .andExpect(jsonPath("$.refresh_token").value("mock-refresh-token"))
            .andExpect(jsonPath("$.token_type").value("bearer"))
    }

    @Test
    fun `비밀번호가 6자 미만이면 400 Bad Request를 반환한다`() {
        mockMvc.perform(
            post("/api/v1/auth/signup")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""{"email":"test@fconline.com","password":"123"}""")
        )
            .andExpect(status().isBadRequest)
            .andExpect(jsonPath("$.status").value(400))
    }

    @Test
    fun `Supabase 인증 실패 시 401과 한글 에러 메시지를 반환한다`() {
        val req = AuthRequest("test@fconline.com", "wrongpw")
        `when`(authService.login(req)).thenThrow(
            RestClientResponseException(
                "Unauthorized",
                401,
                "Unauthorized",
                HttpHeaders.EMPTY,
                ByteArray(0),
                StandardCharsets.UTF_8
            )
        )

        mockMvc.perform(
            post("/api/v1/auth/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""{"email":"test@fconline.com","password":"wrongpw"}""")
        )
            .andExpect(status().isUnauthorized)
            .andExpect(jsonPath("$.message").value("인증에 실패했습니다. 이메일, 비밀번호 또는 토큰을 확인하세요."))
    }
}
