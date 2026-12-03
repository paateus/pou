package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class jj0 extends l60 {
    public hj0 j;
    public ez2 k;
    public ez2 l;
    public ez2 m;
    public ez2 n;
    public cz2 o;
    public dz2 p;
    public dz2 q;
    public dz2 r;
    public dz2 s;
    public dz2 t;
    public float u;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements m32 {
        public a() {
        }

        @Override // defpackage.m32
        public void q0() {
            jj0.this.i();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements m32 {
        public b() {
        }

        @Override // defpackage.m32
        public void q0() {
            jj0.this.t.a = "x" + jj0.this.j.v();
            jj0.this.o.f(0);
        }
    }

    public jj0(fn1 fn1Var, hj0 hj0Var) {
        String str;
        super(fn1Var, 440.0f, 110.0f);
        this.j = hj0Var;
        this.u = this.e * 5.0f;
        dj0 dj0VarW = hj0Var.w();
        ez2 ez2Var = new ez2(dj0VarW.o());
        this.k = ez2Var;
        float f = this.u;
        float f2 = this.e;
        ez2Var.s((f * 2.0f) + (f2 * 50.0f), f + (f2 * 50.0f));
        int iV = hj0Var.v();
        if (iV > 0) {
            str = "x" + iV;
        } else {
            str = "";
        }
        dz2 dz2Var = new dz2(str, 20.0f, -16777216, 3.0f, -1, ((j60) fn1Var).a.z);
        this.t = dz2Var;
        ez2 ez2Var2 = this.k;
        dz2Var.l(ez2Var2.k + (ez2Var2.e / 2.0f), (ez2Var2.l + ez2Var2.f) - (this.e * 10.0f));
        this.t.h(Paint.Align.CENTER);
        dz2 dz2Var2 = new dz2(dj0VarW.s(), 28.0f, -1, 5.0f, -16777216, ((j60) fn1Var).a.z, this.e * 195.0f);
        this.p = dz2Var2;
        dz2Var2.l(this.e * 120.0f, (this.i / 2.0f) - (this.u * 2.0f));
        ez2 ez2Var3 = new ez2(n23.t("status/fullness_icon.png"));
        this.m = ez2Var3;
        dz2 dz2Var3 = this.p;
        ez2Var3.x(dz2Var3.b, dz2Var3.c + (this.u * 2.0f));
        dz2 dz2Var4 = new dz2("+" + dj0VarW.p() + "%", 20.0f, -16777216, 4.0f, -1, ((j60) fn1Var).a.z);
        this.r = dz2Var4;
        ez2 ez2Var4 = this.m;
        float f3 = ez2Var4.k + ez2Var4.e;
        float f4 = this.u;
        dz2Var4.l(f3 + f4, (ez2Var4.l + ez2Var4.f) - f4);
        int iR = dj0VarW.r();
        int iQ = dj0VarW.q();
        if (iR != 0 || iQ != 0) {
            StringBuilder sb = new StringBuilder("status/");
            sb.append(iR != 0 ? "health" : "fun");
            sb.append("_icon.png");
            ez2 ez2Var5 = new ez2(n23.t(sb.toString()));
            this.n = ez2Var5;
            ez2 ez2Var6 = this.m;
            ez2Var5.x(ez2Var6.k + (this.e * 100.0f), ez2Var6.l + this.u);
            StringBuilder sb2 = new StringBuilder();
            sb2.append((iR > 0 || iQ > 0) ? "+" : "");
            sb2.append(iR == 0 ? iQ : iR);
            sb2.append("%");
            dz2 dz2Var5 = new dz2(sb2.toString(), 20.0f, -16777216, 4.0f, -1, ((j60) fn1Var).a.z);
            this.s = dz2Var5;
            ez2 ez2Var7 = this.n;
            dz2Var5.l(ez2Var7.k + ez2Var7.e + this.u, this.r.c);
        }
        this.o = new cz2("", 24, -16711936, ((j60) fn1Var).a.z, this.e * 105.0f);
        this.l = new ez2((Bitmap) null);
        dz2 dz2Var6 = new dz2("", 20.0f, -16777216, 4.0f, -1, this.b.z, this.e * 80.0f);
        this.q = dz2Var6;
        dz2Var6.h(Paint.Align.RIGHT);
        dz2 dz2Var7 = this.q;
        float f5 = this.h;
        float f6 = this.e;
        dz2Var7.l(f5 - (20.0f * f6), f6 * 35.0f);
        i();
    }

    @Override // defpackage.l60
    public void a(Canvas canvas) {
        this.k.f(canvas);
        this.t.c(canvas);
        this.p.c(canvas);
        this.m.f(canvas);
        this.r.c(canvas);
        ez2 ez2Var = this.n;
        if (ez2Var != null) {
            ez2Var.f(canvas);
            this.s.c(canvas);
        }
        this.l.f(canvas);
        this.q.c(canvas);
        this.o.b(canvas);
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        if (this.o.k(f, f2)) {
            this.b.m.d(ap2.B);
            if (!this.j.l(this.c)) {
                this.j.c(this.b, this.c, this.d, this.a, new b());
            } else {
                g33 g33Var = this.d;
                g33Var.I(new k2(this.b, this.c, g33Var, this.a, this.j, new a()));
            }
        }
    }

    @Override // defpackage.l60
    public void e(double d) {
        this.o.l();
    }

    public void i() {
        String strX1;
        int iF = this.j.f();
        boolean zL = this.j.l(this.c);
        cz2 cz2Var = this.o;
        if (zL) {
            cz2Var.i(App.X1(xz1.V2));
            this.o.g(-256);
            this.l.q(dl2.h());
            int i = this.j.i();
            dz2 dz2Var = this.q;
            if (i > zp2.w0.d()) {
                strX1 = App.X1(xz1.U5);
            } else {
                strX1 = App.X1(xz1.Q2) + " " + i;
            }
            dz2Var.o(strX1);
        } else {
            cz2Var.i(App.X1(xz1.H));
            this.o.g(-16711936);
            ez2 ez2Var = this.l;
            if (iF >= 0) {
                ez2Var.q(dl2.d());
                this.q.o(iF + "");
            } else {
                ez2Var.q(dl2.c());
                this.q.o(this.j.a.i());
            }
        }
        cz2 cz2Var2 = this.o;
        float f = this.h;
        float f2 = this.u;
        cz2Var2.h((f - (3.0f * f2)) - cz2Var2.l, (this.i - (f2 * 2.0f)) - cz2Var2.m);
        this.o.p = 5;
        ez2 ez2Var2 = this.l;
        dz2 dz2Var2 = this.q;
        float fG = dz2Var2.b - dz2Var2.g();
        float f3 = this.u;
        ez2Var2.x((fG - f3) - this.l.e, this.q.c - (f3 * 4.0f));
    }
}
