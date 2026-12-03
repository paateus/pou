package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.vungle.ads.internal.protos.Sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class vh1 extends ew {
    public r91 o;
    public ut1 p;
    public dz2 q;

    public vh1(fn1 fn1Var, r91 r91Var, ut1 ut1Var) {
        super(fn1Var, Sdk.SDKError.Reason.AD_RESPONSE_EMPTY_VALUE, 170, r91Var.l(), true);
        this.o = r91Var;
        this.p = ut1Var;
        dz2 dz2Var = new dz2(fn1Var.a.b2(r91.k(((gl2) r91Var).d)), 25.0f, -1, 5.0f, -16777216, fn1Var.a.z);
        this.q = dz2Var;
        dz2Var.h(Paint.Align.CENTER);
        this.q.l(((l60) this).h / 2.0f, (((l60) this).i / 2.0f) + (((l60) this).e * 10.0f));
    }

    public void a(Canvas canvas) {
        super.a(canvas);
        this.q.c(canvas);
    }

    public void c(float f, float f2) {
        ((l60) this).b.m.d(ap2.B);
        w91 w91Var = ((l60) this).c.V;
        r91 r91Var = this.o;
        w91Var.b = r91Var;
        this.p.Y.n(r91Var);
        ((l60) this).d.j();
    }

    public void e(double d) {
    }
}
