package defpackage;

import me.pou.app.App;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class xq1 extends df1 {
    public xq1(App app, zp2 zp2Var, do0 do0Var) {
        super(app, zp2Var, do0Var);
    }

    @Override // defpackage.bf1
    public mf1 a(int i, String str, JSONObject jSONObject, boolean z) {
        return new zq1(i, str, jSONObject, z);
    }

    @Override // defpackage.bf1
    public String b() {
        return "c8a2633b-2194-4661-94c6-a53d5c55df47";
    }

    @Override // defpackage.bf1
    public JSONObject c() throws JSONException {
        JSONObject jSONObjectB = mf1.b(this.b);
        try {
            jSONObjectB.put("pet", ep1.d(this.b.m0.d));
        } catch (JSONException unused) {
        }
        return jSONObjectB;
    }

    @Override // defpackage.df1
    public int g() {
        return 2;
    }
}
