package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class b53 extends ez2 {
    public ez2 K;
    public ez2 L;
    public boolean M;
    public boolean N;
    public int O;
    public int P;
    public int Q;

    public b53(gh0 gh0Var, Bitmap bitmap, Bitmap bitmap2, Bitmap bitmap3) {
        super(bitmap);
        o();
        z(0.7f, 0.7f);
        ez2 ez2Var = new ez2(bitmap2);
        this.K = ez2Var;
        ez2Var.x(this.g - ez2Var.g, (-11.25f) - ez2Var.f);
        ez2 ez2Var2 = new ez2(bitmap3);
        this.L = ez2Var2;
        ez2Var2.x(this.g - ez2Var2.g, (-11.25f) - ez2Var2.f);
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
