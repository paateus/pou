package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class xs2 extends vt1 {
    public Paint r;
    public Paint s;
    public RectF t;
    public ez2 u;
    public ez2 v;
    public ez2 w;
    public ez2 x;
    public ez2 y;

    public xs2(App app, ut1 ut1Var, zp2 zp2Var, int i, int i2, int i3) {
        Bitmap bitmapB;
        Bitmap bitmapB2;
        Bitmap bitmapB3;
        Bitmap bitmapB4;
        super(app, ut1Var, zp2Var);
        int i4 = i == 0 ? 1 : i;
        super.i(mw.c(i4));
        int i5 = i2 == 0 ? 1 : i2;
        int iC = mw.c(i5);
        float fI = ut1.i() * 2.3f * this.d;
        float fJ = ut1.j() * 1.1f * this.d;
        float f = (-ut1.k()) * this.d;
        this.t = new RectF(-fI, f - fJ, fI, f + fJ);
        this.r = new Paint(1);
        Paint paint = new Paint(1);
        this.s = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.s.setStrokeWidth(this.d * 2.0f);
        this.s.setColor(-15658735);
        if (i5 == 6) {
            bitmapB = n23.t("outfits/superhero/fc.png");
        } else {
            String str = "" + i5;
            Bitmap bitmapW1 = App.W1("outfits/superhero/fc", str);
            if (bitmapW1 == null) {
                bitmapB = mw.b(n23.t("outfits/superhero/fc.png"), i5, true);
                App.C3(bitmapB, "outfits/superhero/fc", str);
            } else {
                bitmapB = bitmapW1;
            }
        }
        ez2 ez2VarO = new ez2(bitmapB).o();
        this.v = ez2VarO;
        float f2 = this.d;
        ez2VarO.x(115.0f * f2, f2 * (-50.0f));
        ez2 ez2VarO2 = new ez2(bitmapB).o();
        this.u = ez2VarO2;
        ez2VarO2.z(-1.0f, 1.0f);
        ez2 ez2Var = this.u;
        ez2 ez2Var2 = this.v;
        ez2Var.x((-ez2Var2.k) - ez2Var.e, ez2Var2.l);
        if (i5 == 6) {
            bitmapB2 = n23.t("outfits/superhero/bc.png");
        } else {
            String str2 = "" + i5;
            Bitmap bitmapW12 = App.W1("outfits/superhero/bc", str2);
            if (bitmapW12 == null) {
                bitmapB2 = mw.b(n23.t("outfits/superhero/bc.png"), i5, true);
                App.C3(bitmapB2, "outfits/superhero/bc", str2);
            } else {
                bitmapB2 = bitmapW12;
            }
        }
        ez2 ez2VarO3 = new ez2(bitmapB2).o();
        this.x = ez2VarO3;
        float f3 = this.d;
        ez2VarO3.x(120.0f * f3, f3 * (-25.0f));
        ez2 ez2VarO4 = new ez2(bitmapB2).o();
        this.w = ez2VarO4;
        ez2VarO4.z(-1.0f, 1.0f);
        ez2 ez2Var3 = this.w;
        ez2 ez2Var4 = this.x;
        ez2Var3.x((-ez2Var4.k) - ez2Var3.e, ez2Var4.l);
        String str3 = i4 + "_" + i5 + "_" + i3;
        Bitmap bitmapW13 = App.W1("outfits/superhero", str3);
        if (bitmapW13 == null) {
            float fT = ut1.t() * this.d;
            float f4 = (-0.3f) * fT;
            float f5 = 0.7f * fT;
            float f6 = fT * 1.05f;
            float f7 = 1.35f * fT;
            float f8 = 1.6f * fT;
            Path path = new Path();
            float f9 = -f8;
            path.moveTo(f9, f4);
            path.cubicTo(f9, f6, f8, f6, f8, f4);
            path.lineTo(f7, f4);
            float f10 = -f7;
            path.cubicTo(f7, f5, f10, f5, f10, f4);
            path.close();
            Paint paint2 = new Paint(1);
            paint2.setColor(iC);
            if (i4 == 6) {
                bitmapB3 = n23.t("outfits/superhero/bf.png");
            } else {
                String str4 = "" + i4;
                Bitmap bitmapW14 = App.W1("outfits/superhero", str3);
                if (bitmapW14 == null) {
                    bitmapB3 = mw.b(n23.t("outfits/superhero/bf.png"), i4, true);
                    App.C3(bitmapB3, "outfits/superhero/bf", str4);
                } else {
                    bitmapB3 = bitmapW14;
                }
            }
            float f11 = 85.0f * this.d;
            ez2 ez2Var5 = new ez2(bitmapB3);
            ez2Var5.s(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f11);
            if (i5 == 6) {
                bitmapB4 = n23.t("outfits/superhero/bo.png");
            } else {
                String str5 = "" + i4;
                Bitmap bitmapW15 = App.W1("outfits/superhero", str3);
                if (bitmapW15 == null) {
                    bitmapB4 = mw.b(n23.t("outfits/superhero/bo.png"), i5, true);
                    App.C3(bitmapB4, "outfits/superhero/bo", str5);
                } else {
                    bitmapB4 = bitmapW15;
                }
            }
            ez2 ez2Var6 = new ez2(bitmapB4);
            ez2Var6.s(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f11);
            dz2 dz2Var = new dz2(w81.a(i3) + "", 58.0f, iC, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0, app.z);
            dz2Var.h(Paint.Align.CENTER);
            dz2Var.l(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f11 + (this.d * 20.0f));
            float fU = ((float) (ut1.u() + ut1.m())) * this.d * 2.0f;
            float f12 = fU / 2.0f;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((int) fU, (int) fT, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.translate(f12, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            canvas.drawPath(path, paint2);
            ez2Var5.f(canvas);
            ez2Var6.f(canvas);
            dz2Var.c(canvas);
            App.C3(bitmapCreateBitmap, "outfits/superhero", str3);
            bitmapW13 = bitmapCreateBitmap;
        }
        ez2 ez2VarO5 = new ez2(bitmapW13).o();
        this.y = ez2VarO5;
        ez2VarO5.k = -ez2VarO5.g;
    }

    @Override // defpackage.vt1
    public void a(Canvas canvas) {
        this.w.f(canvas);
        this.x.f(canvas);
        m(canvas);
        canvas.drawPath(this.e, this.l);
        canvas.save();
        canvas.clipPath(this.e);
        this.y.f(canvas);
        canvas.restore();
        canvas.drawPath(this.e, this.m);
        this.u.f(canvas);
        this.v.f(canvas);
        canvas.save();
        ut1 ut1Var = this.b;
        canvas.translate(ut1Var.a0, ut1Var.b0);
        canvas.drawOval(this.t, this.r);
        canvas.drawOval(this.t, this.s);
        canvas.restore();
        if (this.o > 0) {
            canvas.drawPath(this.e, this.n);
        }
    }

    @Override // defpackage.vt1
    public float d() {
        float fD = super.d();
        ez2 ez2Var = this.x;
        return Math.max(fD, ez2Var.k + ez2Var.e);
    }

    @Override // defpackage.vt1
    public float e() {
        return Math.max(super.e(), this.w.k);
    }

    @Override // defpackage.vt1
    public void i(int i) {
        this.r.setColor(i);
    }
}
