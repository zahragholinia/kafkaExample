# Kafka Example

A Spring Boot application demonstrating event-driven communication with Apache Kafka.

This project shows how a Spring Boot application can produce and consume messages through Kafka topics and consumer groups.

## Architecture

```text
                    ┌─────────────────────┐
                    │   Spring Boot API   │
                    │      Controller     │
                    └──────────┬──────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │   Kafka Producer    │
                    │    KafkaTemplate    │
                    └──────────┬──────────┘
                               │
                               ▼
                    ┌─────────────────────┐
                    │    Apache Kafka     │
                    │                     │
                    │   Topic A / Topic B │
                    └──────────┬──────────┘
                               │
                    ┌──────────┴──────────┐
                    ▼                     ▼
             ┌─────────────┐       ┌─────────────┐
             │  Consumer A │       │  Consumer B │
             │  Group A    │       │  Group B    │
             └─────────────┘       └─────────────┘
```

## What This Project Demonstrates:

* Kafka Producer and Consumer
* Spring Kafka integration
* Kafka Topics
* Consumer Groups
* Asynchronous message processing
* Message serialization and deserialization
* Event-driven communication
* Basic Kafka configuration

## Message Flow

```text
HTTP Request
     │
     ▼
Spring Boot Controller
     │
     ▼
Kafka Producer
     │
     ▼
Kafka Topic
     │
     ▼
Kafka Consumer
     │
     ▼
Message Processing
```

## Key Kafka Concepts

### Producer

The producer sends messages to Kafka using Spring's `KafkaTemplate`.

### Consumer

Consumers listen to Kafka topics and process incoming messages.

### Consumer Group

Consumers are organized into consumer groups. Kafka distributes partitions of a topic among consumers within the same group.

Different consumer groups can independently consume the same topic.

### Topic

A Kafka topic is the logical channel where messages are published and consumed.

## Technology Stack

* Java 21
* Spring Boot
* Spring Kafka
* Apache Kafka
* Maven

## Running the Project

Start a Kafka instance and configure the Kafka bootstrap server in the application configuration.

Then run:

```bash
./mvnw spring-boot:run
```

Or:

```bash
mvn spring-boot:run
```

## Learning Goals

This project was created to explore Kafka-based asynchronous communication and understand the fundamental concepts behind event-driven backend systems.
