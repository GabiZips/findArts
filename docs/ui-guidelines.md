# Diretrizes de interface do ArtFinder

Mantenha a hierarquia visual, os espaçamentos e as áreas clicáveis consistentes.
Use os componentes da [interface egui](../desktop-rust/src/interface.rs) no
Windows e os componentes e o tema do [cliente Android](../android-native/README.md)
no Jetpack Compose.

## Artes e privacidade

- Mantenha revelar, abrir, guardar, baixar e ocultar como ações distintas.
- Na grade, a primeira ação sobre uma arte protegida revela a imagem. A próxima
  abre o visualizador. Ofereça um controle de ocultar na grade e no visualizador.
- Não usar multisseleção de artes, checkbox, Shift ou modo de seleção por toque longo.
- Guardar e baixar são ações individuais e visíveis; escolher coleções continua permitido.
- Cartões usam botões com texto Guardar/Baixar, sem botão redundante de ampliar.
- Use o menu de opções para abrir a publicação original e para ações como
  remover ou bloquear. No Windows, permita fechar o menu com Escape.
- Dê prioridade ao nome do artista no cartão. Fonte, classificação e resolução
  são informações secundárias.
- Rolagem e arrasto não devem revelar conteúdo. Usar os controles/gestos nativos.
- Guarde o estado de revelação apenas em memória, com identificação por
  fonte e ID. Reativar a proteção global limpa as revelações.
- Aplique a proteção à grade e ao visualizador, incluindo vídeos. Exiba um
  marcador de conteúdo protegido até a pessoa revelar a arte.

## Legibilidade e acesso

- No Windows, mantenha o foco visível e teste a ativação por teclado. No
  Android, use alvos de toque de pelo menos 48 dp.
- Use botões para ações e links para navegação.
- Mantenha nomes acessíveis e textos explícitos em português do Brasil e inglês.
- Preserve espaço para a arte e mantenha os controles principais visíveis em
  janelas e telas compactas.

## Validação

- Windows. Rode os testes Cargo. Confira em janelas compactas e amplas como
  buscar, ordenar, revelar, abrir e ocultar artes. Teste também com teclado.
- Android. Rode os testes e o lint do Gradle e siga o
  [roteiro em aparelho](android-device-validation.md) para verificar gestos e
  integração com a galeria do sistema.
- Use imagens sintéticas ou públicas para reproduzir falhas.

## Referências

Princípios adaptados, não cópias nem dependências instaladas:

- [Frontend design SKILL.md](https://github.com/anthropics/skills/blob/main/skills/frontend-design/SKILL.md): intenção visual e contenção.
- [Web interface guidelines](https://github.com/vercel-labs/web-interface-guidelines/blob/main/command.md): foco, teclado, alvos de toque, responsividade.

Essas referências não criam vínculo com hospedagem ou serviços externos.
