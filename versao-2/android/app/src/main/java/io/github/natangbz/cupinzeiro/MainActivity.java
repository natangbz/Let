package io.github.natangbz.cupinzeiro;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import androidx.webkit.WebViewAssetLoader;

/**
 * Guardiões do Cupinzeiro — app Android nativo.
 * O jogo vem dentro do app (pasta assets) e abre em tela cheia, sem navegador
 * e sem internet. O botão "voltar" do celular pausa o jogo / volta do Guia.
 */
public class MainActivity extends Activity {
    private static final String ENDERECO = "https://appassets.androidplatform.net/assets/index.html";
    private WebView web;

    @Override
    protected void onCreate(Bundle estado) {
        super.onCreate(estado);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);   // a tela não apaga durante a partida

        web = new WebView(this);
        web.setBackgroundColor(Color.rgb(28, 18, 10));
        setContentView(web);

        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);                       // salva dificuldade, gráficos, tutorial
        s.setMediaPlaybackRequiresUserGesture(false);       // música e efeitos
        s.setAllowFileAccess(false);
        s.setAllowContentAccess(false);
        s.setTextZoom(100);                                 // ignora o tamanho de fonte do sistema (o jogo tem layout fixo)

        // Serve os arquivos do app num endereço https local (seguro, sem acesso à internet)
        final WebViewAssetLoader carregador = new WebViewAssetLoader.Builder()
                .addPathHandler("/assets/", new WebViewAssetLoader.AssetsPathHandler(this))
                .build();
        web.setWebViewClient(new WebViewClient() {
            @Override
            public WebResourceResponse shouldInterceptRequest(WebView v, WebResourceRequest req) {
                return carregador.shouldInterceptRequest(req.getUrl());
            }
            @Override
            public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest req) {
                Uri u = req.getUrl();
                if ("appassets.androidplatform.net".equals(u.getHost())) return false;
                try { startActivity(new Intent(Intent.ACTION_VIEW, u)); } catch (Exception ignored) { }   // links externos no navegador
                return true;
            }
        });
        web.setWebChromeClient(new WebChromeClient());

        if (estado != null) web.restoreState(estado);
        else web.loadUrl(ENDERECO);
        telaCheia();
    }

    /** Esconde barra de status e de navegação (voltam com um deslize na borda) */
    private void telaCheia() {
        if (Build.VERSION.SDK_INT >= 30) {
            getWindow().setDecorFitsSystemWindows(false);
            WindowInsetsController c = getWindow().getInsetsController();
            if (c != null) {
                c.hide(WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars());
                c.setSystemBarsBehavior(WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE);
            }
        } else {
            getWindow().getDecorView().setSystemUiVisibility(
                    View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY | View.SYSTEM_UI_FLAG_FULLSCREEN
                            | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                            | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);
        }
    }

    @Override
    public void onWindowFocusChanged(boolean foco) {
        super.onWindowFocusChanged(foco);
        if (foco) telaCheia();
    }

    /** Voltar: em jogo pausa; no Guia volta; na tela inicial minimiza o app */
    @Override
    @SuppressWarnings("deprecation")
    public void onBackPressed() {
        web.evaluateJavascript(
                "(function(){try{if(G.screen==='play'){openGuide();return 'p';}"
                        + "if(G.screen==='guide'){closeGuide();return 'g';}"
                        + "if(G.screen==='start')return 'x';}catch(e){return 'x';}return 'n';})()",
                r -> { if ("\"x\"".equals(r)) moveTaskToBack(true); });
    }

    @Override
    protected void onPause() {
        // pausa a partida ao sair do app (ligação, trocar de app...)
        web.evaluateJavascript("try{if(G.screen==='play')openGuide();}catch(e){}", null);
        web.onPause();
        web.pauseTimers();
        super.onPause();
    }

    @Override
    protected void onResume() {
        super.onResume();
        web.onResume();
        web.resumeTimers();
        telaCheia();
    }

    @Override
    protected void onSaveInstanceState(Bundle estado) {
        super.onSaveInstanceState(estado);
        web.saveState(estado);
    }

    @Override
    protected void onDestroy() {
        web.destroy();
        super.onDestroy();
    }
}
