package ads_mobile_sdk;

import defpackage.lg4;
import defpackage.o54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class v40 implements lg4 {
    public final /* synthetic */ i2 a;
    public final /* synthetic */ defpackage.kj3 b;

    public v40(i2 i2Var, defpackage.vl3 vl3Var) {
        this.a = i2Var;
        this.b = vl3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(defpackage.fc3 fc3Var, r10 r10Var) {
        u40 u40Var;
        if (r10Var instanceof u40) {
            u40Var = (u40) r10Var;
            int i = u40Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                u40Var.c = i - Integer.MIN_VALUE;
            } else {
                u40Var = new u40(this, r10Var);
            }
        }
        Object obj = u40Var.a;
        Object objF = xz0.f();
        int i2 = u40Var.c;
        if (i2 == 0) {
            n32.b(obj);
            if (!this.a.H0) {
                return j03.a;
            }
            Object obj2 = this.b.get();
            obj2.getClass();
            i50 i50Var = new i50((o54) obj2);
            u40Var.c = 1;
            if (fc3Var.a("/clearLocalStorageKeys", (o54) i50Var, (r10) u40Var) == objF) {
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
