# jenkins-hello-web

## Build

```bash
mvn clean package
```

## Run

```bash
java -jar target/jenkins-hello-web-1.0.0.jar
```

## Endpoints

- `GET /hello` -> `Hello Jenkins`
- `GET /health` -> `ok`

## Linux Deploy

```bash
chmod +x start.sh
./start.sh
```
