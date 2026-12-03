package defpackage;

import android.graphics.Canvas;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class fr extends l60 {
    public dr j;
    public h2 k;
    public fq l;
    public ez2 m;
    public ez2 n;

    public fr(fn1 fn1Var, ez2 ez2Var, dr drVar, h2 h2Var, fq fqVar) {
        super(fn1Var, 100.0f, 100.0f);
        this.j = drVar;
        this.k = h2Var;
        this.l = fqVar;
        this.m = ez2Var;
        this.n = new ez2(drVar.e());
    }

    @Override // defpackage.l60
    public void a(Canvas canvas) {
        this.m.f(canvas);
        this.n.f(canvas);
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        g33 g33Var = this.d;
        g33Var.I(new er(this.b, this.c, g33Var, this.a, this.j, this.k, this.l));
    }

    @Override // defpackage.l60
    public void e(double d) {
    }
}
