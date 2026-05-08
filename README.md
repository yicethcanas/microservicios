# Sistema de Gestion de Casos Clinicos
# YICETH CAÑAS - VICTOR BRACAMONTE
Proyecto pequeño basado en dos microservicios independientes con comunicacion REST y evidencia de comportamiento orientado a eventos.

## Microservicios

- `patient-service`: consulta pacientes y permite validar si existen y si estan activos.
- `clinical-case-service`: registra casos clinicos, consulta a `patient-service` antes de guardar y genera el evento `ClinicalCaseCreated`.

## Puertos

- `patient-service`: `8081`
- `clinical-case-service`: `8082`

## Ejecutar con Docker Compose

```bash
docker compose up --build
```

## Ejecutar localmente

Terminal 1:

```bash
cd patient-service
mvn spring-boot:run
```

Terminal 2:

```bash
cd clinical-case-service
mvn spring-boot:run
```

## Endpoints

### Consultar paciente

```http
GET http://localhost:8081/patients/1
```

Respuesta esperada:

```json
{
  "id": "1",
  "name": "Maria Gomez",
  "status": "ACTIVE"
}
```

### Crear caso clinico

```http
POST http://localhost:8082/clinical-cases
Content-Type: application/json
```

Body:

```json
{
  "patientId": "1",
  "symptom": "Dolor toracico",
  "severity": "HIGH"
}
```

### Consultar casos clinicos

```http
GET http://localhost:8082/clinical-cases
```

### Consultar eventos

```http
GET http://localhost:8082/events
```

Respuesta esperada despues de crear un caso valido:

```json
[
  {
    "type": "ClinicalCaseCreated",
    "patientId": "1",
    "symptom": "Dolor toracico",
    "severity": "HIGH",
    "occurredAt": "2026-05-07T00:00:00Z"
  }
]
```

## Flujo tecnico

1. El usuario envia `POST /clinical-cases`.
2. `clinical-case-service` recibe la solicitud.
3. `clinical-case-service` llama por REST a `patient-service`.
4. `patient-service` responde con los datos del paciente o `404`.
5. `clinical-case-service` valida que el paciente este en estado `ACTIVE`.
6. Si la validacion cumple, registra el caso clinico en memoria.
7. Luego genera el evento `ClinicalCaseCreated`.
8. El evento queda disponible en consola y en `GET /events`.
