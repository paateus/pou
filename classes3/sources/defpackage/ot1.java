package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ot1 extends l60 {
    public nt1 j;
    public ez2 k;
    public ez2 l;
    public cz2 m;
    public dz2 n;
    public dz2 o;
    public dz2 p;
    public dz2 q;
    public float r;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements ll2 {
        public a() {
        }

        @Override // defpackage.ll2
        public void a() {
            ot1.this.j();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements hl2 {
        public b() {
        }

        @Override // defpackage.hl2
        public void a() {
            ot1.this.q.a = "x" + ot1.this.j.i();
            ot1.this.m.f(0);
        }
    }

    public ot1(fn1 fn1Var, nt1 nt1Var) {
        String str;
        super(fn1Var, 440.0f, 110.0f);
        this.j = nt1Var;
        this.r = this.e * 5.0f;
        ez2 ez2Var = new ez2(nt1Var.l(this.b));
        this.k = ez2Var;
        float f = this.r;
        float f2 = this.e;
        ez2Var.s((3.0f * f) + (f2 * 50.0f), f + (f2 * 50.0f));
        int i = nt1Var.i();
        if (i > 0) {
            str = "x" + i;
        } else {
            str = "";
        }
        dz2 dz2Var = new dz2(str, 20.0f, -16777216, 3.0f, -1, ((j60) fn1Var).a.z);
        this.q = dz2Var;
        ez2 ez2Var2 = this.k;
        dz2Var.l(ez2Var2.k + ez2Var2.e + (this.e * 5.0f), (ez2Var2.l + ez2Var2.f) - this.r);
        dz2 dz2Var2 = new dz2(nt1Var.n(), 28.0f, -1, 5.0f, -16777216, ((j60) fn1Var).a.z, this.e * 195.0f);
        this.n = dz2Var2;
        dz2Var2.l(this.e * 115.0f, (this.i / 2.0f) - (this.r * 2.0f));
        dz2 dz2Var3 = new dz2(nt1Var.m(), 20.0f, -16777216, 4.0f, -1, ((j60) fn1Var).a.z, this.e * 195.0f);
        this.p = dz2Var3;
        dz2 dz2Var4 = this.n;
        dz2Var3.l(dz2Var4.b, dz2Var4.c + (this.r * 5.0f));
        this.m = new cz2("", 24, -16711936, ((j60) fn1Var).a.z, this.e * 105.0f);
        this.l = new ez2((Bitmap) null);
        dz2 dz2Var5 = new dz2("", 20.0f, -16777216, 4.0f, -1, this.b.z, this.e * 80.0f);
        this.o = dz2Var5;
        dz2Var5.h(Paint.Align.RIGHT);
        dz2 dz2Var6 = this.o;
        float f3 = this.h;
        float f4 = this.e;
        dz2Var6.l(f3 - (20.0f * f4), f4 * 35.0f);
        j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        String strX1;
        boolean z = this.j.k;
        cz2 cz2Var = this.m;
        if (z) {
            cz2Var.i(App.X1(xz1.V2));
            this.m.g(-256);
            this.l.q(dl2.h());
            int iD = this.j.f.d();
            dz2 dz2Var = this.o;
            if (iD > zp2.w0.d()) {
                strX1 = App.X1(xz1.U5);
            } else {
                strX1 = App.X1(xz1.Q2) + " " + iD;
            }
            dz2Var.o(strX1);
        } else {
            cz2Var.i(App.X1(xz1.H));
            this.m.g(-16711936);
            int iD2 = this.j.e.d();
            ez2 ez2Var = this.l;
            if (iD2 >= 0) {
                ez2Var.q(dl2.d());
                this.o.o(this.j.e.d() + "");
            } else {
                ez2Var.q(dl2.c());
                this.o.o(this.j.m);
            }
        }
        cz2 cz2Var2 = this.m;
        float f = this.h;
        float f2 = this.r;
        cz2Var2.h((f - (3.0f * f2)) - cz2Var2.l, (this.i - (f2 * 2.0f)) - cz2Var2.m);
        this.m.p = 5;
        ez2 ez2Var2 = this.l;
        dz2 dz2Var2 = this.o;
        float fG = dz2Var2.b - dz2Var2.g();
        float f3 = this.r;
        ez2Var2.x((fG - f3) - this.l.e, this.o.c - (f3 * 4.0f));
    }

    @Override // defpackage.l60
    public void a(Canvas canvas) {
        this.k.f(canvas);
        this.q.c(canvas);
        this.n.c(canvas);
        this.p.c(canvas);
        this.l.f(canvas);
        this.o.c(canvas);
        this.m.b(canvas);
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        if (this.m.k(f, f2)) {
            this.b.m.d(ap2.B);
            nt1 nt1Var = this.j;
            if (!nt1Var.k) {
                nt1Var.a(this.b, this.c, this.d, this.a, new b());
            } else {
                g33 g33Var = this.d;
                g33Var.I(new c01(this.b, this.c, g33Var, this.a, new ml2(nt1Var, new a())));
            }
        }
    }

    @Override // defpackage.l60
    public void e(double d) {
        this.m.l();
    }
}
