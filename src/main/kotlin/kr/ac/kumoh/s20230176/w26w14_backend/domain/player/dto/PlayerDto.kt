package kr.ac.kumoh.s20230176.w26w14_backend.domain.player.dto

import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.constraints.Max
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Pattern
import jakarta.validation.constraints.Positive
import kr.ac.kumoh.s20230176.w26w14_backend.domain.player.entity.Player
import java.time.OffsetDateTime
import java.util.UUID

/**
 * FC 온라인 선수 등록 요청 DTO.
 * 보안상 클라이언트가 타인의 userId를 위변조하지 못하도록 userId 필드는 포함하지 않고,
 * 컨트롤러에서 JWT(sub)로부터 추출한 userId를 toEntity(userId)에 전달한다.
 */
@Schema(description = "FC 온라인 선수 등록 요청")
data class CreatePlayerRequest(
    @field:Positive(message = "SPID는 양의 정수여야 합니다.")
    @field:Schema(description = "FC 온라인 선수 고유 ID (선택)", example = "864200104", nullable = true)
    val spid: Int? = null,

    @field:NotBlank(message = "선수명은 필수입니다.")
    @field:Schema(description = "선수명", example = "손흥민")
    val name: String,

    @field:NotBlank(message = "시즌명은 필수입니다.")
    @field:Schema(description = "시즌명 (예: ICON TM, 26 TOTY, 26 TOTS, TK)", example = "TK")
    val season: String,

    @field:NotBlank(message = "포지션은 필수입니다.")
    @field:Pattern(
        regexp = "^(ST|CF|LW|RW|LF|RF|CAM|CM|CDM|LM|RM|CB|LB|RB|LWB|RWB|SW|GK)$",
        message = "유효한 FC 온라인 포지션 코드가 아닙니다."
    )
    @field:Schema(description = "세부 포지션", example = "LW")
    val position: String,

    @field:Min(value = 1, message = "OVR은 1 이상이어야 합니다.")
    @field:Max(value = 150, message = "OVR은 150 이하여야 합니다.")
    @field:Schema(description = "오버롤 (1~150)", example = "117")
    val ovr: Int,

    @field:Min(value = 1, message = "급여는 1 이상이어야 합니다.")
    @field:Max(value = 50, message = "급여는 50 이하여야 합니다.")
    @field:Schema(description = "급여 (1~50)", example = "28")
    val salary: Int,

    @field:Min(value = 1, message = "강화 단계는 1 이상이어야 합니다.")
    @field:Max(value = 13, message = "강화 단계는 13 이하여야 합니다.")
    @field:Schema(description = "강화 단계 (1~13강)", example = "5")
    val grade: Int = 1,

    @field:NotBlank(message = "국적은 필수입니다.")
    @field:Schema(description = "국적", example = "대한민국")
    val nationality: String,

    @field:NotBlank(message = "소속 클럽/팀컬러는 필수입니다.")
    @field:Schema(description = "소속 클럽 또는 대표 팀컬러", example = "대한민국 국가대표")
    val club: String,

    @field:NotBlank(message = "주발 정보는 필수입니다.")
    @field:Schema(description = "주발 및 양발 정보", example = "양발 (5/5)")
    val preferredFoot: String,

    @field:Min(value = 1, message = "평점은 1 이상이어야 합니다.")
    @field:Max(value = 5, message = "평점은 5 이하여야 합니다.")
    @field:Schema(description = "체감 별점 (1~5)", example = "5")
    val rating: Int,

    @field:NotBlank(message = "이미지 URL은 필수입니다.")
    @field:Pattern(
        regexp = "^https?://.*",
        message = "이미지 URL은 http:// 또는 https://로 시작해야 합니다."
    )
    @field:Schema(
        description = "선수 액션샷 또는 프로필 이미지 URL",
        example = "https://fco.dn.nexoncdn.co.kr/live/externalAssets/common/playersAction/p864200104.png"
    )
    val imageUrl: String,

    @field:Pattern(
        regexp = "^https?://.*",
        message = "시즌 배지 URL은 http:// 또는 https://로 시작해야 합니다."
    )
    @field:Schema(
        description = "시즌 배지 이미지 URL (선택)",
        example = "https://ssl.nexon.com/s2/game/fc/online/obt/externalAssets/new/season/tk.png",
        nullable = true
    )
    val seasonImageUrl: String? = null,

    @field:NotBlank(message = "체감 리뷰는 필수입니다.")
    @field:Schema(
        description = "인게임 체감 리뷰 및 활용 메모",
        example = "양발 감아차기 궤적이 독보적이며 역습 침투 속도가 매우 빠름."
    )
    val review: String
) {
    /** 요청 DTO를 JWT 기반 userId가 바인딩된 Player 엔티티로 변환한다. */
    fun toEntity(userId: UUID): Player = Player(
        userId = userId,
        spid = spid,
        name = name.trim(),
        season = season.trim(),
        position = position.trim().uppercase(),
        ovr = ovr,
        salary = salary,
        grade = grade,
        nationality = nationality.trim(),
        club = club.trim(),
        preferredFoot = preferredFoot.trim(),
        rating = rating,
        imageUrl = imageUrl.trim(),
        seasonImageUrl = seasonImageUrl?.trim()?.takeIf { it.isNotEmpty() },
        review = review.trim()
    )
}

/**
 * FC 온라인 선수 수정 요청 DTO.
 */
@Schema(description = "FC 온라인 선수 수정 요청")
data class UpdatePlayerRequest(
    @field:Positive(message = "SPID는 양의 정수여야 합니다.")
    @field:Schema(description = "FC 온라인 선수 고유 ID (선택)", example = "864200104", nullable = true)
    val spid: Int? = null,

    @field:NotBlank(message = "선수명은 필수입니다.")
    @field:Schema(description = "선수명", example = "손흥민")
    val name: String,

    @field:NotBlank(message = "시즌명은 필수입니다.")
    @field:Schema(description = "시즌명", example = "TK")
    val season: String,

    @field:NotBlank(message = "포지션은 필수입니다.")
    @field:Pattern(
        regexp = "^(ST|CF|LW|RW|LF|RF|CAM|CM|CDM|LM|RM|CB|LB|RB|LWB|RWB|SW|GK)$",
        message = "유효한 FC 온라인 포지션 코드가 아닙니다."
    )
    @field:Schema(description = "세부 포지션", example = "ST")
    val position: String,

    @field:Min(value = 1, message = "OVR은 1 이상이어야 합니다.")
    @field:Max(value = 150, message = "OVR은 150 이하여야 합니다.")
    @field:Schema(description = "오버롤 (1~150)", example = "121")
    val ovr: Int,

    @field:Min(value = 1, message = "급여는 1 이상이어야 합니다.")
    @field:Max(value = 50, message = "급여는 50 이하여야 합니다.")
    @field:Schema(description = "급여 (1~50)", example = "28")
    val salary: Int,

    @field:Min(value = 1, message = "강화 단계는 1 이상이어야 합니다.")
    @field:Max(value = 13, message = "강화 단계는 13 이하여야 합니다.")
    @field:Schema(description = "강화 단계 (1~13강)", example = "8")
    val grade: Int,

    @field:NotBlank(message = "국적은 필수입니다.")
    @field:Schema(description = "국적", example = "대한민국")
    val nationality: String,

    @field:NotBlank(message = "소속 클럽/팀컬러는 필수입니다.")
    @field:Schema(description = "소속 클럽 또는 대표 팀컬러", example = "토트넘 홋스퍼")
    val club: String,

    @field:NotBlank(message = "주발 정보는 필수입니다.")
    @field:Schema(description = "주발 및 양발 정보", example = "양발 (5/5)")
    val preferredFoot: String,

    @field:Min(value = 1, message = "평점은 1 이상이어야 합니다.")
    @field:Max(value = 5, message = "평점은 5 이하여야 합니다.")
    @field:Schema(description = "체감 별점 (1~5)", example = "5")
    val rating: Int,

    @field:NotBlank(message = "이미지 URL은 필수입니다.")
    @field:Pattern(
        regexp = "^https?://.*",
        message = "이미지 URL은 http:// 또는 https://로 시작해야 합니다."
    )
    @field:Schema(
        description = "선수 액션샷 또는 프로필 이미지 URL",
        example = "https://fco.dn.nexoncdn.co.kr/live/externalAssets/common/playersAction/p864200104.png"
    )
    val imageUrl: String,

    @field:Pattern(
        regexp = "^https?://.*",
        message = "시즌 배지 URL은 http:// 또는 https://로 시작해야 합니다."
    )
    @field:Schema(
        description = "시즌 배지 이미지 URL (선택)",
        example = "https://ssl.nexon.com/s2/game/fc/online/obt/externalAssets/new/season/tk.png",
        nullable = true
    )
    val seasonImageUrl: String? = null,

    @field:NotBlank(message = "체감 리뷰는 필수입니다.")
    @field:Schema(description = "인게임 체감 리뷰 및 활용 메모", example = "8카 업그레이드 후 슈팅 파워와 가속력이 눈에 띄게 향상됨.")
    val review: String
)

/**
 * FC 온라인 선수 조회 응답 DTO.
 * 엔티티를 컨트롤러 밖으로 직접 노출하지 않고 불변 DTO로 직렬화한다.
 */
@Schema(description = "FC 온라인 선수 응답")
data class PlayerResponse(
    val id: UUID,
    val createdAt: OffsetDateTime,
    val userId: UUID,
    val spid: Int?,
    val name: String,
    val season: String,
    val position: String,
    val positionGroup: String,
    val ovr: Int,
    val salary: Int,
    val grade: Int,
    val nationality: String,
    val club: String,
    val preferredFoot: String,
    val rating: Int,
    val imageUrl: String,
    val seasonImageUrl: String?,
    val review: String
) {
    companion object {
        private val FW_POSITIONS = setOf("ST", "CF", "LW", "RW", "LF", "RF")
        private val MF_POSITIONS = setOf("CAM", "CM", "CDM", "LM", "RM")
        private val DF_POSITIONS = setOf("CB", "LB", "RB", "LWB", "RWB", "SW")

        /** 세부 포지션 코드를 대분류(FW/MF/DF/GK)로 변환한다. */
        fun resolvePositionGroup(position: String): String = when (position.uppercase()) {
            in FW_POSITIONS -> "FW"
            in MF_POSITIONS -> "MF"
            in DF_POSITIONS -> "DF"
            "GK" -> "GK"
            else -> "ETC"
        }

        fun from(player: Player): PlayerResponse = PlayerResponse(
            id = player.id,
            createdAt = player.createdAt,
            userId = player.userId,
            spid = player.spid,
            name = player.name,
            season = player.season,
            position = player.position,
            positionGroup = resolvePositionGroup(player.position),
            ovr = player.ovr,
            salary = player.salary,
            grade = player.grade,
            nationality = player.nationality,
            club = player.club,
            preferredFoot = player.preferredFoot,
            rating = player.rating,
            imageUrl = player.imageUrl,
            seasonImageUrl = player.seasonImageUrl,
            review = player.review
        )
    }
}
