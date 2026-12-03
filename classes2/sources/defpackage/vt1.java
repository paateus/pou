package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class vt1 {
    public static BitmapShader q;
    public App a;
    public ut1 b;
    public zp2 c;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public Paint m;
    public Paint n;
    public int o;
    public boolean p;
    public float d = 2.25f;
    public Path e = new Path();
    public Paint l = new Paint(1);

    public vt1(App app, ut1 ut1Var, zp2 zp2Var) {
        this.o = 0;
        this.a = app;
        this.b = ut1Var;
        this.c = zp2Var;
        Paint paint = new Paint(1);
        this.m = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.m.setStrokeWidth(this.d * 3.0f);
        this.m.setColor(-15658735);
        Paint paint2 = new Paint();
        this.n = paint2;
        paint2.setStyle(Paint.Style.FILL);
        Bitmap bitmapT = n23.t("pou/dirt.png");
        if (bitmapT != null) {
            if (q == null) {
                Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                q = new BitmapShader(bitmapT, tileMode, tileMode);
            }
            this.n.setShader(q);
        } else {
            this.n.setColor(0);
        }
        if (zp2Var.t) {
            this.o = 255;
        }
    }

    public void a(Canvas canvas) {
        m(canvas);
        canvas.drawPath(this.e, this.l);
        canvas.drawPath(this.e, this.m);
        if (this.o > 0) {
            canvas.drawPath(this.e, this.n);
        }
    }

    public float c() {
        return ((ut1.t() * this.c.j) + 2.0f) * this.d;
    }

    public float d() {
        float fW = ut1.w();
        zp2 zp2Var = this.c;
        return ((fW * zp2Var.j) + ((float) zp2Var.l)) * this.d;
    }

    public float e() {
        float f = -ut1.w();
        zp2 zp2Var = this.c;
        return ((f * zp2Var.j) - ((float) zp2Var.l)) * this.d;
    }

    public float f() {
        return (((-ut1.t()) * this.c.j) - 2.0f) * this.d;
    }

    public boolean g(g33 g33Var) {
        int i = this.o;
        if (i > 0) {
            int iMax = Math.max(0, i - 5);
            this.o = iMax;
            this.n.setAlpha(iMax);
            if (this.o == 0) {
                this.c.r(g33Var);
                return true;
            }
        }
        return false;
    }

    public boolean h(g33 g33Var) {
        int i = this.o;
        if (i > 0) {
            int iMax = Math.max(0, i - 1);
            this.o = iMax;
            this.n.setAlpha(iMax);
            if (this.o == 0) {
                this.c.s(g33Var);
                return true;
            }
        }
        return false;
    }

    public void i(int i) {
        this.l.setColor(i);
    }

    public void j(float f) {
        float f2 = f * this.d;
        float fT = ut1.t() * f2;
        this.h = fT;
        this.f = fT;
        this.g = -fT;
        float fU = ut1.u() * f2;
        this.i = fU;
        this.j = -fU;
        this.k = (-ut1.v()) * f2;
    }

    public void k(int i) {
        this.m.setColor(i);
    }

    public void l(double d) {
        int i;
        if (!this.p || (i = this.o) >= 255) {
            return;
        }
        Paint paint = this.n;
        int i2 = i + 1;
        this.o = i2;
        paint.setAlpha(i2);
    }

    public void m(Canvas canvas) {
        this.e.reset();
        this.e.moveTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.f);
        this.e.quadTo((this.j - this.b.z) - (((float) this.c.l) * this.d), this.f, this.g, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        Path path = this.e;
        ut1 ut1Var = this.b;
        path.quadTo(ut1Var.a0, this.k + ut1Var.b0, this.h, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        Path path2 = this.e;
        float f = this.i + this.b.z + (((float) this.c.l) * this.d);
        float f2 = this.f;
        path2.quadTo(f, f2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f2);
    }

    public void b(Canvas canvas) {
    }
}
