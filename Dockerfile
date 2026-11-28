
# Build mərhələsi
FROM eclipse-temurin:17-jdk AS build

WORKDIR /app

# Gradle faylları
COPY gradlew .
COPY gradle ./gradle
COPY build.gradle .
COPY settings.gradle .

RUN chmod +x gradlew

# Layihənin mənbə kodları
COPY src ./src

# Spring Boot tətbiqini build et
RUN ./gradlew clean bootJar --no-daemon

# Runtime mərhələsi
FROM eclipse-temurin:17-jre

WORKDIR /app

# Plain JAR deyil, Spring Boot JAR faylını götür
COPY --from=build /app/build/libs/ /tmp/jars/

RUN find /tmp/jars -maxdepth 1 -name "*.jar" ! -name "*-plain.jar" -exec cp {} /app/app.jar \;

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
