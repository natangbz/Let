# Guardiões do Cupinzeiro — aplicativo (PWA)

Esta pasta é o jogo em formato de **aplicativo instalável**. Ele se instala em
Android, iPhone/iPad e computador, ganha ícone na tela inicial, abre em tela
cheia na horizontal e **funciona sem internet** depois da primeira abertura.

## O que tem aqui

| Arquivo | Para que serve |
|---|---|
| `index.html` | O jogo completo (3D, fontes, música e sons já embutidos) |
| `manifest.webmanifest` | Nome, ícone, cores e modo tela cheia do app |
| `sw.js` | Guarda o app no aparelho para funcionar offline |
| `icons/` | Ícones do app (soldado mandibulado) |
| `guardioes-do-cupinzeiro.apk` | App Android nativo, pronto para instalar |
| `android/` | Código do app Android (gera o `.apk`) |

> Um app instalável precisa estar num **site com https**. Abrir o `index.html`
> direto do computador funciona para jogar, mas não aparece a opção de instalar.

## Publicar de graça no GitHub Pages (uns 5 minutos)

1. Crie uma conta em https://github.com (se ainda não tiver).
2. Clique em **New repository**, dê o nome `cupinzeiro`, marque **Public** e clique em **Create repository**.
3. Na página do repositório, clique em **uploading an existing file** e arraste
   **todo o conteúdo desta pasta** (`index.html`, `manifest.webmanifest`, `sw.js` e a pasta `icons`). Clique em **Commit changes**.
4. Vá em **Settings → Pages**. Em *Branch*, escolha **main** e **/(root)** e clique em **Save**.
5. Em 1 a 2 minutos o endereço aparece no topo da página, algo como
   `https://SEU-USUARIO.github.io/cupinzeiro/`. Esse é o link do app.

Outras opções que também funcionam: Netlify Drop (https://app.netlify.com/drop —
é só arrastar a pasta) ou o servidor do próprio laboratório/UEPB, desde que use https.

## Instalar nos aparelhos

- **Android — app nativo (recomendado):** abra o link → toque em **📲 Baixar o app Android**
  → **Baixar o app**. Abra o arquivo `guardioes-do-cupinzeiro.apk`, permita *instalar apps
  desta fonte* se o celular pedir e toque em **Instalar**. Ele abre como app de verdade (sem
  barra do navegador) e já vem com o jogo inteiro dentro: **funciona sem internet desde o
  primeiro uso**. Link direto: <https://natangbz.github.io/Let/guardioes-do-cupinzeiro.apk>
- **iPhone / iPad (Safari):** abra o link → toque em **📲 Instalar o app** e siga o passo a
  passo (Compartilhar → *Adicionar à Tela de Início*).
- **Computador (Chrome ou Edge):** abra o link → botão **📲 Instalar o app** ou o ícone de
  instalar na barra de endereço.

Depois de instalado, abra o app **uma vez com internet**; a partir daí ele funciona offline
(bom para a exposição).

## Celulares e computadores mais fracos

O jogo escolhe sozinho a qualidade gráfica pelo aparelho e, durante a partida,
ajusta a resolução para continuar fluido. Para escolher na mão, toque em
**⚙️ Gráficos** no canto da tela inicial:

- **Leve** — para celulares simples e computadores antigos (sem sombras, 30 quadros por segundo).
- **Média** — celulares intermediários e notebooks.
- **Alta** — computadores com boa placa de vídeo (sombras suaves, máximo de detalhes).

Na opção **Automática** o jogo baixa a resolução sozinho se ficar lento; escolhendo
um nível na mão, ele nunca muda por conta própria. A escolha fica salva no aparelho. Para conferir o desempenho, abra o jogo com
`#fps` no fim do endereço (ex.: `.../Let/#fps`): aparece um medidor no canto.

## Atualizar o jogo depois

1. Substitua o `index.html` no repositório pela versão nova.
2. Em `sw.js`, troque `cupinzeiro-v1` por `cupinzeiro-v2` (v3, v4…) e envie também.
3. Os aparelhos recebem a versão nova na próxima vez que abrirem o app com internet.

## App Android nativo (pasta `android/`)

O `guardioes-do-cupinzeiro.apk` é um app Android próprio (Android 7 ou mais novo) que
carrega o jogo de dentro do aparelho, em tela cheia e na horizontal. O botão **voltar** do
celular pausa o jogo e abre o Guia; na tela inicial, sai do app.

Para gerar um APK novo depois de mudar o `index.html` (precisa do Android SDK e do Gradle):

```bash
cd android
python3 preparar_jogo.py
gradle assembleRelease
```

O APK sai em `android/app/build/outputs/apk/release/app-release.apk`. A assinatura usa a
chave `cupinzeiro-release.jks` (arquivo `android/chave.properties` aponta para ela). **A chave
não fica no GitHub**: guarde-a bem, porque só APKs assinados com ela conseguem atualizar o
app já instalado nos celulares. Aumente `versionCode` em `android/app/build.gradle` a cada
versão nova.

## Licenças

Three.js (MIT) e as fontes Fraunces e Karla (SIL Open Font License) estão embutidas no
`index.html` e podem ser distribuídas junto com o jogo.
