package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class sj1 extends o2 {
    public lj1 d;

    public sj1() {
        super(new rj1(), null);
    }

    @Override // defpackage.o2
    public j2 f(jl2 jl2Var) {
        return new lj1(jl2Var, this);
    }

    @Override // defpackage.o2
    public void n(String str, int i, int i2) {
        if (str.equals("")) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            m(jSONObject, i, i2);
            this.d = (lj1) g(jSONObject.optInt("a"));
        } catch (Exception unused) {
        }
    }

    @Override // defpackage.o2
    public JSONObject p() throws JSONException {
        JSONObject jSONObjectP = super.p();
        if (jSONObjectP != null) {
            try {
                lj1 lj1Var = this.d;
                if (lj1Var != null) {
                    jSONObjectP.put("a", lj1Var.e());
                }
            } catch (Exception unused) {
            }
        }
        return jSONObjectP;
    }

    @Override // defpackage.o2
    public void o() {
    }
}
