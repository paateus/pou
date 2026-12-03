package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class km {
    public final rc1 A;
    public final dx2 B;
    public vm a;
    public int b;
    public int c;
    public final dx2 d;
    public final mt2 e;
    public final q23 f;
    public float g;
    public final q23 h;
    public float i;
    public ua3 j;
    public km k;
    public km l;
    public vg0 m;
    public int n;
    public t21 o;
    public m00 p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public float v;
    public float w;
    public float x;
    public Object y;
    public final wg0 z;

    public km(um umVar, ua3 ua3Var) {
        dx2 dx2Var = new dx2();
        this.d = dx2Var;
        mt2 mt2Var = new mt2();
        this.e = mt2Var;
        q23 q23Var = new q23();
        this.f = q23Var;
        this.g = 0.0f;
        q23 q23Var2 = new q23();
        this.h = q23Var2;
        this.i = 0.0f;
        this.z = new wg0();
        this.A = new rc1();
        this.B = new dx2();
        this.b = 0;
        if (umVar.l) {
            this.b = 8;
        }
        if (umVar.k) {
            this.b |= 16;
        }
        if (umVar.i) {
            this.b |= 4;
        }
        if (umVar.j) {
            this.b |= 2;
        }
        if (umVar.m) {
            this.b |= 32;
        }
        this.j = ua3Var;
        dx2Var.a.n(umVar.c);
        dx2Var.b.h(umVar.d);
        mt2Var.a.o();
        mt2Var.b.n(dx2Var.a);
        mt2Var.c.n(dx2Var.a);
        float f = umVar.d;
        mt2Var.d = f;
        mt2Var.e = f;
        mt2Var.f = 0.0f;
        this.o = null;
        this.p = null;
        this.k = null;
        this.l = null;
        q23Var.n(umVar.e);
        this.g = umVar.f;
        this.u = umVar.g;
        this.v = umVar.h;
        this.w = umVar.n;
        q23Var2.o();
        this.i = 0.0f;
        this.x = 0.0f;
        vm vmVar = umVar.a;
        this.a = vmVar;
        if (vmVar == vm.c) {
            this.q = 1.0f;
            this.r = 1.0f;
        } else {
            this.q = 0.0f;
            this.r = 0.0f;
        }
        this.s = 0.0f;
        this.t = 0.0f;
        this.y = umVar.b;
        this.m = null;
        this.n = 0;
    }

    public final void a(float f) {
        this.e.a(f);
        mt2 mt2Var = this.e;
        mt2Var.c.n(mt2Var.b);
        mt2 mt2Var2 = this.e;
        float f2 = mt2Var2.d;
        mt2Var2.e = f2;
        this.d.b.h(f2);
        dx2 dx2Var = this.d;
        p42.d(dx2Var.b, this.e.a, dx2Var.a);
        this.d.a.j(-1.0f).b(this.e.c);
    }

    public final void b(q23 q23Var, q23 q23Var2) {
        if (this.a != vm.c) {
            return;
        }
        if (!p()) {
            t(true);
        }
        q23 q23Var3 = this.f;
        float f = q23Var3.a;
        float f2 = q23Var.a;
        float f3 = this.r;
        q23Var3.a = f + (f2 * f3);
        q23Var3.b += q23Var.b * f3;
        float f4 = this.g;
        float f5 = this.t;
        float f6 = q23Var2.a;
        q23 q23Var4 = this.e.c;
        this.g = f4 + (f5 * (((f6 - q23Var4.a) * q23Var.b) - ((q23Var2.b - q23Var4.b) * q23Var.a)));
    }

    public final vg0 c(wg0 wg0Var) {
        if (this.j.i()) {
            return null;
        }
        vg0 vg0Var = new vg0();
        vg0Var.a(this, wg0Var);
        if ((this.b & 32) == 32) {
            vg0Var.b(this.j.d.a, this.d);
        }
        vg0Var.b = this.m;
        this.m = vg0Var;
        this.n++;
        vg0Var.c = this;
        if (vg0Var.a > 0.0f) {
            r();
        }
        this.j.c |= 1;
        return vg0Var;
    }

    public final float d() {
        return this.e.e;
    }

    public final m00 e() {
        return this.p;
    }

    public final vg0 f() {
        return this.m;
    }

    public final void g(q23 q23Var, q23 q23Var2) {
        dx2.c(this.d, q23Var, q23Var2);
    }

    public final void h(q23 q23Var, q23 q23Var2) {
        p42.e(this.d.b, q23Var, q23Var2);
    }

    public final float i() {
        return this.q;
    }

    public final km j() {
        return this.l;
    }

    public final q23 k() {
        return this.d.a;
    }

    public final dx2 l() {
        return this.d;
    }

    public vm m() {
        return this.a;
    }

    public final q23 n() {
        return this.e.c;
    }

    public boolean o() {
        return (this.b & 32) == 32;
    }

    public boolean p() {
        return (this.b & 2) == 2;
    }

    public final boolean q() {
        return (this.b & 8) == 8;
    }

    public final void r() {
        this.q = 0.0f;
        this.r = 0.0f;
        this.s = 0.0f;
        this.t = 0.0f;
        this.e.a.o();
        vm vmVar = this.a;
        if (vmVar == vm.a || vmVar == vm.b) {
            this.e.b.n(this.d.a);
            this.e.c.n(this.d.a);
            mt2 mt2Var = this.e;
            mt2Var.d = mt2Var.e;
            return;
        }
        q23 q23VarH = this.j.g().h();
        q23VarH.o();
        q23 q23VarH2 = this.j.g().h();
        rc1 rc1Var = this.A;
        for (vg0 vg0Var = this.m; vg0Var != null; vg0Var = vg0Var.b) {
            if (vg0Var.a != 0.0f) {
                vg0Var.g(rc1Var);
                this.q += rc1Var.a;
                q23VarH2.n(rc1Var.b).j(rc1Var.a);
                q23VarH.b(q23VarH2);
                this.s += rc1Var.c;
            }
        }
        float f = this.q;
        if (f > 0.0f) {
            float f2 = 1.0f / f;
            this.r = f2;
            q23VarH.j(f2);
        } else {
            this.q = 1.0f;
            this.r = 1.0f;
        }
        float f3 = this.s;
        if (f3 <= 0.0f || (this.b & 16) != 0) {
            this.s = 0.0f;
            this.t = 0.0f;
        } else {
            float fG = f3 - (this.q * q23.g(q23VarH, q23VarH));
            this.s = fG;
            this.t = 1.0f / fG;
        }
        q23 q23VarH3 = this.j.g().h();
        q23VarH3.n(this.e.c);
        this.e.a.n(q23VarH);
        dx2 dx2Var = this.d;
        mt2 mt2Var2 = this.e;
        dx2.b(dx2Var, mt2Var2.a, mt2Var2.b);
        mt2 mt2Var3 = this.e;
        mt2Var3.c.n(mt2Var3.b);
        q23VarH2.n(this.e.c).p(q23VarH3);
        q23.e(this.g, q23VarH2, q23VarH3);
        this.f.b(q23VarH3);
        this.j.g().r(3);
    }

    public final void s(float f) {
        if (this.a == vm.a) {
            return;
        }
        if (f * f > 0.0f) {
            t(true);
        }
        this.g = f;
    }

    public void t(boolean z) {
        int i = this.b;
        if (z) {
            if ((i & 2) == 0) {
                this.b = i | 2;
                this.x = 0.0f;
                return;
            }
            return;
        }
        this.b = i & (-3);
        this.x = 0.0f;
        this.f.o();
        this.g = 0.0f;
        this.h.o();
        this.i = 0.0f;
    }

    public void u(float f) {
        this.w = f;
    }

    public final void v(q23 q23Var) {
        if (this.a == vm.a) {
            return;
        }
        if (q23.g(q23Var, q23Var) > 0.0f) {
            t(true);
        }
        this.f.n(q23Var);
    }

    public final void w(q23 q23Var, float f) {
        if (this.j.i()) {
            return;
        }
        this.d.b.h(f);
        this.d.a.n(q23Var);
        dx2 dx2Var = this.d;
        mt2 mt2Var = this.e;
        dx2.b(dx2Var, mt2Var.a, mt2Var.c);
        mt2 mt2Var2 = this.e;
        mt2Var2.e = f;
        mt2Var2.b.n(mt2Var2.c);
        mt2 mt2Var3 = this.e;
        mt2Var3.d = mt2Var3.e;
        hn hnVar = this.j.d.a;
        for (vg0 vg0Var = this.m; vg0Var != null; vg0Var = vg0Var.b) {
            dx2 dx2Var2 = this.d;
            vg0Var.l(hnVar, dx2Var2, dx2Var2);
        }
        this.j.d.d();
    }

    public boolean x(km kmVar) {
        vm vmVar = this.a;
        vm vmVar2 = vm.c;
        if (vmVar != vmVar2 && kmVar.a != vmVar2) {
            return false;
        }
        for (t21 t21Var = this.o; t21Var != null; t21Var = t21Var.d) {
            if (t21Var.a == kmVar && !t21Var.b.f()) {
                return false;
            }
        }
        return true;
    }

    public final void y() {
        dx2 dx2Var = this.B;
        dx2Var.b.a = fd1.n(this.e.d);
        dx2Var.b.b = fd1.d(this.e.d);
        q23 q23Var = dx2Var.a;
        mt2 mt2Var = this.e;
        q23 q23Var2 = mt2Var.b;
        float f = q23Var2.a;
        p42 p42Var = dx2Var.b;
        float f2 = p42Var.b;
        q23 q23Var3 = mt2Var.a;
        float f3 = f - (q23Var3.a * f2);
        float f4 = p42Var.a;
        float f5 = q23Var3.b;
        q23Var.a = f3 + (f4 * f5);
        q23Var.b = (q23Var2.b - (f4 * q23Var3.a)) - (f2 * f5);
        for (vg0 vg0Var = this.m; vg0Var != null; vg0Var = vg0Var.b) {
            vg0Var.l(this.j.d.a, dx2Var, this.d);
        }
    }

    public final void z() {
        this.d.b.a = fd1.n(this.e.e);
        this.d.b.b = fd1.d(this.e.e);
        dx2 dx2Var = this.d;
        p42 p42Var = dx2Var.b;
        mt2 mt2Var = this.e;
        q23 q23Var = mt2Var.a;
        q23 q23Var2 = dx2Var.a;
        q23 q23Var3 = mt2Var.c;
        float f = q23Var3.a;
        float f2 = p42Var.b;
        float f3 = f - (q23Var.a * f2);
        float f4 = p42Var.a;
        float f5 = q23Var.b;
        q23Var2.a = f3 + (f4 * f5);
        q23Var2.b = (q23Var3.b - (f4 * q23Var.a)) - (f2 * f5);
    }
}
