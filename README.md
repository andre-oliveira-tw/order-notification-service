# bradesco-prep — Order Notification Service

Preparation challenge for a Systems Architect client engagement.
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
- [ ] Bootstrap Lambda project with TypeScript
- [ ] Define Zod validation schema for order payload
- [ ] Implement Lambda handler (`APIGatewayProxyEvent`)
- [ ] Publish validated message to SQS (AWS SDK v3)
- [ ] Test locally with SAM CLI (`docker run public.ecr.aws/sam/build-java17`)
- [ ] Git commit + phase summary

### Phase 4 — Azure DevOps Pipeline
- [ ] Write `build-pipeline.yml` — Java and TypeScript build stages
- [ ] Add artifact publish/download between stages
- [ ] Define deploy stages (Lambda + ECS) conceptually
- [ ] Add environment approval gate for production
- [ ] Git commit + phase summary

### Phase 5 — Architecture Review
- [ ] Whiteboard the full architecture end-to-end
- [ ] Justify each AWS service choice (SQS vs SNS vs EventBridge, ECS vs Lambda, etc.)
- [ ] Walk through interview question map per pillar (see CLAUDE.md)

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
