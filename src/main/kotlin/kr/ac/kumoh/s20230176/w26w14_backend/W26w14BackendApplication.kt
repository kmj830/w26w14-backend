package kr.ac.kumoh.s20230176.w26w14_backend

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

/**
 * FC Online 스카우트 노트 백엔드 애플리케이션 진입점.
 * Spring Boot 자동 구성 및 컴포넌트 스캔을 수행한다.
 */
@SpringBootApplication
class W26w14BackendApplication

fun main(args: Array<String>) {
    runApplication<W26w14BackendApplication>(*args)
}
