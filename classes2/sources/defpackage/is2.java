package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class is2 extends vt1 {
    public ez2 r;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements bm {
        public final /* synthetic */ float a;
        public final /* synthetic */ Path b;
        public final /* synthetic */ Paint c;
        public final /* synthetic */ Path d;
        public final /* synthetic */ Paint e;
        public final /* synthetic */ float f;
        public final /* synthetic */ Bitmap g;
        public final /* synthetic */ int h;
        public final /* synthetic */ int i;
        public final /* synthetic */ int j;
        public final /* synthetic */ is2 k;

        public a(is2 is2Var, float f, Path path, Paint paint, Path path2, Paint paint2, float f2, Bitmap bitmap, int i, int i2, int i3) {
            this.a = f;
            this.b = path;
            this.c = paint;
            this.d = path2;
            this.e = paint2;
            this.f = f2;
            this.g = bitmap;
            this.h = i;
            this.i = i2;
            this.j = i3;
            this.k = is2Var;
        }

        @Override // defpackage.bm
        public void a(Canvas canvas) {
            canvas.translate(this.a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            canvas.drawPath(this.b, this.c);
            canvas.translate(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.k.d * 5.0f);
            canvas.drawPath(this.d, this.e);
            canvas.translate(-this.f, this.k.d * 12.0f);
            new ez2(this.g).f(canvas);
            canvas.translate(this.f, this.k.d * (-12.0f));
            if (this.h > 0) {
                dz2 dz2Var = new dz2("" + this.h, 54.0f, this.i, 1.0f, this.j, this.k.a.z, this.k.d * 60.0f);
                dz2Var.h(Paint.Align.CENTER);
                dz2Var.l(this.k.d * (-120.0f), this.k.d * 85.0f);
                dz2Var.c(canvas);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x012e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public is2(App app, ut1 ut1Var, zp2 zp2Var, int i, int i2, int i3) {
        Bitmap bitmap;
        Bitmap bitmapA;
        super(app, ut1Var, zp2Var);
        String str = i + "_" + i2 + "_" + i3;
        Bitmap bitmapW1 = App.W1("outfits/jersey/stripes", str);
        if (bitmapW1 == null) {
            int iC = mw.c(i);
            float fT = ut1.t() * this.d;
            float fU = ut1.u() + ut1.m();
            float f = this.d;
            float f2 = fU * f;
            float f3 = f * 28.0f;
            float f4 = 0.211f * fT;
            float f5 = 0.37f * fT;
            float f6 = 0.8f * fT;
            float f7 = 0.9f * f4;
            Path path = new Path();
            path.moveTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, fT);
            float f8 = -f2;
            path.lineTo(f8, fT);
            path.lineTo(f8, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            float f9 = -fT;
            path.lineTo(f9, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            float f10 = -f6;
            float f11 = -f3;
            path.quadTo(f10, f7, f11, (this.d * 2.0f) + f4);
            path.lineTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f5);
            path.lineTo(f3, (this.d * 2.0f) + f4);
            path.quadTo(f6, f7, fT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            path.lineTo(f2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            path.lineTo(f2, fT);
            path.close();
            Paint paint = new Paint(1);
            paint.setColor(iC);
            int iC2 = mw.c(i2);
            Path path2 = new Path();
            path2.moveTo(f9, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            path2.quadTo(f10, f7, f11, f4);
            path2.lineTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f5);
            path2.lineTo(f3, f4);
            path2.quadTo(f6, f7, fT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            Paint paint2 = new Paint(1);
            paint2.setColor(iC2);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeWidth(this.d * 10.0f);
            paint2.setStrokeCap(Paint.Cap.SQUARE);
            if (i2 == 6) {
                bitmapA = n23.t("outfits/jersey/stripes.png");
            } else {
                String str2 = "stripes" + i2;
                Bitmap bitmapW12 = App.W1("outfits/jersey/stripes", str2);
                if (bitmapW12 == null) {
                    bitmapA = mw.a(n23.t("outfits/jersey/stripes.png"), i2);
                    App.C3(bitmapA, "outfits/jersey/stripes", str2);
                } else {
                    bitmap = bitmapW12;
                    if (bitmap == null) {
                        float f12 = f2 * 2.0f;
                        bitmapW1 = n23.j((int) f12, bitmap.getHeight(), new a(this, f12 / 2.0f, path, paint, path2, paint2, bitmap.getWidth() / 2, bitmap, i3, iC, iC2));
                    } else {
                        bitmapW1 = bitmapW1;
                    }
                    App.C3(bitmapW1, "outfits/jersey/stripes", str);
                }
            }
            bitmap = bitmapA;
            if (bitmap == null) {
            }
            App.C3(bitmapW1, "outfits/jersey/stripes", str);
        }
        ez2 ez2Var = new ez2(bitmapW1);
        this.r = ez2Var;
        ez2Var.k = -ez2Var.g;
        ez2Var.j = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        ez2Var.o();
    }

    @Override // defpackage.vt1
    public void a(Canvas canvas) {
        m(canvas);
        canvas.drawPath(this.e, this.l);
        canvas.save();
        canvas.clipPath(this.e);
        this.r.f(canvas);
        canvas.restore();
        canvas.drawPath(this.e, this.m);
        if (this.o > 0) {
            canvas.drawPath(this.e, this.n);
        }
    }

    @Override // defpackage.vt1
    public void j(float f) {
        super.j(f);
        this.r.z(f, f);
    }
}
