package ads_mobile_sdk;

import android.util.Log;
import android.view.View;
import android.webkit.WebView;
import defpackage.e94;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class aq1 implements defpackage.up3 {
    public final bj2 a;
    public final WebView b;
    public final boolean c;
    public e94 d;
    public final HashMap e = new HashMap();
    public final ux0 f = new ux0();
    public final g04 g;

    public aq1(bj2 bj2Var, WebView webView, boolean z) {
        defpackage.rs3.a();
        defpackage.rs3.b(bj2Var, "Partner is null");
        defpackage.rs3.b(webView, "WebView is null");
        this.a = bj2Var;
        this.b = webView;
        this.c = z;
        if (z) {
            a(webView);
        }
        g04 g04Var = new g04(webView, this);
        this.g = g04Var;
        g04Var.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(String str) {
        l40 l40Var = l40.b;
        x91 x91Var = x91.b;
        xh2 xh2Var = xh2.c;
        int i = 0;
        m9 m9VarA = m9.a(l40Var, x91Var, xh2Var, xh2Var, false);
        boolean z = this.c;
        bj2 bj2Var = this.a;
        p9 p9Var = new p9(m9VarA, z ? n9.a(bj2Var, this.b, null, null) : n9.b(bj2Var, this.b, null, null), str);
        this.e.put(str, p9Var);
        e94 e94Var = this.d;
        p9Var.a(e94Var != null ? (View) e94Var.get() : null);
        ArrayList arrayList = this.f.a;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sx0 sx0Var = (sx0) obj;
            View view = (View) sx0Var.a.get();
            tx0 tx0Var = sx0Var.c;
            String str2 = sx0Var.d;
            if (!p9Var.f) {
                p9Var.b.a(view, tx0Var, str2);
            }
        }
        p9Var.b();
    }

    @Override // defpackage.up3
    public final void b() {
        throw new UnsupportedOperationException("The JavaScriptSessionService cannot be supported in this WebView version.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(View view) {
        e94 e94Var = this.d;
        if ((e94Var == null ? null : (View) e94Var.get()) == view) {
            return;
        }
        Iterator it = this.e.values().iterator();
        while (it.hasNext()) {
            ((defpackage.lv3) it.next()).a(view);
        }
        this.d = new e94(view);
    }

    @Override // defpackage.up3
    public final void a(String str, JSONObject jSONObject) throws JSONException {
        defpackage.lv3 lv3Var;
        try {
            String string = jSONObject.getString("adSessionId");
            if (str.equals("startSession")) {
                a(string);
            } else {
                if (!str.equals("finishSession") || (lv3Var = (defpackage.lv3) this.e.get(string)) == null) {
                    return;
                }
                lv3Var.a();
                this.e.remove(string);
            }
        } catch (JSONException e) {
            Log.e("OMIDLIB", "Error parsing JS message in JavaScriptSessionService.", e);
        }
    }

    @Override // defpackage.up3
    public final String a() {
        return "omidJsSessionService";
    }
}
