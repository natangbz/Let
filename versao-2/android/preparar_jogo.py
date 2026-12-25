#!/usr/bin/env python3
"""Copia o jogo do site (../index.html) para dentro do app, sem as partes
exclusivas de PWA (manifesto, ícones, service worker, botão de instalar)."""
import os
AQUI = os.path.dirname(os.path.abspath(__file__))
src = open(os.path.join(AQUI, '..', 'index.html'), encoding='utf-8').read()

def cortar(s, ini, fim, manter_fim=True):
    i = s.index(ini); j = s.index(fim, i)
    return s[:i] + (s[j:] if manter_fim else s[j + len(fim):])

s = cortar(src, '<!-- Aplicativo instalável (PWA) -->\n', '<meta name="apple-mobile-web-app-title" content="Cupinzeiro 2">\n', False)
s = cortar(s, '  /* ---------- Instalar o app ---------- */\n', '  /* ---------- Tutorial ---------- */')
s = cortar(s, '  <button id="btnInstall"', '  <div id="tut" class="hidden"></div>')
s = cortar(s, '/* =====================================================================\n   APLICATIVO (PWA)', '/* =====================================================================\n   8. ENTRADA E LAÇO PRINCIPAL')
for k in ['btnInstall', 'installHelp', 'serviceWorker', 'manifest.webmanifest']:
    assert k not in s, k
s = s.replace('<html lang="pt-BR">', '<html lang="pt-BR" class="app-nativo">', 1)
os.makedirs(os.path.join(AQUI, 'app', 'build', 'jogo'), exist_ok=True)
open(os.path.join(AQUI, 'app', 'build', 'jogo', 'index.html'), 'w', encoding='utf-8').write(s)
print('jogo copiado para o app:', len(s) // 1024, 'KB')
