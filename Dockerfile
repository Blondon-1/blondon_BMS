# Use OpenJDK 17 as the base image
FROM openjdk:17-slim

# Set the working directory inside the container
WORKDIR /app

# Copy the JAR file into the container
COPY BusM.jar /app/BusM.jar

# Command to run the application
CMD ["java", "-jar", "BusM.jar"]
