package defpackage;

import android.graphics.Canvas;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class z32 extends am {
    public int o;
    public int p;
    public dz2 q;

    public z32(fn1 fn1Var, int i, int i2) {
        super(fn1Var, 440, 100, n23.t("house/roofs/c" + i + ".png"), false);
        this.o = i;
        this.p = i2;
        dz2 dz2Var = new dz2(App.Y1(x32.m(i)), 50.0f, -1, 8.0f, -16777216, ((j60) fn1Var).a.z, this.e * 400.0f);
        this.q = dz2Var;
        float f = this.e;
        dz2Var.l(20.0f * f, (this.i / 2.0f) + (f * 18.0f));
    }

    @Override // defpackage.am, defpackage.l60
    public void a(Canvas canvas) {
        super.a(canvas);
        this.q.c(canvas);
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        zn1 zn1Var = this.d;
        zn1Var.I(new y32(this.b, this.c, zn1Var, this.a, this.o, this.p));
    }
}
