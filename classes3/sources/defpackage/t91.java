package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class t91 extends l60 {
    public int j;
    public ut1 k;
    public Bitmap l;
    public Paint m;
    public dz2 n;

    public t91(fn1 fn1Var, int i, ut1 ut1Var) {
        super(fn1Var, 440.0f, 110.0f);
        this.j = i;
        this.k = ut1Var;
        this.l = n23.t("lipsticks/c" + i + ".png");
        this.m = new Paint();
        dz2 dz2Var = new dz2(this.b.b2(r91.k(i)), 45.0f, -1, 6.0f, -16777216, this.b.z, this.h - (this.e * 105.0f));
        this.n = dz2Var;
        float f = this.e;
        dz2Var.l(f * 15.0f, (this.i / 2.0f) + (f * 15.0f));
    }

    @Override // defpackage.l60
    public void a(Canvas canvas) {
        canvas.drawBitmap(this.l, 0.0f, 0.0f, this.m);
        this.n.c(canvas);
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        g33 g33Var = this.d;
        g33Var.I(new s91(this.b, this.c, g33Var, this.a, this.j, this.k));
    }

    @Override // defpackage.l60
    public void e(double d) {
    }
}
