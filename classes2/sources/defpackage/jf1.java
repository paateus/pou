package defpackage;

import com.fyber.inneractive.sdk.external.InneractiveMediationDefs;
import com.vungle.ads.internal.protos.Sdk;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class jf1 extends Thread {
    public mf1 a;
    public nf1 b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements kf1 {
        public a() {
        }

        @Override // defpackage.kf1
        public void a(mf1 mf1Var, JSONObject jSONObject) throws JSONException {
            if (mf1Var == jf1.this.a) {
                if (!jSONObject.optString("mC").equals(n23.x("p0v" + jf1.this.a.c + "s"))) {
                    jf1.this.a.a.e();
                    return;
                }
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("n", af1.b());
                    jf1.this.a.a.i(Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, jSONObject2.toString());
                } catch (Exception unused) {
                }
                jf1.this.a.d = jSONObject.optString("n");
                jf1.this.b.a(jf1.this.a);
            }
        }
    }

    public jf1(mf1 mf1Var, nf1 nf1Var) {
        this.a = mf1Var;
        this.b = nf1Var;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws JSONException {
        this.a.a.j(Sdk.SDKError.Reason.PLACEMENT_SLEEP_VALUE, new a());
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("pI", this.a.c);
            jSONObject.put("mC", n23.x("p0v" + this.a.c + InneractiveMediationDefs.GENDER_MALE));
            this.a.a.i(211, jSONObject.toString());
        } catch (JSONException unused) {
        }
    }
}
