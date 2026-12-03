package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class vl extends vt1 {
    public Paint r;
    public Paint s;
    public Paint t;
    public RectF u;
    public ez2 v;
    public ez2 w;
    public ez2 x;
    public ez2 y;
    public Path z;

    public vl(App app, ut1 ut1Var, zp2 zp2Var, boolean z) {
        super(app, ut1Var, zp2Var);
        super.i(z ? -256 : -16777216);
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
        float f2 = fT * (-0.3f);
        float f3 = 0.4f * fT;
        float f4 = 0.67f * fT;
        float f5 = 0.94f * fT;
        float f6 = fT * 1.21f;
        float f7 = fT + (0.2f * fT);
        float f8 = fT + f3;
        float f9 = fT + (0.6f * fT);
        Path path = new Path();
        this.z = path;
        float f10 = -f9;
        path.moveTo(f10, f2);
        this.z.cubicTo(f10, f6, f9, f6, f9, f2);
        this.z.lineTo(f8, f2);
        float f11 = -f8;
        this.z.cubicTo(f8, f5, f11, f5, f11, f2);
        this.z.close();
        float f12 = -f7;
        this.z.moveTo(f12, f2);
        this.z.cubicTo(f12, f4, f7, f4, f7, f2);
        this.z.lineTo(fT, f2);
        float f13 = -fT;
        this.z.cubicTo(fT, f3, f13, f3, f13, f2);
        this.z.close();
        Paint paint2 = new Paint(1);
        this.t = paint2;
        paint2.setColor(z ? -16777216 : -256);
        Bitmap bitmapT = n23.t("outfits/bee/antenna.png");
        ez2 ez2Var = new ez2(bitmapT);
        this.w = ez2Var;
        float f14 = this.d;
        ez2Var.x(15.0f * f14, f14 * (-200.0f));
        this.w.o();
        ez2 ez2Var2 = new ez2(bitmapT);
        this.v = ez2Var2;
        ez2Var2.z(-1.0f, 1.0f);
        ez2 ez2Var3 = this.v;
        ez2 ez2Var4 = this.w;
        ez2Var3.x((-ez2Var4.k) - ez2Var3.e, ez2Var4.l);
        this.v.o();
        Bitmap bitmapT2 = n23.t("outfits/bee/wing.png");
        ez2 ez2Var5 = new ez2(bitmapT2);
        this.y = ez2Var5;
        float f15 = this.d;
        ez2Var5.x(70.0f * f15, f15 * (-150.0f));
        this.y.o();
        ez2 ez2Var6 = new ez2(bitmapT2);
        this.x = ez2Var6;
        ez2Var6.z(-1.0f, 1.0f);
        ez2 ez2Var7 = this.x;
        ez2 ez2Var8 = this.y;
        ez2Var7.x((-ez2Var8.k) - ez2Var7.e, ez2Var8.l);
        this.x.o();
    }

    @Override // defpackage.vt1
    public void a(Canvas canvas) {
        canvas.save();
        ut1 ut1Var = this.b;
        canvas.translate(ut1Var.a0 * 0.4f, ut1Var.b0 * 0.4f);
        this.v.f(canvas);
        this.w.f(canvas);
        canvas.restore();
        canvas.save();
        ut1 ut1Var2 = this.b;
        canvas.translate(ut1Var2.a0 * 0.3f, ut1Var2.b0 * 0.3f);
        this.x.f(canvas);
        this.y.f(canvas);
        canvas.restore();
        m(canvas);
        canvas.drawPath(this.e, this.l);
        canvas.save();
        canvas.clipPath(this.e);
        canvas.drawPath(this.z, this.t);
        canvas.restore();
        canvas.drawPath(this.e, this.m);
        canvas.save();
        ut1 ut1Var3 = this.b;
        canvas.translate(ut1Var3.a0, ut1Var3.b0);
        canvas.drawOval(this.u, this.r);
        canvas.drawOval(this.u, this.s);
        canvas.restore();
        if (this.o > 0) {
            canvas.drawPath(this.e, this.n);
        }
    }

    @Override // defpackage.vt1
    public float d() {
        float fD = super.d();
        ez2 ez2Var = this.y;
        return Math.max(fD, ez2Var.k + ez2Var.e);
    }

    @Override // defpackage.vt1
    public float e() {
        return Math.min(super.e(), this.x.k);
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
