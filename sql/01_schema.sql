-- ============================================================================
-- FC Online 스카우트 노트 - Supabase PostgreSQL DDL
-- 테이블: public.players (사용자별 FC 온라인 선수 스카우트 목록)
-- Supabase SQL Editor에서 실행하세요.
-- ============================================================================

-- 기존 테이블을 초기화하고 다시 생성할 때 사용
DROP TABLE IF EXISTS public.players;

CREATE TABLE public.players (
    id               UUID        DEFAULT gen_random_uuid() PRIMARY KEY,
    created_at       TIMESTAMPTZ DEFAULT NOW() NOT NULL,
    user_id          UUID        DEFAULT auth.uid() NOT NULL,
    spid             INT         CHECK (spid IS NULL OR spid > 0),
    name             TEXT        NOT NULL,
    season           TEXT        NOT NULL,
    position         TEXT        NOT NULL,
    ovr              INT         CHECK (ovr >= 1 AND ovr <= 150) NOT NULL,
    salary           INT         CHECK (salary >= 1 AND salary <= 50) NOT NULL,
    grade            INT         CHECK (grade >= 1 AND grade <= 13) NOT NULL DEFAULT 1,
    nationality      TEXT        NOT NULL,
    club             TEXT        NOT NULL,
    preferred_foot   TEXT        NOT NULL,
    rating           INT         CHECK (rating >= 1 AND rating <= 5) NOT NULL,
    image_url        TEXT        NOT NULL,
    season_image_url TEXT,
    review           TEXT        NOT NULL,

    CONSTRAINT players_user_id_fkey
        FOREIGN KEY (user_id) REFERENCES auth.users(id) ON DELETE CASCADE
);

-- 사용자별 최신 등록순 조회 성능 향상을 위한 복합 인덱스
CREATE INDEX IF NOT EXISTS players_user_id_created_at_idx
    ON public.players (user_id, created_at DESC);

-- 사용자별 포지션 필터 조회를 위한 복합 인덱스
CREATE INDEX IF NOT EXISTS players_user_id_position_idx
    ON public.players (user_id, position);

-- RLS(Row Level Security, 행 단위 보안) 활성화
ALTER TABLE public.players ENABLE ROW LEVEL SECURITY;

-- 인증된 사용자는 본인이 등록한 선수 데이터만 조회 가능
-- (select auth.uid()) 래핑으로 쿼리당 1회만 평가되도록 최적화
CREATE POLICY "players_select_own"
ON public.players
FOR SELECT
TO authenticated
USING ((SELECT auth.uid()) = user_id);

-- 인증된 사용자는 본인의 user_id로만 선수 데이터 등록 가능
CREATE POLICY "players_insert_own"
ON public.players
FOR INSERT
TO authenticated
WITH CHECK ((SELECT auth.uid()) = user_id);

-- 인증된 사용자는 본인이 등록한 선수 데이터만 수정 가능
CREATE POLICY "players_update_own"
ON public.players
FOR UPDATE
TO authenticated
USING ((SELECT auth.uid()) = user_id)
WITH CHECK ((SELECT auth.uid()) = user_id);

-- 인증된 사용자는 본인이 등록한 선수 데이터만 삭제 가능
CREATE POLICY "players_delete_own"
ON public.players
FOR DELETE
TO authenticated
USING ((SELECT auth.uid()) = user_id);
