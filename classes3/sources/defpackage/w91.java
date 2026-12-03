package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class w91 extends dl2 {
    public r91 b;

    public w91(zp2 zp2Var) {
        super(zp2Var);
        a(new r91(200, 201, 299, 40));
        for (int i = 2; i < 18; i++) {
            a(new r91(100, i + 100, 99, 20));
            a(new r91(200, i + 200, 299, 40));
        }
    }

    @Override // defpackage.dl2
    public void w(String str, int i, int i2) {
        if (str.equals("")) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            v(jSONObject, i, i2);
            this.b = (r91) f(jSONObject.optInt("a"));
        } catch (Exception unused) {
        }
    }

    @Override // defpackage.dl2
    public String y() throws JSONException {
        try {
            JSONStringer jSONStringer = new JSONStringer();
            jSONStringer.object().key("i").value(x());
            if (this.b != null) {
                jSONStringer.key("a").value(this.b.c);
            }
            jSONStringer.endObject();
            return jSONStringer.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public void z() {
    }
}
