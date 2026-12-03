package defpackage;

import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class q2 extends j2 {
    public boolean f;
    public boolean g;

    public q2(jl2 jl2Var, o2 o2Var) {
        super(jl2Var, o2Var);
    }

    @Override // defpackage.j2
    public void a() {
        this.g = true;
    }

    @Override // defpackage.j2
    public void b() {
        this.f = true;
    }

    @Override // defpackage.j2
    public boolean j() {
        return this.g;
    }

    @Override // defpackage.j2
    public boolean k() {
        return this.f;
    }

    @Override // defpackage.j2
    public boolean m() {
        return this.f || this.g;
    }

    @Override // defpackage.j2
    public void n(JSONObject jSONObject, int i, int i2) {
        if (jSONObject.optInt("g") > 0) {
            this.f = true;
        }
        if (jSONObject.optInt(i2 < 74 ? "o" : "b") > 0) {
            this.g = true;
        }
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
        this.g = false;
    }

    @Override // defpackage.j2
    public JSONObject t() throws JSONException {
        JSONObject jSONObject = null;
        try {
            if (this.f || this.g || this.d) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("i", e());
                    if (this.f) {
                        jSONObject2.put("g", 1);
                    }
                    if (this.g) {
                        jSONObject2.put("b", 1);
                    }
                    if (this.d) {
                        jSONObject2.put("u", 1);
                    }
                    jSONObject = jSONObject2;
                } catch (JSONException unused) {
                    return jSONObject2;
                }
            }
            ArrayList arrayList = this.c;
            if (arrayList == null) {
                return jSONObject;
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                o2 o2Var = (o2) obj;
                if (o2Var.k() > 0) {
                    if (jSONObject == null) {
                        JSONObject jSONObject3 = new JSONObject();
                        try {
                            jSONObject3.put("i", e());
                            jSONObject = jSONObject3;
                        } catch (JSONException unused2) {
                            return jSONObject3;
                        }
                    }
                    JSONObject jSONObjectP = o2Var.p();
                    if (jSONObjectP != null) {
                        jSONObject.put(o2Var.a.j(), jSONObjectP.toString());
                    }
                }
            }
            return jSONObject;
        } catch (JSONException unused3) {
            return jSONObject;
        }
    }
}
