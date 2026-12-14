FROM eclipse-temurin:17-jre
WORKDIR /app
COPY target/simple-calculator-jenkins-1.0-SNAPSHOT.jar app.jar
ENTRYPOINT ["java", "-cp", "app.jar", "com.calculator.Calculator"]