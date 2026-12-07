package kr.ac.kumoh.s20230176.w26w14_backend.domain.player.controller

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import kr.ac.kumoh.s20230176.w26w14_backend.domain.player.dto.CreatePlayerRequest
import kr.ac.kumoh.s20230176.w26w14_backend.domain.player.dto.PlayerResponse
import kr.ac.kumoh.s20230176.w26w14_backend.domain.player.dto.UpdatePlayerRequest
import kr.ac.kumoh.s20230176.w26w14_backend.domain.player.service.PlayerService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.oauth2.jwt.Jwt
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import java.util.UUID

/**
 * FC 온라인 선수 관리 REST API 컨트롤러.
 * 모든 엔드포인트는 유효한 Supabase JWT를 필요로 하며,
 * @AuthenticationPrincipal jwt.subject(UUID)로 본인 데이터만 처리한다.
 */
@Tag(name = "Players", description = "FC 온라인 선수 관리 API")
@RestController
@RequestMapping("/api/v1/players")
class PlayerController(
    private val playerService: PlayerService
) {
    @Operation(summary = "선수 등록", description = "내 스카우트 노트에 새 FC 온라인 선수를 등록합니다.")
    @PostMapping
    fun createPlayer(
        @AuthenticationPrincipal jwt: Jwt,
        @Valid @RequestBody request: CreatePlayerRequest
    ): ResponseEntity<PlayerResponse> {
        val userId = UUID.fromString(jwt.subject)
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(playerService.createPlayer(userId, request))
    }

    @Operation(summary = "선수 상세 조회", description = "ID로 내가 등록한 선수의 상세 정보를 조회합니다.")
    @GetMapping("/{id}")
    fun getPlayer(
        @AuthenticationPrincipal jwt: Jwt,
        @PathVariable id: UUID
    ): ResponseEntity<PlayerResponse> {
        val userId = UUID.fromString(jwt.subject)
        return ResponseEntity.ok(playerService.getPlayer(userId, id))
    }

    @Operation(summary = "선수 전체 조회", description = "내가 등록한 선수 목록을 최신 등록순으로 조회합니다. 포지션 대분류(FW/MF/DF/GK)와 검색어 필터를 지원합니다.")
    @GetMapping
    fun getAllPlayers(
        @AuthenticationPrincipal jwt: Jwt,
        @Parameter(description = "포지션 대분류 필터 (ALL, FW, MF, DF, GK)")
        @RequestParam(required = false) positionGroup: String?,
        @Parameter(description = "검색어 (선수명, 시즌, 클럽, 국적, 포지션)")
        @RequestParam(required = false) keyword: String?
    ): ResponseEntity<List<PlayerResponse>> {
        val userId = UUID.fromString(jwt.subject)
        return ResponseEntity.ok(playerService.getAllPlayers(userId, positionGroup, keyword))
    }

    @Operation(summary = "선수 정보 수정", description = "내가 등록한 선수의 스탯, 강화 단계, 이미지, 리뷰를 수정합니다.")
    @PutMapping("/{id}")
    fun updatePlayer(
        @AuthenticationPrincipal jwt: Jwt,
        @PathVariable id: UUID,
        @Valid @RequestBody request: UpdatePlayerRequest
    ): ResponseEntity<PlayerResponse> {
        val userId = UUID.fromString(jwt.subject)
        return ResponseEntity.ok(playerService.updatePlayer(userId, id, request))
    }

    @Operation(summary = "선수 삭제", description = "내가 등록한 선수를 스카우트 노트에서 삭제합니다.")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun deletePlayer(
        @AuthenticationPrincipal jwt: Jwt,
        @PathVariable id: UUID
    ) {
        val userId = UUID.fromString(jwt.subject)
        playerService.deletePlayer(userId, id)
    }
}
