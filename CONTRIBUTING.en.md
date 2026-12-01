# Contributing to ArtFinder

[Português (Brasil)](CONTRIBUTING.md) · [User guide](docs/user-guide.en.md)

Before opening a pull request, explain the affected behavior and keep the change focused. Use test data that can be shared publicly.

## Windows desktop

The Rust code lives in `desktop-rust/`. Use stable Rust and the MSVC toolchain with the Visual Studio build tools. Run these commands from the repository root.

```powershell
cargo fmt --check --manifest-path desktop-rust/Cargo.toml
cargo test --release --locked --manifest-path desktop-rust/Cargo.toml
cargo build --release --locked --manifest-path desktop-rust/Cargo.toml
```

Set `ARTFINDER_RUST_DIR` to keep the development build in a separate profile. See [desktop build and tests](desktop-rust/README.md) and the [Windows installer](scripts/README.md).

## Android

The Kotlin and Jetpack Compose client lives in `android-native/`. Set up Java 17 and Android SDK 36, then run these commands from the client directory.

```powershell
cd android-native
.\gradlew.bat testDebugUnitTest lintDebug assembleDebug
```

See [Android build](android-native/README.md) and [APK signing](docs/android-signing.md).

## Legacy code and documentation

The previous Windows desktop code is in `desktop.py`, `artfinder/`, `sources/`, and `templates/`. For changes to that code, use Python 3.12 and run the checks from the repository root.

```powershell
py -3.12 -m venv venv
venv\Scripts\python -m pip install -r requirements-dev.txt
venv\Scripts\python -m unittest discover -s tests -v
venv\Scripts\python -m ruff check .
```

Update both English and Brazilian Portuguese when changing user-facing text. Record significant architecture decisions under [docs/adr/](docs/adr/).

## Security and privacy

Keep `.env`, tokens, cookies, databases, personal tags, pairing codes, and downloaded artwork out of commits and attachments. Follow [SECURITY.md](SECURITY.md) for vulnerability reports.
