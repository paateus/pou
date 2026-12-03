package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class jd0 {
    public Paint A;
    public Paint B;
    public Paint C;
    public Paint D;
    public Paint E;
    public boolean F;
    public boolean G;
    public boolean H;
    public int I;
    public float J;
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public float l;
    public float m;
    public float n;
    public float o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public Paint u;
    public float v;
    public float w;
    public float x;
    public float y;
    public Path z = new Path();

    public jd0(Paint paint, Paint paint2, Paint paint3, Paint paint4, float f) {
        this.a = ut1.i() * 2.25f * f;
        float fJ = ut1.j() * 2.25f * f;
        this.b = fJ;
        float f2 = this.a;
        this.e = -f2;
        this.f = f2;
        this.g = -fJ;
        this.h = fJ;
        this.i = ut1.h() * 2.25f * f;
        float fI = ut1.i() * 0.8f * 2.25f * f;
        this.n = fI;
        this.o = 0.25f * fI;
        this.p = fI * 0.1f;
        float f3 = (-15.75f) * f;
        this.q = f3;
        this.s = f3;
        float f4 = 11.25f * f;
        this.r = f4;
        this.t = f4;
        this.B = paint;
        Paint paint5 = new Paint(1);
        this.u = paint5;
        paint5.setColor(-1);
        Paint paint6 = new Paint(1);
        this.A = paint6;
        paint6.setColor(-1);
        this.C = paint2;
        this.D = paint3;
        this.E = paint4;
        this.I = 3;
        this.J = 2.25f;
    }

    public void a(float f, float f2) {
        this.c = f;
        this.d = f2;
    }

    public void b() {
        this.y = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.w = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    public void c(Canvas canvas) {
        canvas.save();
        canvas.translate(this.c, this.d);
        this.z.reset();
        this.z.moveTo(this.f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        Path path = this.z;
        float f = this.f;
        float f2 = this.h;
        float f3 = this.e;
        path.cubicTo(f, f2, f3, f2, f3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        Path path2 = this.z;
        float f4 = this.e;
        float f5 = this.g;
        float f6 = this.f;
        path2.cubicTo(f4, f5, f6, f5, f6, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        canvas.drawPath(this.z, this.A);
        if (this.F) {
            canvas.save();
            float f7 = this.j;
            float f8 = this.J;
            canvas.translate(f7 + f8, this.l + f8);
            canvas.drawCircle(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.n, this.B);
            canvas.drawCircle(this.q, this.s, this.o, this.u);
            canvas.drawCircle(this.r, this.t, this.p, this.u);
            canvas.restore();
        } else {
            canvas.drawCircle(this.j, this.l, this.i, this.B);
        }
        this.z.reset();
        this.z.moveTo(this.f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        Path path3 = this.z;
        float f9 = this.f;
        float f10 = this.g;
        float f11 = this.e;
        path3.cubicTo(f9, f10, f11, f10, f11, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        Path path4 = this.z;
        float f12 = this.e;
        float f13 = this.v;
        float f14 = this.f;
        path4.cubicTo(f12, f13, f14, f13, f14, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        canvas.drawPath(this.z, this.C);
        canvas.drawPath(this.z, this.E);
        this.z.reset();
        this.z.moveTo(this.f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        Path path5 = this.z;
        float f15 = this.f;
        float f16 = this.h;
        float f17 = this.e;
        path5.cubicTo(f15, f16, f17, f16, f17, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        Path path6 = this.z;
        float f18 = this.e;
        float f19 = this.x;
        float f20 = this.f;
        path6.cubicTo(f18, f19, f20, f19, f20, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        canvas.drawPath(this.z, this.D);
        canvas.drawPath(this.z, this.E);
        canvas.restore();
    }

    public void d(Canvas canvas) {
        canvas.save();
        canvas.translate(this.c, this.d);
        this.z.reset();
        this.z.moveTo(this.f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        Path path = this.z;
        float f = this.f;
        float f2 = this.h;
        float f3 = this.e;
        path.cubicTo(f, f2, f3, f2, f3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        Path path2 = this.z;
        float f4 = this.e;
        float f5 = this.g;
        float f6 = this.f;
        path2.cubicTo(f4, f5, f6, f5, f6, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        canvas.drawPath(this.z, this.C);
        canvas.drawPath(this.z, this.E);
        canvas.drawLine(this.e, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.E);
        canvas.restore();
    }

    public void e(Canvas canvas, boolean z) {
        canvas.save();
        canvas.translate(this.c, this.d);
        this.z.reset();
        this.z.moveTo(this.f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        Path path = this.z;
        float f = this.f;
        float f2 = this.h;
        float f3 = this.e;
        path.cubicTo(f, f2, f3, f2, f3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        Path path2 = this.z;
        float f4 = this.e;
        float f5 = this.g;
        float f6 = this.f;
        path2.cubicTo(f4, f5, f6, f5, f6, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        canvas.drawPath(this.z, this.A);
        canvas.drawPath(this.z, this.E);
        if (z) {
            canvas.drawCircle(this.j, this.l, this.i, this.B);
        }
        canvas.restore();
    }

    public void f(float f, float f2) {
        double dMax;
        double dMax2;
        if (this.F) {
            if (f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                dMax2 = 0.0d;
            } else {
                float f3 = this.a;
                dMax2 = Math.max(f3 * (-0.1d), Math.min((f - this.c) * 0.1d, f3 * 0.1d));
            }
            this.k = (float) dMax2;
            this.m = (float) (f2 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? Math.max((-this.v) * (-0.09d), Math.min(f2 * 0.1d, this.x * 0.09d)) : 0.0d);
            return;
        }
        if (f == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            dMax = 0.0d;
        } else {
            float f4 = this.a;
            dMax = Math.max(f4 * (-0.48d), Math.min((f - this.c) * 0.1d, f4 * 0.48d));
        }
        this.k = (float) dMax;
        this.m = (float) (f2 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? Math.max((-this.v) * (-0.43d), Math.min(f2 * 0.1d, this.x * 0.43d)) : 0.0d);
    }

    public void g() {
        if (this.G) {
            this.w = this.g / 2.0f;
            this.y = this.h - (this.b / 4.0f);
            return;
        }
        boolean z = this.H;
        float f = this.g;
        if (z) {
            this.w = f * 0.7f;
        } else {
            this.w = f;
        }
        this.y = this.h;
    }

    public void h() {
        this.j = this.k;
        this.l = this.m;
    }

    public void i() {
        this.v = this.w;
        this.x = this.y;
    }

    public void j() {
        float f = this.j;
        float f2 = this.k - f;
        int i = this.I;
        this.j = f + (f2 / i);
        float f3 = this.l;
        this.l = f3 + ((this.m - f3) / i);
        float f4 = this.v;
        this.v = f4 + ((this.w - f4) / i);
        float f5 = this.x;
        this.x = f5 + ((this.y - f5) / i);
    }
}
