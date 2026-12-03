package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class jh1 extends ew {
    public af0 o;
    public ut1 p;
    public dz2 q;

    public jh1(fn1 fn1Var, af0 af0Var, ut1 ut1Var) {
        super(fn1Var, 215, 170, af0Var.v().n(), true);
        this.o = af0Var;
        this.p = ut1Var;
        dz2 dz2Var = new dz2(((we0) af0Var.v().a).e(), 25.0f, -1, 5.0f, -16777216, ((j60) fn1Var).a.z);
        this.q = dz2Var;
        dz2Var.h(Paint.Align.CENTER);
        this.q.l(this.h / 2.0f, (this.i / 2.0f) + (this.e * 10.0f));
    }

    @Override // defpackage.ew, defpackage.l60
    public void a(Canvas canvas) {
        super.a(canvas);
        this.q.c(canvas);
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        hf0 hf0Var = this.c.P;
        af0 af0Var = this.o;
        hf0Var.d = af0Var;
        this.p.V.p(af0Var);
        this.d.j();
    }

    @Override // defpackage.ew, defpackage.l60
    public void e(double d) {
    }
}
