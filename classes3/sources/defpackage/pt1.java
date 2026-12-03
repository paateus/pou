package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class pt1 extends dl2 {
    public pt1(zp2 zp2Var) {
        super(zp2Var);
        a(new do2());
        a(new tu0());
        a(new yf0());
        a(new bc0());
        a(new jd1());
        a(new gx0());
        a(new w3());
        a(new yj());
    }

    @Override // defpackage.dl2
    public void w(String str, int i, int i2) {
        if (str.equals("")) {
            return;
        }
        try {
            v(new JSONObject(str), i, i2);
            if (i2 < 74) {
                gl2 gl2VarF = f(1);
                gl2VarF.g.a(2);
                gl2VarF.h.f(2);
            }
        } catch (Exception unused) {
        }
    }

    @Override // defpackage.dl2
    public String y() throws JSONException {
        try {
            JSONStringer jSONStringer = new JSONStringer();
            jSONStringer.object().key("i").value(x()).endObject();
            return jSONStringer.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public void z() {
        ((nt1) f(1)).g.g(2);
    }
}
