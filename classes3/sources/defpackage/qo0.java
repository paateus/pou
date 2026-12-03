package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class qo0 extends am {
    public po0 o;
    public ez2 p;
    public dz2 q;
    public dz2 r;
    public dz2 s;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements m32 {
        public a() {
        }

        @Override // defpackage.m32
        public void q0() {
            qo0.this.i();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements m32 {
        public b() {
        }

        @Override // defpackage.m32
        public void q0() {
            qo0.this.j();
        }
    }

    public qo0(fn1 fn1Var, po0 po0Var, boolean z) {
        super(fn1Var, 440, 100, po0Var.a.u(), z);
        this.o = po0Var;
        dz2 dz2Var = new dz2(po0Var.a.r(), 30.0f, -1, 5.0f, -16777216, this.b.z);
        this.q = dz2Var;
        float f = this.e;
        dz2Var.l(f * 10.0f, (this.i / 2.0f) - (f * 10.0f));
        dz2 dz2Var2 = new dz2("score x" + po0Var.a.w(), 22.0f, -1, 5.0f, -16777216, this.b.z);
        this.s = dz2Var2;
        dz2Var2.h(Paint.Align.RIGHT);
        dz2 dz2Var3 = this.s;
        float f2 = this.h;
        float f3 = this.e;
        dz2Var3.l(f2 - (f3 * 10.0f), (this.i / 2.0f) + (f3 * 10.0f));
        this.p = new ez2((Bitmap) null);
        this.r = new dz2("", 25.0f, -1, 4.0f, -16777216, this.b.z);
        i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        String strX1;
        int iF = this.o.f();
        if (this.o.m()) {
            this.p.q(dl2.q());
            this.r.o(App.X1(xz1.X3));
        } else if (this.o.l(this.c)) {
            this.p.q(dl2.h());
            int i = this.o.i();
            dz2 dz2Var = this.r;
            if (i > zp2.w0.d()) {
                strX1 = App.X1(xz1.V2);
            } else {
                strX1 = App.X1(xz1.Q2) + " " + i;
            }
            dz2Var.o(strX1);
        } else {
            ez2 ez2Var = this.p;
            if (iF >= 0) {
                ez2Var.q(dl2.d());
                this.r.o(iF + "");
            } else {
                ez2Var.q(dl2.c());
                this.r.o(this.o.a.i());
            }
        }
        ez2 ez2Var2 = this.p;
        dz2 dz2Var2 = this.q;
        ez2Var2.x(dz2Var2.b, dz2Var2.c + (this.e * 20.0f));
        dz2 dz2Var3 = this.r;
        ez2 ez2Var3 = this.p;
        float f = ez2Var3.k + ez2Var3.e;
        float f2 = this.e;
        dz2Var3.l(f + (5.0f * f2), (ez2Var3.l + ez2Var3.f) - (f2 * 2.0f));
    }

    @Override // defpackage.am, defpackage.l60
    public void a(Canvas canvas) {
        super.a(canvas);
        this.q.c(canvas);
        this.p.f(canvas);
        this.r.c(canvas);
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        if (this.o.m()) {
            j();
            return;
        }
        boolean zL = this.o.l(this.c);
        g33 g33Var = this.d;
        if (zL) {
            g33Var.I(new k2(this.b, this.c, g33Var, this.a, this.o, new a()));
        } else {
            g33Var.I(new oy(this.b, this.c, g33Var, this.a, this.o, new b()));
        }
    }

    public final void j() {
        po0 po0Var = this.o;
        ((to0) po0Var.b).d = po0Var;
        this.d.j();
    }

    @Override // defpackage.am, defpackage.l60
    public void e(double d) {
    }
}
