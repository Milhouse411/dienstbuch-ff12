# Dienstbuch FF12 – Backend (Spring Boot)

## Start
```bash
mvn spring-boot:run
```

Öffne anschließend: http://localhost:8080/

## Admin-Endpunkte
- `POST /api/admin/sync/download?pin=XXXX`
- `POST /api/admin/sync/upload?pin=XXXX`
- `GET  /api/admin/health`

PIN, URL und Zugangsdaten werden über `application.yml` (oder Umgebungsvariablen) gesetzt.
**Keine echten Secrets committen!**
