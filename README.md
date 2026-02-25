 Threadpilot Insurance Microservices Assessment

1. Overview
This project demonstrates a microservices-based insurance platform built using Spring Boot.
The solution consists of two independent applications:
  Vehicle service
  Insurance service
Both applications are standalone projects and communicate via REST APIs.

The solution demonstrates:
- Microservice separation
- Runtime feature toggling
- Controlled feature rollout to subsets of users
- Test pyramid implementation
- CI-based continuous testing
- Safe delivery strategy using feature flags

2. Architecture & Design Decisions
  2.1 Microservice Separation
The system is split into two services:
VEHICLE SERVICE
- Manages vehicle information.
- Exposes REST endpoints to retrieve vehicle data.
INSURANE SERVICE
- Provides insurance offerings (Pet, Health, Car).
- Calls vehicle-service via rest template to get Car Insurance with vehicle details.
- Contains business logic and feature toggles.
This approach ensures:Clear functional boundaries, scalability, deployments and maintainability

3. FEATURE TOGGLING
  Feature toggles are implemented using configuration-driven properties in application.properties. They were manually written and we can update the values in boolean.

3.1 FEATURE TOGGLE ON CAR INSURANCE
  feature.car-insurance.enabled=true
  feature.car-insurance.allowed-users=123,999
 Car Insurance is only shown if:
  - The feature toggle is enabled
  - The user ID is present in the allowed-users list
This allows controlled rollout without code changes.

3.2 CAMPAIGN DISCOUNT
feature.discount.enabled=true
feature.discount.allowed-users=999
feature.discount.percentage=10
  - Discount is applied only if discount feature is enabled
  - The user is in the discount allowed list
  - Core features (Pet, Health Insurance) remain unaffected.
 
 4. TEST STRATEGY
    4.1 Unit Tests
      - Business logic validation
      - Feature toggle behavior
      - Discount calculation verification
    4.2 Integration Tests
      - Spring context loading
      - REST layer validation
      - Service wiring verification
 This ensures components work together correctly.

5. CONTINOUS INTEGRATION (CI/CD)
  A GitHub Actions pipeline is configured:
  File: .github/workflows/ci.yml
Pipeline actions:
- Trigger on push to main branch
- Set up Java 17
- Run mvn clean verify
- Execute all tests
- Fails build if tests fail
This ensures continuous testing and prevents the failed builds from being deployed.

6. SAFE DELIVERY
  Feature toggles separate:
Code Deployment from Feature Release
This enables:
- Deploying unfinished features safely
- Enabling features for selected users
- Simulating canary rollout
- Rolling back instantly via configuration change
This approach reduces risk to  business functionality.

7.RUNNING THE APPLICATION LOCALLY
  Step 1: Run vehicle-service
  cd service-vehicle
  mvn spring-boot:run
  It will run on http://localhost:8080/vehicles
  Step 2 : Run Insurance service
  cd insurance-service
  mvn spring-boot:run
  It will run on http://localhost:8081/insurances/123
  Sample API call : http://localhost:8081/insurances/999

8. EXTENSIBILITY
  The system is designed for extensibility:
  - New insurance types can be added inside insurance-service.
  - New feature toggles can be added via configuration properties.
  - Feature targeting can be expanded to environment-based or percentage-based rollout.
  - Services can be extended with database integration if required.
 
 9. ERROR HANDLING
Currently:
- Basic REST error handling is provided.
- Service calls are assuming valid vehicle-service availability.
Future improvements:
- We can add global exception handling
- we can add fallback handling for external service failures like if the vehicle service is down.

10. SECURITY
Potential enhancements:
- We can add authentication using Spring Security
- Protect endpoints with JWT
- Restrict feature toggles to authenticated roles

11. PERSONAL REFLECTION
    I am currently working with feature flags where we wrap up the code under a feature flag and if it is causing any issue we just turn it off so that the existing code runs smoothly.
    This assignment was interesting because it required building the complete microservices setup from scratch, including CI integration and test strategy.
    But one thing I could not complete was proper database integration, so I used hardcoded values.
    I would replace that with  storage and improve error handling. 
    And also I found something interesting here was building everything from scratch — setting up two services, wiring them together, adding CI, writing tests, and managing feature toggles manually through configuration.
    In Guidewire, many things like permissions and feature falgs are handled through built-in configurations with minimal coding.
    This assessment helped me understand what actually happens underneath and i understood how do we link git in Intellij without having it,
     as in project we directly get the studio setup and we just add our credentials to use git and mostly we don't even use git as everything is done internally in studio.
    So, i felt this was a nice pratice just to add everything and write commands to push the code.
NOTE : 1 file named DS_Store was added unintentionally and it just got stuck there. Please ignore that. 

