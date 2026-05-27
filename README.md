## SANRAFAEL STATUS

Proyecto que registra el estado de multiples servicios.

## Usuario de prueba

- user: `admin`
- contrasena: `admin123`

## Endpoints de prueba

- Publico: http://localhost:8080/
- Login admin: http://localhost:8080/login
- CRUD productos: http://localhost:8080/admin/products
- H2 console: http://localhost:8080/h2-console

## Base de datos

Por defecto el proyecto usa H2 en memoria para que arranque sin instalar nada:

```bash
.\gradlew.bat bootRun
```

Para usar PostgreSQL con Docker:

```bash
docker compose up -d
.\gradlew.bat bootRun --args='--spring.profiles.active=postgres'
```


## JSON esperado por cada URL de salud

Por ejemplo
`http://localhost:9001/api/health`. Esa URL debe responder un JSON parecido a este:

```json
{
  "date": "2026-05-22",
  "ramUsagePercentage": 42,
  "diskUsagePercentage": 68,
  "events": [
    {
      "condition": "CONDITION_WARNING",
      "description": "Uso de RAM elevado"
    }
  ]
}
```