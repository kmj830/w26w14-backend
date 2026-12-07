package kr.ac.kumoh.s20230176.w26w14_backend.domain.player.repository

import kr.ac.kumoh.s20230176.w26w14_backend.domain.player.entity.Player
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

/**
 * Spring Data JPA 쿼리 메서드 인터페이스.
 * players_user_id_created_at_idx 인덱스를 활용하도록 userId 조건과 createdAt 내림차순 정렬을 사용한다.
 */
interface SpringDataPlayerRepository : JpaRepository<Player, UUID> {
    fun findByIdAndUserId(id: UUID, userId: UUID): Player?
    fun findAllByUserIdOrderByCreatedAtDesc(userId: UUID): List<Player>
    fun deleteByIdAndUserId(id: UUID, userId: UUID): Long
}

/**
 * PlayerRepository 인터페이스의 JPA 구현체 어댑터.
 */
@Repository
class JpaPlayerRepository(
    private val jpaRepository: SpringDataPlayerRepository
) : PlayerRepository {

    override fun save(player: Player): Player =
        jpaRepository.save(player)

    override fun findByIdAndUserId(id: UUID, userId: UUID): Player? =
        jpaRepository.findByIdAndUserId(id, userId)

    override fun findAllByUserId(userId: UUID): List<Player> =
        jpaRepository.findAllByUserIdOrderByCreatedAtDesc(userId)

    override fun deleteByIdAndUserId(id: UUID, userId: UUID): Boolean =
        jpaRepository.deleteByIdAndUserId(id, userId) > 0
}
