package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class fz2 {
    public float a;
    public float b;
    public TextPaint c;
    public TextPaint d;
    public StaticLayout e;
    public StaticLayout f;

    public fz2(String str, float f, Layout.Alignment alignment, int i, int i2, float f2, int i3, Typeface typeface, float f3) {
        TextPaint textPaint = new TextPaint();
        this.d = textPaint;
        textPaint.setColor(i2);
        int i4 = i;
        this.d.setTextSize(i4 * 2.25f);
        this.d.setAntiAlias(true);
        this.d.setTypeface(typeface);
        int i5 = (int) f;
        this.f = new StaticLayout(str, this.d, i5, alignment, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false);
        while (this.f.getHeight() > f3) {
            i4--;
            this.d.setTextSize(i4 * 2.25f);
            int i6 = i5;
            i5 = i6;
            this.f = new StaticLayout(str, this.d, i6, alignment, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false);
        }
        TextPaint textPaint2 = new TextPaint();
        this.c = textPaint2;
        textPaint2.setStyle(Paint.Style.STROKE);
        this.c.setColor(i3);
        this.c.setStrokeWidth(f2 * 2.25f);
        this.c.setTextSize(i4 * 2.25f);
        this.c.setAntiAlias(true);
        this.c.setTypeface(typeface);
        this.e = new StaticLayout(str, this.c, i5, alignment, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false);
    }

    public void a(Canvas canvas) {
        canvas.save();
        canvas.translate(this.a, this.b);
        this.e.draw(canvas);
        this.f.draw(canvas);
        canvas.restore();
    }

    public float b() {
        return this.f.getHeight();
    }

    public void c(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public fz2(String str, float f, Layout.Alignment alignment, int i, int i2, float f2, int i3, Typeface typeface) {
        TextPaint textPaint = new TextPaint();
        this.d = textPaint;
        textPaint.setColor(i2);
        float f3 = i * 2.25f;
        this.d.setTextSize(f3);
        this.d.setAntiAlias(true);
        this.d.setTypeface(typeface);
        int i4 = (int) f;
        this.f = new StaticLayout(str, this.d, i4, alignment, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false);
        TextPaint textPaint2 = new TextPaint();
        this.c = textPaint2;
        textPaint2.setStyle(Paint.Style.STROKE);
        this.c.setColor(i3);
        this.c.setStrokeWidth(2.25f * f2);
        this.c.setTextSize(f3);
        this.c.setAntiAlias(true);
        this.c.setTypeface(typeface);
        this.e = new StaticLayout(str, this.c, i4, alignment, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false);
    }
}
