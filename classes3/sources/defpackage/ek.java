package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ek extends wx0 {
    public ck l;

    public ek(fn1 fn1Var, ck ckVar) {
        super(fn1Var, null, "");
        this.l = ckVar;
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        ArrayList arrayListC = this.l.c();
        g33 g33Var = this.d;
        if (arrayListC != null) {
            g33Var.I(new lk(this.b, this.c, g33Var, this.a, this.l, arrayListC));
        } else {
            g33Var.I(new dk(this.b, this.c, g33Var, this.a, this.l));
        }
    }

    @Override // defpackage.wx0
    public void f(Bitmap bitmap) {
        super.f(bitmap);
        ez2 ez2Var = this.k;
        float f = ez2Var.f;
        float f2 = this.e;
        if (f <= f2 * 90.0f) {
            ez2Var.t = 1.0f;
            ez2Var.r = 1.0f;
        } else {
            float f3 = (f2 * 90.0f) / f;
            ez2Var.t = f3;
            ez2Var.r = f3;
        }
    }

    public void h() {
        f(((fk) new jk().b(this.l.e())).o());
        g(this.l.f());
    }
}
