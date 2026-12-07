# =============================================================
# 1단계: Builder Stage (Gradle 빌드 환경)
# =============================================================
FROM eclipse-temurin:25-jdk-alpine AS builder

WORKDIR /build

# Gradle Wrapper 및 빌드 설정 파일 먼저 복사 (의존성 레이어 캐시 활용)
COPY gradlew .
COPY gradle gradle
COPY build.gradle.kts .
COPY settings.gradle.kts .

RUN chmod +x ./gradlew
# 의존성 사전 다운로드 (소스 코드만 변경 시 재다운로드 방지)
RUN ./gradlew dependencies --no-daemon

# 소스 코드 복사 후 실행 가능한 Fat JAR 빌드
COPY src src
RUN ./gradlew bootJar --no-daemon

# =============================================================
# 2단계: Runtime Stage (경량 JRE 실행 환경)
# =============================================================
FROM eclipse-temurin:25-jre-alpine

WORKDIR /app

# 보안을 위해 비루트(non-root) 사용자로 애플리케이션 실행
RUN addgroup -S appgroup && adduser -S appuser -G appgroup

# plain.jar를 제외하고 실행 가능한 bootJar(*-SNAPSHOT.jar)만 복사
COPY --from=builder /build/build/libs/*-SNAPSHOT.jar /app/app.jar
RUN chown appuser:appgroup /app/app.jar

USER appuser

EXPOSE 8080

# Render 무료 플랜(512MB RAM) OOM 방지를 위해 힙 메모리 비율 제한
ENTRYPOINT ["java", "-XX:MaxRAMPercentage=75.0", "-Djava.security.egd=file:/dev/./urandom", "-jar", "app.jar"]
