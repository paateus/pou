package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class z11 extends ez2 {
    public ez2 K;
    public boolean L;
    public double M;

    public z11(Bitmap bitmap, Bitmap bitmap2) {
        super(bitmap);
        ez2 ez2Var = new ez2(bitmap2);
        this.K = ez2Var;
        ez2Var.x(6.75f, 369.0f);
    }

    public void I() {
        this.L = false;
    }

    public void J(double d) {
        this.M = d;
        this.L = true;
    }

    public void K(double d) {
        if (!this.L || d <= this.M) {
            return;
        }
        this.L = false;
    }

    @Override // defpackage.ez2
    public void h(Canvas canvas) {
        if (this.L) {
            this.K.f(canvas);
        }
        super.h(canvas);
    }
}
