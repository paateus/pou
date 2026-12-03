package ads_mobile_sdk;

import defpackage.lg4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class uu3 implements lg4 {
    public static final uu3 a = new uu3();

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(defpackage.fc3 fc3Var, r10 r10Var) {
        tu3 tu3Var;
        if (r10Var instanceof tu3) {
            tu3Var = (tu3) r10Var;
            int i = tu3Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                tu3Var.c = i - Integer.MIN_VALUE;
            } else {
                tu3Var = new tu3(this, r10Var);
            }
        }
        Object obj = tu3Var.a;
        Object objF = xz0.f();
        int i2 = tu3Var.c;
        if (i2 == 0) {
            n32.b(obj);
            bn0 su3Var = new su3(null);
            tu3Var.c = 1;
            if (fc3Var.a(su3Var, tu3Var) == objF) {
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
