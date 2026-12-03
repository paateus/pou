package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class cs1 extends vt1 {
    public ez2 r;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements bm {
        public final /* synthetic */ float a;
        public final /* synthetic */ Path b;
        public final /* synthetic */ Paint c;
        public final /* synthetic */ Path d;
        public final /* synthetic */ Paint e;
        public final /* synthetic */ int f;
        public final /* synthetic */ int g;
        public final /* synthetic */ int h;
        public final /* synthetic */ App i;
        public final /* synthetic */ cs1 j;

        public a(cs1 cs1Var, float f, Path path, Paint paint, Path path2, Paint paint2, int i, int i2, int i3, App app) {
            this.a = f;
            this.b = path;
            this.c = paint;
            this.d = path2;
            this.e = paint2;
            this.f = i;
            this.g = i2;
            this.h = i3;
            this.i = app;
            this.j = cs1Var;
        }

        @Override // defpackage.bm
        public void a(Canvas canvas) {
            canvas.translate(this.a, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            canvas.drawPath(this.b, this.c);
            canvas.translate(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.j.d * 5.0f);
            canvas.drawPath(this.d, this.e);
            if (this.f > 0) {
                dz2 dz2Var = new dz2("" + this.f, 60.0f, this.g, 1.0f, this.h, this.i.z);
                dz2Var.h(Paint.Align.CENTER);
                dz2Var.l(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.j.d * 120.0f);
                dz2Var.c(canvas);
            }
        }
    }

    public cs1(App app, ut1 ut1Var, zp2 zp2Var, int i, int i2, int i3) {
        super(app, ut1Var, zp2Var);
        String str = i + "_" + i2 + " " + i3;
        Bitmap bitmapW1 = App.W1("outfits/jersey/plain", str);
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
            float f12 = f2 * 2.0f;
            bitmapW1 = n23.j((int) f12, (int) fT, new a(this, f12 / 2.0f, path, paint, path2, paint2, i3, iC2, iC, app));
            App.C3(bitmapW1, "outfits/jersey/plain", str);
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
