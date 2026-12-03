package ads_mobile_sdk;

import defpackage.lg4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class s40 implements lg4 {
    public final /* synthetic */ v3 a;

    public s40(v3 v3Var) {
        this.a = v3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(defpackage.fc3 fc3Var, r10 r10Var) {
        r40 r40Var;
        if (r10Var instanceof r40) {
            r40Var = (r40) r10Var;
            int i = r40Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                r40Var.c = i - Integer.MIN_VALUE;
            } else {
                r40Var = new r40(this, r10Var);
            }
        }
        Object obj = r40Var.a;
        Object objF = xz0.f();
        int i2 = r40Var.c;
        if (i2 == 0) {
            n32.b(obj);
            bn0 q40Var = new q40(this.a, null);
            r40Var.c = 1;
            if (fc3Var.a(q40Var, r40Var) == objF) {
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
