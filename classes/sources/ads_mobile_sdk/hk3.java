package ads_mobile_sdk;

import defpackage.o54;
import defpackage.z94;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class hk3 implements o54 {
    public final if1 a;
    public final ex0 b;
    public final z94 c;

    public hk3(if1 if1Var, ex0 ex0Var, z94 z94Var) {
        if1Var.getClass();
        ex0Var.getClass();
        z94Var.getClass();
        this.a = if1Var;
        this.b = ex0Var;
        this.c = z94Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.o54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        gk3 gk3Var;
        if (r10Var instanceof gk3) {
            gk3Var = (gk3) r10Var;
            int i = gk3Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                gk3Var.e = i - Integer.MIN_VALUE;
            } else {
                gk3Var = new gk3(this, r10Var);
            }
        }
        Object obj = gk3Var.c;
        Object objF = xz0.f();
        int i2 = gk3Var.e;
        try {
            if (i2 == 0) {
                n32.b(obj);
                if (!this.b.a0()) {
                    return j03.a;
                }
                String str = (String) map.get("extras");
                if (str == null || str.length() == 0) {
                    xs3.a("Network Extras is missing from SingleAdSource GMSG: " + map, null, 6);
                    f01.c("Missing network extras in SingleAdSourceTesting request.", null);
                    return j03.a;
                }
                if1 if1Var = this.a;
                String str2 = (String) map.get("expires");
                Long lD = fn.d(str2 != null ? Long.parseLong(str2) : Long.MAX_VALUE);
                gk3Var.a = this;
                gk3Var.b = map;
                gk3Var.e = 1;
                if (if1.a(if1Var, str, lD, gk3Var) == objF) {
                    return objF;
                }
            } else {
                if (i2 != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Map map2 = gk3Var.b;
                hk3 hk3Var = gk3Var.a;
                n32.b(obj);
            }
            return j03.a;
        } catch (NumberFormatException e) {
            f01.c("Invalid expiration in SingleAdSourceTesting GMSG.", null);
            ((as3) this.c).a("SingleAdSourceTestingGmsgHandler.onGmsg", (Throwable) e);
            xs3.a("Invalid expiration in SingleAdSource GMSG: " + map, null, 6);
            return j03.a;
        }
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_INSPECTOR_SINGLE_AD_SOURCE_TEST;
    }
}
