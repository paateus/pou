package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class ko0 extends l60 {
    public io0 j;
    public ez2 k;
    public dz2 l;
    public dz2 m;
    public Paint n;
    public float o;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements m32 {
        public a() {
        }

        public void q0() {
            ((l60) ko0.this).d.I(ko0.this.j.a.v().z(((l60) ko0.this).b, ((l60) ko0.this).c, ((l60) ko0.this).d, ((l60) ko0.this).a, ko0.this.j));
        }
    }

    public ko0(fn1 fn1Var, io0 io0Var) {
        super(fn1Var, 440.0f, 100.0f);
        this.j = io0Var;
        dz2 dz2Var = new dz2(io0Var.b.i, 28.0f, -1, 6.0f, -16777216, fn1Var.a.z);
        this.l = dz2Var;
        dz2Var.l(((l60) this).e * 110.0f, ((l60) this).i / 2.0f);
        dz2 dz2Var2 = new dz2(io0Var.a(), 20.0f, io0Var.b(), 6.0f, -16777216, fn1Var.a.z);
        this.m = dz2Var2;
        dz2 dz2Var3 = this.l;
        dz2Var2.l(dz2Var3.b, dz2Var3.c + (((l60) this).e * 30.0f));
        Paint paint = new Paint();
        this.n = paint;
        paint.setColor(-13421773);
        this.o = ((l60) this).i - ((l60) this).e;
    }

    public void a(Canvas canvas) {
        ez2 ez2Var = this.k;
        if (ez2Var != null) {
            ez2Var.f(canvas);
        }
        this.l.c(canvas);
        this.m.c(canvas);
        float f = this.o;
        canvas.drawLine(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, ((l60) this).h, f, this.n);
    }

    public void c(float f, float f2) {
        ((l60) this).b.m.d(ap2.B);
        ((l60) this).b.h.I(this.j, new a());
    }

    public void l() {
        Bitmap bitmapA = this.j.b.a(((l60) this).i);
        if (bitmapA != null) {
            ez2 ez2Var = new ez2(bitmapA);
            this.k = ez2Var;
            float f = ((l60) this).e;
            ez2Var.s(f * 50.0f, f * 50.0f);
        }
    }

    public void e(double d) {
    }
}
