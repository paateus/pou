package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class e42 extends dl2 {
    public x32 b;

    public e42(zp2 zp2Var) {
        super(zp2Var);
        zp2.w0.d();
        for (int i = 1000; i <= 7000; i += 1000) {
            for (int i2 = 1; i2 <= 20; i2++) {
                a(new x32(i, i + i2, 1999, 1));
                int i3 = i + 100;
                a(new x32(i3, i3 + i2, 2999, 20));
                int i4 = i + 200;
                a(new x32(i4, i4 + i2, 2999, 40));
                int i5 = i + 300;
                a(new x32(i5, i5 + i2, 2999, 60));
            }
        }
    }

    @Override // defpackage.dl2
    public void w(String str, int i, int i2) {
        if (i2 < 111) {
            z();
        } else if (!str.equals("")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                v(jSONObject, i, i2);
                this.b = (x32) f(jSONObject.optInt("a"));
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
        x32 x32Var = (x32) f(1006);
        this.b = x32Var;
        x32Var.g.g(1);
        this.b.k = false;
    }
}
