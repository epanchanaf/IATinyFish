# IATinyFish · TinyPrice

[![CI](https://github.com/epanchanaf/IATinyFish/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/epanchanaf/IATinyFish/actions/workflows/ci.yml)

TinyPrice es una app Android para comparar precios, gastos de envío y disponibilidad de productos. La interfaz está hecha en Kotlin con Jetpack Compose. Para buscar ofertas reales, una función local de Supabase usa TinyFish Search para encontrar tiendas y TinyFish Agent para verificar las páginas de producto.

## Probar la app sin credenciales

Necesitas el SDK de Android 37, un JDK 25 para Gradle y un dispositivo o emulador con Android 6.0 (API 23) o posterior. Configura el SDK desde Android Studio o con `ANDROID_HOME`.

```bash
git clone --recurse-submodules https://github.com/epanchanaf/IATinyFish.git
cd IATinyFish
./gradlew :app:installDebug -PuseLocalSearch=false
```

Abre la app en el dispositivo y busca **Nintendo Switch OLED** para comparar las ofertas de ejemplo. En Windows, usa `gradlew.bat` en lugar de `./gradlew`. Para generar solo el APK, sustituye `:app:installDebug` por `:app:assembleDebug`.

## Buscar ofertas reales

1. Instala Docker con Compose y copia la plantilla desde la raíz del proyecto.

   ```bash
   cp -n supabase/.env.local.example supabase/.env.local
   ```

2. Escribe tu clave en `TINYFISH_API_KEY` dentro de `supabase/.env.local`. Mantén la clave en el servidor. El archivo queda excluido de Git. Las búsquedas pueden consumir créditos de TinyFish.
3. Inicia el servicio, comprueba su estado e instala la variante de depuración en el emulador.

   ```bash
   docker compose -f docker-compose.edge-functions.yml up -d --force-recreate
   curl http://localhost:9000/health
   ./gradlew :app:installDebug
   ```

El emulador se conecta a `http://10.0.2.2:9000`. El servicio de desarrollo publica el puerto 9000 en las interfaces del equipo y acepta búsquedas sin autenticación. Úsalo solo en una red de confianza. Consulta la [guía del servidor](supabase/README.md) para configurar un teléfono físico o limitar las verificaciones por búsqueda.

Para detener el servicio, ejecuta `docker compose -f docker-compose.edge-functions.yml down`. La variante `release` usa datos de ejemplo.

## Codelab para estudiantes

Elige la [ruta local con Docker](https://epanchanaf.github.io/tinyprice-codelab/?modo=local#step-0), [Supabase Cloud](https://epanchanaf.github.io/tinyprice-codelab/?modo=nube#step-0) o [Google Cloud Run](https://epanchanaf.github.io/tinyprice-codelab/?modo=google#step-0). Las tres incluyen 16 pasos y una demo sin credenciales.

Para seguir el laboratorio, abre `codelab-tinyprice/reference` como proyecto independiente en Android Studio. Si la carpeta está vacía, ejecuta `git submodule update --init --recursive` desde la raíz. La referencia educativa comienza con datos de ejemplo y añade un acceso temporal para los servidores alojados. La ruta de Google Cloud incluye configuración de presupuesto, despliegue y retirada de recursos. Los comandos anteriores corresponden a la app principal.

## Desarrollo

- [Aplicación Android](app/src/main/java/com/apps/iatinyfish) con la interfaz, el modelo de ofertas y el cliente HTTP.
- [Funciones de Supabase](supabase/functions) con el servidor local y la búsqueda de productos.
- [Codelab TinyPrice](https://github.com/epanchanaf/tinyprice-codelab) con una implementación didáctica independiente. Si clonaste sin submódulos, ejecuta `git submodule update --init --recursive` para obtenerlo. La app se compila sin el codelab.

Ejecuta las pruebas unitarias con `./gradlew :app:testDebugUnitTest`. Antes de enviar una contribución, revisa los archivos que vas a publicar y excluye credenciales, claves de firma y configuraciones locales.

### Integración continua y secretos

GitHub Actions valida Docker Compose, compila la app con datos de ejemplo y ejecuta las pruebas unitarias en cada cambio de `main` y en las solicitudes de incorporación a esa rama. El flujo no necesita una clave de TinyFish.

GitHub puede bloquear envíos con secretos que reconoce. Después del envío, Gitleaks revisa el historial e incluye una regla para asignaciones directas de `TINYFISH_API_KEY`. Si tienes Gitleaks instalado, puedes revisar los cambios preparados antes de hacer un commit con `gitleaks git --staged --redact=100`. Si publicas una clave por accidente, revócala y genera otra.

## Licencia

El código propio de IATinyFish se distribuye bajo la [licencia MIT](LICENSE). El codelab y los componentes de terceros conservan sus propios términos.
