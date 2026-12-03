package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class wx0 extends l60 {
    public dz2 j;
    public ez2 k;

    public wx0(fn1 fn1Var, Bitmap bitmap, String str) {
        super(fn1Var, 143.0f, 143.0f);
        this.k = new ez2((Bitmap) null).o();
        f(bitmap);
        dz2 dz2Var = new dz2(str, 30.0f, -1, 6.0f, -16777216, ((j60) fn1Var).a.z, this.e * 143.0f);
        this.j = dz2Var;
        dz2Var.l(this.h / 2.0f, this.e * 130.0f);
        this.j.h(Paint.Align.CENTER);
    }

    @Override // defpackage.l60
    public void a(Canvas canvas) {
        this.k.f(canvas);
        this.j.c(canvas);
    }

    public void f(Bitmap bitmap) {
        this.k.q(bitmap);
        this.k.s(this.h / 2.0f, this.e * 60.0f);
    }

    public void g(String str) {
        this.j.o(str);
    }

    @Override // defpackage.l60
    public void e(double d) {
    }
}
