package defpackage;

import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class fq2 {
    public zp2 a;
    public c62 b = new c62();
    public c62 c = new c62();
    public c62 d = new c62();
    public c62 e = new c62();
    public c62 f = new c62();
    public c62 g = new c62();
    public c62 h = new c62();
    public c62 i = new c62();

    public fq2(zp2 zp2Var) {
        this.a = zp2Var;
    }

    public int a() {
        return this.c.d() + this.d.d();
    }

    public int b() {
        return this.h.d() + this.i.d();
    }

    public void c(String str, int i) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.b.g(jSONObject.optInt("nEF"));
            this.c.g(jSONObject.optInt("cS"));
            this.d.g(jSONObject.optInt("cW"));
            this.e.g(jSONObject.optInt("hFP"));
            this.f.g(jSONObject.optInt("eFS"));
            this.g.g(jSONObject.optInt("eFP"));
            this.h.g(jSONObject.optInt("wF"));
            this.i.g(jSONObject.optInt("wFF"));
            if (i < 4) {
                do0 do0Var = (do0) this.a.K.g(1);
                do0 do0Var2 = (do0) this.a.K.g(2);
                do0 do0Var3 = (do0) this.a.K.g(3);
                do0 do0Var4 = (do0) this.a.K.g(4);
                do0 do0Var5 = (do0) this.a.K.g(5);
                if (i < 3) {
                    do0Var.h.g(jSONObject.optInt("gFP"));
                    do0Var.l.g(jSONObject.optInt("gFS"));
                    do0Var2.h.g(jSONObject.optInt("gJP"));
                    do0Var2.l.g(jSONObject.optInt("gJS"));
                    do0Var3.h.g(jSONObject.optInt("gFFP"));
                    do0Var3.l.g(jSONObject.optInt("gFFS"));
                    do0Var4.h.g(jSONObject.optInt("gMP"));
                    do0Var4.l.g(jSONObject.optInt("gMS"));
                    do0Var5.h.g(jSONObject.optInt("gSP"));
                    do0Var5.l.g(jSONObject.optInt("gSS"));
                    return;
                }
                do0Var.h.g(jSONObject.optInt("g1P"));
                do0Var.l.g(jSONObject.optInt("g1S"));
                do0Var2.h.g(jSONObject.optInt("g2P"));
                do0Var2.l.g(jSONObject.optInt("g2S"));
                do0Var3.h.g(jSONObject.optInt("g3P"));
                do0Var3.l.g(jSONObject.optInt("g3S"));
                do0Var4.h.g(jSONObject.optInt("g4P"));
                do0Var4.l.g(jSONObject.optInt("g4S"));
                do0Var5.h.g(jSONObject.optInt("g5P"));
                do0Var5.l.g(jSONObject.optInt("g5S"));
            }
        } catch (JSONException unused) {
        }
    }

    public String d() throws JSONException {
        JSONStringer jSONStringer = new JSONStringer();
        try {
            jSONStringer.object().key("nEF").value(this.b.d()).key("cS").value(this.c.d()).key("cW").value(this.d.d()).key("hFP").value(this.e.d()).key("eFS").value(this.f.d()).key("eFP").value(this.g.d()).key("wF").value(this.h.d()).key("wFF").value(this.i.d()).endObject();
        } catch (JSONException unused) {
        }
        return jSONStringer.toString();
    }
}
