FROM gradle:jdk21-alpine AS build
WORKDIR /app

COPY gradlew settings.gradle build.gradle ./
COPY gradle ./gradle
COPY resource-service/build.gradle ./resource-service/build.gradle
COPY song-service/build.gradle ./song-service/build.gradle

RUN chmod +x gradlew && ./gradlew :resource-service:dependencies --no-daemon

COPY resource-service/src ./resource-service/src
RUN ./gradlew :resource-service:assemble --no-daemon -x test

FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

COPY --from=build /app/resource-service/build/libs/*.jar app.jar

EXPOSE 8071
CMD ["java", "-jar", "app.jar"]
