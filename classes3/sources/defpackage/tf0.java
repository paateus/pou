package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class tf0 extends o2 {
    public mf0 d;

    public tf0(j2 j2Var) {
        super(new sf0(), j2Var);
    }

    @Override // defpackage.o2
    public j2 f(jl2 jl2Var) {
        return new mf0(jl2Var, this);
    }

    @Override // defpackage.o2
    public void n(String str, int i, int i2) {
        if (str.equals("")) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            m(jSONObject, i, i2);
            this.d = (mf0) g(jSONObject.optInt("a"));
        } catch (Exception unused) {
        }
    }

    @Override // defpackage.o2
    public JSONObject p() throws JSONException {
        JSONObject jSONObjectP = super.p();
        if (jSONObjectP != null) {
            try {
                mf0 mf0Var = this.d;
                if (mf0Var != null) {
                    jSONObjectP.put("a", mf0Var.e());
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
