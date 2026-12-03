package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class no2 extends dl2 {
    public jo2 b;

    public no2(zp2 zp2Var) {
        super(zp2Var);
        a(new jo2(100, 118, 999, 20));
        for (int i = 3; i < 18; i++) {
            a(new jo2(100, i + 100, 999, 20));
        }
    }

    @Override // defpackage.dl2
    public void w(String str, int i, int i2) {
        if (!str.equals("")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                v(jSONObject, i, i2);
                if (i2 < 98) {
                    z();
                }
                this.b = (jo2) f(jSONObject.optInt("a"));
            } catch (Exception unused) {
            }
        }
        if (this.b == null) {
            z();
        }
    }

    @Override // defpackage.dl2
    public String y() throws JSONException {
        try {
            JSONStringer jSONStringer = new JSONStringer();
            jSONStringer.object().key("i").value(x()).key("a").value(this.b.c).endObject();
            return jSONStringer.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public void z() {
        jo2 jo2Var = (jo2) f(113);
        this.b = jo2Var;
        jo2Var.g.g(1);
        this.b.k = false;
    }
}
