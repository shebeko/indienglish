# Indienglish

**Indienglish** is a web-based English learning platform built around carefully curated quizzes with calibrated difficulty levels.

The platform helps users practice English through short quizzes covering grammar, idioms, phrasal verbs and other topics. Questions are organized by category and difficulty, allowing users to choose what they want to practice or simply start a quiz with a random selection of questions.

The platform focuses on a simple and accessible learning experience:

- Carefully curated questions with calibrated difficulty levels
- Short quizzes with up to 7 questions
- A variety of categories, including grammar, idioms and phrasal verbs
- Multiple difficulty levels
- Flexible quiz selection by categories, difficulty and source
- No registration required
- No advertisements

**Live demo:** https://indienglish.rocks

## Screenshots

### Quiz Setup

![Quiz_Setup](docs/images/HomePage.png)

### Quiz Session

![Quiz_Session](docs/images/QuizSession.png)

### Quiz Results

![Quiz_Results](docs/images/QuizResults.png)

## Technology Stack

### Frontend

- React 19.3
- TypeScript 6.0
- Vite 8.3
- Chakra UI 3.37
- TanStack Query 5.105
- Zustand 5.0
- React Router 7.18
- React Hook Form 7.92
- Zod 4.6
- Axios 1.20

### Backend

- Java 25
- Spring Boot 4.2.1
- Spring Data JPA
- Spring Security
- Hibernate ORM 7.4.5
- PostgreSQL 18.6
- Flyway
- MapStruct 1.6.3
- Maven

### Testing

- JUnit 6
- Spring Boot Test
- Spring Security Test
- Spring Data JPA Test
- Spring WebMVC Test
- Testcontainers 2.0.5

### Infrastructure & Deployment

- Kubernetes (K3s) — container orchestration
- Helm — application packaging and deployment configuration
- GitLab CI/CD — automated backend testing, Docker image builds and publishing
- GitOps — automated image tag updates in a separate GitOps repository
- Argo CD — GitOps-based deployment and synchronization
- Traefik — ingress routing, TLS termination and rate limiting
