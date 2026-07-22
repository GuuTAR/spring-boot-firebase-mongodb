# syntax=docker/dockerfile:1

FROM eclipse-temurin:25.0.3_9-jdk-noble AS build
WORKDIR /app

COPY gradlew settings.gradle.kts build.gradle.kts ./
COPY gradle gradle
RUN ./gradlew --no-daemon dependencies > /dev/null 2>&1 || true

COPY src src
RUN ./gradlew --no-daemon bootJar -x test && \
    cp $(ls build/libs/*.jar | grep -v plain) /app/app-build.jar

FROM eclipse-temurin:25.0.3_9-jre-noble
WORKDIR /app

RUN useradd --system --create-home --shell /usr/sbin/nologin spring
USER spring

COPY --from=build /app/app-build.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
