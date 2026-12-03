package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class tu extends dl2 {
    public nu b;

    public tu(zp2 zp2Var) {
        super(zp2Var);
        a(new nu(100, 118, 1999, 45));
        a(new nu(100, 120, 1999, 45));
        for (int i = 3; i < 18; i++) {
            a(new nu(100, i + 100, 1999, 45));
        }
        a(new nu(100, 119, 1999, 45));
    }

    @Override // defpackage.dl2
    public void w(String str, int i, int i2) {
        if (!str.equals("")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                v(jSONObject, i, i2);
                this.b = (nu) f(jSONObject.optInt("a"));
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
        nu nuVar = (nu) f(118);
        this.b = nuVar;
        nuVar.g.g(1);
        this.b.k = false;
    }
}
