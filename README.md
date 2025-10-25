    # SupplyChain Demo - Complete (with Docker, Run Configs, Frontend scaffold)

This package includes:
- config-server, api-gateway, product-service, order-service (Spring Boot + H2)
- Dockerfiles and docker-compose to build/run the stack
- IntelliJ run configurations so you can run services directly from the IDE
- A lightweight frontend scaffold (webpack + axios) to call the API Gateway

## IntelliJ
1. Open this folder in IntelliJ (File > Open)
2. Import Maven projects and download dependencies
3. Ensure Project SDK is Java 17
4. You should see run configurations under Run/Debug Configurations: ConfigServer, ProductService, OrderService, ApiGateway
5. Run them in this order: ConfigServer -> ProductService -> OrderService -> ApiGateway

## Docker
Build and run with Docker Compose:

    docker compose build
    docker compose up

## Frontend
- To run frontend locally:
    cd frontend-angular
    npm install
    npm run start
- Frontend will open at http://localhost:4200 and call API Gateway at http://localhost:8080

