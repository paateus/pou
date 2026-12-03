package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import com.vungle.ads.internal.protos.Sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class mh1 extends ew {
    public mf0 o;
    public ut1 p;
    public dz2 q;

    public mh1(fn1 fn1Var, mf0 mf0Var, ut1 ut1Var) {
        super(fn1Var, Sdk.SDKError.Reason.AD_RESPONSE_EMPTY_VALUE, 170, mf0Var.v().n(), true);
        this.o = mf0Var;
        this.p = ut1Var;
        dz2 dz2Var = new dz2(mf0Var.v().p(), 25.0f, -1, 5.0f, -16777216, fn1Var.a.z);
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
        tf0 tf0Var = ((l60) this).c.Q;
        mf0 mf0Var = this.o;
        tf0Var.d = mf0Var;
        this.p.V.q(mf0Var);
        ((l60) this).d.j();
    }

    public void e(double d) {
    }
}
