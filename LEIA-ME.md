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

> Um app instalável precisa estar num **site com https**. Abrir o `index.html`
> direto do computador funciona para jogar, mas não aparece a opção de instalar.

## Instalar nos aparelhos

- **Android (Chrome):** abra o link → toque em **📲 Instalar o app** na tela inicial do jogo
  (ou menu ⋮ → *Instalar aplicativo*).
- **iPhone / iPad (Safari):** abra o link → toque em **📲 Instalar o app** e siga o passo a
  passo (Compartilhar → *Adicionar à Tela de Início*).
- **Computador (Chrome ou Edge):** abra o link → botão **📲 Instalar o app** ou o ícone de
  instalar na barra de endereço.

Depois de instalado, abra o app **uma vez com internet**; a partir daí ele funciona offline.

## Licenças

Three.js (MIT) e as fontes Fraunces e Karla (SIL Open Font License) estão embutidas no
`index.html` e podem ser distribuídas junto com o jogo.
