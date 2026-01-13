
.PHONY: build test run docker

build:
	mvn -q clean package

test:
	mvn -q test

run:
	mvn -q exec:java -Dexec.mainClass=com.example.app.HelloApp

docker:
	docker build -t hello-devops:latest .
	docker run --rm hello-devops:latest
