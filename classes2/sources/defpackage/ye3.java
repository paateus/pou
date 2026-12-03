package defpackage;

import android.os.Handler;
import android.util.Log;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.unity3d.ads.core.domain.WebViewScreenCapture;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /content/classes2.dex */
public class ye3 extends r3 {
    public WebView g;
    public Long h;
    public final Map i;
    public final String j;

    public class a extends WebViewClient {
        public a() {
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            Log.w("NativeBridge", "WebView renderer gone: " + renderProcessGoneDetail.toString() + "for WebView: " + webView);
            if (ye3.this.w() == webView) {
                Log.w("NativeBridge", "Deallocating the Native bridge as it is unusable. No further events will be generated for this session.");
                ye3.this.h(null);
            }
            webView.destroy();
            return true;
        }
    }

    public class b implements Runnable {
        public final WebView a;

        public b() {
            this.a = ye3.this.g;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.destroy();
        }
    }

    public ye3(String str, Map map, String str2) {
        super(str);
        this.h = null;
        this.i = map;
        this.j = str2;
    }

    public void A() {
        WebView webView = new WebView(vo3.c().a());
        this.g = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.g.getSettings().setAllowContentAccess(false);
        this.g.getSettings().setAllowFileAccess(false);
        this.g.setWebViewClient(new a());
        h(this.g);
        rp3.a().p(this.g, this.j);
        for (String str : this.i.keySet()) {
            rp3.a().q(this.g, ((w23) this.i.get(str)).c().toExternalForm(), str);
        }
        this.h = Long.valueOf(kn3.b());
    }

    @Override // defpackage.r3
    public void f(nc3 nc3Var, o3 o3Var) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Map mapF = o3Var.f();
        for (String str : mapF.keySet()) {
            vh3.i(jSONObject, str, ((w23) mapF.get(str)).f());
        }
        g(nc3Var, o3Var, jSONObject);
    }

    @Override // defpackage.r3
    public void o() {
        super.o();
        new Handler().postDelayed(new b(), Math.max(4000 - (this.h == null ? 4000L : (kn3.b() - this.h.longValue()) / 1000000), WebViewScreenCapture.CACHE_TTL_MS));
        this.g = null;
    }

    @Override // defpackage.r3
    public void y() {
        super.y();
        A();
    }
}
