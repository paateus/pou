package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class pe0 extends o2 {
    public oe0 d;

    public pe0(j2 j2Var) {
        super(new ne0(), j2Var);
    }

    @Override // defpackage.o2
    public j2 f(jl2 jl2Var) {
        return new oe0(jl2Var, this);
    }

    @Override // defpackage.o2
    public void n(String str, int i, int i2) {
        if (str.equals("")) {
            o();
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            m(jSONObject, i, i2);
            if (i2 < 74) {
                j2 j2VarG = g(101);
                j2VarG.b();
                j2VarG.r();
            }
            this.d = (oe0) g(jSONObject.optInt("a"));
        } catch (Exception unused) {
        }
    }

    @Override // defpackage.o2
    public void o() {
        d(101);
    }

    @Override // defpackage.o2
    public JSONObject p() throws JSONException {
        JSONObject jSONObjectP = super.p();
        if (jSONObjectP != null) {
            try {
                oe0 oe0Var = this.d;
                if (oe0Var != null) {
                    jSONObjectP.put("a", oe0Var.e());
                }
            } catch (Exception unused) {
            }
        }
        return jSONObjectP;
    }
}
