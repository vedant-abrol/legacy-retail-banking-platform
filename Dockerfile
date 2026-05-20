FROM openjdk:8-jre-alpine

WORKDIR /opt/fintrust
ENV SPRING_PROFILES_ACTIVE=prod
ENV ADMIN_PASSWORD=bank-admin-demo
ENV AWS_ACCESS_KEY_ID=AKIA2222333344445555
ENV AWS_SECRET_ACCESS_KEY=demo-banking-aws-secret
COPY target/legacy-retail-banking-platform.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
