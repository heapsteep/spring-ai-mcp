# Heapsteep Travel MCP Demo

A Travel-domain demo of the Model Context Protocol (MCP) with Spring AI:

- 3 MCP Server applications, each exposing method tools over streamable-HTTP:
  - `heapsteep-flight-service` (port 8091, db `flight_db`) - search/book/cancel flights
  - `heapsteep-hotel-service` (port 8092, db `hotel_db`) - search/book/cancel hotels
  - `heapsteep-cab-service` (port 8093, db `cab_db`) - book/cancel cabs
- 1 MCP Client application:
  - `heapsteep-travel-assistant` (port 8080) - REST chat endpoint backed by Groq
    (`openai/gpt-oss-120b`). The LLM understands the user's intent and decides
    which MCP tools to call, in which order.

## Architecture

```
User -> POST /chat -> heapsteep-travel-assistant :8080 -> Groq LLM
                              |  (streamable-http MCP)
                              +--> heapsteep-flight-service :8091 -> flight_db
                              +--> heapsteep-hotel-service  :8092 -> hotel_db
                              +--> heapsteep-cab-service    :8093 -> cab_db
```

## Tech stack

- Java 21, Spring AI 1.1.2, Gradle (Groovy)
- Spring Boot 4.0.3 for the three MCP servers; Spring Boot 3.5.11 for the
  travel-assistant client (Spring AI 1.1.x's OpenAI starter is not compatible with
  Boot 4 - its autoconfiguration references Boot 3.x class locations)
- PostgreSQL + Flyway (each server has its own database, schema + seed data migrations)
- Groq (OpenAI-compatible API) as the free LLM provider

## Prerequisites

1. Java 21
2. PostgreSQL running on `localhost:5432` with user/password `postgres`/`postgres`.
   Create the three databases:

```sql
CREATE DATABASE flight_db;
CREATE DATABASE hotel_db;
CREATE DATABASE cab_db;
```

3. A free Groq API key from https://console.groq.com. Set it as an environment variable:

```powershell
$env:GROQ_API_KEY = "gsk_..."
```

## Running

Start the three MCP servers first, then the client (each in its own terminal):

```powershell
cd heapsteep-flight-service;   .\gradlew bootRun
cd heapsteep-hotel-service;    .\gradlew bootRun
cd heapsteep-cab-service;      .\gradlew bootRun
cd heapsteep-travel-assistant; .\gradlew bootRun   # needs GROQ_API_KEY
```

Flyway creates the schema and seeds sample flights, hotels and cabs on first startup.

## Trying the demo

Send prompts to the chat endpoint:

```powershell
curl -X POST http://localhost:8080/chat -H "Content-Type: application/json" -d '{"message": "..."}'
```

The LLM picks the tool chain based on intent:

### Scenario 1: flight -> hotel -> cab

> Plan my trip from Delhi to Goa on 2026-08-10 for 3 nights. Book the cheapest flight,
> a good hotel and a cab from the airport to the hotel.

### Scenario 2: hotel -> cab

> I already have a flight to Goa arriving on 2026-08-10 at 10:30. Book me a hotel
> from Aug 10 to Aug 13 and a cab from Goa Airport to the hotel.

### Scenario 3: cab only

> Book a cab in Goa from the airport to Baga Beach tomorrow at 10 AM.

## MCP tools exposed

| Service | Tools |
|---|---|
| flight-service | `searchFlights`, `bookFlight`, `getFlightBookings`, `cancelFlightBooking` |
| hotel-service | `searchHotels`, `bookHotel`, `getHotelBookings`, `cancelHotelBooking` |
| cab-service | `bookCab`, `getCabBookings`, `cancelCabBooking` |

Each server also exposes plain REST endpoints (`/flights/*`, `/hotels/*`, `/cabs/*`)
for direct verification without the LLM.

## Seeded data

- Flights between Delhi, Mumbai, Goa and Bengaluru (e.g. `AI101` Delhi -> Goa at 08:00)
- Hotels in the same cities (e.g. `Sea Breeze Inn` at Baga Beach Road, Goa)
- Cab drivers per city (Goa, Mumbai, Delhi, Bengaluru)
