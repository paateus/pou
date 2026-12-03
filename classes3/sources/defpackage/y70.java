package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class y70 extends ew {
    public ArrayList o;
    public j2 p;
    public bw0 q;
    public ez2 r;
    public dz2 s;
    public dz2 t;

    public y70(fn1 fn1Var, ArrayList arrayList, j2 j2Var, bw0 bw0Var) {
        super(fn1Var, 215, 100, ((t70) j2Var.a).q(), false);
        this.o = arrayList;
        this.p = j2Var;
        this.q = bw0Var;
        dz2 dz2Var = new dz2(((t70) j2Var.a).t(), 30.0f, -1, 5.0f, -16777216, this.b.z);
        this.s = dz2Var;
        float f = this.e;
        dz2Var.l(f * 10.0f, (this.i / 2.0f) - (f * 10.0f));
        this.r = new ez2((Bitmap) null);
        this.t = new dz2("", 25.0f, -1, 4.0f, -16777216, this.b.z);
        f();
    }

    @Override // defpackage.ew, defpackage.l60
    public void a(Canvas canvas) {
        super.a(canvas);
        this.s.c(canvas);
        this.r.f(canvas);
        this.t.c(canvas);
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        g33 g33Var = this.d;
        g33Var.I(new z70(this.b, this.c, g33Var, this.a, this.o, (x70) this.p, this.q));
    }

    public void f() {
        String strX1;
        int iF = this.p.f();
        if (this.p.m()) {
            this.r.q(dl2.q());
            this.t.o(App.X1(xz1.X3));
        } else if (this.p.l(this.c)) {
            this.r.q(dl2.h());
            int i = this.p.i();
            dz2 dz2Var = this.t;
            if (i > zp2.w0.d()) {
                strX1 = App.X1(xz1.U5);
            } else {
                strX1 = App.X1(xz1.Q2) + " " + i;
            }
            dz2Var.o(strX1);
        } else {
            ez2 ez2Var = this.r;
            if (iF >= 0) {
                ez2Var.q(dl2.d());
                this.t.o(iF + "");
            } else {
                ez2Var.q(dl2.c());
                this.t.o(this.p.a.i());
            }
        }
        ez2 ez2Var2 = this.r;
        dz2 dz2Var2 = this.s;
        ez2Var2.x(dz2Var2.b, dz2Var2.c + (this.e * 20.0f));
        dz2 dz2Var3 = this.t;
        ez2 ez2Var3 = this.r;
        float f = ez2Var3.k + ez2Var3.e;
        float f2 = this.e;
        dz2Var3.l(f + (5.0f * f2), (ez2Var3.l + ez2Var3.f) - (f2 * 2.0f));
    }

    @Override // defpackage.ew, defpackage.l60
    public void e(double d) {
    }
}
