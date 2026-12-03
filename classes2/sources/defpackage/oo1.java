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
public class oo1 extends vt1 {
    public Paint r;
    public Paint s;
    public Paint t;
    public RectF u;
    public ez2 v;
    public ez2 w;
    public Path x;

    public oo1(App app, ut1 ut1Var, zp2 zp2Var, int i) {
        super(app, ut1Var, zp2Var);
        super.i(i);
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
        float fT = ut1.t() * this.d;
        float fU = (ut1.u() + ut1.m() + 100) * this.d;
        float f2 = fT * (-0.3f);
        float f3 = fT * 0.4f;
        Path path = new Path();
        this.x = path;
        path.moveTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, fT);
        float f4 = -fU;
        this.x.lineTo(f4, fT);
        this.x.lineTo(f4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        float f5 = -fT;
        this.x.lineTo(f5, f2);
        this.x.cubicTo(f5, f3, fT, f3, fT, f2);
        this.x.lineTo(fU, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.x.lineTo(fU, fT);
        this.x.close();
        Paint paint2 = new Paint(1);
        this.t = paint2;
        paint2.setColor(-16777216);
        Bitmap bitmapT = n23.t("outfits/panda/ear.png");
        ez2 ez2Var = new ez2(bitmapT);
        this.w = ez2Var;
        float f6 = this.d;
        ez2Var.x(45.0f * f6, f6 * (-175.0f));
        this.w.o();
        ez2 ez2Var2 = new ez2(bitmapT);
        this.v = ez2Var2;
        ez2Var2.z(-1.0f, 1.0f);
        ez2 ez2Var3 = this.v;
        ez2 ez2Var4 = this.w;
        ez2Var3.x((-ez2Var4.k) - ez2Var3.e, ez2Var4.l);
        this.v.o();
    }

    @Override // defpackage.vt1
    public void a(Canvas canvas) {
        canvas.save();
        ut1 ut1Var = this.b;
        canvas.translate(ut1Var.a0 * 0.4f, ut1Var.b0 * 0.4f);
        this.v.f(canvas);
        this.w.f(canvas);
        canvas.restore();
        m(canvas);
        canvas.drawPath(this.e, this.l);
        canvas.save();
        canvas.clipPath(this.e);
        canvas.drawPath(this.x, this.t);
        canvas.restore();
        canvas.drawPath(this.e, this.m);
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
    public float f() {
        return Math.min(super.f(), this.v.l);
    }

    @Override // defpackage.vt1
    public void i(int i) {
        this.r.setColor(i);
    }
}
