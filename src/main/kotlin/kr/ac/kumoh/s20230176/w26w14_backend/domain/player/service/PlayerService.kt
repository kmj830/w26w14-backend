package kr.ac.kumoh.s20230176.w26w14_backend.domain.player.service

import kr.ac.kumoh.s20230176.w26w14_backend.domain.player.dto.CreatePlayerRequest
import kr.ac.kumoh.s20230176.w26w14_backend.domain.player.dto.PlayerResponse
import kr.ac.kumoh.s20230176.w26w14_backend.domain.player.dto.UpdatePlayerRequest
import kr.ac.kumoh.s20230176.w26w14_backend.domain.player.repository.PlayerRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.util.UUID

/**
 * FC 온라인 선수 CRUD 비즈니스 로직 서비스.
 * 클래스 기본 트랜잭션은 readOnly = true로 설정하여 조회 성능을 최적화하고,
 * 쓰기 작업(등록/수정/삭제)에만 개별 @Transactional을 부여한다.
 */
@Service
@Transactional(readOnly = true)
class PlayerService(
    private val playerRepository: PlayerRepository
) {
    /** 새 선수를 인증된 사용자 소유로 등록한다. */
    @Transactional
    fun createPlayer(userId: UUID, request: CreatePlayerRequest): PlayerResponse {
        val saved = playerRepository.save(request.toEntity(userId))
        return PlayerResponse.from(saved)
    }

    /** 본인 소유의 선수 단건 상세 정보를 조회한다. */
    fun getPlayer(userId: UUID, id: UUID): PlayerResponse {
        val player = playerRepository.findByIdAndUserId(id, userId)
            ?: throw NoSuchElementException("해당 ID의 선수를 찾을 수 없습니다: $id")
        return PlayerResponse.from(player)
    }

    /**
     * 본인 소유의 선수 전체 목록을 최신 등록순으로 조회한다.
     * 선택적 필터(positionGroup: FW/MF/DF/GK, keyword: 선수명·시즌·클럽·국적·포지션)를 지원한다.
     */
    fun getAllPlayers(
        userId: UUID,
        positionGroup: String? = null,
        keyword: String? = null
    ): List<PlayerResponse> {
        val normalizedGroup = positionGroup?.trim()?.uppercase()?.takeIf { it.isNotEmpty() && it != "ALL" }
        val normalizedKeyword = keyword?.trim()?.lowercase()?.takeIf { it.isNotEmpty() }

        return playerRepository.findAllByUserId(userId)
            .asSequence()
            .map(PlayerResponse::from)
            .filter { player ->
                normalizedGroup == null || player.positionGroup == normalizedGroup
            }
            .filter { player ->
                normalizedKeyword == null ||
                    player.name.lowercase().contains(normalizedKeyword) ||
                    player.season.lowercase().contains(normalizedKeyword) ||
                    player.club.lowercase().contains(normalizedKeyword) ||
                    player.nationality.lowercase().contains(normalizedKeyword) ||
                    player.position.lowercase().contains(normalizedKeyword)
            }
            .toList()
    }

    /** 본인 소유의 선수 정보를 수정한다. */
    @Transactional
    fun updatePlayer(userId: UUID, id: UUID, request: UpdatePlayerRequest): PlayerResponse {
        val existing = playerRepository.findByIdAndUserId(id, userId)
            ?: throw NoSuchElementException("해당 ID의 선수를 찾을 수 없습니다: $id")

        existing.spid = request.spid
        existing.name = request.name.trim()
        existing.season = request.season.trim()
        existing.position = request.position.trim().uppercase()
        existing.ovr = request.ovr
        existing.salary = request.salary
        existing.grade = request.grade
        existing.nationality = request.nationality.trim()
        existing.club = request.club.trim()
        existing.preferredFoot = request.preferredFoot.trim()
        existing.rating = request.rating
        existing.imageUrl = request.imageUrl.trim()
        existing.seasonImageUrl = request.seasonImageUrl?.trim()?.takeIf { it.isNotEmpty() }
        existing.review = request.review.trim()

        return PlayerResponse.from(playerRepository.save(existing))
    }

    /** 본인 소유의 선수를 삭제한다. */
    @Transactional
    fun deletePlayer(userId: UUID, id: UUID) {
        if (!playerRepository.deleteByIdAndUserId(id, userId)) {
            throw NoSuchElementException("삭제할 선수를 찾을 수 없습니다: $id")
        }
    }
}
