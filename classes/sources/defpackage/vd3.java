package defpackage;

import ads_mobile_sdk.g;
import ads_mobile_sdk.gl3;
import ads_mobile_sdk.p9;
import ads_mobile_sdk.pe2;
import ads_mobile_sdk.q9;
import ads_mobile_sdk.qd2;
import ads_mobile_sdk.r9;
import android.text.TextUtils;
import android.webkit.WebView;
import java.util.Collections;
import java.util.HashSet;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class vd3 extends g {
    public vd3(gl3 gl3Var, HashSet hashSet, JSONObject jSONObject, long j) {
        super(gl3Var, hashSet, jSONObject, j);
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        if (pe2.c(this.d, ((gl3) this.b).a)) {
            return null;
        }
        ly3 ly3Var = this.b;
        JSONObject jSONObject = this.d;
        ((gl3) ly3Var).a = jSONObject;
        return jSONObject.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ads_mobile_sdk.nd2, android.os.AsyncTask
    public final void onPostExecute(String str) {
        q9 q9Var;
        if (!TextUtils.isEmpty(str) && (q9Var = q9.c) != null) {
            for (p9 p9Var : Collections.unmodifiableCollection(q9Var.a)) {
                if (this.c.contains(p9Var.g)) {
                    r9 r9Var = p9Var.d;
                    if (this.e >= r9Var.d) {
                        r9Var.c = 2;
                        qd2.a.a((WebView) r9Var.b.get(), "setNativeViewHierarchy", str, r9Var.a);
                    }
                }
            }
        }
        super.onPostExecute(str);
    }
}
