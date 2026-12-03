package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class sn0 extends q71 {
    public Paint[] p;
    public float q;
    public float r;
    public float s;
    public int t;

    public sn0(fn1 fn1Var) {
        super(fn1Var, 440, 100, App.X1(xz1.z1), null, true);
        this.t = 9;
        this.p = new Paint[9];
        for (int i = 0; i < this.t; i++) {
            this.p[i] = new Paint();
        }
        float f = this.h;
        float f2 = this.e;
        this.q = f - (69.0f * f2);
        this.r = 23.0f * f2;
        this.s = f2 * 18.0f;
        h();
    }

    @Override // defpackage.q71, defpackage.l60
    public void a(Canvas canvas) {
        super.a(canvas);
        int i = 0;
        float f = this.q;
        float f2 = this.r;
        while (i < this.t) {
            float f3 = this.s;
            Canvas canvas2 = canvas;
            canvas2.drawRect(f, f2, f + f3, f2 + f3, this.p[i]);
            if (i == 2 || i == 5) {
                float f4 = this.q;
                f2 += this.s;
                f = f4;
            } else {
                f += this.s;
            }
            i++;
            canvas = canvas2;
        }
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        g33 g33Var = this.d;
        g33Var.I(new tn0(this.b, this.c, g33Var, this.a));
    }

    public final void h() {
        int[] iArrA = rn0.a(this.b.v);
        for (int i = 0; i < this.t; i++) {
            this.p[i].setColor(iArrA[i] - 16777216);
        }
    }
}
