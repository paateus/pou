package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import me.pou.app.App;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class j2 implements Serializable {
    public jl2 a;
    public o2 b;
    public ArrayList c = g();
    public boolean d;
    public boolean e;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements kv {
        public final /* synthetic */ g33 a;
        public final /* synthetic */ j60 b;
        public final /* synthetic */ j2 c;

        public a(j2 j2Var, g33 g33Var, j60 j60Var) {
            this.a = g33Var;
            this.b = j60Var;
            this.c = j2Var;
        }

        @Override // defpackage.kv
        public void a(int i) {
            this.a.I(this.b);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements kv {
        public final /* synthetic */ g33 a;
        public final /* synthetic */ j60 b;
        public final /* synthetic */ j2 c;

        public b(j2 j2Var, g33 g33Var, j60 j60Var) {
            this.a = g33Var;
            this.b = j60Var;
            this.c = j2Var;
        }

        @Override // defpackage.kv
        public void a(int i) {
            this.a.I(this.b);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class c implements zl {
        public final /* synthetic */ App a;
        public final /* synthetic */ zp2 b;
        public final /* synthetic */ g33 c;
        public final /* synthetic */ m32 d;
        public final /* synthetic */ j2 e;

        public c(j2 j2Var, App app, zp2 zp2Var, g33 g33Var, m32 m32Var) {
            this.a = app;
            this.b = zp2Var;
            this.c = g33Var;
            this.d = m32Var;
            this.e = j2Var;
        }

        public boolean a() {
            if (this.e.a.m() && this.e.m()) {
                return false;
            }
            App.q3(1500L);
            this.a.m.d(ap2.q);
            this.e.o(this.a, this.b, this.c, true);
            this.d.q0();
            this.b.c = true;
            this.a.B3(true, false, true, false, (m32) null);
            return true;
        }
    }

    public j2(jl2 jl2Var, o2 o2Var) {
        this.a = jl2Var;
        this.b = o2Var;
    }

    public abstract void a();

    public abstract void b();

    public final void c(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, m32 m32Var) {
        if (l(zp2Var)) {
            return;
        }
        int iK = this.a.k(this);
        if (this.a.m() && m()) {
            m32Var.q0();
            return;
        }
        if (iK == 0) {
            o(app, zp2Var, g33Var, true);
            m32Var.q0();
            return;
        }
        if (iK <= 0) {
            app.S1(this.a.h(), this.a.i(), this.a.g(), new c(this, app, zp2Var, g33Var, m32Var));
            return;
        }
        if (zp2Var.D.E() < iK) {
            if (g33Var != null) {
                g33Var.I(new vk1(app, zp2Var, g33Var, j60Var, iK - zp2Var.D.E(), false, new b(this, g33Var, j60Var)));
                return;
            }
            return;
        }
        zp2Var.D.f.a(iK);
        if (g33Var != null) {
            g33Var.P();
        }
        App.q3(1500L);
        app.m.d(ap2.q);
        o(app, zp2Var, g33Var, true);
        m32Var.q0();
    }

    public final void d(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, m32 m32Var) {
        if (l(zp2Var)) {
            int iE = gl2.e();
            int iE2 = zp2Var.D.E();
            if (iE2 < iE) {
                if (g33Var != null) {
                    g33Var.I(new vk1(app, zp2Var, g33Var, j60Var, iE - iE2, true, new a(this, g33Var, j60Var)));
                }
            } else {
                zp2Var.D.f.a(iE);
                if (g33Var != null) {
                    g33Var.P();
                }
                q(app, zp2Var, g33Var);
                app.m.d(ap2.y);
                m32Var.q0();
            }
        }
    }

    public int e() {
        return this.a.f();
    }

    public int f() {
        return this.a.k(this);
    }

    public ArrayList g() {
        return null;
    }

    public o2 h(int i) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            o2 o2Var = (o2) obj;
            if (o2Var.a.l() == i) {
                return o2Var;
            }
        }
        return null;
    }

    public int i() {
        return this.a.l(this);
    }

    public abstract boolean j();

    public abstract boolean k();

    public boolean l(zp2 zp2Var) {
        return (this.d || this.e || zp2Var.h() >= this.a.l(this)) ? false : true;
    }

    public abstract boolean m();

    public abstract void n(JSONObject jSONObject, int i, int i2);

    public void o(App app, zp2 zp2Var, g33 g33Var, boolean z) {
        if (z) {
            a();
        } else {
            b();
        }
        this.b.b(this);
        app.D3();
    }

    public void p(zp2 zp2Var, g33 g33Var) {
        this.e = true;
        this.b.b(this);
    }

    public void q(App app, zp2 zp2Var, g33 g33Var) {
        this.d = true;
        this.b.b(this);
        app.D3();
    }

    public abstract void r();

    public void s() {
        ArrayList arrayList = this.c;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((o2) obj).o();
            }
        }
    }

    public abstract JSONObject t();
}
