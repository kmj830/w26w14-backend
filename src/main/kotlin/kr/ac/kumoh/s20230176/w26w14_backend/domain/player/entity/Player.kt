package kr.ac.kumoh.s20230176.w26w14_backend.domain.player.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.OffsetDateTime
import java.util.UUID

/**
 * FC 온라인 선수 스카우트 JPA 엔티티.
 * Supabase PostgreSQL의 public.players 테이블과 1:1 매핑된다.
 * Spring Boot Hibernate의 camelCase -> snake_case 물리 네이밍 전략을 따르며,
 * TEXT 컬럼은 ddl-auto: validate 검증 일치를 위해 명시적으로 columnDefinition을 지정한다.
 */
@Entity
@Table(name = "players")
class Player(
    @Id
    val id: UUID = UUID.randomUUID(),

    @Column(name = "created_at", nullable = false, updatable = false)
    val createdAt: OffsetDateTime = OffsetDateTime.now(),

    @Column(name = "user_id", nullable = false, updatable = false)
    val userId: UUID,

    // 넥슨 FC 온라인 선수 고유 식별자(SPID = 시즌ID * 1,000,000 + PID). 수동 등록 시 생략 가능
    @Column(name = "spid")
    var spid: Int? = null,

    @Column(name = "name", columnDefinition = "TEXT", nullable = false)
    var name: String,

    @Column(name = "season", columnDefinition = "TEXT", nullable = false)
    var season: String,

    @Column(name = "position", columnDefinition = "TEXT", nullable = false)
    var position: String,

    @Column(name = "ovr", nullable = false)
    var ovr: Int,

    @Column(name = "salary", nullable = false)
    var salary: Int,

    @Column(name = "grade", nullable = false)
    var grade: Int,

    @Column(name = "nationality", columnDefinition = "TEXT", nullable = false)
    var nationality: String,

    @Column(name = "club", columnDefinition = "TEXT", nullable = false)
    var club: String,

    @Column(name = "preferred_foot", columnDefinition = "TEXT", nullable = false)
    var preferredFoot: String,

    @Column(name = "rating", nullable = false)
    var rating: Int,

    @Column(name = "image_url", columnDefinition = "TEXT", nullable = false)
    var imageUrl: String,

    @Column(name = "season_image_url", columnDefinition = "TEXT")
    var seasonImageUrl: String? = null,

    @Column(name = "review", columnDefinition = "TEXT", nullable = false)
    var review: String
)
