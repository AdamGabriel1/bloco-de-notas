# 📝 Bloco de Notas

Aplicativo Android de bloco de notas, desenvolvido como projeto da disciplina de **Programação para Dispositivos Móveis**.

## ✨ Funcionalidades

- Splash screen na abertura
- Tela de login
- Listagem de notas em `RecyclerView` (adapter próprio em `NotaAdapter.kt`)
- Edição de notas em uma tela dedicada (`EditNotaActivity.kt`)

## 🧰 Tecnologias

- Kotlin
- Android SDK (`minSdk` 24, `compileSdk` 35)
- Gradle com Kotlin DSL e catálogo de versões (`gradle/libs.versions.toml`)
- AndroidX (AppCompat, Activity, ConstraintLayout), Material Components, RecyclerView e CardView
- Room (dependências declaradas no módulo `app`)

## 📁 Estrutura

```
app/src/main/java/com/example/blocodenotas/
├── MainActivity.kt        # lista de notas
├── EditNotaActivity.kt    # criação/edição de nota
├── NotaAdapter.kt         # adapter do RecyclerView
├── auth/login.kt          # tela de login
└── splash/splash.kt       # splash screen
```

## ▶️ Como rodar

Requisitos: **Android Studio** recente, com o JDK que ele usar para o Gradle do projeto.

1. Clone o repositório e abra a pasta no Android Studio.
2. Aguarde a sincronização do Gradle.
3. Execute o módulo `app` em um emulador ou dispositivo com Android 7.0+ (API 24).

Pela linha de comando:

```bash
./gradlew assembleDebug    # gera o APK de debug em app/build/outputs/apk/debug/
```

## 🔒 Repositório

A pasta `.idea/` (configurações da IDE) não é versionada.
