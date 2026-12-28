# Runtime local de TinyPrice

Este directorio contiene una función de Supabase Edge Runtime que corre solo en Docker local.

## Activación privada de TinyFish

1. Copia `.env.local.example` como `.env.local`.
2. Escribe `TINYFISH_API_KEY` en `.env.local`. Este archivo está ignorado por Git.
   Opcionalmente ajusta `TINYFISH_AGENT_MAX_CANDIDATES` entre 1 y 6. El valor por
   defecto es 4; cada candidato ejecuta una verificación con TinyFish Agent.
3. Recrea el runtime para que lea el secreto:

   ```bash
   docker compose -f docker-compose.edge-functions.yml up -d --force-recreate
   ```

4. Prueba la función:

   ```bash
   curl --request POST http://localhost:9000/search-products \
     --header 'Content-Type: application/json' \
     --data '{"query":"Nintendo Switch OLED"}'
   ```

## Flujo de comparación

La función ya no trata los fragmentos del buscador como precios confiables:

1. TinyFish Search descubre páginas candidatas.
2. TinyFish Agent visita en paralelo las primeras páginas configuradas.
3. Cada agente devuelve precio, moneda, precio anterior, envío, disponibilidad,
   entrega y valoración en JSON estructurado.
4. La función valida el resultado, descarta páginas que no correspondan al
   producto y marca el menor precio solo cuando todas las ofertas usan la misma
   moneda.

Search sirve para descubrir fuentes, mientras que las verificaciones con Agent
pueden consumir créditos de la cuenta de TinyFish. Reduce
`TINYFISH_AGENT_MAX_CANDIDATES` si deseas priorizar costo y velocidad.

## Uso desde Android

El emulador Android alcanza el host local en `http://10.0.2.2:9000`. La variante de depuración usa esa búsqueda local automáticamente; ejecútala desde Android Studio o genera el APK mediante:

```bash
./gradlew :app:assembleDebug
```

Para un dispositivo físico, pasa la IP LAN del equipo en lugar de `10.0.2.2`:

```bash
./gradlew :app:assembleDebug -PlocalEdgeUrl=http://IP_DEL_EQUIPO:9000
```
