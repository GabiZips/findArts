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

## Documentation

Update both English and Brazilian Portuguese when changing user-facing text. Use the [documentation index](docs/README.md) to find the relevant guide.

## Security and privacy

Keep `.env`, tokens, cookies, databases, personal tags, pairing codes, and downloaded artwork out of commits and attachments. Follow [SECURITY.md](SECURITY.md) for vulnerability reports.
