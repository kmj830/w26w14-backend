package kr.ac.kumoh.s20230176.w26w14_backend.global.config

import io.swagger.v3.oas.models.Components
import io.swagger.v3.oas.models.OpenAPI
import io.swagger.v3.oas.models.info.Info
import io.swagger.v3.oas.models.security.SecurityRequirement
import io.swagger.v3.oas.models.security.SecurityScheme
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

/**
 * OpenAPI 3 및 Scalar API 문서 설정.
 * Scalar UI(/scalar)에서 매 요청마다 Authorization 헤더를 직접 입력하지 않고
 * 전역 Bearer JWT 토큰을 등록해 테스트할 수 있도록 보안 스키마를 정의한다.
 */
@Configuration
class OpenApiConfig {

    @Bean
    fun openAPI(): OpenAPI {
        val securitySchemeName = "bearerAuth"
        return OpenAPI()
            .info(
                Info()
                    .title("FC Online 스카우트 노트 API")
                    .version("v1")
                    .description("Supabase 인증 및 JPA 기반 FC 온라인 선수 스카우트·리뷰 관리 REST API")
            )
            .addSecurityItem(SecurityRequirement().addList(securitySchemeName))
            .components(
                Components().addSecuritySchemes(
                    securitySchemeName,
                    SecurityScheme()
                        .name(securitySchemeName)
                        .type(SecurityScheme.Type.HTTP)
                        .scheme("bearer")
                        .bearerFormat("JWT")
                )
            )
    }
}
