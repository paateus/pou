package defpackage;

import android.os.Handler;
import android.util.Log;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.unity3d.ads.core.domain.WebViewScreenCapture;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /content/classes2.dex */
public class xe3 extends s3 {
    public WebView f;
    public Long g;
    public final Map h;
    public final String i;

    public class a extends WebViewClient {
        public a() {
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Log.w("NativeBridge", "WebView renderer gone: " + renderProcessGoneDetail.toString() + "for WebView: " + webView);
            if (xe3.this.r() == webView) {
                Log.w("NativeBridge", "Deallocating the Native bridge as it is unusable. No further events will be generated for this session.");
                xe3.this.g(null);
            }
            webView.destroy();
            return true;
        }
    }

    public class b implements Runnable {
        public final WebView a;

        public b() {
            this.a = xe3.this.f;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.destroy();
        }
    }

    public xe3(String str, Map map, String str2) {
        super(str);
        this.g = null;
        this.h = map;
        this.i = str2;
    }

    @Override // defpackage.s3
    public void e(yc3 yc3Var, n3 n3Var) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Map mapF = n3Var.f();
        Iterator it = mapF.keySet().iterator();
        if (it.hasNext()) {
            ae3.a(mapF.get((String) it.next()));
            throw null;
        }
        f(yc3Var, n3Var, jSONObject);
    }

    @Override // defpackage.s3
    public void l() {
        super.l();
        new Handler().postDelayed(new b(), Math.max(4000 - (this.g == null ? 4000L : (pn3.b() - this.g.longValue()) / 1000000), WebViewScreenCapture.CACHE_TTL_MS));
        this.f = null;
    }

    @Override // defpackage.s3
    public void t() {
        super.t();
        v();
    }

    public void v() {
        WebView webView = new WebView(on3.c().a());
        this.f = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f.getSettings().setAllowContentAccess(false);
        this.f.getSettings().setAllowFileAccess(false);
        this.f.setWebViewClient(new a());
        g(this.f);
        so3.a().n(this.f, this.i);
        Iterator it = this.h.keySet().iterator();
        if (!it.hasNext()) {
            this.g = Long.valueOf(pn3.b());
        } else {
            ae3.a(this.h.get((String) it.next()));
            throw null;
        }
    }
}
