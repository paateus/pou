package ads_mobile_sdk;

import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class jc1 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;

    public jc1(defpackage.vl3 vl3Var, ol0 ol0Var) {
        this.a = vl3Var;
        this.b = ol0Var;
    }

    @Override // defpackage.kj3
    public final Object get() {
        gl2 gl2Var = (gl2) this.a.get();
        im2 im2Var = (im2) this.b.get();
        gl2Var.getClass();
        im2Var.getClass();
        return new sa1(gl2Var, im2Var);
    }
}
