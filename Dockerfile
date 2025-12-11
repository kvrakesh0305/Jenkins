FROM eclipse-temurin:17-jdk
COPY target/jenkins.jar jenkins.jar
CMD ["java","-jar","jenkins.jar"]
