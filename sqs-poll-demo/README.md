# sqs-poll-demo

Spring Boot 3.2.x project that demonstrates:
- Producer API that sends messages to SQS (LocalStack)
- Scheduled poller that polls SQS every 60 seconds and processes messages
- Moves failed messages to a DLQ

## Requirements
- Java 17+
- Maven 3.8+
- Docker (to run LocalStack)

## Start LocalStack (SQS)
```bash
docker run --rm -d -p 4566:4566 -p 4571:4571 --name localstack localstack/localstack
```

## Create queues (LocalStack / AWS CLI)
```bash
aws --endpoint-url=http://localhost:4566 sqs create-queue --queue-name demo-queue
aws --endpoint-url=http://localhost:4566 sqs create-queue --queue-name demo-dlq
```

To get the queue URL (example):
```bash
aws --endpoint-url=http://localhost:4566 sqs get-queue-url --queue-name demo-queue
```

## Build & Run
```bash
mvn clean package
mvn spring-boot:run
```

## Test
POST messages:
```
curl -X POST -H "Content-Type: text/plain" --data "Order 1" http://localhost:8080/sqs/send
curl -X POST -H "Content-Type: text/plain" --data "Order error" http://localhost:8080/sqs/send
curl -X POST -H "Content-Type: text/plain" --data "Order retry" http://localhost:8080/sqs/send
```

Poller runs every 60 seconds and will process messages; messages containing "error" will be moved to DLQ.
