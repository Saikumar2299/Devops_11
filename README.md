
# Java Hello DevOps Starter

A minimal, production-ready Java **Maven** project you can push to GitHub and use as a base for DevOps learning.

## What's included
- Maven project (`pom.xml`) targeting Java 17
- Sample app (`HelloApp`) and a JUnit 5 unit test
- `.gitignore` for Java/Maven/IDE files
- GitHub Actions workflow for CI (build & tests)
- Dockerfile to containerize the app
- Jenkinsfile (optional) for Jenkins pipelines
- Makefile for common tasks

## Prerequisites
- Java 17 (JDK)
- Maven 3.8+
- Git
- Docker (optional, for container build)

## Quick start
```bash
# Build & run tests
mvn -v
mvn clean verify

# Run the app
mvn -q exec:java -Dexec.mainClass=com.example.app.HelloApp

# Package a jar
mvn clean package
java -jar target/java-hello-devops-starter-1.0.0.jar

# Build Docker image
docker build -t hello-devops:latest .
docker run --rm hello-devops:latest
```

## GitHub: push steps
```bash
git init
git add .
git commit -m "Initial commit: Java DevOps starter"
git branch -M main
git remote add origin https://github.com/<your-username>/<your-repo>.git
git push -u origin main
```

## CI with GitHub Actions
- Workflow file: `.github/workflows/maven.yml`
- Runs on Ubuntu, caches Maven, builds and tests on every push/pull request.

## Jenkins (optional)
- Pipeline defined in `Jenkinsfile` using Maven and JDK 17.

## Project structure
```
java-hello-devops-starter/
├─ pom.xml
├─ Dockerfile
├─ Jenkinsfile
├─ Makefile
├─ .gitignore
├─ .editorconfig
├─ src/
│  ├─ main/java/com/example/app/HelloApp.java
│  └─ test/java/com/example/app/HelloAppTest.java
└─ .github/workflows/maven.yml
```
