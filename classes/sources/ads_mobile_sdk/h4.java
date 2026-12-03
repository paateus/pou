package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class h4 extends pl3 {
    public final g30 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4(g30 g30Var) {
        super(s11.CUI_NAME_SDKINIT_INIT_AD_ID_PERMISSION);
        g30Var.getClass();
        this.d = g30Var;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.AD_ID_PERMISSION;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.z54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(r10 r10Var) {
        g4 g4Var;
        if (r10Var instanceof g4) {
            g4Var = (g4) r10Var;
            int i = g4Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                g4Var.c = i - Integer.MIN_VALUE;
            } else {
                g4Var = new g4(this, r10Var);
            }
        }
        Object objA = g4Var.a;
        Object objF = xz0.f();
        int i2 = g4Var.c;
        if (i2 == 0) {
            n32.b(objA);
            g30 g30Var = this.d;
            g4Var.c = 1;
            g30Var.getClass();
            defpackage.wx3 wx3Var = o21.f;
            objA = fn.a(defpackage.wx3.h(g30Var.c, "com.google.android.gms.permission.AD_ID"));
            if (objA == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(objA);
        }
        return new q01(new f4(((Boolean) objA).booleanValue()));
    }
}
