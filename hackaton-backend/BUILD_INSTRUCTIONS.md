# 🚀 Instrucciones para Compilar el Backend

## Si tienes errores de Maven

### Opción 1: Limpiar y Descargar Dependencias (RECOMENDADO)

```bash
# 1. Elimina la carpeta .m2 local de Maven (si existe)
cd %USERPROFILE%
rmdir /s /q .m2\repository

# 2. Elimina la carpeta target del proyecto
cd c:\Users\gustavo\OneDrive\Desktop\hackaton-backend
rmdir /s /q target

# 3. Ejecuta Maven clean install
mvn clean install -DskipTests

# 4. Si aún hay problemas, ejecuta:
mvn clean install -U -DskipTests
# (El -U fuerza la actualización de dependencias)
```

### Opción 2: En IntelliJ IDEA

1. Abre el proyecto en IntelliJ
2. Click derecho en el `pom.xml`
3. Selecciona: **Maven** → **Reload Projects**
4. Espera a que Maven descargue todas las dependencias
5. Run → Build Project

### Opción 3: En Eclipse

1. Click derecho en el proyecto
2. **Maven** → **Update Project** (Alt + F5)
3. Marca la opción "Force Update of Snapshots/Releases"
4. Click OK

## Estructura del Backend (100% Renombrado)

```
src/main/java/vallegrande/edu/pe/
├── HackatonBackendApplication.java
├── model/
│   └── Matricula.java
├── repository/
│   └── MatriculaRepository.java
├── service/
│   ├── MatriculaService.java
│   └── impl/
│       └── MatriculaServiceImpl.java
└── rest/
    └── MatriculaRest.java
```

## Dependencias Necesarias

El `pom.xml` ya contiene:
- ✅ Apache POI 5.2.5 (Excel)
- ✅ OpenPDF 1.3.30 (PDF)
- ✅ Spring Boot 3.2.4
- ✅ SQL Server JDBC
- ✅ Lombok

## Endpoints Disponibles

```
GET    /api/matricula               → Listar todas
POST   /api/matricula               → Crear
GET    /api/matricula/{id}          → Por ID
GET    /api/matricula/estado        → Por estado
PUT    /api/matricula/{id}          → Actualizar
PATCH  /api/matricula/{id}/eliminar → Desactivar (lógico)
PATCH  /api/matricula/{id}/restaurar → Restaurar
DELETE /api/matricula/{id}          → Eliminar físicamente
GET    /api/matricula/excel?estado=Activo → Descargar Excel
GET    /api/matricula/pdf?estado=Activo   → Descargar PDF
```

## Si aún no funciona

Trata esto en Terminal/CMD:

```bash
cd c:\Users\gustavo\OneDrive\Desktop\hackaton-backend

# Opción 1: Forzar descarga de todas las dependencias
mvn dependency:resolve

# Opción 2: Si hay problemas con POI
mvn dependency:tree | findstr poi

# Opción 3: Compilar sin tests
mvn compile -DskipTests

# Opción 4: Si todo falla, reinstala Maven
# (Descarga nuevamente desde apache.org)
```

---

**Todos los archivos antigos "Equipo" han sido eliminados. Solo existe "Matricula".**
