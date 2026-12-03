package ads_mobile_sdk;

import defpackage.lg4;
import defpackage.u04;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ru3 implements lg4 {
    public final /* synthetic */ Map a;

    public ru3(Map map) {
        this.a = map;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(defpackage.fc3 fc3Var, r10 r10Var) {
        qu3 qu3Var;
        if (r10Var instanceof qu3) {
            qu3Var = (qu3) r10Var;
            int i = qu3Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                qu3Var.c = i - Integer.MIN_VALUE;
            } else {
                qu3Var = new qu3(this, r10Var);
            }
        }
        Object obj = qu3Var.a;
        Object objF = xz0.f();
        int i2 = qu3Var.c;
        if (i2 == 0) {
            n32.b(obj);
            t41 t41Var = new t41(this.a);
            qu3Var.c = 1;
            if (t41Var.a((u04) fc3Var, (r10) qu3Var) == objF) {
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
        return a((defpackage.fc3) obj, (r10) or1Var);
    }
}
