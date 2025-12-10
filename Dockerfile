FROM eclipse-temurin:17-jdk

COPY target/shipping-service-0.0.1-SNAPSHOT.jar shipping-service-0.0.1-SNAPSHOT.jar

ENTRYPOINT [ "java", "-jar", "shipping-service-0.0.1-SNAPSHOT.jar" ]