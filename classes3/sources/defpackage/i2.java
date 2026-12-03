package defpackage;

import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class i2 extends j2 {
    public c62 f;
    public c62 g;
    public c62 h;
    public c62 i;

    public i2(jl2 jl2Var, o2 o2Var) {
        super(jl2Var, o2Var);
        this.f = new c62();
        this.g = new c62();
        this.h = new c62();
        this.i = new c62();
    }

    @Override // defpackage.j2
    public void a() {
        this.g.e();
    }

    @Override // defpackage.j2
    public void b() {
        this.f.e();
    }

    @Override // defpackage.j2
    public boolean j() {
        return this.g.d() > 0;
    }

    @Override // defpackage.j2
    public boolean k() {
        return this.f.d() > 0;
    }

    @Override // defpackage.j2
    public boolean m() {
        return v() > 0;
    }

    @Override // defpackage.j2
    public void n(JSONObject jSONObject, int i, int i2) {
        this.f.g(jSONObject.optInt("g"));
        this.g.g(jSONObject.optInt(i2 < 74 ? "o" : "b"));
        this.h.g(jSONObject.optInt("s"));
        this.i.g(jSONObject.optInt("t"));
        if (jSONObject.optInt("u") == 1) {
            this.d = true;
        }
        ArrayList arrayList = this.c;
        if (arrayList != null) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                o2 o2Var = (o2) obj;
                o2Var.n(jSONObject.optString(o2Var.a.g(i, i2)), i, i2);
            }
        }
    }

    @Override // defpackage.j2
    public void r() {
        this.g.b();
    }

    @Override // defpackage.j2
    public JSONObject t() throws JSONException {
        JSONObject jSONObject;
        JSONObject jSONObject2 = null;
        try {
            int iD = this.f.d();
            int iD2 = this.g.d();
            if (iD > 0 || iD2 > 0 || this.d) {
                int iD3 = this.h.d();
                int iD4 = this.i.d();
                jSONObject = new JSONObject();
                try {
                    jSONObject.put("i", e());
                    if (iD > 0) {
                        jSONObject.put("g", iD);
                    }
                    if (iD2 > 0) {
                        jSONObject.put("b", iD2);
                    }
                    if (iD3 > 0) {
                        jSONObject.put("s", iD3);
                    }
                    if (iD4 > 0) {
                        jSONObject.put("t", iD4);
                    }
                    if (this.d) {
                        jSONObject.put("u", 1);
                    }
                    jSONObject2 = jSONObject;
                } catch (JSONException unused) {
                    return jSONObject;
                }
            }
            ArrayList arrayList = this.c;
            if (arrayList == null) {
                return jSONObject2;
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                o2 o2Var = (o2) obj;
                if (o2Var.k() > 0) {
                    if (jSONObject2 == null) {
                        jSONObject = new JSONObject();
                        jSONObject.put("i", e());
                        jSONObject2 = jSONObject;
                    }
                    JSONObject jSONObjectP = o2Var.p();
                    if (jSONObjectP != null) {
                        jSONObject2.put(o2Var.a.j(), jSONObjectP.toString());
                    }
                }
            }
            return jSONObject2;
        } catch (JSONException unused2) {
            return jSONObject2;
        }
    }

    public int v() {
        return ((this.f.d() + this.g.d()) - this.h.d()) - this.i.d();
    }
}
