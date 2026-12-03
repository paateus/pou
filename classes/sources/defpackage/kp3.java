package defpackage;

import ads_mobile_sdk.bo;
import ads_mobile_sdk.g04;
import ads_mobile_sdk.pe2;
import ads_mobile_sdk.wh1;
import android.util.Log;
import android.webkit.WebView;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class kp3 implements up3 {
    public kp3(WebView webView) {
        new g04(webView, this).a();
    }

    @Override // defpackage.up3
    public final void a(String str, JSONObject jSONObject) throws JSONException {
        if ("attest".equals(str)) {
            try {
                String string = jSONObject.getString("mechanism");
                String string2 = jSONObject.getString("version");
                HashMap mapA = pe2.a(jSONObject.getJSONObject("attestationArgs"));
                mapA.put("version", string2);
                fo3.a(wh1.b.a.getApplicationContext(), string, new bo(mapA));
            } catch (Exception e) {
                Log.e("OMIDLIB", "Error processing attestation request", e);
            }
        }
    }

    @Override // defpackage.up3
    public final void b() {
    }

    @Override // defpackage.up3
    public final String a() {
        return "omidJsAttestationListener";
    }
}
