package kr.ac.kumoh.s20230176.w26w14_backend.domain.auth.controller

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import kr.ac.kumoh.s20230176.w26w14_backend.domain.auth.dto.AuthRequest
import kr.ac.kumoh.s20230176.w26w14_backend.domain.auth.dto.RefreshTokenRequest
import kr.ac.kumoh.s20230176.w26w14_backend.domain.auth.dto.SupabaseTokenResponse
import kr.ac.kumoh.s20230176.w26w14_backend.domain.auth.service.AuthService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestHeader
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

/**
 * 사용자 인증 API 컨트롤러.
 * SecurityConfig에서 `/api/v1/auth/` 하위 경로는 비인증 접근이 허용된다.
 */
@Tag(name = "Auth", description = "Supabase 인증 API")
@RestController
@RequestMapping("/api/v1/auth")
class AuthController(
    private val authService: AuthService
) {
    @Operation(summary = "로그인 (JWT 발급)", description = "이메일과 비밀번호로 로그인하여 Access/Refresh Token을 발급받습니다.")
    @PostMapping("/login")
    fun login(@Valid @RequestBody request: AuthRequest): ResponseEntity<SupabaseTokenResponse> =
        ResponseEntity.ok(authService.login(request))

    @Operation(summary = "회원가입", description = "Supabase Authentication에 새 사용자 계정을 생성합니다.")
    @PostMapping("/signup")
    fun signup(@Valid @RequestBody request: AuthRequest): ResponseEntity<Map<*, *>> =
        ResponseEntity.status(HttpStatus.CREATED).body(authService.signup(request))

    @Operation(summary = "Access Token 재발급", description = "Refresh Token으로 만료된 Access Token을 갱신합니다.")
    @PostMapping("/refresh")
    fun refresh(@Valid @RequestBody request: RefreshTokenRequest): ResponseEntity<SupabaseTokenResponse> =
        ResponseEntity.ok(authService.refresh(request.refreshToken))

    @Operation(summary = "로그아웃", description = "Supabase 세션을 종료하고 Refresh Token을 폐기합니다.")
    @PostMapping("/logout")
    fun logout(@RequestHeader("Authorization") bearerToken: String): ResponseEntity<Void> {
        authService.logout(bearerToken)
        return ResponseEntity.noContent().build()
    }
}
