package kr.ac.kumoh.s20230176.w26w14_backend.domain.player.service

import kr.ac.kumoh.s20230176.w26w14_backend.domain.player.dto.CreatePlayerRequest
import kr.ac.kumoh.s20230176.w26w14_backend.domain.player.dto.UpdatePlayerRequest
import kr.ac.kumoh.s20230176.w26w14_backend.domain.player.entity.Player
import kr.ac.kumoh.s20230176.w26w14_backend.domain.player.repository.PlayerRepository
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import java.util.UUID

/**
 * PlayerService 단위 테스트.
 * 인메모리 Fake Repository를 사용하여 외부 DB 없이 비즈니스 로직과 소유권 격리를 검증한다.
 */
class PlayerServiceTest {

    private lateinit var repository: InMemoryFakePlayerRepository
    private lateinit var service: PlayerService

    private val ownerId = UUID.randomUUID()
    private val otherUserId = UUID.randomUUID()

    @BeforeEach
    fun setUp() {
        repository = InMemoryFakePlayerRepository()
        service = PlayerService(repository)
    }

    @Test
    fun `선수를 등록하면 JWT 사용자 ID와 포지션 대분류가 정확히 매핑된다`() {
        val created = service.createPlayer(ownerId, sampleCreateRequest("손흥민", "LW"))

        assertEquals(ownerId, created.userId)
        assertEquals("손흥민", created.name)
        assertEquals("LW", created.position)
        assertEquals("FW", created.positionGroup)
        assertEquals(5, created.grade)
    }

    @Test
    fun `포지션 대분류와 키워드로 본인 소유 선수만 필터링된다`() {
        service.createPlayer(ownerId, sampleCreateRequest("손흥민", "LW", season = "TK", club = "대한민국"))
        service.createPlayer(ownerId, sampleCreateRequest("루드 굴리트", "CM", season = "ICON TM", club = "AC 밀란"))
        service.createPlayer(ownerId, sampleCreateRequest("김민재", "CB", season = "25 UCL", club = "바이에른 뮌헨"))
        service.createPlayer(otherUserId, sampleCreateRequest("손흥민", "ST", season = "26 TOTS", club = "토트넘"))

        val allMine = service.getAllPlayers(ownerId)
        assertEquals(3, allMine.size)

        val onlyMf = service.getAllPlayers(ownerId, positionGroup = "MF")
        assertEquals(1, onlyMf.size)
        assertEquals("루드 굴리트", onlyMf.first().name)

        val searchSon = service.getAllPlayers(ownerId, keyword = "뮌헨")
        assertEquals(1, searchSon.size)
        assertEquals("김민재", searchSon.first().name)
    }

    @Test
    fun `타인의 선수를 조회하거나 수정 또는 삭제하면 NoSuchElementException이 발생한다`() {
        val created = service.createPlayer(ownerId, sampleCreateRequest("차범근", "ST"))

        assertThrows(NoSuchElementException::class.java) {
            service.getPlayer(otherUserId, created.id)
        }
        assertThrows(NoSuchElementException::class.java) {
            service.updatePlayer(otherUserId, created.id, sampleUpdateRequest())
        }
        assertThrows(NoSuchElementException::class.java) {
            service.deletePlayer(otherUserId, created.id)
        }
    }

    @Test
    fun `본인 소유 선수의 정보를 수정하고 삭제할 수 있다`() {
        val created = service.createPlayer(ownerId, sampleCreateRequest("손흥민", "LW"))

        val updated = service.updatePlayer(ownerId, created.id, sampleUpdateRequest())
        assertEquals("ST", updated.position)
        assertEquals(8, updated.grade)
        assertEquals(121, updated.ovr)

        service.deletePlayer(ownerId, created.id)
        assertEquals(0, service.getAllPlayers(ownerId).size)
    }

    private fun sampleCreateRequest(
        name: String,
        position: String,
        season: String = "TK",
        club: String = "대한민국 국가대표"
    ) = CreatePlayerRequest(
        spid = 864200104,
        name = name,
        season = season,
        position = position,
        ovr = 117,
        salary = 28,
        grade = 5,
        nationality = "대한민국",
        club = club,
        preferredFoot = "양발 (5/5)",
        rating = 5,
        imageUrl = "https://fco.dn.nexoncdn.co.kr/live/externalAssets/common/playersAction/p864200104.png",
        seasonImageUrl = "https://ssl.nexon.com/s2/game/fc/online/obt/externalAssets/new/season/tk.png",
        review = "양발 감아차기 체감이 뛰어남."
    )

    private fun sampleUpdateRequest() = UpdatePlayerRequest(
        spid = 864200104,
        name = "손흥민",
        season = "TK",
        position = "ST",
        ovr = 121,
        salary = 28,
        grade = 8,
        nationality = "대한민국",
        club = "토트넘 홋스퍼",
        preferredFoot = "양발 (5/5)",
        rating = 5,
        imageUrl = "https://fco.dn.nexoncdn.co.kr/live/externalAssets/common/playersAction/p864200104.png",
        seasonImageUrl = "https://ssl.nexon.com/s2/game/fc/online/obt/externalAssets/new/season/tk.png",
        review = "8카 업그레이드 완료."
    )

    private class InMemoryFakePlayerRepository : PlayerRepository {
        private val store = linkedMapOf<UUID, Player>()

        override fun save(player: Player): Player {
            store[player.id] = player
            return player
        }

        override fun findByIdAndUserId(id: UUID, userId: UUID): Player? =
            store[id]?.takeIf { it.userId == userId }

        override fun findAllByUserId(userId: UUID): List<Player> =
            store.values.filter { it.userId == userId }.sortedByDescending { it.createdAt }

        override fun deleteByIdAndUserId(id: UUID, userId: UUID): Boolean {
            val target = store[id] ?: return false
            if (target.userId != userId) return false
            store.remove(id)
            return true
        }
    }
}
