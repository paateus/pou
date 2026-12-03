package defpackage;

import me.pou.app.App;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class qs2 extends do0 {
    public c62 p;
    public c62 q;
    public c62 r;
    public c62 s;

    public qs2(jl2 jl2Var, o2 o2Var) {
        super(jl2Var, o2Var);
        this.p = new c62(1);
        this.q = new c62();
        this.r = new c62();
        this.s = new c62();
    }

    public float A() {
        int iD = this.p.d();
        if (iD != 2) {
            return iD != 3 ? 0.5f : 0.3f;
        }
        return 0.4f;
    }

    public String B() {
        int i = xz1.A1;
        int iD = this.p.d();
        if (iD == 2) {
            i = xz1.O1;
        } else if (iD == 3) {
            i = xz1.I1;
        }
        return App.X1(i);
    }

    public void C(int i) {
        c62 c62Var = this.q;
        int iD = this.p.d();
        if (iD == 2) {
            c62Var = this.r;
        } else if (iD == 3) {
            c62Var = this.s;
        }
        c62Var.g(i);
    }

    public void n(JSONObject jSONObject, int i, int i2) {
        super.n(jSONObject, i, i2);
        int iOptInt = jSONObject.optInt("dfc");
        if (iOptInt > 0) {
            this.p.g(iOptInt);
        }
        this.q.g(jSONObject.optInt("bTE"));
        this.r.g(jSONObject.optInt("bTM"));
        this.s.g(jSONObject.optInt("bTH"));
    }

    public JSONObject t() throws JSONException {
        JSONObject jSONObjectT = super.t();
        if (jSONObjectT != null) {
            try {
                int iD = this.p.d();
                int iD2 = this.q.d();
                int iD3 = this.r.d();
                int iD4 = this.s.d();
                if (iD > 1) {
                    jSONObjectT.put("dfc", iD);
                }
                if (iD2 > 0) {
                    jSONObjectT.put("bTE", iD2);
                }
                if (iD3 > 0) {
                    jSONObjectT.put("bTM", iD3);
                }
                if (iD4 > 0) {
                    jSONObjectT.put("bTH", iD4);
                }
            } catch (JSONException unused) {
            }
        }
        return jSONObjectT;
    }

    public int x() {
        int iD = this.p.d() + 1;
        int i = iD <= 3 ? iD : 1;
        this.p.g(i);
        return i;
    }

    public int y() {
        c62 c62Var = this.q;
        int iD = this.p.d();
        if (iD == 2) {
            c62Var = this.r;
        } else if (iD == 3) {
            c62Var = this.s;
        }
        return c62Var.d();
    }

    public int z(double d) {
        int i = (int) (d / 60.0d);
        int iD = this.p.d();
        if (iD == 1) {
            return (Math.min(i, 5) * 8) + 10;
        }
        if (iD == 2) {
            return (Math.min(i, 8) * 10) + 20;
        }
        if (iD != 3) {
            return 0;
        }
        return (Math.min(i, 10) * 12) + 30;
    }
}
