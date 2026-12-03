package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class on2 extends ez2 {
    public ez2 K;
    public ez2 L;
    public boolean M;
    public boolean N;
    public int O;
    public int P;
    public int Q;
    public int R;

    public on2(Bitmap bitmap, Bitmap bitmap2) {
        super(null);
        this.K = new ez2(bitmap);
        this.L = new ez2(bitmap2);
    }

    public void I(boolean z) {
        this.N = z;
        if (z) {
            ez2 ez2Var = this.L;
            ez2Var.x(this.g - ez2Var.g, (-11.25f) - ez2Var.f);
        }
    }

    public void J(boolean z) {
        this.M = z;
        if (z) {
            ez2 ez2Var = this.K;
            ez2Var.x(this.g - ez2Var.g, (-11.25f) - ez2Var.f);
        }
    }

    @Override // defpackage.ez2
    public void f(Canvas canvas) {
        super.f(canvas);
        if (this.M) {
            canvas.save();
            canvas.translate(this.k, this.l);
            this.K.f(canvas);
            canvas.restore();
            return;
        }
        if (this.N) {
            canvas.save();
            canvas.translate(this.k, this.l);
            this.L.f(canvas);
            canvas.restore();
        }
    }
}
