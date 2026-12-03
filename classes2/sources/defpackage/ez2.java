package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class ez2 {
    public float A;
    public float B;
    public int C;
    public int D;
    public int E;
    public float F;
    public float G;
    public boolean H;
    public boolean I;
    public double J;
    public Bitmap a;
    public Matrix b;
    public Paint c;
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
    public float u;
    public float v;
    public float w;
    public float x;
    public float y;
    public float z;

    public ez2(Bitmap bitmap) {
        Matrix matrix = new Matrix();
        this.b = matrix;
        matrix.reset();
        this.c = new Paint();
        q(bitmap);
        this.d = 2.25f;
        this.u = 1.0f;
        this.t = 1.0f;
        this.s = 1.0f;
        this.r = 1.0f;
        this.D = 255;
        this.C = 255;
        this.A = 3.0f;
        this.o = 3.0f;
        this.v = 5.0f;
    }

    public void A() {
        int i = this.C;
        int i2 = this.E;
        int i3 = i + i2;
        this.C = i3;
        int iMin = i2 > 0 ? Math.min(i3, 255) : Math.max(0, i3);
        this.C = iMin;
        this.c.setAlpha(iMin);
    }

    public void B(double d) {
        if (this.H) {
            if (d - this.J > 0.3d) {
                this.J = d;
                boolean z = this.I;
                this.I = !z;
                if (z) {
                    this.u = 1.0f;
                    this.s = 1.0f;
                } else {
                    this.u = 1.2f;
                    this.s = 1.2f;
                }
            }
            E();
        }
    }

    public void C() {
        float f = this.p;
        if (f != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || this.q != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            this.k += f;
            this.l += this.q;
            return;
        }
        float f2 = this.k;
        float f3 = this.m;
        if (f2 != f3) {
            float f4 = f2 + ((f3 - f2) / this.o);
            this.k = f4;
            if (Math.abs(f4 - f3) < this.d) {
                this.k = this.m;
            }
        }
        float f5 = this.l;
        float f6 = this.n;
        if (f5 != f6) {
            float f7 = f5 + ((f6 - f5) / this.o);
            this.l = f7;
            if (Math.abs(f7 - f6) < this.d) {
                this.l = this.n;
            }
        }
    }

    public void D() {
        float f = this.B;
        float f2 = this.y;
        if (f != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            this.y = f2 + f;
            return;
        }
        float f3 = this.z;
        if (f2 != f3) {
            this.y = f2 + ((f3 - f2) / this.A);
        }
    }

    public void E() {
        float f = this.w;
        if (f != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || this.x != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            this.r += f;
            this.t += this.x;
            return;
        }
        float f2 = this.r;
        float f3 = this.s;
        if (f2 != f3) {
            this.r = f2 + ((f3 - f2) / this.v);
        }
        float f4 = this.t;
        float f5 = this.u;
        if (f4 != f5) {
            this.t = f4 + ((f5 - f4) / this.v);
        }
    }

    public void F() {
        float f = this.p;
        if (f != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            this.k += f;
        }
    }

    public void G() {
        float f = this.q;
        if (f != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            this.l += f;
        }
    }

    public void H() {
        float f = this.l;
        float f2 = this.n;
        if (f != f2) {
            float f3 = f + ((f2 - f) / this.o);
            this.l = f3;
            if (Math.abs(f3 - f2) < this.d) {
                this.l = this.n;
            }
        }
    }

    public void a(float f) {
        float f2 = this.p;
        if (f2 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            this.p = f2 * f;
        }
        float f3 = this.q;
        if (f3 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            this.q = f3 * f;
        }
        float f4 = this.B;
        if (f4 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            this.B = f4 * f;
        }
    }

    public boolean b() {
        float fAbs = Math.abs(this.k - this.m);
        float f = this.p;
        if (f <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f = -f;
        }
        if (fAbs >= f) {
            return false;
        }
        this.k = this.m;
        this.p = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        return true;
    }

    public boolean c() {
        float fAbs = Math.abs(this.l - this.n);
        float f = this.q;
        if (f <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f = -f;
        }
        if (fAbs >= f) {
            return false;
        }
        this.l = this.n;
        this.q = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        return true;
    }

    public double d(float f, float f2) {
        return ed1.a(this.k + this.g, this.l + this.h, f, f2);
    }

    public void e(float f, float f2, boolean z) {
        float f3 = this.F;
        if (z) {
            this.k = f - f3;
            this.l = f2 - this.G;
        } else {
            this.m = f - f3;
            this.n = f2 - this.G;
        }
    }

    public void f(Canvas canvas) {
        canvas.save();
        canvas.translate(this.k, this.l);
        float f = this.y;
        if (f != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            canvas.rotate(f, this.i, this.j);
        }
        float f2 = this.r;
        if (f2 != 1.0f || this.t != 1.0f) {
            canvas.scale(f2, this.t, this.i, this.j);
        }
        h(canvas);
        canvas.restore();
    }

    public void g(Canvas canvas, float f) {
        canvas.save();
        canvas.translate(this.k + (this.p * f), this.l + (this.q * f));
        float f2 = this.y;
        if (f2 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            canvas.rotate(f2 + (this.B * f), this.i, this.j);
        }
        float f3 = this.r;
        if (f3 != 1.0f || this.t != 1.0f) {
            canvas.scale(f3, this.t, this.i, this.j);
        }
        h(canvas);
        canvas.restore();
    }

    public void h(Canvas canvas) {
        Bitmap bitmap = this.a;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, this.b, this.c);
        }
    }

    public float i() {
        return this.k + this.g;
    }

    public float j() {
        return this.l + this.h;
    }

    public boolean k(float f, float f2, boolean z) {
        try {
            float f3 = f - this.k;
            float f4 = f2 - this.l;
            if (f3 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || f3 > this.e || f4 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || f4 > this.f) {
                return false;
            }
            this.F = f3;
            this.G = f4;
            return true;
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    public void l() {
        this.k = this.m;
        this.l = this.n;
    }

    public void m(float f, float f2) {
        float f3 = this.e;
        if (f3 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            float f4 = this.f;
            if (f4 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                return;
            }
            float f5 = f3 > f4 ? f / f3 : f2 / f4;
            this.s = f5;
            this.r = f5;
            this.u = f5;
            this.t = f5;
        }
    }

    public void n(int i) {
        this.D = i;
        this.C = i;
        this.c.setAlpha(i);
    }

    public ez2 o() {
        this.c.setFilterBitmap(true);
        return this;
    }

    public void p(Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        boolean z = this.H;
        if (zBooleanValue) {
            if (z) {
                return;
            }
            this.H = true;
            this.J = 0.0d;
            this.I = false;
            return;
        }
        if (z) {
            this.H = false;
            this.t = 1.0f;
            this.u = 1.0f;
            this.r = 1.0f;
            this.s = 1.0f;
        }
    }

    public void q(Bitmap bitmap) {
        this.a = bitmap;
        if (bitmap != null) {
            this.e = bitmap.getWidth();
            this.f = this.a.getHeight();
        } else {
            this.f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            this.e = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        float f = this.e / 2.0f;
        this.g = f;
        float f2 = this.f / 2.0f;
        this.h = f2;
        this.i = f;
        this.j = f2;
    }

    public void r(float f, float f2, float f3, boolean z) {
        float f4 = this.k + this.g;
        float f5 = this.l + this.h;
        if (z) {
            double dAtan2 = Math.atan2(f2 - f5, f - f4);
            if (f4 != f) {
                this.p = (float) (Math.cos(dAtan2) * f3);
            }
            if (f5 != f2) {
                this.q = (float) (Math.sin(dAtan2) * f3);
                return;
            }
            return;
        }
        if (f4 != f) {
            this.p = f4 > f ? -f3 : f3;
        }
        if (f5 != f2) {
            if (f5 > f2) {
                f3 = -f3;
            }
            this.q = f3;
        }
    }

    public void s(float f, float f2) {
        float f3 = f - this.g;
        this.m = f3;
        this.k = f3;
        float f4 = f2 - this.h;
        this.n = f4;
        this.l = f4;
    }

    public void t(float f, float f2) {
        this.m = f - this.g;
        this.n = f2 - this.h;
    }

    public void u(float f) {
        this.n = f - this.h;
    }

    public void v(float f) {
        float f2 = f - this.g;
        this.m = f2;
        this.k = f2;
    }

    public void w(float f, float f2) {
        this.i = f;
        this.j = f2;
    }

    public void x(float f, float f2) {
        this.m = f;
        this.k = f;
        this.n = f2;
        this.l = f2;
    }

    public void y(float f) {
        this.z = f;
        this.y = f;
    }

    public void z(float f, float f2) {
        this.s = f;
        this.r = f;
        this.u = f2;
        this.t = f2;
    }
}
