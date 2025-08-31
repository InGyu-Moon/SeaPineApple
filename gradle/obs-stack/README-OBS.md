# Observability Quickstart

## Run stack
docker compose -f docker-compose.observability.yml up -d

## Verify
- Prometheus: http://localhost:9090
- Grafana: http://localhost:3000 (admin/admin)
- Loki: http://localhost:3100
- Tempo: gRPC ingest on 4317

## Spring service integration
- Add dependencies:
  - spring-boot-starter-actuator
  - micrometer-registry-prometheus
  - opentelemetry-exporter-otlp
  - opentelemetry-spring-boot-starter
  - logstash-logback-encoder
- Expose /actuator/prometheus
- OTLP endpoint: http://localhost:4317
- JSON logs with traceId/spanId
