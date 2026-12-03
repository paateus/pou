package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class kh0 extends dl2 {
    public gh0 b;

    public kh0(zp2 zp2Var) {
        super(zp2Var);
        for (int i = 1; i <= 19; i++) {
            a(new gh0(100, i + 100, 999, 30));
        }
    }

    @Override // defpackage.dl2
    public void w(String str, int i, int i2) {
        if (!str.equals("")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                v(jSONObject, i, i2);
                this.b = (gh0) f(jSONObject.optInt("a"));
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
        gh0 gh0Var = (gh0) f(103);
        this.b = gh0Var;
        gh0Var.g.g(1);
        this.b.k = false;
    }
}
