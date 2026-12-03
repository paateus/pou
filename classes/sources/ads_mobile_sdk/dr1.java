package ads_mobile_sdk;

import defpackage.lg4;
import defpackage.u04;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class dr1 implements lg4 {
    public final /* synthetic */ Map a;

    public dr1(Map map) {
        this.a = map;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(defpackage.de3 de3Var, r10 r10Var) {
        cr1 cr1Var;
        if (r10Var instanceof cr1) {
            cr1Var = (cr1) r10Var;
            int i = cr1Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cr1Var.c = i - Integer.MIN_VALUE;
            } else {
                cr1Var = new cr1(this, r10Var);
            }
        }
        Object obj = cr1Var.a;
        Object objF = xz0.f();
        int i2 = cr1Var.c;
        if (i2 == 0) {
            n32.b(obj);
            t41 t41Var = new t41(this.a);
            cr1Var.c = 1;
            if (t41Var.a((u04) de3Var, (r10) cr1Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        return j03.a;
    }

    @Override // defpackage.lg4
    public final /* bridge */ /* synthetic */ Object a(Object obj, or1 or1Var) {
        return a((defpackage.de3) obj, (r10) or1Var);
    }
}
