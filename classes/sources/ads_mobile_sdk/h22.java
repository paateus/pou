package ads_mobile_sdk;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.webkit.WebViewFeature;
import defpackage.ga4;
import defpackage.t54;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class h22 extends r9 {
    public WebView e;
    public Long f;
    public final Map g;
    public final String h;

    public h22(String str, String str2, Map map) {
        super(str);
        this.f = null;
        this.g = map;
        this.h = str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        Log.w("NativeBridge", "WebView renderer gone: " + renderProcessGoneDetail.toString() + " for WebView: " + webView);
        if (((WebView) this.b.get()) == webView) {
            Log.w("NativeBridge", "Deallocating the Native bridge as it is unusable. No further events will be generated for this session.");
            this.b = new ga4(null);
        }
        if (webView != null) {
            webView.destroy();
        }
    }

    @Override // ads_mobile_sdk.r9
    public final void b() {
        this.b.clear();
        new Handler().postDelayed(new g22(this), Math.max(4000 - (this.f == null ? 4000L : (System.nanoTime() - this.f.longValue()) / 1000000), 2000L));
        this.e = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x009b  */
    @Override // ads_mobile_sdk.r9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        WebViewClient e22Var;
        Iterator it;
        wh1 wh1Var = wh1.b;
        Context context = wh1Var.a;
        WebView webView = new WebView(context);
        this.e = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.e.getSettings().setAllowContentAccess(false);
        this.e.getSettings().setAllowFileAccess(false);
        WebView webView2 = this.e;
        try {
        } catch (Exception e) {
            Log.e("OMIDLIB", "Error during initialization of AttestationMessageListener", e);
        } catch (NoClassDefFoundError unused) {
        }
        if (!WebViewFeature.a(WebViewFeature.WEB_MESSAGE_LISTENER) || ((ArrayList) Cdo.a(wh1Var.a).a()).size() <= 0) {
            if (((ArrayList) Cdo.a(context).a()).size() > 0) {
                e22Var = new e22(this);
            }
            this.e.setWebViewClient(e22Var);
            this.b = new ga4(this.e);
            qd2.a(this.e, this.h);
            it = this.g.keySet().iterator();
            if (it.hasNext()) {
                this.f = Long.valueOf(System.nanoTime());
                return;
            }
            this.g.get((String) it.next()).getClass();
            t54.a();
            return;
        }
        new defpackage.kp3(webView2);
        e22Var = new f22(this);
        this.e.setWebViewClient(e22Var);
        this.b = new ga4(this.e);
        qd2.a(this.e, this.h);
        it = this.g.keySet().iterator();
        if (it.hasNext()) {
        }
    }

    @Override // ads_mobile_sdk.r9
    public final void a(p9 p9Var, n9 n9Var) {
        JSONObject jSONObject = new JSONObject();
        Map mapUnmodifiableMap = Collections.unmodifiableMap(n9Var.d);
        Iterator it = mapUnmodifiableMap.keySet().iterator();
        if (!it.hasNext()) {
            a(p9Var, n9Var, jSONObject);
        } else {
            mapUnmodifiableMap.get((String) it.next()).getClass();
            t54.a();
        }
    }
}
