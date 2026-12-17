FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline -B
COPY src ./src
RUN mvn clean package -DskipTests -B

FROM tomcat:11.0-jdk17-temurin
RUN rm -rf /usr/local/tomcat/webapps/*
RUN sed -i 's/port="8005"/port="-1"/' /usr/local/tomcat/conf/server.xml
COPY --from=build /app/target/*.war /usr/local/tomcat/webapps/ROOT.war
EXPOSE 8080
CMD sed -i "s/port=\"[0-9]*\" protocol=\"HTTP\/1\.1\"/port=\"${PORT:-8080}\" protocol=\"HTTP\/1.1\"/" /usr/local/tomcat/conf/server.xml && exec catalina.sh run
