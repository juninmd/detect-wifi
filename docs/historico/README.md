# Documentos históricos

Anotações de fases antigas do projeto, guardadas sem alteração. **Não descrevem o app atual.** Para o que vale hoje, use o
[README](../../README.md), o [CONTRIBUTING](../../CONTRIBUTING.md), o [AGENTS](../../AGENTS.md) e o
[sensor de presença](../PRESENCE_SNIFFER.md).

O que mais diverge do código de hoje:

| Os documentos dizem | O código faz | Onde ver |
|---|---|---|
| Android 5.0 (API 21) ou mais novo | Android 13 (API 33) ou mais novo | `minSdk` em `app/build.gradle` |
| Alertas por Firebase, com `google-services.json` | Alertas por notificação local e Telegram; o app só tenta iniciar o Firebase, e nada recebe mensagens dele | `PresenceDetectorApp.kt` |
| Varredura de Wi-Fi a cada 3 s e de Bluetooth a cada 10 s | A cada 15 s e 30 s | `SCAN_INTERVAL` em `WiFiDetectionService.kt` e `BluetoothDetectionService.kt` |
| Sinal mínimo de Bluetooth de -70 dBm | -85 dBm | `SIGNAL_THRESHOLD` em `BluetoothDetectionService.kt` |
| Backend em NestJS com WebSocket | Node.js e TypeScript puros, só HTTP | `backend/src/` |

## O que cada um guarda

| Tema | Arquivos |
|---|---|
| Como funcionava a detecção | [TECHNICAL](TECHNICAL.md), [BACKGROUND_SERVICE](BACKGROUND_SERVICE.md), [BLUETOOTH_INTEGRATION](BLUETOOTH_INTEGRATION.md), [BLUETOOTH_STATUS](BLUETOOTH_STATUS.md), [HOTSPOT_DETECTION](HOTSPOT_DETECTION.md) |
| Uso, instalação e problemas da primeira versão | [QUICKSTART](QUICKSTART.md), [TROUBLESHOOTING](TROUBLESHOOTING.md), [FIREBASE_SETUP](FIREBASE_SETUP.md) |
| Planos e estrutura | [FLUTTER_NESTJS_ARCHITECTURE](FLUTTER_NESTJS_ARCHITECTURE.md), [PROJECT_STRUCTURE](PROJECT_STRUCTURE.md) |
| Resumos de entregas | [EXECUTIVE_SUMMARY](EXECUTIVE_SUMMARY.md), [IMPLEMENTATION_SUMMARY](IMPLEMENTATION_SUMMARY.md), [BEFORE_AFTER](BEFORE_AFTER.md), [IMPROVEMENTS_LOG](IMPROVEMENTS_LOG.md), [IMPROVEMENTS_v2_1](IMPROVEMENTS_v2_1.md), [RELEASE_NOTES](RELEASE_NOTES.md), [TELEGRAM_FIX](TELEGRAM_FIX.md) |
