package defpackage;

import android.graphics.Canvas;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class g62 extends l60 {
    public o1 j;
    public cz2 k;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements m32 {
        public a() {
        }

        @Override // defpackage.m32
        public void q0() {
            g62.this.b.e4(App.X1(xz1.d5));
            g62.this.k.i(App.X1(xz1.d5));
            g62.this.h();
        }
    }

    public g62(fn1 fn1Var, o1 o1Var) {
        super(fn1Var, 440.0f, 100.0f);
        this.j = o1Var;
        this.k = new cz2(App.X1(xz1.c5), 25, -16711936, ((j60) fn1Var).a.z, this.e * 420.0f);
        h();
    }

    @Override // defpackage.l60
    public void a(Canvas canvas) {
        this.k.b(canvas);
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        if (this.k.k(f, f2)) {
            this.b.m.d(ap2.B);
            this.k.a();
            this.k.i(App.X1(xz1.f5));
            h();
            App app = this.b;
            app.B3(true, app.j.d, false, false, new a());
        }
    }

    public final void h() {
        cz2 cz2Var = this.k;
        cz2Var.h((this.h / 2.0f) - (cz2Var.l / 2.0f), this.e * 20.0f);
    }

    @Override // defpackage.l60
    public void e(double d) {
    }
}
