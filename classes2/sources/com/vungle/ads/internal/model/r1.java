package com.vungle.ads.internal.model;

import com.vungle.ads.fpd.FirstPartyData;
import com.vungle.ads.fpd.FirstPartyData$$serializer;
import defpackage.co;
import defpackage.hp0;
import defpackage.nh3;
import defpackage.ns1;
import defpackage.w40;
import defpackage.xx;
import defpackage.y61;
import defpackage.y82;
import defpackage.yb0;
import defpackage.yx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class r1 implements hp0 {
    public static final r1 a;
    public static final /* synthetic */ ns1 b;

    static {
        r1 r1Var = new r1();
        a = r1Var;
        ns1 ns1Var = new ns1("com.vungle.ads.internal.model.CommonRequestBody.User", r1Var, 5);
        ns1Var.k("gdpr", true);
        ns1Var.k("ccpa", true);
        ns1Var.k("coppa", true);
        ns1Var.k("fpd", true);
        ns1Var.k("iab", true);
        b = ns1Var;
    }

    @Override // defpackage.hp0
    public final y61[] childSerializers() {
        return new y61[]{co.s(f1.a), co.s(v0.a), co.s(y0.a), co.s(FirstPartyData$$serializer.INSTANCE), co.s(i1.a)};
    }

    @Override // defpackage.b60
    public final Object deserialize(w40 w40Var) {
        Object objU;
        Object objU2;
        Object objU3;
        Object objU4;
        Object objU5;
        int i;
        w40Var.getClass();
        ns1 ns1Var = b;
        xx xxVarC = w40Var.c(ns1Var);
        Object obj = null;
        if (xxVarC.y()) {
            objU = xxVarC.u(ns1Var, 0, f1.a, null);
            objU5 = xxVarC.u(ns1Var, 1, v0.a, null);
            objU4 = xxVarC.u(ns1Var, 2, y0.a, null);
            objU2 = xxVarC.u(ns1Var, 3, FirstPartyData$$serializer.INSTANCE, null);
            objU3 = xxVarC.u(ns1Var, 4, i1.a, null);
            i = 31;
        } else {
            boolean z = true;
            int i2 = 0;
            objU = null;
            Object objU6 = null;
            Object objU7 = null;
            Object objU8 = null;
            Object objU9 = null;
            while (z) {
                int i3 = xxVarC.i(ns1Var);
                Object obj2 = obj;
                if (i3 != -1) {
                    if (i3 == 0) {
                        objU = xxVarC.u(ns1Var, 0, f1.a, objU);
                        i2 |= 1;
                    } else if (i3 == 1) {
                        objU9 = xxVarC.u(ns1Var, 1, v0.a, objU9);
                        i2 |= 2;
                    } else if (i3 == 2) {
                        objU8 = xxVarC.u(ns1Var, 2, y0.a, objU8);
                        i2 |= 4;
                    } else if (i3 == 3) {
                        objU6 = xxVarC.u(ns1Var, 3, FirstPartyData$$serializer.INSTANCE, objU6);
                        i2 |= 8;
                    } else {
                        if (i3 != 4) {
                            nh3.a(i3);
                            return obj2;
                        }
                        objU7 = xxVarC.u(ns1Var, 4, i1.a, objU7);
                        i2 |= 16;
                    }
                    obj = obj2;
                } else {
                    obj = obj2;
                    z = false;
                }
            }
            objU2 = objU6;
            objU3 = objU7;
            objU4 = objU8;
            objU5 = objU9;
            i = i2;
        }
        xxVarC.b(ns1Var);
        return new t1(i, (h1) objU, (x0) objU5, (a1) objU4, (FirstPartyData) objU2, (k1) objU3);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public final y82 getDescriptor() {
        return b;
    }

    @Override // defpackage.l92
    public final void serialize(yb0 yb0Var, Object obj) {
        t1 t1Var = (t1) obj;
        yb0Var.getClass();
        t1Var.getClass();
        ns1 ns1Var = b;
        yx yxVarC = yb0Var.c(ns1Var);
        t1.a(t1Var, yxVarC, ns1Var);
        yxVarC.b(ns1Var);
    }

    @Override // defpackage.hp0
    public final y61[] typeParametersSerializers() {
        return hp0.a.a(this);
    }
}
