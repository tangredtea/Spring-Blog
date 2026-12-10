# syntax=docker/dockerfile:1
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /build
COPY pom.xml ./
COPY src ./src
RUN --mount=type=cache,target=/root/.m2/repository mvn -B -ntp package

FROM eclipse-temurin:21-jre-jammy
LABEL org.opencontainers.image.source="https://github.com/tangredtea/Spring-Blog"
ENV TZ=Asia/Shanghai \
    JAVA_OPTS="-Dfile.encoding=UTF-8 -Duser.timezone=Asia/Shanghai" \
    JVM_OPTS="-Xmx512m -Xms512m" \
    APP_OPTS=""
RUN command -v curl
WORKDIR /app
COPY --from=build /build/target/blog-1.0.0.jar app.jar
EXPOSE 8080
HEALTHCHECK --interval=15s --timeout=4s --start-period=40s --retries=5 \
  CMD ["curl", "-fsS", "--max-time", "3", "http://127.0.0.1:8080/actuator/health"]
ENTRYPOINT ["sh", "-c", "exec java $JAVA_OPTS $JVM_OPTS $APP_OPTS -jar app.jar"]
