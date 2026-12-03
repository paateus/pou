package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class un1 extends o2 {
    public nn1 d;

    public un1() {
        super(new tn1(), null);
    }

    @Override // defpackage.o2
    public j2 f(jl2 jl2Var) {
        return new nn1(jl2Var, this);
    }

    @Override // defpackage.o2
    public void n(String str, int i, int i2) {
        if (str.equals("")) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            m(jSONObject, i, i2);
            this.d = (nn1) g(this.a.a(jSONObject.optInt("a"), i, i2));
        } catch (Exception unused) {
        }
    }

    @Override // defpackage.o2
    public JSONObject p() throws JSONException {
        JSONObject jSONObjectP = super.p();
        if (jSONObjectP != null) {
            try {
                nn1 nn1Var = this.d;
                if (nn1Var != null) {
                    jSONObjectP.put("a", nn1Var.e());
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
