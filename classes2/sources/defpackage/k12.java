package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class k12 extends vt1 {
    public ez2 A;
    public Paint r;
    public Paint s;
    public Paint t;
    public RectF u;
    public float v;
    public ez2 w;
    public ez2 x;
    public ez2 y;
    public ez2 z;

    public k12(App app, ut1 ut1Var, zp2 zp2Var) {
        super(app, ut1Var, zp2Var);
        super.i(-3381760);
        super.k(-11786752);
        float fI = ut1.i() * 2.3f * this.d;
        float fJ = ut1.j() * 1.1f * this.d;
        float f = (-ut1.k()) * this.d;
        this.u = new RectF(-fI, f - fJ, fI, f + fJ);
        this.r = new Paint(1);
        Paint paint = new Paint(1);
        this.s = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.s.setStrokeWidth(this.d * 2.0f);
        this.s.setColor(-11786752);
        ez2 ez2Var = new ez2(n23.t("outfits/reindeer/nose.png"));
        this.A = ez2Var;
        float f2 = this.d;
        ez2Var.x((-11.0f) * f2, f2 * (-50.0f));
        this.A.o();
        Paint paint2 = new Paint(1);
        this.t = paint2;
        paint2.setColor(-146038);
        this.v = this.d * 70.0f;
        Bitmap bitmapT = n23.t("outfits/reindeer/ear.png");
        ez2 ez2Var2 = new ez2(bitmapT);
        this.x = ez2Var2;
        float f3 = this.d;
        ez2Var2.x(60.0f * f3, f3 * (-150.0f));
        this.x.o();
        ez2 ez2Var3 = new ez2(bitmapT);
        this.w = ez2Var3;
        ez2Var3.z(-1.0f, 1.0f);
        ez2 ez2Var4 = this.w;
        ez2 ez2Var5 = this.x;
        ez2Var4.x((-ez2Var5.k) - ez2Var4.e, ez2Var5.l);
        this.w.o();
        Bitmap bitmapT2 = n23.t("outfits/reindeer/horn.png");
        ez2 ez2Var6 = new ez2(bitmapT2);
        this.z = ez2Var6;
        float f4 = this.d;
        ez2Var6.x(30.0f * f4, f4 * (-225.0f));
        this.z.o();
        ez2 ez2Var7 = new ez2(bitmapT2);
        this.y = ez2Var7;
        ez2Var7.z(-1.0f, 1.0f);
        ez2 ez2Var8 = this.y;
        ez2 ez2Var9 = this.z;
        ez2Var8.x((-ez2Var9.k) - ez2Var8.e, ez2Var9.l);
        this.y.o();
    }

    @Override // defpackage.vt1
    public void a(Canvas canvas) {
        canvas.save();
        ut1 ut1Var = this.b;
        canvas.translate(ut1Var.a0 * 0.4f, ut1Var.b0 * 0.4f);
        this.w.f(canvas);
        this.x.f(canvas);
        this.y.f(canvas);
        this.z.f(canvas);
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
        this.A.f(canvas);
        canvas.restore();
        if (this.o > 0) {
            canvas.drawPath(this.e, this.n);
        }
    }

    @Override // defpackage.vt1
    public float f() {
        return Math.min(super.f(), this.y.l);
    }

    @Override // defpackage.vt1
    public void i(int i) {
        this.r.setColor(i);
    }
}
