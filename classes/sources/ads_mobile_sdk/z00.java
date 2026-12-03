package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class z00 implements defpackage.wd3 {
    public final i2 a;
    public final vn b;

    public z00(i2 i2Var, vn vnVar) {
        i2Var.getClass();
        vnVar.getClass();
        this.a = i2Var;
        this.b = vnVar;
    }

    @Override // defpackage.wd3
    public final Object h(r10 r10Var) {
        if (this.a.H0) {
            vn vnVar = this.b;
            synchronized (vnVar.c) {
                vnVar.e++;
            }
        }
        return j03.a;
    }
}
