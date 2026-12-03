package defpackage;

import android.graphics.Bitmap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class zu0 extends ez2 {
    public Bitmap K;
    public Bitmap L;
    public boolean M;
    public boolean N;
    public int O;
    public km P;

    public zu0(Bitmap bitmap, Bitmap bitmap2) {
        super(null);
        this.K = bitmap;
        this.L = bitmap2;
    }

    public void I(boolean z, int i, ua3 ua3Var, float f, float f2) {
        this.M = z;
        q(z ? this.K : this.L);
        this.O = i;
        km kmVar = this.P;
        if (kmVar != null) {
            ua3Var.e(kmVar);
        }
        this.P = ua3Var.c(new um());
        lt ltVar = new lt();
        ((ck2) ltVar).b = 0.2f;
        q23 q23Var = ltVar.c;
        q23Var.a = f;
        q23Var.b = f2;
        wg0 wg0Var = new wg0();
        wg0Var.a = ltVar;
        wg0Var.f = true;
        this.P.c(wg0Var);
        this.P.y = this;
        this.N = false;
    }

    public void J() {
        this.P = null;
    }
}
