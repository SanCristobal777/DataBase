# Backend ACIS

Backend Spring Boot organizado como un proyecto Maven multi-módulo. Cada servicio es un módulo independiente y comparte la versión de Spring Boot, Java 17 y el wrapper Maven del proyecto padre.

## Estructura

```text
acis-backend/
├── pom.xml
├── mvnw
├── mvnw.cmd
├── .mvn/
├── ms-usuarios/
│   ├── pom.xml
│   ├── requests.http
│   └── src/
├── ms-ordenes/
│   ├── pom.xml
│   ├── requests.http
│   └── src/
└── ms-catalogos/
    ├── pom.xml
    ├── requests.http
    └── src/
```

## Requisitos y configuración

Inicia MySQL/XAMPP con el usuario `root` y contraseña vacía. En modo local cada servicio usa MySQL en `localhost:3306` y crea su base automáticamente mediante `createDatabaseIfNotExist=true`.

Las variables `DB_URL`, `DB_USERNAME` y `DB_PASSWORD` pueden sobreescribir los valores locales. `ms-catalogos` también permite configurar `UPLOADS_DIR` para la carpeta de fotos; `uploads/` está ignorada por Git. Los archivos `application-local.properties` quedan disponibles para ajustes locales sin modificar la configuración común.

Para producción activa `SPRING_PROFILES_ACTIVE=prod` y define `SERVER_PORT`, `DB_URL`, `DB_USERNAME`, `DB_PASSWORD` y, para catálogos, `UPLOADS_DIR`. El perfil `prod` no contiene credenciales ni URLs locales.

## Arranque

Desde la raíz, compila y ejecuta un servicio con:

```powershell
.\mvnw.cmd -pl ms-usuarios spring-boot:run
.\mvnw.cmd -pl ms-ordenes spring-boot:run
.\mvnw.cmd -pl ms-catalogos spring-boot:run
```

También puedes abrir **Ejecutar y Depurar** y elegir `ACIS - ms-usuarios`, `ACIS - ms-ordenes` o `ACIS - ms-catalogos` en `.vscode/launch.json`. Con las extensiones Java y Spring recomendadas, los tres módulos aparecen además en **Spring Boot Dashboard**, desde donde puedes iniciar y detener cada servicio.

Para ejecutar todas las pruebas desde la raíz:

```powershell
.\mvnw.cmd test
```

## Puertos y bases

| Servicio | Puerto | Base MySQL |
|---|---:|---|
| ms-usuarios | 8089 | acis_usuarios |
| ms-ordenes | 8082 | acis_ordenes |
| ms-catalogos | 8083 | acis_catalogos |

## Identidad local

La identidad se simplifica mediante headers, sin JWT. `ms-usuarios` recibe `X-Usuario-Id`; `ms-ordenes` y `ms-catalogos` reciben `X-Usuario-Id` y `X-Usuario-Rol`. En producción estos valores deberían provenir de claims de un token validado. Las solicitudes de ejemplo están en el archivo `requests.http` de cada módulo.

## Endpoints principales

Health público de cada servicio (sin headers de identidad): `GET /api/health`. Responde `{"servicio":"<servicio>","estado":"ok"}`.

### ms-usuarios — `http://localhost:8089`

- `POST /api/usuarios/registro` y `POST /api/usuarios/login`
- `GET/POST /api/usuarios` y `GET/PUT/PATCH /api/usuarios/{id}`
- `POST /api/usuarios/recuperar` y `POST /api/usuarios/restablecer`
- `POST /api/usuarios/{id}/restablecer-password` (solo ADMINISTRADOR; devuelve la contraseña temporal una sola vez)
- `POST /api/usuarios/{id}/cambiar-password`
- `POST /api/usuarios/{id}/cambiar-password-obligatorio`
- `POST /api/usuarios/{id}/aceptar-terminos`

### ms-ordenes — `http://localhost:8082`

- `GET/POST /api/ordenes`
- `GET/PUT/DELETE /api/ordenes/{id}`
- `POST /api/ordenes/{id}/acciones`
- `GET /api/ordenes/{id}/eventos`
- `GET /api/ordenes/{id}/acciones-disponibles`
- `GET /api/ordenes/metricas`

### ms-catalogos — `http://localhost:8083`

- CRUD de `/api/clientes`, `/api/equipos` y `/api/motivos`
- `PATCH /api/clientes/{id}/activar`
- `PATCH /api/equipos/{id}/activar`
- `POST /api/fotos`
- `GET /api/fotos/orden/{ordenId}` y `GET /api/fotos/{id}/archivo`
- `DELETE /api/fotos/{id}`
