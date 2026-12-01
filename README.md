<p align="center">
  <img src="assets/artfinder-icon.png" width="88" alt="Ícone do ArtFinder">
</p>

<h1 align="center">ArtFinder</h1>
<p align="center">Pesquise, guarde e baixe artes de várias fontes em um só lugar.</p>
<p align="center">
  <a href="README.en.md">English</a> ·
  <a href="docs/guia.md">Guia de uso</a> ·
  <a href="https://github.com/GabiZips/findArts/releases/latest">Downloads</a>
</p>

## Baixar

| Plataforma | Download |
| --- | --- |
| Windows x64 | [Instalador](https://github.com/GabiZips/findArts/releases/latest/download/ArtFinder-Windows-Setup.exe) · [Portátil](https://github.com/GabiZips/findArts/releases/latest/download/ArtFinder-Windows.exe) |
| Android 10+ | [APK assinado](https://github.com/GabiZips/findArts/releases/latest/download/ArtFinder-Android-10-16.apk) |

Veja as versões e seus arquivos `SHA256SUMS.txt` em [Releases](https://github.com/GabiZips/findArts/releases). A versão oferecida nos links acima é a indicada como **Latest**. A transição do Windows legado para o desktop em Rust está registrada no [PR #22](https://github.com/GabiZips/findArts/pull/22).

## Primeiros passos

1. Instale o aplicativo para seu dispositivo.
2. Comece por **Safebooru** e tente a tag `landscape`. No Android, salve essa tag em **Tags** antes de pesquisar.
3. Use **Guardar** para manter a publicação na biblioteca, **Baixar** para salvar o arquivo ou **Coleções** para organizar as artes.

O guia mostra como [configurar fontes](docs/guia.md#configurar-fontes), [migrar do Windows legado](docs/guia.md#migrar-do-windows-legado-para-rust) e [parear com o Android](docs/guia.md#parear-pc-e-android).

## O que você pode fazer

- Buscar em Safebooru, Danbooru, Gelbooru, e621, Pixiv, Tumblr, Bluesky e DeviantArt.
- Usar categorias com tags diferentes por fonte, filtros de conteúdo e visualizador com zoom.
- Organizar favoritos, coleções e downloads no dispositivo. O pareamento local transfere categorias e, se você escolher, credenciais.
- No Windows em Rust, ajustar o tamanho das prévias e acompanhar os resultados enquanto as páginas chegam. No Android nativo, navegar entre artes por gesto.

## Desenvolvimento

[Desktop Rust](desktop-rust/README.md) · [Android Kotlin e Jetpack Compose](android-native/README.md) · [Documentação técnica](docs/README.md) · [Como contribuir](CONTRIBUTING.md)

[Relatar um problema](https://github.com/GabiZips/findArts/issues/new/choose) · [Segurança](SECURITY.md) · [Licença](LICENSE)

O ArtFinder é um projeto independente. Respeite as regras das fontes e os direitos dos artistas.
