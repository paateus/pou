package defpackage;

import android.graphics.Bitmap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class rx2 extends ez2 {
    public ua3 K;
    public float L;
    public km M;
    public boolean N;
    public boolean O;

    public rx2(ua3 ua3Var, float f) {
        super(null);
        this.K = ua3Var;
        this.L = f;
    }

    public void I() {
        km kmVar = this.M;
        if (kmVar != null) {
            this.K.e(kmVar);
            this.M = null;
        }
    }

    public void J(boolean z, Bitmap bitmap, float f, float f2) {
        this.N = z;
        q(bitmap);
        s(f, f2);
        km kmVar = this.M;
        if (kmVar != null) {
            this.K.e(kmVar);
        }
        um umVar = new um();
        q23 q23Var = umVar.c;
        float f3 = this.L;
        q23Var.m(f / f3, (-f2) / f3);
        this.M = this.K.c(umVar);
        lt ltVar = new lt();
        ((ck2) ltVar).b = 0.2f;
        wg0 wg0Var = new wg0();
        wg0Var.a = ltVar;
        wg0Var.f = true;
        this.M.c(wg0Var);
        this.M.y = this;
        this.O = false;
    }
}
