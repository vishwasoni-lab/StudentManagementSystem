FROM gradle:8.11.0-jdk21-alpine AS build
WORKDIR /workspace

# Copy build metadata and sources then build the WAR (skipping tests for speed)
COPY build.gradle settings.gradle ./
COPY gradle gradle
COPY src src
COPY gradlew .
RUN chmod +x gradlew
RUN ./gradlew bootWar -x test

FROM tomcat:10.1-jdk21-temurin
WORKDIR /usr/local/tomcat

# Remove default webapps so our app is served as ROOT
RUN rm -rf webapps/*
COPY --from=build /workspace/build/libs/*.war webapps/ROOT.war

EXPOSE 8080
ENV SPRING_PROFILES_ACTIVE=default
CMD ["catalina.sh", "run"]
