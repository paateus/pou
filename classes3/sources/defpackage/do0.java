package defpackage;

import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class do0 extends q2 {
    public c62 h;
    public c62 i;
    public c62 j;
    public c62 k;
    public c62 l;
    public c62 m;
    public c62 n;
    public int o;

    public do0(jl2 jl2Var, o2 o2Var) {
        super(jl2Var, o2Var);
        this.h = new c62();
        this.i = new c62();
        this.j = new c62();
        this.k = new c62();
        this.l = new c62();
        this.m = new c62();
        this.n = new c62();
    }

    @Override // defpackage.j2
    public ArrayList g() {
        if (e() != 21) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new to0(this));
        return arrayList;
    }

    @Override // defpackage.q2, defpackage.j2
    public void n(JSONObject jSONObject, int i, int i2) {
        super.n(jSONObject, i, i2);
        this.h.g(jSONObject.optInt("nP"));
        this.i.g(jSONObject.optInt("nMP"));
        this.j.g(jSONObject.optInt("nW"));
        this.j.g(jSONObject.optInt("nW"));
        this.k.g(jSONObject.optInt("cS"));
        this.l.g(jSONObject.optInt("hS"));
        this.m.g(jSONObject.optInt("hSR"));
        this.n.g(jSONObject.optInt("cC"));
        this.o = jSONObject.optInt("pO");
    }

    @Override // defpackage.q2, defpackage.j2
    public JSONObject t() throws JSONException {
        int iD = this.h.d();
        int iD2 = this.i.d();
        if (this.c == null && iD == 0 && iD2 == 0) {
            return null;
        }
        JSONObject jSONObjectT = super.t();
        if (jSONObjectT != null) {
            try {
                int iD3 = this.j.d();
                int iD4 = this.l.d();
                int iD5 = this.m.d();
                int iD6 = this.n.d();
                int iD7 = this.k.d();
                if (iD > 0) {
                    jSONObjectT.put("nP", iD);
                }
                if (iD2 > 0) {
                    jSONObjectT.put("nMP", iD2);
                }
                if (iD3 > 0) {
                    jSONObjectT.put("nW", iD3);
                }
                if (iD7 > 0) {
                    jSONObjectT.put("cS", iD7);
                }
                if (iD4 > 0) {
                    jSONObjectT.put("hS", iD4);
                }
                if (iD5 > 0) {
                    jSONObjectT.put("hSR", iD5);
                }
                if (iD6 > 0) {
                    jSONObjectT.put("cC", iD6);
                }
                int i = this.o;
                if (i > 0) {
                    jSONObjectT.put("pO", i);
                }
            } catch (JSONException unused) {
            }
        }
        return jSONObjectT;
    }

    public xn0 v() {
        return this.a;
    }

    public to0 w() {
        return (to0) h(32);
    }
}
