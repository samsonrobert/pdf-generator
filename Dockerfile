FROM amazoncorretto:21-alpine-jdk
MAINTAINER samsonrobert

COPY target/pdf-generator-0.0.1-SNAPSHOT.jar pdf-generator-0.0.1-SNAPSHOT.jar
EXPOSE 8085
ENTRYPOINT ["java", "-jar", "/pdf-generator-0.0.1-SNAPSHOT.jar"]