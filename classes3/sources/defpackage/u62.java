package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class u62 extends dl2 {
    public p62 b;

    public u62(zp2 zp2Var) {
        super(zp2Var);
        int iD = zp2.w0.d() + 1;
        a(new p62(1, 101, 0, 1));
        a(new p62(1, 102, 5999, 10));
        a(new p62(1, 103, 6499, 15));
        a(new p62(1, 301, 6999, 20));
        a(new p62(1, 602, 7499, 30));
        a(new p62(1, 604, 7749, 35));
        a(new p62(1, 201, 7999, 40));
        a(new p62(1, 401, 9999, iD));
        a(new p62(1, 501, 11999, 1));
        a(new p62(1, 502, 11999, 1));
        a(new p62(1, 603, 11999, 1));
        a(new p62(1, 601, 11999, 1));
        a(new p62(2, 701, 7999, iD));
        a(new p62(2, 702, 7999, iD));
        a(new p62(2, 703, 7999, iD));
        a(new p62(2, 704, 7999, iD));
        a(new p62(2, 705, 7999, iD));
    }

    @Override // defpackage.dl2
    public void w(String str, int i, int i2) {
        if (!str.equals("")) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                v(jSONObject, i, i2);
                this.b = (p62) f(jSONObject.optInt("a"));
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
        p62 p62Var = (p62) f(101);
        this.b = p62Var;
        p62Var.g.g(1);
        this.b.k = false;
    }
}
