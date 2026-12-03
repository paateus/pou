package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class cz2 {
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public int f;
    public int g;
    public RectF h;
    public Paint i;
    public Paint j;
    public dz2 k;
    public float l;
    public float m;
    public int n;
    public int o;
    public int p;
    public boolean q;

    public cz2(String str, int i, int i2, Typeface typeface, float f) {
        this.a = 2.25f;
        this.f = i;
        this.g = i2;
        this.e = f;
        dz2 dz2Var = new dz2(str, i, -16777216, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, typeface);
        this.k = dz2Var;
        dz2Var.h(Paint.Align.CENTER);
        Paint paint = new Paint();
        this.i = paint;
        paint.setColor(i2);
        this.i.setAntiAlias(true);
        this.i.setAlpha(200);
        Paint paint2 = new Paint();
        this.j = paint2;
        paint2.setColor(-16777216);
        this.j.setStyle(Paint.Style.STROKE);
        this.j.setStrokeWidth(this.a * 3.0f);
        this.j.setAntiAlias(true);
        this.j.setAlpha(200);
        this.b = this.a * 10.0f;
        m();
        this.o = 255;
        this.n = 255;
    }

    public void a() {
        this.q = true;
        this.i.setColor(-6710887);
        this.i.setAlpha(50);
    }

    public void b(Canvas canvas) {
        RectF rectF = this.h;
        float f = this.b;
        canvas.drawRoundRect(rectF, f, f, this.i);
        RectF rectF2 = this.h;
        float f2 = this.b;
        canvas.drawRoundRect(rectF2, f2, f2, this.j);
        this.k.c(canvas);
    }

    public void c() {
        this.q = false;
        this.i.setColor(this.g);
        this.i.setAlpha(200);
    }

    public float d() {
        return this.h.top + (this.m / 2.0f);
    }

    public float e() {
        return this.h.top;
    }

    public void f(int i) {
        this.o = i;
        this.n = i;
        this.i.setAlpha(i);
        this.j.setAlpha(i);
        this.k.i(i);
    }

    public void g(int i) {
        this.g = i;
        this.i.setColor(i);
    }

    public void h(float f, float f2) {
        RectF rectF = this.h;
        rectF.left = f;
        float f3 = this.l;
        rectF.right = f + f3;
        rectF.top = f2;
        float f4 = this.m;
        rectF.bottom = f2 + f4;
        this.k.l(f + (f3 / 2.0f), (f2 + f4) - this.d);
    }

    public void i(String str) {
        this.k.o(str);
        m();
    }

    public void j(float f) {
        RectF rectF = this.h;
        rectF.left = f;
        float f2 = this.l;
        rectF.right = f + f2;
        this.k.b = f + (f2 / 2.0f);
    }

    public boolean k(float f, float f2) {
        if (this.q) {
            return false;
        }
        RectF rectF = this.h;
        return rectF.left <= f && f <= rectF.right && rectF.top <= f2 && f2 <= rectF.bottom;
    }

    public void l() {
        int i = this.p;
        if ((i >= 0 || this.n <= 0) && (i <= 0 || this.n >= 255)) {
            return;
        }
        int i2 = this.n + i;
        this.n = i2;
        int iMin = i > 0 ? Math.min(i2, 255) : Math.max(0, i2);
        this.n = iMin;
        this.i.setAlpha(iMin);
        this.j.setAlpha(this.n);
        this.k.i(this.n);
    }

    public final void m() {
        float fG;
        float f;
        int i = this.f;
        this.k.m(i);
        float f2 = i;
        float f3 = this.a;
        float f4 = (f2 / 40.0f) * f3;
        float f5 = 5.0f * f3;
        float f6 = 30.0f * f4;
        this.d = f6;
        this.m = (f6 * 2.0f) + (f2 * 0.75f * f3);
        this.c = (f4 * 35.0f) + f5;
        do {
            float f7 = this.c;
            if (f7 > 0.1f + f5) {
                float f8 = f7 - f5;
                this.c = f8;
                if (f8 < f5) {
                    this.c = f5;
                }
            } else {
                i--;
                this.k.m(i);
            }
            fG = (this.c * 2.0f) + this.k.g();
            this.l = fG;
            f = this.e;
            if (f <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                break;
            }
        } while (fG > f);
        RectF rectF = this.h;
        if (rectF == null) {
            this.h = new RectF();
        } else {
            h(rectF.left, rectF.top);
        }
    }

    public cz2(String str, int i, int i2, Typeface typeface) {
        this(str, i, i2, typeface, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }
}
