# Contribuindo com o ArtFinder

[English](CONTRIBUTING.en.md) · [Guia de uso](docs/guia.md)

Antes de abrir um pull request, explique o comportamento afetado e mantenha a mudança focada. Use exemplos de teste que possam ser compartilhados.

## Desktop Windows

O código Rust fica em `desktop-rust/`. Use Rust estável e a toolchain MSVC com as ferramentas de build do Visual Studio. Rode na raiz do repositório.

```powershell
cargo fmt --check --manifest-path desktop-rust/Cargo.toml
cargo test --release --locked --manifest-path desktop-rust/Cargo.toml
cargo build --release --locked --manifest-path desktop-rust/Cargo.toml
```

Use `ARTFINDER_RUST_DIR` para apontar a versão de desenvolvimento para um perfil separado. Veja [build e testes do desktop](desktop-rust/README.md) e [instalador Windows](scripts/README.md).

## Android

O cliente Kotlin e Jetpack Compose fica em `android-native/`. Configure Java 17 e Android SDK 36, depois rode os comandos na pasta do cliente.

```powershell
cd android-native
.\gradlew.bat testDebugUnitTest lintDebug assembleDebug
```

Veja [build Android](android-native/README.md) e [assinatura do APK](docs/android-signing.md).

## Código legado e documentação

A versão Windows anterior fica em `desktop.py`, `artfinder/`, `sources/` e `templates/`. Para mudanças que envolvam esse código, use Python 3.12 e rode os testes na raiz.

```powershell
py -3.12 -m venv venv
venv\Scripts\python -m pip install -r requirements-dev.txt
venv\Scripts\python -m unittest discover -s tests -v
venv\Scripts\python -m ruff check .
```

Atualize português e inglês juntos ao alterar textos visíveis. Registre decisões de arquitetura relevantes em [docs/adr/](docs/adr/).

## Segurança e privacidade

Exclua `.env`, tokens, cookies, bancos, tags pessoais, códigos de pareamento e imagens baixadas de commits e anexos. Siga [SECURITY.md](SECURITY.md) para relatar falhas de segurança.
