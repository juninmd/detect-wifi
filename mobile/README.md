# mobile

Esqueleto Flutter mínimo do Presence Detector. O app principal é o Android nativo em `app/`; aqui existem apenas
a camada `lib/domain` (entidades, repositórios e casos de uso), o `main.dart` padrão de contador e os testes
correspondentes.

## Comandos

Mantidos em sincronia com o job `mobile-ci` de `.github/workflows/main.yml`:

```bash
flutter pub get
dart format --output=none --set-exit-if-changed .
flutter analyze --no-fatal-infos
flutter test --coverage
```

O CI extrai `lib/domain/*` do `coverage/lcov.info` e exige 100% de cobertura de linhas nessa camada.
