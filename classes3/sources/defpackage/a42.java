package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class a42 extends l60 {
    public x32 j;
    public Paint k;
    public ez2 l;
    public dz2 m;
    public dz2 n;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements ll2 {
        public a() {
        }

        @Override // defpackage.ll2
        public void a() {
            a42.this.h();
        }
    }

    public a42(fn1 fn1Var, x32 x32Var) {
        super(fn1Var, 215.0f, 100.0f);
        this.j = x32Var;
        Paint paint = new Paint();
        this.k = paint;
        paint.setColor(mw.c(x32Var.n()));
        dz2 dz2Var = new dz2(((j60) fn1Var).a.b2(mw.f(x32Var.n())), 30.0f, -1, 5.0f, -16777216, this.b.z);
        this.m = dz2Var;
        float f = this.e;
        dz2Var.l(f * 10.0f, (this.i / 2.0f) - (f * 10.0f));
        h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        String strX1;
        if (this.j.i() > 0 || this.j.e.d() == 0) {
            this.l = new ez2(dl2.q());
            this.n = new dz2(App.X1(xz1.X3), 25.0f, -1, 4.0f, -16777216, this.b.z);
        } else {
            x32 x32Var = this.j;
            if (x32Var.k) {
                this.l = new ez2(dl2.h());
                if (this.j.f.d() > zp2.w0.d()) {
                    strX1 = App.X1(xz1.U5);
                } else {
                    strX1 = App.X1(xz1.Q2) + " " + this.j.f.d();
                }
                this.n = new dz2(strX1, 25.0f, -1, 4.0f, -16777216, this.b.z);
            } else if (x32Var.e.d() > 0) {
                this.l = new ez2(dl2.d());
                this.n = new dz2(this.j.e.d() + "", 25.0f, -1, 4.0f, -16777216, this.b.z);
            } else {
                this.l = new ez2(dl2.c());
                this.n = new dz2(this.j.m, 25.0f, -1, 4.0f, -16777216, this.b.z);
            }
        }
        ez2 ez2Var = this.l;
        dz2 dz2Var = this.m;
        ez2Var.x(dz2Var.b, dz2Var.c + (this.e * 20.0f));
        dz2 dz2Var2 = this.n;
        ez2 ez2Var2 = this.l;
        float f = ez2Var2.k + ez2Var2.e;
        float f2 = this.e;
        dz2Var2.l(f + (5.0f * f2), (ez2Var2.l + ez2Var2.f) - (f2 * 2.0f));
    }

    @Override // defpackage.l60
    public void a(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, this.h, this.i, this.k);
        this.m.c(canvas);
        this.l.f(canvas);
        this.n.c(canvas);
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        x32 x32Var = this.j;
        boolean z = x32Var.k;
        zn1 zn1Var = this.d;
        if (z) {
            zn1Var.I(new c01(this.b, this.c, zn1Var, this.a, new ml2(x32Var, new a())));
        } else {
            zn1Var.I(new b42(this.b, this.c, zn1Var, this.a, x32Var));
        }
    }

    public void g() {
        Bitmap bitmapK;
        if (!this.j.q() || (bitmapK = this.j.k(this.b)) == null) {
            return;
        }
        Paint paint = this.k;
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        paint.setShader(new BitmapShader(bitmapK, tileMode, tileMode));
    }

    @Override // defpackage.l60
    public void e(double d) {
    }
}
