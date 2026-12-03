package defpackage;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class mi0 extends dl2 {
    public int b;
    public ArrayList c;

    public mi0(zp2 zp2Var) {
        super(zp2Var);
        this.b = 5;
        this.c = new ArrayList(5);
        for (int i = 0; i < this.b; i++) {
            this.c.add(null);
        }
        int iD = zp2.w0.d() + 1;
        for (int i2 = 1; i2 <= 19; i2++) {
            a(new hi0(0, i2, 1999, iD));
        }
        for (int i3 = 3; i3 <= 19; i3++) {
            a(new hi0(40, i3 + 40, 1999, 30));
            a(new hi0(60, i3 + 60, 2999, 60));
        }
    }

    public void B() {
        hi0 hi0Var = (hi0) f(1);
        hi0Var.g.g(1);
        hi0Var.k = false;
        for (int i = 0; i < this.b; i++) {
            this.c.set(i, hi0Var);
        }
    }

    public void C(int i, hi0 hi0Var) {
        this.c.set(i, hi0Var);
    }

    @Override // defpackage.dl2
    public void w(String str, int i, int i2) {
        if (i2 < 111) {
            B();
            return;
        }
        if (str.equals("")) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            v(jSONObject, i, i2);
            JSONArray jSONArray = new JSONArray(jSONObject.optString("a"));
            hi0 hi0Var = null;
            for (int i3 = 0; i3 < this.b; i3++) {
                int iOptInt = jSONArray.optInt(i3);
                if (iOptInt != 0) {
                    hi0 hi0Var2 = (hi0) f(iOptInt);
                    if (hi0Var2 != null) {
                        this.c.set(i3, hi0Var2);
                        hi0Var = hi0Var2;
                    }
                } else if (hi0Var != null) {
                    this.c.set(i3, hi0Var);
                }
            }
        } catch (JSONException | Exception unused) {
        }
    }

    @Override // defpackage.dl2
    public String y() throws JSONException {
        try {
            JSONStringer jSONStringer = new JSONStringer();
            jSONStringer.object().key("i").value(x());
            JSONArray jSONArray = new JSONArray();
            hi0 hi0Var = null;
            for (int i = 0; i < this.b; i++) {
                hi0 hi0Var2 = (hi0) this.c.get(i);
                if (hi0Var2 == null || hi0Var2 == hi0Var) {
                    jSONArray.put(0);
                } else {
                    jSONArray.put(hi0Var2.c);
                    hi0Var = hi0Var2;
                }
            }
            jSONStringer.key("a").value(jSONArray.toString());
            jSONStringer.endObject();
            return jSONStringer.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public hi0 z(int i) {
        if (i < this.c.size()) {
            return (hi0) this.c.get(i);
        }
        return null;
    }
}
