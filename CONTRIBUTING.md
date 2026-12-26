# Contribuindo com o Presence Detector

Obrigado pelo interesse! O projeto tem quatro componentes: app Android (`app/`), backend do sensor
(`backend/`), firmware ESP32 (`firmware/`) e esqueleto Flutter (`mobile/`). Convenções detalhadas ficam em
`AGENTS.md` e `gemini.md`.

## Ambiente

- **App Android:** JDK 21 e Android SDK (plataforma 37; `minSdk 33`, `targetSdk 35`). Crie `local.properties` na raiz
  com `sdk.dir=/caminho/para/seu/android/sdk` (arquivo ignorado pelo git).
- **Backend:** Node.js 20 ou superior e npm.
- **Mobile Flutter:** Flutter estável com Dart `^3.11.0`.

## Fluxo de desenvolvimento

1. Crie uma branch a partir de `main`:
   ```bash
   git checkout -b feature/minha-mudanca
   ```
2. Faça a mudança e rode os gates do componente afetado.

### App Android (na raiz)

```bash
./gradlew testDebugUnitTest
./gradlew assembleDebug
./gradlew spotlessCheck              # spotlessApply corrige a formatação
./gradlew jacocoTestReport jacocoTestCoverageVerification   # cobertura mínima de 80%
./gradlew connectedDebugAndroidTest  # exige emulador/dispositivo conectado
```

### Backend (`cd backend`)

```bash
npm ci
npm run lint          # ESLint com --fix
npm run test:cov      # Jest com cobertura global de 100%
npm run build         # tsc -> dist/
```

### Mobile Flutter (`cd mobile`)

```bash
flutter pub get
dart format --output=none --set-exit-if-changed .
flutter analyze --no-fatal-infos
flutter test --coverage
```

A cobertura de `lib/domain` é verificada em 100% pelo CI.

## Padrões de qualidade

- **Formatação:** código Kotlin segue `ktfmt` (Google Style) via Spotless; Dart segue `dart format`.
- **Cobertura:** não reduza os limiares (80% no app Android, 100% no backend e em `mobile/lib/domain`).
- **Segurança:** nunca commite `.env`, keystores, `google-services.json`, tokens ou chaves. Gitleaks roda no CI e
  `.gitleaks.toml` tem apenas allowlists justificadas.

## CI/CD

Workflows em `.github/workflows/`:

- **`main.yml` (`CI/CD Pipeline`)**: roda em push/PR para `main`.
  - **Android App CI:** `./gradlew --continue assembleDebug testDebugUnitTest spotlessCheck` com JDK 21.
  - **Flutter Mobile CI:** `dart format`, `flutter analyze --no-fatal-infos`, `flutter test --coverage`, cobertura de
    `lib/domain` em 100%, `flutter build apk --release` e upload do APK como artefato.
  - **Backend CI:** `npm ci`, `npm run lint`, `npm run test:cov` (100%) e `npm run build`.
- **`validate.yml`**: reusable `juninmd/base-actions` (`reusable-validate.yml`) para validação de PR/push.
- **`security.yml`**: Gitleaks no histórico completo (`reusable-security-scan.yml`).
- **`sast.yml`**: Semgrep em modo relatório (`fail-semgrep: false`), manual e em push para `main`/`master`.
- **`release-drafter.yml`**: mantém apenas o rascunho de release; não publica release nem faz deploy.

O CI **não** roda o JaCoCo do app Android nem testes instrumentados, e não há emulador, Trivy, Codecov, Slack ou
publicação automática.
A assinatura de release só acontece em build local quando `KEYSTORE_FILE`, `KEYSTORE_PASSWORD`, `KEY_ALIAS` e
`KEY_PASSWORD` estão definidas no ambiente (lidas por `app/build.gradle`); nenhum desses valores vai para o CI.

## Pull Requests

1. Faça push da branch no seu fork.
2. Abra o PR contra `main` descrevendo o problema, a solução e os comandos de validação executados.
3. Aguarde os checks e trate os comentários de review.
4. Nunca faça merge automático nem force-push em branch compartilhada.
