package ads_mobile_sdk;

import defpackage.ja4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a02 implements nh0 {
    public final /* synthetic */ nh0 a;
    public final /* synthetic */ e02 b;

    public a02(nh0 nh0Var, e02 e02Var) {
        this.a = nh0Var;
        this.b = e02Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, r10 r10Var) throws ok1 {
        zz1 zz1Var;
        if (r10Var instanceof zz1) {
            zz1Var = (zz1) r10Var;
            int i = zz1Var.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                zz1Var.b = i - Integer.MIN_VALUE;
            } else {
                zz1Var = new zz1(this, r10Var);
            }
        }
        Object obj2 = zz1Var.a;
        Object objF = xz0.f();
        int i2 = zz1Var.b;
        if (i2 == 0) {
            n32.b(obj2);
            nh0 nh0Var = this.a;
            ja4 q01Var = (ja4) obj;
            if (q01Var instanceof q01) {
                q01Var = new q01(this.b.c.invoke(((q01) q01Var).b));
            } else if (!(q01Var instanceof i01)) {
                defpackage.iq3.a();
                return null;
            }
            zz1Var.b = 1;
            if (nh0Var.emit(q01Var, zz1Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj2);
        }
        return j03.a;
    }
}
