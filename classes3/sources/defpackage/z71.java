package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class z71 extends dl2 {
    public u71 b;

    public z71(zp2 zp2Var) {
        super(zp2Var);
        for (int i = 2; i < 18; i++) {
            a(new u71(100, i + 100, 1999, 40));
        }
        a(new u71(200, 201, 5999, 60));
        a(new u71(200, 202, 5999, 60));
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
                this.b = (u71) f(jSONObject.optInt("a"));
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
        u71 u71Var = (u71) f(112);
        this.b = u71Var;
        u71Var.g.g(1);
        this.b.k = false;
    }
}
