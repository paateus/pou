package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class bp1 extends vt1 {
    public Paint r;
    public Paint s;
    public Paint t;
    public RectF u;
    public float v;
    public ez2 w;
    public ez2 x;
    public ez2 y;

    public bp1(App app, ut1 ut1Var, zp2 zp2Var, int i) {
        Bitmap bitmapT;
        super(app, ut1Var, zp2Var);
        i = i == 0 ? 1 : i;
        int iC = mw.c(i);
        super.i(iC);
        super.k(n23.n(iC, 0.5f));
        float fI = ut1.i() * 2.3f * this.d;
        float fJ = ut1.j() * 1.1f * this.d;
        float f = (-ut1.k()) * this.d;
        this.u = new RectF(-fI, f - fJ, fI, f + fJ);
        this.r = new Paint(1);
        Paint paint = new Paint(1);
        this.s = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.s.setStrokeWidth(this.d * 2.0f);
        this.s.setColor(-15658735);
        if (i == 6) {
            bitmapT = n23.t("outfits/penguin/wing.png");
        } else {
            String str = "" + i;
            Bitmap bitmapW1 = App.W1("outfits/penguin/wing", str);
            if (bitmapW1 == null) {
                Bitmap bitmapB = mw.b(n23.t("outfits/penguin/wing.png"), i, true);
                App.C3(bitmapB, "outfits/penguin/wing", str);
                bitmapT = bitmapB;
            } else {
                bitmapT = bitmapW1;
            }
        }
        ez2 ez2Var = new ez2(bitmapT);
        this.x = ez2Var;
        float f2 = this.d;
        ez2Var.x(102.0f * f2, f2 * (-65.0f));
        this.x.o();
        ez2 ez2Var2 = new ez2(bitmapT);
        this.w = ez2Var2;
        ez2Var2.z(-1.0f, 1.0f);
        ez2 ez2Var3 = this.w;
        ez2 ez2Var4 = this.x;
        ez2Var3.x((-ez2Var4.k) - ez2Var3.e, ez2Var4.l);
        this.w.o();
        Paint paint2 = new Paint(1);
        this.t = paint2;
        paint2.setColor(-1);
        this.v = this.d * 70.0f;
        ez2 ez2Var5 = new ez2(n23.t("outfits/penguin/face.png"));
        this.y = ez2Var5;
        ez2Var5.s(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.d * (-116.0f));
    }

    @Override // defpackage.vt1
    public void a(Canvas canvas) {
        canvas.save();
        ut1 ut1Var = this.b;
        canvas.translate(ut1Var.a0 * 0.3f, ut1Var.b0 * 0.3f);
        this.w.f(canvas);
        this.x.f(canvas);
        canvas.restore();
        m(canvas);
        canvas.drawPath(this.e, this.l);
        canvas.drawPath(this.e, this.m);
        canvas.save();
        canvas.scale(0.75f, 0.6f);
        canvas.translate(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.v);
        canvas.drawPath(this.e, this.t);
        canvas.restore();
        canvas.save();
        ut1 ut1Var2 = this.b;
        canvas.translate(ut1Var2.a0, ut1Var2.b0);
        canvas.drawOval(this.u, this.r);
        canvas.drawOval(this.u, this.s);
        canvas.restore();
        if (this.o > 0) {
            canvas.drawPath(this.e, this.n);
        }
    }

    @Override // defpackage.vt1
    public void b(Canvas canvas) {
        this.y.f(canvas);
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
