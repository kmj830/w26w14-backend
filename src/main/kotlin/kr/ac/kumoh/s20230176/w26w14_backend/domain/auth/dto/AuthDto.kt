package kr.ac.kumoh.s20230176.w26w14_backend.domain.auth.dto

import com.fasterxml.jackson.annotation.JsonProperty
import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

/**
 * 로그인 및 회원가입 공통 요청 DTO.
 */
@Schema(description = "로그인 및 회원가입 요청")
data class AuthRequest(
    @field:Email(message = "올바른 이메일 형식이 아닙니다.")
    @field:NotBlank(message = "이메일은 필수입니다.")
    @field:Schema(description = "사용자 이메일", example = "test@fconline.com")
    val email: String,

    @field:NotBlank(message = "비밀번호는 필수입니다.")
    @field:Size(min = 6, message = "비밀번호는 최소 6자 이상이어야 합니다.")
    @field:Schema(description = "비밀번호 (최소 6자 이상)", example = "pass123")
    val password: String
)

/**
 * 만료된 Access Token 재발급 요청 DTO.
 */
@Schema(description = "토큰 재발급 요청")
data class RefreshTokenRequest(
    @field:NotBlank(message = "리프레시 토큰은 필수입니다.")
    @field:Schema(description = "Supabase Refresh Token")
    val refreshToken: String
)

/**
 * Supabase Auth 토큰 발급/갱신 응답 DTO.
 * Supabase JSON 키(snake_case)와 Kotlin 프로퍼티(camelCase)를 매핑한다.
 */
@Schema(description = "Supabase 토큰 응답")
data class SupabaseTokenResponse(
    @field:JsonProperty("access_token")
    @param:JsonProperty("access_token")
    val accessToken: String,

    @field:JsonProperty("refresh_token")
    @param:JsonProperty("refresh_token")
    val refreshToken: String,

    @field:JsonProperty("expires_in")
    @param:JsonProperty("expires_in")
    val expiresIn: Long,

    @field:JsonProperty("token_type")
    @param:JsonProperty("token_type")
    val tokenType: String
)
