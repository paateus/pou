package ads_mobile_sdk;

import defpackage.lg4;
import defpackage.u04;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class p40 implements lg4 {
    public final /* synthetic */ Map a;

    public p40(Map map) {
        this.a = map;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(defpackage.fc3 fc3Var, r10 r10Var) {
        o40 o40Var;
        if (r10Var instanceof o40) {
            o40Var = (o40) r10Var;
            int i = o40Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                o40Var.c = i - Integer.MIN_VALUE;
            } else {
                o40Var = new o40(this, r10Var);
            }
        }
        Object obj = o40Var.a;
        Object objF = xz0.f();
        int i2 = o40Var.c;
        if (i2 == 0) {
            n32.b(obj);
            t41 t41Var = new t41(this.a);
            o40Var.c = 1;
            if (t41Var.a((u04) fc3Var, (r10) o40Var) == objF) {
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
