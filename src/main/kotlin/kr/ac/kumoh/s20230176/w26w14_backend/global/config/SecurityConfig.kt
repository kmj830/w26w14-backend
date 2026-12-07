package kr.ac.kumoh.s20230176.w26w14_backend.global.config

import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity
import org.springframework.security.config.annotation.web.invoke
import org.springframework.security.config.http.SessionCreationPolicy
import org.springframework.security.web.SecurityFilterChain
import org.springframework.web.cors.CorsConfiguration
import org.springframework.web.cors.CorsConfigurationSource
import org.springframework.web.cors.UrlBasedCorsConfigurationSource

/**
 * Spring Security 전역 보안 설정.
 * - JWT 기반 무상태(STATELESS) REST API 정책을 적용한다.
 * - Supabase Auth가 발급한 ES256 JWT를 JWKS 공개키로 검증한다.
 * - 환경 변수 CORS_ORIGIN에 등록된 프론트엔드 도메인만 CORS 요청을 허용한다.
 */
@Configuration
@EnableWebSecurity
class SecurityConfig(
    @Value("\${cors.origin}") private val corsOrigin: String
) {
    @Bean
    fun filterChain(http: HttpSecurity): SecurityFilterChain {
        http {
            // 프론트엔드(React CSR)와의 교차 출처 요청 허용 설정
            cors {
                configurationSource = corsConfigurationSource()
            }
            // Authorization 헤더의 Bearer 토큰을 사용하므로 CSRF/세션/기본 로그인 비활성화
            csrf { disable() }
            sessionManagement {
                sessionCreationPolicy = SessionCreationPolicy.STATELESS
            }
            httpBasic { disable() }
            formLogin { disable() }
            logout { disable() }

            // 인증 API 및 OpenAPI/Scalar 문서는 비인증 접근 허용, 나머지 API는 JWT 인증 필수
            authorizeHttpRequests {
                authorize("/api/v1/auth/**", permitAll)
                authorize("/scalar/**", permitAll)
                authorize("/v3/api-docs/**", permitAll)
                authorize(anyRequest, authenticated)
            }

            // OAuth2 Resource Server를 통한 JWT 서명 및 만료 자동 검증
            oauth2ResourceServer {
                jwt { }
            }
        }
        return http.build()
    }

    @Bean
    fun corsConfigurationSource(): CorsConfigurationSource {
        val configuration = CorsConfiguration().apply {
            // 쉼표(,)로 구분된 복수 Origin 지원 (끝 슬래시 '/'는 제거하여 매칭 오류 방지)
            allowedOrigins = corsOrigin
                .split(",")
                .map { it.trim().trimEnd('/') }
                .filter { it.isNotEmpty() }
            allowedMethods = listOf("GET", "POST", "PUT", "DELETE", "OPTIONS")
            allowedHeaders = listOf("*")
            allowCredentials = true
        }
        return UrlBasedCorsConfigurationSource().apply {
            registerCorsConfiguration("/**", configuration)
        }
    }
}
