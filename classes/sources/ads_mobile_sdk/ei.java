package ads_mobile_sdk;

import defpackage.z54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ei implements z54 {
    public final g30 a;

    public ei(g30 g30Var) {
        g30Var.getClass();
        this.a = g30Var;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.AMAZON_FIRE_AD_ID;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.z54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(r10 r10Var) {
        di diVar;
        String str;
        if (r10Var instanceof di) {
            diVar = (di) r10Var;
            int i = diVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                diVar.d = i - Integer.MIN_VALUE;
            } else {
                diVar = new di(this, r10Var);
            }
        }
        Object objD = diVar.b;
        Object objF = xz0.f();
        int i2 = diVar.d;
        if (i2 == 0) {
            n32.b(objD);
            g30 g30Var = this.a;
            diVar.a = this;
            diVar.d = 1;
            objD = g30Var.D(diVar);
            if (objD != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = (String) diVar.a;
            n32.b(objD);
            return new q01(new ci(str, (Boolean) objD));
        }
        this = (ei) diVar.a;
        n32.b(objD);
        String str2 = (String) objD;
        g30 g30Var2 = this.a;
        diVar.a = str2;
        diVar.d = 2;
        Object objL = g30Var2.L(diVar);
        if (objL != objF) {
            objD = objL;
            str = str2;
            return new q01(new ci(str, (Boolean) objD));
        }
        return objF;
    }
}
