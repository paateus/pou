package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class kk1 extends vt1 {
    public Paint r;
    public Paint s;
    public Path t;
    public ez2 u;
    public boolean v;

    public kk1(App app, ut1 ut1Var, zp2 zp2Var, int i, Bitmap bitmap, boolean z) {
        float f;
        float f2;
        super(app, ut1Var, zp2Var);
        super.i(i);
        this.v = z;
        float fI = ut1.i() * 2.5f * this.d;
        float f3 = -fI;
        float f4 = (-ut1.k()) * this.d;
        float fJ = ut1.j() * 0.8f * this.d;
        if (z) {
            f = f4 - (2.1f * fJ);
            f2 = f4 + fJ;
        } else {
            f = (2.1f * fJ) + f4;
            f2 = f4 - fJ;
        }
        float f5 = f2;
        float f6 = f;
        Path path = new Path();
        this.t = path;
        path.moveTo(fI, f5);
        this.t.lineTo(f3, f5);
        this.t.cubicTo(f3, f6, fI, f6, fI, f5);
        this.r = new Paint(1);
        Paint paint = new Paint(1);
        this.s = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.s.setStrokeWidth(this.d * 2.0f);
        this.s.setColor(-15658735);
        ez2 ez2Var = new ez2(bitmap);
        this.u = ez2Var;
        float f7 = this.d;
        ez2Var.x(30.0f * f7, f7 * (-240.0f));
    }

    @Override // defpackage.vt1
    public void a(Canvas canvas) {
        canvas.save();
        ut1 ut1Var = this.b;
        canvas.translate(ut1Var.a0 * 0.3f, ut1Var.b0 * 0.3f);
        this.u.f(canvas);
        canvas.restore();
        m(canvas);
        canvas.drawPath(this.e, this.l);
        canvas.save();
        if (!this.v) {
            canvas.clipPath(this.e);
        }
        ut1 ut1Var2 = this.b;
        canvas.translate(ut1Var2.a0, ut1Var2.b0);
        canvas.drawPath(this.t, this.r);
        canvas.restore();
        canvas.drawPath(this.e, this.m);
        if (this.o > 0) {
            canvas.drawPath(this.e, this.n);
        }
    }

    @Override // defpackage.vt1
    public float f() {
        return Math.min(super.f(), this.u.l);
    }

    @Override // defpackage.vt1
    public void i(int i) {
        this.r.setColor(i);
    }
}
