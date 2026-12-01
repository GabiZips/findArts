# Scripts auxiliares

## Instalador Windows

Com Inno Setup 6 e Rust instalados, execute na raiz do projeto.

```powershell
./scripts/build-windows-installer.ps1
```

Adicione `-SkipBuild` para reaproveitar o executável compilado ou `-IsccPath` para indicar o caminho do `ISCC.exe`. A versão vem de `desktop-rust/Cargo.toml`. O instalador é gerado em `dist/review/` e instala por usuário em `%LOCALAPPDATA%\Programs\ArtFinder`.

O workflow de Windows compila e testa o executável Rust em um perfil temporário.
