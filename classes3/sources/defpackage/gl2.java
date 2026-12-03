package defpackage;

import java.io.Serializable;
import me.pou.app.App;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class gl2 implements Serializable {
    public dl2 a;
    public int b;
    public int c;
    public int d;
    public c62 e;
    public c62 f;
    public c62 g;
    public c62 h;
    public c62 i;
    public c62 j;
    public boolean k;
    public boolean l;
    public String m;
    public String n;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements kv {
        public final /* synthetic */ g33 a;
        public final /* synthetic */ j60 b;
        public final /* synthetic */ gl2 c;

        public a(gl2 gl2Var, g33 g33Var, j60 j60Var) {
            this.a = g33Var;
            this.b = j60Var;
            this.c = gl2Var;
        }

        @Override // defpackage.kv
        public void a(int i) {
            this.a.I(this.b);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements zl {
        public final /* synthetic */ App a;
        public final /* synthetic */ zp2 b;
        public final /* synthetic */ g33 c;
        public final /* synthetic */ hl2 d;
        public final /* synthetic */ gl2 e;

        public b(gl2 gl2Var, App app, zp2 zp2Var, g33 g33Var, hl2 hl2Var) {
            this.a = app;
            this.b = zp2Var;
            this.c = g33Var;
            this.d = hl2Var;
            this.e = gl2Var;
        }

        public boolean a() {
            if (this.e.f() && this.e.i() > 0) {
                return false;
            }
            App.q3(1500L);
            this.a.m.d(ap2.q);
            this.e.h(this.a, this.b, this.c, true);
            this.d.a();
            this.b.c = true;
            this.a.B3(true, false, true, false, (m32) null);
            return true;
        }
    }

    public gl2(int i, int i2, int i3, int i4, int i5) {
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = new c62(i4);
        this.f = new c62(i5);
        this.k = i5 != 1;
        this.g = new c62();
        this.h = new c62();
        this.i = new c62();
        this.j = new c62();
    }

    public static final int e() {
        return 1999;
    }

    public final void a(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, hl2 hl2Var) {
        if (this.k) {
            return;
        }
        if (f() && i() > 0) {
            hl2Var.a();
            return;
        }
        if (this.e.d() == 0) {
            h(app, zp2Var, g33Var, true);
            hl2Var.a();
            return;
        }
        if (this.e.d() <= 0) {
            app.S1(this.n, this.m, b(), new b(this, app, zp2Var, g33Var, hl2Var));
            return;
        }
        if (zp2Var.D.E() < this.e.d()) {
            if (g33Var != null) {
                g33Var.I(new vk1(app, zp2Var, g33Var, j60Var, this.e.d() - zp2Var.D.E(), false, new a(this, g33Var, j60Var)));
                return;
            }
            return;
        }
        zp2Var.D.f.a(this.e.d());
        if (g33Var != null) {
            g33Var.P();
        }
        App.q3(1500L);
        app.m.d(ap2.q);
        h(app, zp2Var, g33Var, true);
        hl2Var.a();
    }

    public String b() {
        return "";
    }

    public gl2 c() {
        return this.a.i(this);
    }

    public gl2 d() {
        return this.a.s(this);
    }

    public boolean f() {
        int i = this.b;
        return (i == 3 || i == 16) ? false : true;
    }

    public void g(JSONObject jSONObject, int i, int i2) {
        this.g.g(jSONObject.optInt("g"));
        this.h.g(jSONObject.optInt(i2 < 74 ? "o" : "b"));
        this.i.g(jSONObject.optInt("s"));
        this.j.g(jSONObject.optInt("t"));
        if (i() > 0) {
            this.k = false;
        }
        if (jSONObject.optInt("u") == 1) {
            this.l = true;
            this.k = false;
        }
    }

    public void h(App app, zp2 zp2Var, g33 g33Var, boolean z) {
        if (z) {
            this.h.e();
        } else {
            this.g.e();
        }
        app.D3();
    }

    public int i() {
        return ((this.g.d() + this.h.d()) - this.i.d()) - this.j.d();
    }

    public JSONObject j() {
        int iD = this.g.d();
        int iD2 = this.h.d();
        if (iD <= 0 && iD2 <= 0 && !this.l) {
            return null;
        }
        try {
            int iD3 = this.i.d();
            int iD4 = this.j.d();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("i", this.c);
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
            if (this.l) {
                jSONObject.put("u", 1);
            }
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }
}
