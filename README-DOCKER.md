# Docker Compose - Środowiska

## Uruchamianie

### Środowisko lokalne (local)
```bash
docker-compose -f docker-compose.yml -f docker-compose.local.yml up --build
```

lub używając skryptu:
```bash
./start-local.sh
```

Zatrzymywanie:
```bash
./stop-local.sh
```

### Środowisko deweloperskie (dev)
```bash
docker-compose -f docker-compose.yml -f docker-compose.dev.yml up --build
```

## Różnice między środowiskami

### LOCAL
- Porty dostępne lokalnie (8080, 5432)
- Spring profile: local

### DEV
- Porty dostępne lokalnie (8080, 5432)
- Hot reload włączony
- Spring DevTools aktywny
- Prostsze logowanie
- Brak automatycznego restartu
