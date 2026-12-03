package defpackage;

import android.graphics.Bitmap;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class pn0 {
    public c62 a;
    public int[] b;
    public Bitmap[] c;
    public Bitmap[] d;
    public Bitmap[] e;
    public Bitmap[] f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public float l;
    public float m;
    public float n;
    public ez2 o;
    public App p;
    public zp2 q;
    public float r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements m32 {
        public final /* synthetic */ m32 a;
        public final /* synthetic */ pn0 b;

        public a(pn0 pn0Var, m32 m32Var) {
            this.a = m32Var;
            this.b = pn0Var;
        }

        public void q0() {
            this.b.b();
            this.a.q0();
        }
    }

    public pn0(App app, zp2 zp2Var, int i, float f, boolean z, boolean z2, boolean z3, boolean z4, m32 m32Var) {
        this.p = app;
        this.q = zp2Var;
        this.a = new c62(i);
        this.r = f;
        this.s = z;
        this.t = z2;
        this.u = z3;
        this.v = z4;
        b();
        rn0.a = new a(this, m32Var);
    }

    public final void b() {
        this.b = rn0.a(this.p.v);
        zp2 zp2VarK = this.q.K();
        zp2VarK.j = 1.0f;
        zp2VarK.l = 0.0d;
        zp2VarK.v = 80.0d;
        zp2VarK.y = false;
        zp2VarK.z = false;
        zp2VarK.q = false;
        zp2VarK.t = false;
        zp2VarK.w = true;
        ut1 ut1Var = new ut1(this.p, zp2VarK);
        ut1Var.W();
        float f = this.r / ut1Var.o;
        ut1Var.g0(f);
        int iD = this.a.d();
        this.c = new Bitmap[iD];
        if (this.t) {
            this.e = new Bitmap[iD];
        }
        if (this.s) {
            this.d = new Bitmap[iD];
        }
        this.f = new Bitmap[iD];
        for (int i = 0; i < iD; i++) {
            ut1Var.a0(new mm(new lm(0, this.b[i]), (o2) null));
            ut1Var.Y.b();
            ut1Var.Y.j();
            this.c[i] = ut1Var.l0();
            if (this.s) {
                ut1Var.Y.e();
                ut1Var.Y.j();
                this.d[i] = ut1Var.l0();
            }
            if (this.t) {
                ut1Var.Y.d();
                ut1Var.Y.j();
                this.e[i] = ut1Var.l0();
            }
            this.f[i] = ut1Var.V.B(f);
        }
        float f2 = ut1Var.o / 2.0f;
        float f3 = ut1Var.p / 2.0f;
        this.g = f2;
        this.h = f3 - ((ut1.k() * f) * 2.25f);
        this.l = ut1.i() * f * 2.25f;
        this.m = ut1.j() * f * 2.25f;
        Bitmap bitmap = this.f[0];
        this.i = (-bitmap.getWidth()) / 2;
        this.j = (-bitmap.getHeight()) / 2;
        this.n = ut1.h() * f * 2.25f;
        this.k = f * ut1.l() * 2.25f;
        if (this.u) {
            StringBuilder sb = new StringBuilder("coin/coin_");
            sb.append(this.v ? "x" : "");
            sb.append("tiny.png");
            ez2 ez2VarO = new ez2(n23.t(sb.toString())).o();
            this.o = ez2VarO;
            ez2VarO.s(f2, f3 + ((this.v ? 15 : 20) * 2.25f));
        }
    }
}
