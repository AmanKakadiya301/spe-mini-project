FROM eclipse-temurin:17-jdk

WORKDIR /app

COPY target/scientific-calculator-1.0-SNAPSHOT.jar app.jar

# CMD ["java","-jar","app.jar"]
CMD ["bash","-c","while true; do sleep 1000; done"]
