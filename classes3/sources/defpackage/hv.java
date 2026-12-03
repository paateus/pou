package defpackage;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class hv extends dl2 {
    public c62 b;
    public c62 c;
    public c62 d;
    public c62 e;
    public c62 f;
    public c62 g;
    public c62 h;
    public c62 i;
    public c62 j;
    public c62 k;
    public c62 l;
    public c62 m;
    public c62 n;
    public c62 o;
    public c62 p;

    public hv(zp2 zp2Var) {
        super(zp2Var);
        this.b = new c62();
        this.c = new c62();
        this.d = new c62();
        this.e = new c62();
        this.f = new c62();
        this.g = new c62();
        this.h = new c62();
        this.i = new c62();
        this.j = new c62();
        this.k = new c62();
        this.l = new c62();
        this.m = new c62();
        this.n = new c62();
        this.o = new c62();
        this.p = new c62();
        a(new iv(1, 2000, "2,000", "0.99", 0, "me.pou.coins.two_thousand", true));
        a(new iv(5, 4800, "4,800", "1.99", 16, "me.pou.coins.pack_4800", false));
        a(new iv(2, 6000, "6,000", "2.49", 16, "me.pou.coins.six_thousand", true));
        a(new iv(3, 15000, "15,000", "4.99", 33, "me.pou.coins.fifteen_thousand", true));
        a(new iv(6, 48000, "48,000", "11.99", 50, "me.pou.coins.pack_48000", false));
        a(new iv(4, 50000, "50,000", "12.49", 50, "me.pou.coins.fifty_thousand", true));
        a(new iv(7, 125000, "125,000", "24.99", 60, "me.pou.coins.pack_125k", true));
    }

    public static final int B() {
        return 500;
    }

    public static final int C() {
        return 500;
    }

    public static final int D() {
        return 30;
    }

    public int E() {
        return Math.max(0, ((((this.b.d() + z()) + this.c.d()) + this.d.d()) - this.f.d()) - this.e.d());
    }

    public void F() {
        this.b.g(200);
    }

    @Override // defpackage.dl2
    public void w(String str, int i, int i2) throws JSONException {
        if (str.equals("")) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.b.g(jSONObject.optInt("g"));
            this.c.g(jSONObject.optInt("b"));
            this.d.g(jSONObject.optInt("x"));
            this.f.g(jSONObject.optInt("s"));
            this.e.g(jSONObject.optInt("t"));
            this.g.g(jSONObject.optInt("fL"));
            this.h.g(jSONObject.optInt("fA"));
            this.i.g(jSONObject.optInt("fT"));
            this.j.g(jSONObject.optInt(i2 < 111 ? "fS" : "fC"));
            this.k.g(jSONObject.optInt("fP"));
            this.l.g(jSONObject.optInt("fG"));
            this.m.g(jSONObject.optInt("fF"));
            this.n.g(jSONObject.optInt("fFb"));
            this.o.g(jSONObject.optInt("fTw"));
            this.p.g(jSONObject.optInt("fVA"));
            int i3 = 0;
            if (i2 < 74) {
                JSONArray jSONArray = jSONObject.getJSONArray("p");
                int length = jSONArray.length();
                for (int i4 = 0; i4 < length; i4++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i4);
                    iv ivVar = (iv) f(jSONObjectOptJSONObject.optInt("i"));
                    if (ivVar != null) {
                        ivVar.h.g(jSONObjectOptJSONObject.optInt("o"));
                    }
                }
            } else {
                v(jSONObject, i, i2);
            }
            if (i2 < 62) {
                this.b.g(200);
                int size = size();
                while (i3 < size) {
                    Object obj = get(i3);
                    i3++;
                    iv ivVar2 = (iv) obj;
                    this.c.a(ivVar2.h.d() * ivVar2.q.d());
                }
            }
            int iD = ((((this.b.d() + z()) + this.c.d()) + this.d.d()) - this.f.d()) - this.e.d();
            if (iD < 0) {
                this.d.a(-iD);
                this.b.a(1);
            }
        } catch (Exception unused) {
        }
    }

    @Override // defpackage.dl2
    public String y() throws JSONException {
        try {
            JSONStringer jSONStringer = new JSONStringer();
            jSONStringer.object().key("i").value(x()).key("g").value(this.b.d()).key("b").value(this.c.d()).key("x").value(this.d.d()).key("s").value(this.f.d()).key("t").value(this.e.d()).key("c").value(z()).key("fL").value(this.g.d()).key("fA").value(this.h.d()).key("fT").value(this.i.d()).key("fC").value(this.j.d()).key("fP").value(this.k.d()).key("fG").value(this.l.d()).key("fF").value(this.m.d()).key("fFb").value(this.n.d()).key("fTw").value(this.o.d()).key("fVA").value(this.p.d()).endObject();
            return jSONStringer.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    public int z() {
        return this.g.d() + this.h.d() + this.i.d() + this.j.d() + this.k.d() + this.l.d() + this.m.d() + this.n.d() + this.o.d() + this.p.d();
    }
}
