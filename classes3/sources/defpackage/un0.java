package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class un0 extends l60 {
    public int j;
    public int k;
    public Paint[] l;
    public float m;

    public un0(fn1 fn1Var, int i) {
        super(fn1Var, 440.0f, 100.0f);
        this.j = i;
        this.k = 8;
        int[] iArrA = rn0.a(i);
        this.l = new Paint[this.k];
        int i2 = 0;
        while (true) {
            int i3 = this.k;
            if (i2 >= i3) {
                this.m = this.h / i3;
                return;
            }
            Paint paint = new Paint();
            paint.setColor(iArrA[i2] - 16777216);
            this.l[i2] = paint;
            i2++;
        }
    }

    @Override // defpackage.l60
    public void a(Canvas canvas) {
        for (int i = 0; i < this.k; i++) {
            float f = i;
            float f2 = this.m;
            canvas.drawRect(f * f2, 0.0f, (f * f2) + f2, this.i, this.l[i]);
        }
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        App app = this.b;
        app.m.d(ap2.B);
        app.v = this.j;
        m32 m32Var = rn0.a;
        if (m32Var != null) {
            m32Var.q0();
        }
        ak2 ak2Var = ((j60) this.a).f;
        g33 g33Var = this.d;
        if (ak2Var == null) {
            g33Var.j();
            return;
        }
        g33Var.I(ak2Var);
        if (ak2Var instanceof ak2) {
            ak2Var.W();
        }
    }

    @Override // defpackage.l60
    public void e(double d) {
    }
}
