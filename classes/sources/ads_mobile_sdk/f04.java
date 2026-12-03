package ads_mobile_sdk;

import android.net.Uri;
import android.webkit.WebView;
import androidx.webkit.WebViewCompat;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class f04 implements WebViewCompat.d {
    public final /* synthetic */ g04 a;

    public f04(g04 g04Var) {
        this.a = g04Var;
    }

    @Override // androidx.webkit.WebViewCompat.d
    public final void onPostMessage(WebView webView, defpackage.i53 i53Var, Uri uri, boolean z, defpackage.g01 g01Var) throws JSONException {
        g04 g04Var = this.a;
        String strC = i53Var.c();
        g04Var.getClass();
        try {
            JSONObject jSONObject = new JSONObject(strC);
            g04Var.b.a(jSONObject.getString("method"), jSONObject.getJSONObject("data"));
        } catch (JSONException e) {
            defpackage.gg3.a("Error parsing JS message", e);
        }
    }
}
