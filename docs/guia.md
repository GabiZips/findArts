# Guia do ArtFinder

[English](user-guide.en.md) · [Voltar ao início](../README.md)

## Baixar e instalar

Abra [Releases](https://github.com/GabiZips/findArts/releases/latest) e expanda **Assets**. Escolha o arquivo para o seu dispositivo.

| Dispositivo | Arquivo | Como abrir |
| --- | --- | --- |
| Windows x64 | `ArtFinder-Windows-Setup.exe` | Feche o ArtFinder e execute o instalador. Para atualizar uma instalação existente, instale por cima. |
| Windows x64 portátil | `ArtFinder-Windows.exe` | Abra o executável. |
| Android 10 ou superior | `ArtFinder-Android-10-16.apk` | Abra o APK baixado e confirme a instalação. O Android pode pedir autorização para instalar apps a partir do navegador ou gerenciador de arquivos que você usou. |

Os binários oficiais ficam em **Assets**. Se baixou uma compilação do GitHub Actions, extraia o ZIP antes de abrir o executável ou APK. Para experimentar a troca do desktop antigo pelo Windows em Rust antes da release, acompanhe o [PR #22 e seus checks](https://github.com/GabiZips/findArts/pull/22).

## Fazer a primeira busca

**Windows em Rust.** Vá a **Busca**, selecione **Safebooru**, digite `landscape` e clique em **Buscar**. Para combinar consultas, separe-as com ponto e vírgula. Escolha quantas páginas consultar ou marque **Até o fim**. A grade tem tamanhos **Compacta**, **Grande** e **Uma por linha**.

**Windows legado v0.10.x.** Na aba **Buscar**, abra **Gerenciar categorias**, salve uma categoria com a tag `landscape`, selecione a categoria e a fonte **Safebooru**. Clique em **Buscar**.

**Android.** Abra **Tags → Nova**, dê um nome à categoria e coloque `landscape` em **Tags principais dos boorus**. Salve. Em **Pesquisar**, selecione a categoria e **Safebooru**, e inicie a busca.

Para usar a mesma categoria em várias fontes, adicione consultas específicas, como uma escrita alternativa ou uma tradução. No Windows em Rust, abra **Configurações → Categorias e biblioteca** e escolha **Tags por categoria** para a fonte. No Android, edite a categoria em **Tags** e abra **Tags específicas por fonte**.

## Guardar, baixar e organizar

- **Guardar** mantém a publicação na biblioteca do ArtFinder.
- **Baixar** salva o arquivo. No Android, os downloads também aparecem em `Pictures/ArtFinder`. No Windows em Rust, abra **Configurações → Abrir downloads** para encontrar a pasta.
- Use **Coleções** para agrupar artes. No Windows em Rust, abra o menu **⋯** do cartão para associar a arte a uma coleção.
- Se uma miniatura estiver protegida, use **Mostrar imagem** para revelar aquela arte antes de abri-la.

## Configurar fontes

No Windows em Rust, abra **Configurações → Credenciais**, escolha o campo e clique em **Salvar no cofre do sistema**. No Windows legado, acesse **Stats → Configurar fontes**. No Android, use **Configurações → Fontes e credenciais**.

| Fonte | Campos necessários ou opcionais |
| --- | --- |
| Safebooru e e621 | Buscas públicas sem chave. |
| Danbooru | `DANBOORU_LOGIN` e `DANBOORU_API_KEY` para autenticar. A busca pública também está disponível. |
| Gelbooru | `GELBOORU_USER_ID` e `GELBOORU_API_KEY`. |
| Pixiv | `PIXIV_REFRESH_TOKEN`. Veja o [assistente de autenticação](../scripts/auth/get_pixiv_token.py). |
| Tumblr | `TUMBLR_API_KEY` para a busca por tags. |
| Bluesky | `BSKY_HANDLE` e uma senha de app em `BSKY_PASSWORD`. O Windows em Rust também tenta a busca pública. |
| DeviantArt | `DEVIANTART_CLIENT_ID` e `DEVIANTART_CLIENT_SECRET`. |

Preencha os campos somente no dispositivo em que você usa o ArtFinder. Guarde tokens, chaves e senhas de aplicativo fora de Issues e capturas de tela.

## Migrar do Windows legado para Rust

1. Abra a versão Rust e vá a **Configurações → Importar categorias do ArtFinder instalado**.
2. Escolha **Importar categorias do Windows** para copiar as tags e suas configurações por fonte.
3. Use **Importar biblioteca, favoritos e downloads do Windows** para copiar a biblioteca separadamente.
4. Salve as credenciais no cofre da versão nova. Para reaproveitar valores de um `.env` antigo temporariamente, use **Usar credenciais do arquivo .env do ArtFinder nesta sessão**.

Os dados do Windows em Rust ficam em `%LOCALAPPDATA%\ArtFinder-Rust`. O perfil legado fica em `%LOCALAPPDATA%\ArtFinder`.

## Parear PC e Android

1. Conecte os dois dispositivos à mesma rede privada.
2. No Windows em Rust, abra **Configurações → Parear com outro dispositivo**. Marque **Incluir credenciais na transferência** somente se quiser enviá-las junto das categorias. Gere e copie o código. No Windows legado, abra **Stats → Parear dispositivo**.
3. No Android, abra **Configurações → Parear com o PC**, cole o código, escolha **Mesclar tags** ou **Substituir tags** e toque em **Importar configuração**. **Mesclar** é a opção para conservar categorias já cadastradas no celular.

O código vale por cinco minutos, funciona uma vez e transfere categorias e, se selecionadas, credenciais. Trate-o como uma senha temporária.

## Resolver problemas

| Sintoma | O que conferir |
| --- | --- |
| Busca sem resultados | Tente uma tag em **Safebooru**, depois reveja fontes, tags específicas e filtros. No Windows em Rust, abra **Atividade** para ver erros das fontes. |
| Fonte responde com HTTP 401 ou 403 | Revise a credencial exigida por aquela fonte e confirme que ela ainda tem acesso. |
| Android recusa atualizar | Confira se baixou o APK assinado da release e se o aplicativo instalado usa a mesma assinatura. Preserve os dados do app enquanto verifica. |
| Código de pareamento expirado ou sem conexão | Gere outro código e confirme que PC e celular conseguem se comunicar na mesma rede. Redes de convidados podem isolar os dispositivos. |

Para relatar um problema, informe a versão, o sistema e os passos para reproduzi-lo. Remova dados pessoais dos anexos. [Abrir uma Issue](https://github.com/GabiZips/findArts/issues/new/choose) · [Segurança](../SECURITY.md)
