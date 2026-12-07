package kr.ac.kumoh.s20230176.w26w14_backend.global.exception

import org.slf4j.LoggerFactory
import org.springframework.dao.DataIntegrityViolationException
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.http.converter.HttpMessageNotReadableException
import org.springframework.security.access.AccessDeniedException
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.MissingRequestHeaderException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import org.springframework.web.client.RestClientResponseException
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException

/**
 * 컨트롤러 전역 예외 처리기.
 * 예외 유형별로 적절한 HTTP 상태 코드와 사용자 친화적인 한글 메시지를 ErrorResponse로 반환한다.
 */
@RestControllerAdvice
class GlobalExceptionHandler {

    private val log = LoggerFactory.getLogger(javaClass)

    // 리소스 미존재 또는 본인 소유가 아닌 선수 ID 요청 (404)
    @ExceptionHandler(NoSuchElementException::class)
    fun handleNotFound(e: NoSuchElementException): ResponseEntity<ErrorResponse> =
        ResponseEntity.status(HttpStatus.NOT_FOUND).body(
            ErrorResponse(
                status = HttpStatus.NOT_FOUND.value(),
                error = "Not Found",
                message = e.message ?: "요청한 리소스를 찾을 수 없습니다."
            )
        )

    // @Valid 요청 본문 필드 유효성 검증 실패 (400)
    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidation(e: MethodArgumentNotValidException): ResponseEntity<ErrorResponse> {
        val errorMessage = e.bindingResult.fieldErrors
            .joinToString(", ") { "${it.field}: ${it.defaultMessage}" }

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
            ErrorResponse(
                status = HttpStatus.BAD_REQUEST.value(),
                error = "Bad Request",
                message = errorMessage
            )
        )
    }

    // 잘못된 UUID 등 경로/쿼리 파라미터 타입 변환 실패 (400)
    @ExceptionHandler(MethodArgumentTypeMismatchException::class)
    fun handleTypeMismatch(e: MethodArgumentTypeMismatchException): ResponseEntity<ErrorResponse> =
        ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
            ErrorResponse(
                status = HttpStatus.BAD_REQUEST.value(),
                error = "Bad Request",
                message = "잘못된 형식의 파라미터입니다: ${e.name}"
            )
        )

    // 필수 요청 헤더 누락 (예: 로그아웃 시 Authorization 헤더 누락) (400)
    @ExceptionHandler(MissingRequestHeaderException::class)
    fun handleMissingHeader(e: MissingRequestHeaderException): ResponseEntity<ErrorResponse> =
        ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
            ErrorResponse(
                status = HttpStatus.BAD_REQUEST.value(),
                error = "Bad Request",
                message = "필수 요청 헤더가 누락되었습니다: ${e.headerName}"
            )
        )

    // JSON 파싱 오류 또는 누락된 non-null 필드 (400)
    @ExceptionHandler(HttpMessageNotReadableException::class)
    fun handleUnreadable(e: HttpMessageNotReadableException): ResponseEntity<ErrorResponse> =
        ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
            ErrorResponse(
                status = HttpStatus.BAD_REQUEST.value(),
                error = "Bad Request",
                message = "요청 본문의 형식이 올바르지 않습니다."
            )
        )

    // DB 외래키·CHECK 제약 조건 위반 (400)
    @ExceptionHandler(DataIntegrityViolationException::class)
    fun handleDataIntegrityViolation(e: DataIntegrityViolationException): ResponseEntity<ErrorResponse> =
        ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
            ErrorResponse(
                status = HttpStatus.BAD_REQUEST.value(),
                error = "Bad Request",
                message = "데이터 무결성 제약 조건을 위반했습니다. 입력값 범위를 확인하세요."
            )
        )

    // Supabase Auth API 실패 (비밀번호 불일치, 중복 가입, 만료된 리프레시 토큰 등)
    @ExceptionHandler(RestClientResponseException::class)
    fun handleSupabaseAuthException(e: RestClientResponseException): ResponseEntity<ErrorResponse> {
        val status = HttpStatus.resolve(e.statusCode.value()) ?: HttpStatus.BAD_GATEWAY
        val message = when (status) {
            HttpStatus.BAD_REQUEST, HttpStatus.UNAUTHORIZED ->
                "인증에 실패했습니다. 이메일, 비밀번호 또는 토큰을 확인하세요."
            HttpStatus.UNPROCESSABLE_CONTENT ->
                "이미 등록된 이메일이거나 처리할 수 없는 요청입니다."
            HttpStatus.TOO_MANY_REQUESTS ->
                "요청이 너무 많습니다. 잠시 후 다시 시도하세요."
            else ->
                "인증 서버 처리 중 오류가 발생했습니다."
        }
        return ResponseEntity.status(status).body(
            ErrorResponse(
                status = status.value(),
                error = status.reasonPhrase,
                message = message
            )
        )
    }

    // 권한 위반 (403)
    @ExceptionHandler(AccessDeniedException::class, SecurityException::class)
    fun handleAccessDeniedException(e: Exception): ResponseEntity<ErrorResponse> =
        ResponseEntity.status(HttpStatus.FORBIDDEN).body(
            ErrorResponse(
                status = HttpStatus.FORBIDDEN.value(),
                error = "Forbidden",
                message = e.message ?: "해당 리소스에 대한 권한이 없습니다."
            )
        )

    // 그 외 처리되지 않은 서버 내부 오류 (500)
    @ExceptionHandler(Exception::class)
    fun handleGeneralException(e: Exception): ResponseEntity<ErrorResponse> {
        log.error("처리되지 않은 서버 예외 발생", e)
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
            ErrorResponse(
                status = HttpStatus.INTERNAL_SERVER_ERROR.value(),
                error = "Internal Server Error",
                message = "서버 내부 오류가 발생했습니다."
            )
        )
    }
}
