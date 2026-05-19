#Start with a basse image contaning Java runtime
FROM openjdk:27-ea-jdk

#Information around who maintains the image
MAINTAINER fatylamine.com

#Add the application's jar to the image
COPY target/accounts-0.0.1-SNAPSHOT.jar accounts-0.0.1-SNAPSHOT.jar

#Execute the application
ENTRYPOINT ["java", "-jar", "accounts-0.0.1-SNAPSHOT.jar"]