package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class wf1 extends dl2 {
    public rf1 b;

    public wf1(zp2 zp2Var) {
        super(zp2Var);
        for (int i = 1; i <= 20; i++) {
            a(new rf1(100, i + 100, 199, 1));
            a(new rf1(400, i + 400, 399, 20));
            a(new rf1(200, i + 200, 699, 40));
            a(new rf1(300, i + 300, 999, 60));
            a(new rf1(500, i + 500, 1299, 90));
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
            this.b = (rf1) f(jSONObject.optInt("a"));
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
