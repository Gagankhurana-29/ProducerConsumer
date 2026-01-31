# Use official Java runtime as base image
FROM eclipse-temurin:22-jdk

# Set working directory in container
WORKDIR /app

# Copy Java source files
COPY ProducerConsumer.java .
COPY ProducerConsumerBlockingQueue.java .

# Compile Java files
RUN javac ProducerConsumer.java ProducerConsumerBlockingQueue.java

# Default command - run ProducerConsumer
CMD ["java", "ProducerConsumer"]

# Alternative: To run ProducerConsumerBlockingQueue instead, use:
# CMD ["java", "ProducerConsumerBlockingQueue"]
