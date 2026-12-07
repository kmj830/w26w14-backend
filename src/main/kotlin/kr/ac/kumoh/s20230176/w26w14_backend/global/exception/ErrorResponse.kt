package kr.ac.kumoh.s20230176.w26w14_backend.global.exception

import java.time.OffsetDateTime

/**
 * 모든 REST API 오류 응답의 공통 JSON 포맷.
 * 프론트엔드의 Axios 인터셉터와 폼 에러 처리 로직이 일관된 필드로 메시지를 읽을 수 있게 한다.
 */
data class ErrorResponse(
    val timestamp: OffsetDateTime = OffsetDateTime.now(),
    val status: Int,
    val error: String,
    val message: String
)
