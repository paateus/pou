package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class sq1 extends o2 {
    public nq1 d;

    public sq1(j2 j2Var) {
        super(new rq1(), j2Var);
    }

    @Override // defpackage.o2
    public j2 f(jl2 jl2Var) {
        return new nq1(jl2Var, this);
    }

    @Override // defpackage.o2
    public void n(String str, int i, int i2) {
        if (!str.equals("")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                m(jSONObject, i, i2);
                this.d = (nq1) g(jSONObject.optInt("a"));
            } catch (Exception unused) {
            }
        }
        if (this.d == null) {
            o();
        }
    }

    @Override // defpackage.o2
    public void o() {
        this.d = (nq1) d(((eq1) this.b.a).p());
    }

    @Override // defpackage.o2
    public JSONObject p() throws JSONException {
        JSONObject jSONObjectP = super.p();
        if (jSONObjectP != null) {
            try {
                jSONObjectP.put("a", this.d.e());
            } catch (Exception unused) {
            }
        }
        return jSONObjectP;
    }
}
