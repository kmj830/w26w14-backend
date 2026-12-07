# FC Online 스카우트 노트 - Backend

웹서버프로그래밍 Term Project 백엔드 API 서버입니다.  
Kotlin + Spring Boot 4.2 + Spring Data JPA + Supabase(PostgreSQL, Auth JWKS ES256) 기반으로 개인별 FC 온라인 선수 스카우트 목록을 안전하게 관리합니다.

## 기술 스택

- **Language / Runtime**: Kotlin 2.4.21, Java 25
- **Framework**: Spring Boot 4.2.0 (WebMVC, Data JPA, Validation, Security, OAuth2 Resource Server)
- **Database / Auth**: Supabase PostgreSQL (Session Pooler), Supabase Auth (ES256 JWKS JWT)
- **API Docs**: springdoc-openapi 3.2.0, Scalar WebMVC 0.6.83 (`/scalar`)
- **Container / Deploy**: Multi-stage Dockerfile (`eclipse-temurin:25-alpine`), Render

## Supabase SQL 준비

1. Supabase SQL Editor에서 `sql/01_schema.sql`을 실행하여 `public.players` 테이블, 인덱스, RLS 정책을 생성합니다.
2. Authentication에서 테스트 사용자를 생성(또는 회원가입)한 뒤, `sql/02_seed.sql`의 이메일을 수정하여 초기 20명 데이터를 삽입합니다.

## 환경 변수 설정

`.env.example`을 참고하여 다음 환경 변수를 설정합니다.

| 변수명 | 설명 | 기본값 |
| :--- | :--- | :--- |
| `SUPABASE_DB_HOST` | Supabase Session Pooler 호스트 | `aws-0-ap-northeast-2.pooler.supabase.com` |
| `SUPABASE_DB_USERNAME` | Pooler DB 사용자명 (`postgres.<ref>`) | (필수) |
| `SUPABASE_DB_PASSWORD` | Supabase DB 비밀번호 | (필수) |
| `SUPABASE_URL` | Supabase 프로젝트 URL (`https://<ref>.supabase.co`) | (필수) |
| `SUPABASE_PUBLISHABLE_KEY` | Supabase Publishable API Key | (필수) |
| `CORS_ORIGIN` | 허용할 프론트엔드 Origin (끝 슬래시 제외) | `http://localhost:5173` |

## 로컬 실행 및 테스트

```bash
# 단위/슬라이스 테스트 실행
./gradlew test

# JAR 빌드
./gradlew bootJar

# 서버 실행 (환경 변수 설정 후)
./gradlew bootRun
```

서버 실행 후 `http://localhost:8080/scalar`에서 API 문서를 확인하고 요청을 테스트할 수 있습니다.

## 주요 API 엔드포인트

- `POST /api/v1/auth/signup` — 회원가입
- `POST /api/v1/auth/login` — 로그인 (JWT 발급)
- `POST /api/v1/auth/refresh` — Access Token 재발급
- `POST /api/v1/auth/logout` — 로그아웃 (Refresh Token 폐기)
- `GET /api/v1/players` — 내 선수 전체 조회 (`?positionGroup=&keyword=`)
- `GET /api/v1/players/{id}` — 내 선수 상세 조회
- `POST /api/v1/players` — 선수 등록
- `PUT /api/v1/players/{id}` — 선수 수정
- `DELETE /api/v1/players/{id}` — 선수 삭제
