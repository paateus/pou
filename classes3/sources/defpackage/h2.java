package defpackage;

import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class h2 extends q2 {
    public c62 h;
    public c62 i;
    public c62 j;
    public c62 k;
    public c62 l;
    public c62 m;

    public h2(jl2 jl2Var, o2 o2Var) {
        super(jl2Var, o2Var);
        this.h = new c62(1);
        this.k = new c62(1);
        this.i = new c62(1);
        this.l = new c62(1);
        this.j = new c62(1);
        this.m = new c62(1);
    }

    @Override // defpackage.j2
    public ArrayList g() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new lq(this));
        arrayList.add(new jr(this));
        return arrayList;
    }

    @Override // defpackage.q2, defpackage.j2
    public void n(JSONObject jSONObject, int i, int i2) {
        super.n(jSONObject, i, i2);
        int iOptInt = jSONObject.optInt("eLR");
        int iOptInt2 = jSONObject.optInt("eLA");
        if (iOptInt > 0) {
            this.h.g(iOptInt);
        }
        if (iOptInt2 > 0) {
            this.k.g(iOptInt2);
        }
        int iOptInt3 = jSONObject.optInt("sLR");
        int iOptInt4 = jSONObject.optInt("sLA");
        if (iOptInt3 > 0) {
            this.i.g(iOptInt3);
        }
        if (iOptInt4 > 0) {
            this.l.g(iOptInt4);
        }
        int iOptInt5 = jSONObject.optInt("tLR");
        int iOptInt6 = jSONObject.optInt("tLA");
        if (iOptInt5 > 0) {
            this.j.g(iOptInt5);
        }
        if (iOptInt6 > 0) {
            this.m.g(iOptInt6);
        }
    }

    @Override // defpackage.q2, defpackage.j2
    public JSONObject t() throws JSONException {
        JSONObject jSONObjectT = super.t();
        if (jSONObjectT != null) {
            try {
                int iD = this.h.d();
                int iD2 = this.k.d();
                if (iD > 1) {
                    jSONObjectT.put("eLR", iD);
                }
                if (iD2 > 1) {
                    jSONObjectT.put("eLA", iD2);
                }
                int iD3 = this.i.d();
                int iD4 = this.l.d();
                if (iD3 > 1) {
                    jSONObjectT.put("sLR", iD3);
                }
                if (iD4 > 1) {
                    jSONObjectT.put("sLA", iD4);
                }
                int iD5 = this.j.d();
                int iD6 = this.m.d();
                if (iD5 > 1) {
                    jSONObjectT.put("tLR", iD5);
                }
                if (iD6 > 1) {
                    jSONObjectT.put("tLA", iD6);
                }
            } catch (JSONException unused) {
            }
        }
        return jSONObjectT;
    }

    public pq v() {
        return (pq) this.a;
    }

    public lq w() {
        return (lq) h(34);
    }

    public jr x() {
        return (jr) h(35);
    }
}
