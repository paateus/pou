package defpackage;

import ads_mobile_sdk.yw3;
import defpackage.wc1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface vg4 {
    static {
        i12 i12Var = nd4.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object a(vg4 vg4Var, r10 r10Var) {
        yw3 yw3Var;
        wc1 wc1VarC;
        wc1.b bVarA;
        if (r10Var instanceof yw3) {
            yw3Var = (yw3) r10Var;
            int i = yw3Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                yw3Var.c = i - Integer.MIN_VALUE;
            } else {
                yw3Var = new yw3(vg4Var, r10Var);
            }
        }
        Object objA = yw3Var.a;
        Object objF = xz0.f();
        int i2 = yw3Var.c;
        if (i2 == 0) {
            n32.b(objA);
            yw3Var.c = 1;
            objA = vg4Var.a();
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
        String str = (String) objA;
        if (str == null || (wc1VarC = i12.c(nd4.a, str, 0, 2, (Object) null)) == null || (bVarA = wc1VarC.a()) == null) {
            return null;
        }
        return (String) bVarA.a().b().get(1);
    }

    Object a(s10 s10Var);

    Object b(s10 s10Var);

    default Object a() {
        return null;
    }
}
