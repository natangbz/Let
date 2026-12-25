/* Service worker do Guardiões do Cupinzeiro: guarda o app no aparelho
   para funcionar sem internet. Para publicar uma versão nova, mude VERSAO. */
const VERSAO = 'cupinzeiro2-v1';      // o prefixo cupinzeiro2- separa esta cópia da primeira versão do jogo, que fica no mesmo endereço
const ARQUIVOS = ['./', './index.html', './manifest.webmanifest', './icons/icon-192.png', './icons/icon-512.png', './icons/maskable-512.png', './icons/apple-touch-icon.png', './icons/favicon-32.png'];
self.addEventListener('install', e => {
  e.waitUntil(caches.open(VERSAO).then(c => c.addAll(ARQUIVOS)).then(() => self.skipWaiting()));
});
self.addEventListener('activate', e => {
  e.waitUntil(caches.keys().then(ks => Promise.all(ks.filter(k => k.startsWith('cupinzeiro2-') && k !== VERSAO).map(k => caches.delete(k)))).then(() => self.clients.claim()));
});
// Primeiro a internet (para pegar atualizações); sem conexão, usa a cópia guardada
self.addEventListener('fetch', e => {
  if (e.request.method !== 'GET') return;
  if (new URL(e.request.url).pathname.endsWith('.apk')) return;   // download do app Android: direto da internet
  e.respondWith(
    fetch(e.request).then(r => {
      if (r.ok && new URL(e.request.url).origin === location.origin) { const cp = r.clone(); caches.open(VERSAO).then(c => c.put(e.request, cp)); }
      return r;
    }).catch(() => caches.match(e.request, { ignoreSearch: true }).then(r => r || caches.match('./index.html')))
  );
});
