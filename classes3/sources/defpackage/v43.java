package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class v43 extends l60 {
    public s43 j;
    public Paint k;
    public Paint l;
    public Matrix m;
    public dz2 n;
    public ez2 o;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements ll2 {
        public a() {
        }

        @Override // defpackage.ll2
        public void a() {
            v43.this.h();
        }
    }

    public v43(t43 t43Var, s43 s43Var) {
        super(t43Var, 440.0f, 100.0f);
        this.j = s43Var;
        this.m = new Matrix();
        Paint paint = new Paint();
        this.k = paint;
        int i = s43Var.o;
        if (i != 0) {
            paint.setColor(i - 16777216);
        } else {
            paint.setColor(-1);
        }
        Paint paint2 = new Paint();
        this.l = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        this.l.setStrokeWidth(this.e);
        this.l.setColor(-16777216);
        h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        String strX1;
        if (this.j.i() > 0 || this.j.e.d() == 0) {
            this.o = new ez2(dl2.q());
            this.n = new dz2(App.X1(xz1.X3), 25.0f, -1, 4.0f, -16777216, this.b.z);
        } else {
            s43 s43Var = this.j;
            if (s43Var.k) {
                this.o = new ez2(dl2.h());
                if (this.j.f.d() > zp2.w0.d()) {
                    strX1 = App.X1(xz1.U5);
                } else {
                    strX1 = App.X1(xz1.Q2) + " " + this.j.f.d();
                }
                this.n = new dz2(strX1, 25.0f, -1, 6.0f, -16777216, this.b.z);
            } else if (s43Var.e.d() > 0) {
                this.o = new ez2(dl2.d());
                this.n = new dz2(this.j.e.d() + "", 25.0f, -1, 6.0f, -16777216, this.b.z);
            } else {
                this.o = new ez2(dl2.c());
                this.n = new dz2(this.j.m, 25.0f, -1, 6.0f, -16777216, this.b.z);
            }
        }
        ez2 ez2Var = this.o;
        float f = this.e;
        ez2Var.x(f * 15.0f, (this.i - (f * 15.0f)) - ez2Var.f);
        dz2 dz2Var = this.n;
        ez2 ez2Var2 = this.o;
        float f2 = ez2Var2.k + ez2Var2.e;
        float f3 = this.e;
        dz2Var.l(f2 + (5.0f * f3), (ez2Var2.l + ez2Var2.f) - (f3 * 3.0f));
    }

    @Override // defpackage.l60
    public void a(Canvas canvas) {
        canvas.drawRect(0.0f, 0.0f, this.h, this.i, this.k);
        canvas.drawRect(0.0f, 0.0f, this.h - 1.0f, this.i - 1.0f, this.l);
        this.o.f(canvas);
        this.n.c(canvas);
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        s43 s43Var = this.j;
        boolean z = s43Var.k;
        g33 g33Var = this.d;
        if (z) {
            g33Var.I(new c01(this.b, this.c, g33Var, this.a, new ml2(s43Var, new a())));
        } else {
            g33Var.I(new w43(this.b, this.c, g33Var, this.a, s43Var));
        }
    }

    public void g() {
        Bitmap bitmapK;
        s43 s43Var = this.j;
        if (s43Var.o != 0 || (bitmapK = s43Var.k(this.b)) == null) {
            return;
        }
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        BitmapShader bitmapShader = new BitmapShader(bitmapK, tileMode, tileMode);
        bitmapShader.setLocalMatrix(this.m);
        this.k.setShader(bitmapShader);
    }

    @Override // defpackage.l60
    public void e(double d) {
    }
}
