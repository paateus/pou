package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class tm extends o2 {
    public mm d;

    public tm() {
        super(new sm(), null);
    }

    @Override // defpackage.o2
    public j2 f(jl2 jl2Var) {
        return new mm(jl2Var, this);
    }

    @Override // defpackage.o2
    public void n(String str, int i, int i2) {
        if (!str.equals("")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                m(jSONObject, i, i2);
                if (i2 < 74) {
                    j2 j2VarG = g(1);
                    j2VarG.b();
                    j2VarG.r();
                }
                this.d = (mm) g(jSONObject.optInt("a"));
            } catch (Exception unused) {
            }
        }
        if (this.d == null) {
            o();
        }
    }

    @Override // defpackage.o2
    public void o() {
        this.d = (mm) d(1);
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
