package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class yo1 extends l60 {
    public o1 j;
    public dz2 k;
    public dz2 l;
    public cz2 m;
    public Paint n;

    public yo1(fn1 fn1Var, o1 o1Var) {
        super(fn1Var, 440.0f, 100.0f);
        this.j = o1Var;
        dz2 dz2Var = new dz2(((j60) fn1Var).a.b2("password") + ":", 30.0f, -1, 6.0f, -16777216, ((j60) fn1Var).a.z, this.e * 230.0f);
        this.k = dz2Var;
        float f = this.e;
        dz2Var.l(f * 10.0f, f * 45.0f);
        dz2 dz2Var2 = new dz2("********", 25.0f, -16777216, 2.0f, -1, ((j60) fn1Var).a.z, this.e * 230.0f);
        this.l = dz2Var2;
        dz2 dz2Var3 = this.k;
        dz2Var2.l(dz2Var3.b, dz2Var3.c + (this.e * 30.0f));
        cz2 cz2Var = new cz2(((j60) fn1Var).a.getString(xz1.U), 25, -256, ((j60) fn1Var).a.z, this.e * 100.0f);
        this.m = cz2Var;
        float f2 = this.h - cz2Var.l;
        float f3 = this.e;
        cz2Var.h(f2 - (10.0f * f3), f3 * 20.0f);
        this.n = new Paint();
    }

    @Override // defpackage.l60
    public void a(Canvas canvas) {
        this.k.c(canvas);
        this.l.c(canvas);
        this.m.b(canvas);
        float f = this.i;
        canvas.drawLine(0.0f, f, this.h, f, this.n);
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        if (this.m.k(f, f2)) {
            this.b.m.d(ap2.B);
            this.b.T3(false, new App.y() { // from class: uo1
                public final void a(String str) {
                    this.a.l(str);
                }
            }, this.j.k, false, false);
        }
    }

    public final /* synthetic */ void j(String str, String str2) {
        this.b.h.y(str, str2, new xo1(this));
    }

    public final /* synthetic */ void k(final String str) {
        this.b.R3(new App.y() { // from class: wo1
            public final void a(String str2) {
                this.a.j(str, str2);
            }
        });
    }

    public final /* synthetic */ void l(String str) {
        this.b.h.z(str, new ir2() { // from class: vo1
            @Override // defpackage.ir2
            public final void a(String str2) {
                this.a.k(str2);
            }
        });
    }

    public final /* synthetic */ void m() {
        App app = this.b;
        app.P3((String) null, app.getString(xz1.Y3));
    }

    @Override // defpackage.l60
    public void e(double d) {
    }
}
