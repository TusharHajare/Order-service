#Base image
FROM eclipse-temurin:17-jdk

#In that image where we to store .jar file
WORKDIR /app

COPY target/order_service-0.0.1-SNAPSHOT.jar app.jar

#Runs container on 8082
EXPOSE 9090

#Image starts from here
ENTRYPOINT ["java","-jar","app.jar"]