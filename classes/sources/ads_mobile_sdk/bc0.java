package ads_mobile_sdk;

import com.google.gson.JsonObject;
import defpackage.z54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class bc0 implements z54 {
    public final g30 a;

    public bc0(g30 g30Var) {
        g30Var.getClass();
        this.a = g30Var;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.CSRB_ECO_DATA;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.z54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(r10 r10Var) {
        ac0 ac0Var;
        if (r10Var instanceof ac0) {
            ac0Var = (ac0) r10Var;
            int i = ac0Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ac0Var.c = i - Integer.MIN_VALUE;
            } else {
                ac0Var = new ac0(this, r10Var);
            }
        }
        Object objC = ac0Var.a;
        Object objF = xz0.f();
        int i2 = ac0Var.c;
        if (i2 == 0) {
            n32.b(objC);
            g30 g30Var = this.a;
            ac0Var.c = 1;
            g30Var.getClass();
            objC = g30.c(g30Var, ac0Var);
            if (objC == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(objC);
        }
        return new q01(new zb0((JsonObject) objC));
    }
}
