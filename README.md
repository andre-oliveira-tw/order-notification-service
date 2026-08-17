# Order Notification Service

Event-driven order processing system — Java/Spring Boot, TypeScript Lambda, SQS, Azure DevOps CI/CD.
Stack: Java · TypeScript · AWS · Azure DevOps

---

## Progress

### Phase 1 — Java Spring Boot (local)
- [x] Bootstrap project via Spring Initializr (Spring Boot 4.1.0, Maven, Java 17)
- [x] Verify app starts: Tomcat on 8080, H2 in-memory database connected
- [x] Create `Order` JPA entity
- [x] Create `OrderRepository` (Spring Data)
- [x] Create `OrderService`
- [x] Create `OrderController` — `POST /orders` and `GET /orders/{id}`
- [x] Test endpoints with `curl`
- [x] Git commit + phase summary

### Phase 2 — SQS Listener (Spring Cloud AWS + ElasticMQ)
- [x] Add Spring Cloud AWS dependency (4.1.0)
- [x] Start ElasticMQ via Colima (`docker run softwaremill/elasticmq`)
- [x] Configure SQS queue locally
- [x] Add `@SqsListener` — dedicated `OrderMessageListener` class
- [x] Test message consumption end-to-end locally
- [x] Git commit + phase summary

### Phase 3 — TypeScript Lambda
- [x] Bootstrap Lambda project with TypeScript
- [x] Define Zod validation schema for order payload
- [x] Implement Lambda handler (`APIGatewayProxyEvent`)
- [x] Publish validated message to SQS (AWS SDK v3)
- [x] Test locally with Node.js direct invocation
- [x] Git commit + phase summary

### Phase 4 — Azure DevOps Pipeline
- [x] Write `azure-pipelines.yml` — Java and TypeScript build stages
- [x] Add artifact publish/download between stages
- [x] Define deploy stages (Lambda + ECS) conceptually
- [x] Add environment approval gate for production
- [x] Git commit + phase summary

### Phase 5 — Architecture Review
- [x] Whiteboard the full architecture end-to-end
- [x] Justify each AWS service choice (SQS vs SNS vs EventBridge, ECS vs Lambda, etc.)
- [x] Walk through interview question map per pillar (AWS, Azure DevOps, Java, TypeScript)

---

## Architecture

```
[curl/client]
    │ HTTP POST /orders
    ▼
[API Gateway] → [Lambda TypeScript] → [SQS] → [ECS Fargate Java/Spring Boot] → [RDS]
                                                                              → [SNS notification]
```

CI/CD: Azure DevOps pipeline → AWS
