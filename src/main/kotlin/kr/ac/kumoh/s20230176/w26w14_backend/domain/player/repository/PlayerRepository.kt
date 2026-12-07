package kr.ac.kumoh.s20230176.w26w14_backend.domain.player.repository

import kr.ac.kumoh.s20230176.w26w14_backend.domain.player.entity.Player
import java.util.UUID

/**
 * 선수 도메인 저장소 인터페이스.
 * 서비스 계층이 Spring Data JPA 구현체에 직접 결합되지 않도록 추상화하며,
 * 모든 조회·삭제 메서드에 userId를 포함하여 타인의 데이터 접근을 원천 차단한다.
 */
interface PlayerRepository {
    fun save(player: Player): Player
    fun findByIdAndUserId(id: UUID, userId: UUID): Player?
    fun findAllByUserId(userId: UUID): List<Player>
    fun deleteByIdAndUserId(id: UUID, userId: UUID): Boolean
}
