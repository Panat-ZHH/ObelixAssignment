# Obelix & Co. Webshop 🪨

The Menhir/Quarry logic has been split out of `obelix-webshop` into its own microservice, `obelix-quarry-impl`.
`obelix-webshop` (Basket/Tauschhandel) talks to it over HTTP via `QuarryApi` (`obelix-quarry-api`), using a
Spring 6 HTTP Interface client backed by WebClient.

## Running locally

Both services need to run at the same time (they talk to each other over HTTP):

```
./gradlew :obelix-quarry-impl:bootRun
./gradlew :obelix-webshop:bootRun
```

- Quarry service: http://localhost:8081 (menhir storage)
- Webshop service: http://localhost:8080/api (customer facing, delegates menhir lookups to Quarry)

The Quarry base URL used by the webshop is configurable via `obelix.quarry.base-url`
(see `obelix-webshop/src/main/resources/application.yaml`).

## Tracing & Monitoring (Zipkin, Prometheus, Grafana)

Start the observability stack with Docker Compose:

```
docker compose up -d
```

This starts:

- **Zipkin** (traces) on http://localhost:9411
- **Prometheus** (metrics, scraping both services' `/actuator/prometheus` endpoints) on http://localhost:9090
  - Check that both targets are `UP` under http://localhost:9090/targets
- **Grafana** on http://localhost:3000 (login `admin` / `admin`)

### Grafana setup

1. Open http://localhost:3000 and log in.
2. Add a Prometheus data source: **Connections → Data sources → Add data source → Prometheus**.
3. Set the URL to `http://prometheus:9090` (Grafana reaches Prometheus via the Docker Compose network).
4. Save & test, then create a dashboard/panel using the `obelix.quarry.menhirs` gauge to visualize the
   current number of menhirs in the quarry.
