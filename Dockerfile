# Use official Eclipse Temurin image (recommended OpenJDK)
FROM eclipse-temurin:17-jdk-jammy



# Copy the jar file
COPY target/StudentManagementSystem.jar StudentManagementSystem.jar

# Run the application
ENTRYPOINT ["java", "-jar", "StudentManagementSystem.jar"]
