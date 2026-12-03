package ads_mobile_sdk;

import defpackage.z54;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ca1 implements z54 {
    public final qn a;

    public ca1(qn qnVar) {
        qnVar.getClass();
        this.a = qnVar;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.IN_MEMORY_SDK_CORE_DATA;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.z54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(r10 r10Var) {
        ba1 ba1Var;
        if (r10Var instanceof ba1) {
            ba1Var = (ba1) r10Var;
            int i = ba1Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ba1Var.c = i - Integer.MIN_VALUE;
            } else {
                ba1Var = new ba1(this, r10Var);
            }
        }
        Object objA = ba1Var.a;
        Object objF = xz0.f();
        int i2 = ba1Var.c;
        if (i2 == 0) {
            n32.b(objA);
            qn qnVar = this.a;
            ba1Var.c = 1;
            qnVar.getClass();
            objA = qn.a(qnVar, (r10) ba1Var);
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
        return new q01(new aa1((Map) objA));
    }
}
