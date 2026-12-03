package ads_mobile_sdk;

import defpackage.lg4;
import defpackage.u04;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class lf1 implements lg4 {
    public final /* synthetic */ Map a;

    public lf1(Map map) {
        this.a = map;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(u04 u04Var, r10 r10Var) {
        kf1 kf1Var;
        if (r10Var instanceof kf1) {
            kf1Var = (kf1) r10Var;
            int i = kf1Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                kf1Var.c = i - Integer.MIN_VALUE;
            } else {
                kf1Var = new kf1(this, r10Var);
            }
        }
        Object obj = kf1Var.a;
        Object objF = xz0.f();
        int i2 = kf1Var.c;
        if (i2 == 0) {
            n32.b(obj);
            t41 t41Var = new t41(this.a);
            kf1Var.c = 1;
            if (t41Var.a(u04Var, (r10) kf1Var) == objF) {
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
        return a((u04) obj, (r10) or1Var);
    }
}
