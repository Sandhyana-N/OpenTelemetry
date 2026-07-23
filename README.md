# OpenTelemetry Java Agent + Jaeger — Local Setup (POC)

This guide walks through instrumenting a local Spring Boot / Java app with the
OpenTelemetry Java agent and viewing traces in the Jaeger UI.

## Prerequisites

- Java (JDK 17 used in this POC)
- IntelliJ IDEA
- [OpenTelemetry Java agent JAR](https://github.com/open-telemetry/opentelemetry-java-instrumentation/releases)
  downloaded locally, e.g. `C:\Users\sandhn\POC\opentelemetry-javaagent.jar`
- [Jaeger all-in-one](https://www.jaegertracing.io/download/) (`jaeger.exe` or Docker image)

## 1. Start Jaeger

Run the Jaeger all-in-one binary:

```cmd
jaeger.exe
```

This exposes:

| Purpose                | Port   |
|-------------------------|--------|
| Jaeger UI               | 16686  |
| OTLP HTTP receiver      | 4318   |
| OTLP gRPC receiver      | 4317   |

Once running, confirm it's listening:

```cmd
netstat -ano | findstr :4318
```

Open the UI at: [http://localhost:16686](http://localhost:16686)

> Jaeger must be running **before** you start the instrumented app, otherwise
> the agent's export calls will fail with `Connection refused`.

## 2. Configure the JVM options in IntelliJ

Go to **Run → Edit Configurations → (your app's Run Configuration) → VM options**,
and add:

```
-javaagent:C:\Users\sandhn\POC\opentelemetry-javaagent.jar
-Dotel.service.name=service1
-Dotel.traces.exporter=otlp
-Dotel.metrics.exporter=otlp
-Dotel.logs.exporter=otlp
-Dotel.exporter.otlp.endpoint=http://localhost:4318
-Dotel.exporter.otlp.protocol=http/protobuf
```

## 3. Run the app from IntelliJ

Click **Run** (not a separate `cmd` window — the agent must be part of the
**same JVM process** that starts your application; you cannot "attach" it
afterward from another terminal).

On startup you should see in the console:

```
[otel.javaagent ...] INFO io.opentelemetry.javaagent.tooling.VersionLogger - opentelemetry-javaagent - version: 2.28.1
```

No `ConnectException` errors should follow if Jaeger is up and listening on 4318.

## 4. Generate a trace

Hit any endpoint on your running service (e.g. via Postman, curl, or a browser):

```cmd
curl http://localhost:<your-app-port>/your-endpoint
```

## 5. View the trace in Jaeger UI

1. Open [http://localhost:16686](http://localhost:16686)
2. In the **Service** dropdown, select `service1` (matches `otel.service.name`)
3. Click **Find Traces**
4. Click into a trace to see the full span breakdown (HTTP request, downstream
   calls, DB calls, etc., depending on what auto-instrumentation covers)


