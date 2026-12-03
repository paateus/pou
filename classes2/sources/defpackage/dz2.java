package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class dz2 {
    public String a;
    public float b;
    public float c;
    public Paint d;
    public Paint e;
    public float f;
    public float g;

    public dz2(String str, float f, int i, float f2, int i2, Typeface typeface) {
        a(i, f2, i2, typeface);
        this.a = str == null ? "" : str;
        this.f = f;
        float f3 = f * 2.25f;
        this.e.setTextSize(f3);
        this.d.setTextSize(f3);
    }

    public final void a(int i, float f, int i2, Typeface typeface) {
        Paint paint = new Paint(1);
        this.e = paint;
        paint.setColor(i);
        this.e.setTypeface(typeface);
        Paint paint2 = new Paint(1);
        this.d = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.d.setStrokeWidth(f * 2.25f);
        this.d.setColor(i2);
        this.d.setTypeface(typeface);
    }

    public final void b() {
        this.e.setTextSize(this.f * 2.25f);
        if (this.a == null) {
            return;
        }
        while (this.e.measureText(this.a) > this.g) {
            Paint paint = this.e;
            paint.setTextSize(paint.getTextSize() - 2.25f);
        }
    }

    public void c(Canvas canvas) {
        String str = this.a;
        if (str != null) {
            canvas.drawText(str, this.b, this.c, this.d);
            canvas.drawText(this.a, this.b, this.c, this.e);
        }
    }

    public Rect d() {
        if (this.a == null) {
            return new Rect();
        }
        Rect rect = new Rect();
        Paint paint = this.e;
        String str = this.a;
        paint.getTextBounds(str, 0, str.length(), rect);
        return rect;
    }

    public float e() {
        return this.g;
    }

    public String f() {
        return this.a;
    }

    public float g() {
        Rect rectD = d();
        return rectD.right - rectD.left;
    }

    public void h(Paint.Align align) {
        this.e.setTextAlign(align);
        this.d.setTextAlign(align);
    }

    public void i(int i) {
        this.e.setAlpha(i);
        if (this.d.getColor() != 0) {
            this.d.setAlpha(i);
        }
    }

    public void j(int i) {
        this.e.setColor(i);
    }

    public void k(float f) {
        this.g = f;
        b();
        this.d.setTextSize(this.e.getTextSize());
    }

    public void l(float f, float f2) {
        this.b = f;
        this.c = f2;
    }

    public void m(int i) {
        float f = i;
        this.f = f;
        if (this.g > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            b();
            this.d.setTextSize(this.e.getTextSize());
        } else {
            float f2 = f * 2.25f;
            this.e.setTextSize(f2);
            this.d.setTextSize(f2);
        }
    }

    public void n(int i) {
        this.d.setStrokeWidth(i * 2.25f);
    }

    public void o(String str) {
        if (str == null) {
            str = "";
        }
        this.a = str;
        if (this.g > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            b();
            this.d.setTextSize(this.e.getTextSize());
        }
    }

    public dz2(String str, float f, int i, float f2, int i2, Typeface typeface, float f3) {
        a(i, f2, i2, typeface);
        this.f = f;
        this.g = f3 - (f2 * 2.25f);
        o(str);
    }
}
