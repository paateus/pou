package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class jr extends o2 {
    public j2 d;

    public jr(j2 j2Var) {
        super(new ir(), j2Var);
    }

    @Override // defpackage.o2
    public j2 f(jl2 jl2Var) {
        return new q2(jl2Var, this);
    }

    @Override // defpackage.o2
    public void n(String str, int i, int i2) {
        if (!str.equals("")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                m(jSONObject, i, i2);
                this.d = g(jSONObject.optInt("a"));
            } catch (Exception unused) {
            }
        }
        if (this.d == null) {
            o();
        }
    }

    @Override // defpackage.o2
    public void o() {
        this.d = c(this.a.b(cr.n(((pq) this.b.a).u(), ((pq) this.b.a).t())));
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
