package kr.ac.kumoh.s20230176.w26w14_backend.domain.auth.service

import kr.ac.kumoh.s20230176.w26w14_backend.domain.auth.dto.AuthRequest
import kr.ac.kumoh.s20230176.w26w14_backend.domain.auth.dto.SupabaseTokenResponse
import org.springframework.beans.factory.annotation.Value
import org.springframework.http.MediaType
import org.springframework.stereotype.Service
import org.springframework.web.client.RestClient

/**
 * Supabase Auth(GoTrue) REST API 연동 서비스.
 * 프론트엔드가 Supabase 키를 직접 다루지 않도록 백엔드가 인증 프록시 역할을 수행한다.
 */
@Service
class AuthService(
    @Value("\${supabase.url}") supabaseUrl: String,
    @Value("\${supabase.publishable-key}") publishableKey: String
) {
    // 모든 Supabase Auth 호출에 apikey 및 JSON Content-Type 헤더를 기본 적용
    private val restClient: RestClient = RestClient.builder()
        .baseUrl(supabaseUrl.trimEnd('/'))
        .defaultHeader("apikey", publishableKey)
        .defaultHeader("Content-Type", MediaType.APPLICATION_JSON_VALUE)
        .build()

    /** 이메일/비밀번호 기반 로그인 후 Access/Refresh Token 발급 */
    fun login(request: AuthRequest): SupabaseTokenResponse =
        restClient.post()
            .uri("/auth/v1/token?grant_type=password")
            .body(
                mapOf(
                    "email" to request.email,
                    "password" to request.password
                )
            )
            .retrieve()
            .body(SupabaseTokenResponse::class.java)
            ?: throw IllegalStateException("Supabase 로그인 응답이 비어 있습니다.")

    /** 신규 사용자 회원가입 요청 */
    fun signup(request: AuthRequest): Map<*, *> =
        restClient.post()
            .uri("/auth/v1/signup")
            .body(
                mapOf(
                    "email" to request.email,
                    "password" to request.password
                )
            )
            .retrieve()
            .body(Map::class.java)
            ?: throw IllegalStateException("Supabase 회원가입 응답이 비어 있습니다.")

    /** Refresh Token으로 새로운 Access/Refresh Token 재발급 */
    fun refresh(refreshToken: String): SupabaseTokenResponse =
        restClient.post()
            .uri("/auth/v1/token?grant_type=refresh_token")
            .body(mapOf("refresh_token" to refreshToken))
            .retrieve()
            .body(SupabaseTokenResponse::class.java)
            ?: throw IllegalStateException("Supabase 토큰 갱신 응답이 비어 있습니다.")

    /** 현재 세션의 Refresh Token을 Supabase에서 폐기 */
    fun logout(bearerToken: String) {
        restClient.post()
            .uri("/auth/v1/logout")
            .header("Authorization", bearerToken)
            .retrieve()
            .toBodilessEntity()
    }
}
