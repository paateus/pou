package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class f72 extends l60 {
    public y13 j;
    public ez2 k;
    public ez2 l;
    public dz2 m;
    public dz2 n;
    public Paint o;

    public f72(fn1 fn1Var, y13 y13Var) {
        super(fn1Var, 440.0f, 100.0f);
        this.j = y13Var;
        dz2 dz2Var = new dz2(y13Var.i, 28.0f, -1, 6.0f, -16777216, fn1Var.a.z);
        this.m = dz2Var;
        dz2Var.l(((l60) this).e * 110.0f, ((l60) this).i / 2.0f);
        dz2 dz2Var2 = new dz2("" + y13Var.e, 20.0f, -16777216, 6.0f, -1, fn1Var.a.z);
        this.n = dz2Var2;
        dz2 dz2Var3 = this.m;
        dz2Var2.l(dz2Var3.b, dz2Var3.c + (((l60) this).e * 30.0f));
        StringBuilder sb = new StringBuilder("icons/star_sm");
        sb.append(y13Var.g ? "L" : "");
        sb.append(y13Var.h ? "R" : "");
        sb.append(".png");
        ez2 ez2Var = new ez2(n23.t(sb.toString()));
        this.l = ez2Var;
        float f = ((l60) this).h;
        float f2 = ((l60) this).e;
        ez2Var.x((f - (15.0f * f2)) - ez2Var.e, f2 * 30.0f);
        Paint paint = new Paint();
        this.o = paint;
        paint.setColor(-13421773);
    }

    public void a(Canvas canvas) {
        ez2 ez2Var = this.k;
        if (ez2Var != null) {
            ez2Var.f(canvas);
        }
        this.m.c(canvas);
        this.n.c(canvas);
        if (!this.j.f) {
            this.l.f(canvas);
        }
        float f = ((l60) this).i;
        canvas.drawLine(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, ((l60) this).h, f, this.o);
    }

    public void c(float f, float f2) {
        if (this.j.f) {
            return;
        }
        ((l60) this).b.m.d(ap2.B);
        ((l60) this).b.h.p0(this.j.a);
    }

    public void f() {
        Bitmap bitmapA = this.j.a(((l60) this).i);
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
