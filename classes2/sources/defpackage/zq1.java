package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class zq1 extends ff1 {
    public float p;
    public float q;
    public c62 r;
    public yq1 s;
    public ep1 t;

    public zq1(int i, String str, JSONObject jSONObject, boolean z) {
        super(i, str, jSONObject, z);
        ep1 ep1Var = new ep1();
        this.t = ep1Var;
        ep1Var.p(0.5f);
        this.t.j(1.0f);
    }

    @Override // defpackage.ff1, defpackage.mf1
    public void d() {
        super.d();
        this.f.g0(0.3f);
        this.r = new c62();
        this.s = null;
    }

    @Override // defpackage.mf1
    public void e(JSONObject jSONObject) throws JSONException {
        super.e(jSONObject);
        if (jSONObject != null) {
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject("pet");
                jq1 jq1Var = new jq1();
                eq1 eq1VarB = jq1Var.b(jSONObject2.optInt("knd"));
                if (eq1VarB == null) {
                    eq1VarB = jq1Var.b(30);
                }
                this.t.l(new fq1(eq1VarB, (o2) null));
                this.t.u(jSONObject2);
            } catch (Exception unused) {
            }
        }
    }
}
