# Guardiões do Cupinzeiro 2

Versão nova do jogo, com o visual todo refeito. Ela é independente da primeira versão, que
continua na raiz deste repositório. As duas podem ser jogadas e instaladas lado a lado.

- **Jogar versão 2:** <https://natangbz.github.io/Let/versao-2/>
- **Jogar versão 1:** <https://natangbz.github.io/Let/>
- **App Android da versão 2:** <https://natangbz.github.io/Let/versao-2/guardioes-do-cupinzeiro-2.apk>

## O que mudou em relação à primeira versão

- Mapa em miniatura de mata, com cinco momentos do dia: a partida começa no amanhecer e termina
  na noite dos cupinzeiros luminosos.
- Cupins e formigas com modelos e animações novos.
- Ícones desenhados para o jogo no lugar dos emojis.
- Telas, tutorial, loja e guia de campo novos.
- Cupins e formigas reequilibrados nas duas dificuldades.
- Textos científicos revisados.

## O que tem nesta pasta

| Arquivo | Para que serve |
|---|---|
| `index.html` | O jogo completo (3D, fontes, música e sons já embutidos) |
| `manifest.webmanifest` | Nome, ícone, cores e modo tela cheia do app |
| `sw.js` | Guarda o jogo no aparelho para funcionar sem internet |
| `icons/` | Ícones do app |
| `guardioes-do-cupinzeiro-2.apk` | App Android, pronto para instalar |
| `android/` | Código do app Android (gera o `.apk`) |

## Instalar

- **Android:** abra o link da versão 2, toque em **Baixar o app Android** e abra o arquivo
  baixado. O app se chama **Cupinzeiro 2** e não substitui o da primeira versão. Funciona sem
  internet desde o primeiro uso.
- **iPhone / iPad (Safari):** abra o link e use Compartilhar, **Adicionar à Tela de Início**.
- **Computador (Chrome ou Edge):** abra o link e use **Instalar o app** ou o ícone de instalar
  na barra de endereço.

No navegador, abra a versão 2 **uma vez com internet** antes de usar sem conexão.

## Atualizar depois

1. Substitua o `index.html` desta pasta.
2. Em `sw.js`, troque `cupinzeiro2-v1` por `cupinzeiro2-v2` (v3, v4…). Mantenha o começo
   `cupinzeiro2-`: ele separa os arquivos guardados das duas versões.
3. Para gerar outro app Android (precisa do Android SDK e do Gradle), aumente o `versionCode`
   em `android/app/build.gradle` e rode:

```bash
cd android
python3 preparar_jogo.py
gradle assembleRelease
```

O `.apk` precisa ser assinado sempre com a mesma chave. Ela fica fora do repositório, em
`android/chave.properties`.

## Licenças

Three.js (MIT) e as fontes Kavoon, Spicy Rice e Karla (SIL Open Font License) estão embutidas
no `index.html` e podem ser distribuídas junto com o jogo.
