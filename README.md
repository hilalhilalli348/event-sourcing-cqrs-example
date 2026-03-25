# Event Sourcing CQRS Example

Language / Dil: [English](#english) | [Azərbaycanca](#azərbaycan-dili)

## English

This project is a simple **CQRS + Event Sourcing** example built with **Spring Boot**, **Axon Framework**, and **PostgreSQL**.

It contains two services:

- `command-service`: handles write operations such as creating an account and depositing money
- `query-service`: handles read operations such as fetching the current account balance

Infrastructure is provided with Docker Compose:

- `Axon Server`: command and query routing, event store integration
- `PostgreSQL`: read model database for query side

## Project Structure

- `command-service`
- `query-service`
- `common`
- `docker-compose.yml`

## Requirements

- Java 21
- Docker and Docker Compose

## How to Start

### 1. Start infrastructure

From the project root:

```bash
docker compose up -d
```

This starts:

- Axon Server on `http://localhost:8024`
- PostgreSQL on `localhost:5432`

### 2. Start the command service

```bash
./gradlew :command-service:bootRun
```

Command service runs on:

```text
http://localhost:8080
```

### 3. Start the query service

Open a second terminal and run:

```bash
./gradlew :query-service:bootRun
```

Query service runs on:

```text
http://localhost:8079
```

## Example API Usage

### Create account

```bash
curl -X POST http://localhost:8080/accounts \
  -H "Content-Type: application/json" \
  -d '{"initialBalance":100}'
```

Example response:

```json
{
  "accountId": "generated-uuid"
}
```

### Deposit money

Replace `{accountId}` with the returned account id:

```bash
curl -X PUT http://localhost:8080/accounts/{accountId}/deposit \
  -H "Content-Type: application/json" \
  -d '{"amount":50}'
```

### Get account balance

```bash
curl http://localhost:8079/accounts/{accountId}/balance
```

Example response:

```json
{
  "balance": 150
}
```

## Notes

- Start infrastructure first
- Then start `command-service`
- Then start `query-service`
- The query side stores balance data in PostgreSQL

---

## Azərbaycan dili

Bu layihə **Spring Boot**, **Axon Framework** və **PostgreSQL** ilə yazılmış sadə **CQRS + Event Sourcing** nümunəsidir.

Layihədə iki servis var:

- `command-service`: account yaratmaq və balans artırmaq kimi write əməliyyatlarını idarə edir
- `query-service`: cari balansı oxumaq kimi read əməliyyatlarını idarə edir

İnfrastruktur `docker-compose.yml` ilə qaldırılır:

- `Axon Server`: command/query routing və event store inteqrasiyası
- `PostgreSQL`: query tərəfində read model bazası

## Layihə Strukturu

- `command-service`
- `query-service`
- `common`
- `docker-compose.yml`

## Tələblər

- Java 21
- Docker və Docker Compose

## Layihəni Necə Başlatmaq Olar

### 1. İnfrastrukturu işə sal

Layihənin kök qovluğunda:

```bash
docker compose up -d
```

Bu əmrlə aşağıdakılar ayağa qalxır:

- Axon Server: `http://localhost:8024`
- PostgreSQL: `localhost:5432`

### 2. Command service-i işə sal

```bash
./gradlew :command-service:bootRun
```

Servis bu portda açılır:

```text
http://localhost:8080
```

### 3. Query service-i işə sal

İkinci terminal aç və bu əmri işə sal:

```bash
./gradlew :query-service:bootRun
```

Servis bu portda açılır:

```text
http://localhost:8079
```

## API Nümunələri

### Account yaratmaq

```bash
curl -X POST http://localhost:8080/accounts \
  -H "Content-Type: application/json" \
  -d '{"initialBalance":100}'
```

Nümunə cavab:

```json
{
  "accountId": "generated-uuid"
}
```

### Balansa pul əlavə etmək

`{accountId}` yerinə yaradılmış id-ni yaz:

```bash
curl -X PUT http://localhost:8080/accounts/{accountId}/deposit \
  -H "Content-Type: application/json" \
  -d '{"amount":50}'
```

### Balansı oxumaq

```bash
curl http://localhost:8079/accounts/{accountId}/balance
```

Nümunə cavab:

```json
{
  "balance": 150
}
```

## Qısa Qeyd

- Əvvəlcə infrastrukturu işə sal
- Sonra `command-service`
- Daha sonra `query-service`
- Query tərəfi balans məlumatını PostgreSQL-də saxlayır
