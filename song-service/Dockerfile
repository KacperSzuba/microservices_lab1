FROM gradle:jdk21-alpine AS build
WORKDIR /app

COPY gradlew settings.gradle build.gradle ./
COPY gradle ./gradle
COPY resource-service/build.gradle ./resource-service/build.gradle
COPY song-service/build.gradle ./song-service/build.gradle

RUN chmod +x gradlew && ./gradlew :song-service:dependencies --no-daemon

COPY song-service/src ./song-service/src
RUN ./gradlew :song-service:assemble --no-daemon -x test

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

COPY --from=build /app/song-service/build/libs/*.jar app.jar

EXPOSE 8072
CMD ["java", "-jar", "app.jar"]
