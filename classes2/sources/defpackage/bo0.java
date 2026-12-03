package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class bo0 {
    public Paint a = new Paint();
    public Bitmap b;
    public boolean c;
    public float d;
    public float e;
    public float f;
    public float g;
    public float h;

    public bo0(Bitmap bitmap, boolean z) {
        this.c = z;
        c(bitmap);
    }

    public void a(Canvas canvas) {
        canvas.save();
        canvas.translate(this.e, this.f);
        canvas.drawRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.g, this.h, this.a);
        canvas.restore();
    }

    public final void b() {
        if (this.b == null) {
            this.a.setColor(-11264);
            return;
        }
        Bitmap bitmap = this.b;
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        if (this.c) {
            Matrix matrix = new Matrix();
            matrix.setTranslate((-this.e) % this.d, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            bitmapShader.setLocalMatrix(matrix);
        }
        this.a.setShader(bitmapShader);
    }

    public void c(Bitmap bitmap) {
        this.b = bitmap;
        if (bitmap != null) {
            this.d = bitmap.getWidth();
            this.h = bitmap.getHeight();
            if (this.c) {
                return;
            }
            b();
        }
    }

    public void d(float f) {
        this.e = f;
        if (this.c) {
            b();
        }
    }
}
