package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class l00 {
    public int a;
    public l00 b;
    public l00 c;
    public m00 d;
    public m00 e;
    public int h;
    public int i;
    public float k;
    public float l;
    public float m;
    public float n;
    public float o;
    public final vx0 p;
    public final qb1 q = new qb1();
    public vg0 f = null;
    public vg0 g = null;
    public final qb1 j = new qb1();

    public l00(vx0 vx0Var) {
        this.d = null;
        this.e = null;
        this.d = new m00();
        this.e = new m00();
        this.p = vx0Var;
    }

    public static final float l(float f, float f2) {
        return fd1.p(f * f2);
    }

    public static final float m(float f, float f2) {
        return f > f2 ? f : f2;
    }

    public abstract void a(qb1 qb1Var, dx2 dx2Var, dx2 dx2Var2);

    public void b() {
        this.a |= 8;
    }

    public int c() {
        return this.h;
    }

    public int d() {
        return this.i;
    }

    public vg0 e() {
        return this.f;
    }

    public vg0 f() {
        return this.g;
    }

    public qb1 g() {
        return this.j;
    }

    public l00 h() {
        return this.c;
    }

    public void i(vg0 vg0Var, int i, vg0 vg0Var2, int i2) {
        this.a = 0;
        this.f = vg0Var;
        this.g = vg0Var2;
        this.h = i;
        this.i = i2;
        this.j.e = 0;
        this.b = null;
        this.c = null;
        m00 m00Var = this.d;
        m00Var.b = null;
        m00Var.c = null;
        m00Var.d = null;
        m00Var.a = null;
        m00 m00Var2 = this.e;
        m00Var2.b = null;
        m00Var2.c = null;
        m00Var2.d = null;
        m00Var2.a = null;
        this.k = 0.0f;
        this.m = l(vg0Var.e, vg0Var2.e);
        this.n = m(vg0Var.f, vg0Var2.f);
        this.o = 0.0f;
    }

    public boolean j() {
        return (this.a & 4) == 4;
    }

    public boolean k() {
        return (this.a & 2) == 2;
    }

    public void n(boolean z) {
        int i = this.a;
        if (z) {
            this.a = i | 4;
        } else {
            this.a = i & (-5);
        }
    }

    public void o(q00 q00Var) {
        boolean zJ;
        this.q.a(this.j);
        int i = this.a | 4;
        this.a = i;
        boolean z = (i & 2) == 2;
        boolean z2 = this.f.j() || this.g.j();
        km kmVarE = this.f.e();
        km kmVarE2 = this.g.e();
        dx2 dx2VarL = kmVarE.l();
        dx2 dx2VarL2 = kmVarE2.l();
        if (z2) {
            zJ = this.p.i().j(this.f.h(), this.h, this.g.h(), this.i, dx2VarL, dx2VarL2);
            this.j.e = 0;
        } else {
            a(this.j, dx2VarL, dx2VarL2);
            boolean z3 = this.j.e > 0;
            int i2 = 0;
            while (true) {
                qb1 qb1Var = this.j;
                if (i2 >= qb1Var.e) {
                    break;
                }
                rb1 rb1Var = qb1Var.a[i2];
                rb1Var.b = 0.0f;
                rb1Var.c = 0.0f;
                o00 o00Var = rb1Var.d;
                int i3 = 0;
                while (true) {
                    qb1 qb1Var2 = this.q;
                    if (i3 < qb1Var2.e) {
                        rb1 rb1Var2 = qb1Var2.a[i3];
                        if (rb1Var2.d.f(o00Var)) {
                            rb1Var.b = rb1Var2.b;
                            rb1Var.c = rb1Var2.c;
                            break;
                        }
                        i3++;
                    }
                }
                i2++;
            }
            if (z3 != z) {
                kmVarE.t(true);
                kmVarE2.t(true);
            }
            zJ = z3;
        }
        int i4 = this.a;
        if (zJ) {
            this.a = 2 | i4;
        } else {
            this.a = i4 & (-3);
        }
        if (q00Var == null) {
            return;
        }
        if (!z && zJ) {
            q00Var.d(this);
        }
        if (z && !zJ) {
            q00Var.b(this);
        }
        if (z2 || !zJ) {
            return;
        }
        q00Var.c(this, this.q);
    }
}
