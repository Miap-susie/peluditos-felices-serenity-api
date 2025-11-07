@"
# Peluditos Felices 🐾

Automatización de la API Petstore (Serenity BDD + Cucumber + REST Assured + Screenplay REST + Awaitility).

## Requisitos
- JDK 11 o 17
- Gradle (o usar gradlew si está disponible)
- Conexión a internet para dependencias

## Cómo ejecutar
```powershell
.\gradlew clean
.\gradlew test --warning-mode all
.\gradlew aggregate
Reportes
Serenity: target/site/serenity/index.html

JUnit: build/reports/tests/test/index.html

Notas técnicas
No se cambia el username en PUT (Petstore v2 no renombra recursos).

Awaitility para estabilizar GET/LOGIN/DELETE en entorno público.

serenity-screenplay-rest, serenity-rest-assured, slf4j-simple (runtime) para logs mínimos.

Estructura
src/test/java/com/peluditosfelices/... (steps, tasks, hooks, models, runner)

src/test/resources/features/gestion_usuario.feature

build.gradle / settings.gradle

serenity.properties
"@ | Set-Content -Encoding UTF8 README.md

yaml
Copiar código

