FROM maven:3.9-eclipse-temurin-8 AS build
WORKDIR /app
COPY . .
RUN mvn -B -DskipTests package

FROM tomcat:8.5-jdk8-temurin
WORKDIR /usr/local/tomcat
RUN rm -rf webapps/*
COPY --from=build /app/webapp/target/webapp.war webapps/ROOT.war
EXPOSE 8080
CMD ["catalina.sh", "run"]
