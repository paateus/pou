package com.vungle.ads.internal.model;

import defpackage.co;
import defpackage.gb1;
import defpackage.hp0;
import defpackage.nh3;
import defpackage.nr2;
import defpackage.ns1;
import defpackage.w40;
import defpackage.xx;
import defpackage.y61;
import defpackage.y82;
import defpackage.yb0;
import defpackage.yx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class l1 implements hp0 {
    public static final l1 a;
    public static final /* synthetic */ ns1 b;

    static {
        l1 l1Var = new l1();
        a = l1Var;
        ns1 ns1Var = new ns1("com.vungle.ads.internal.model.CommonRequestBody.RequestExt", l1Var, 3);
        ns1Var.k("config_extension", true);
        ns1Var.k("signals", true);
        ns1Var.k("config_last_validated_ts", true);
        b = ns1Var;
    }

    @Override // defpackage.hp0
    public final y61[] childSerializers() {
        nr2 nr2Var = nr2.a;
        return new y61[]{co.s(nr2Var), co.s(nr2Var), co.s(gb1.a)};
    }

    @Override // defpackage.b60
    public final Object deserialize(w40 w40Var) {
        Object objU;
        Object objU2;
        int i;
        Object objU3;
        w40Var.getClass();
        ns1 ns1Var = b;
        xx xxVarC = w40Var.c(ns1Var);
        if (xxVarC.y()) {
            nr2 nr2Var = nr2.a;
            objU3 = xxVarC.u(ns1Var, 0, nr2Var, null);
            objU = xxVarC.u(ns1Var, 1, nr2Var, null);
            objU2 = xxVarC.u(ns1Var, 2, gb1.a, null);
            i = 7;
        } else {
            boolean z = true;
            int i2 = 0;
            objU = null;
            Object objU4 = null;
            Object objU5 = null;
            while (z) {
                int i3 = xxVarC.i(ns1Var);
                if (i3 == -1) {
                    z = false;
                } else if (i3 == 0) {
                    objU5 = xxVarC.u(ns1Var, 0, nr2.a, objU5);
                    i2 |= 1;
                } else if (i3 == 1) {
                    objU = xxVarC.u(ns1Var, 1, nr2.a, objU);
                    i2 |= 2;
                } else {
                    if (i3 != 2) {
                        nh3.a(i3);
                        return null;
                    }
                    objU4 = xxVarC.u(ns1Var, 2, gb1.a, objU4);
                    i2 |= 4;
                }
            }
            objU2 = objU4;
            i = i2;
            objU3 = objU5;
        }
        xxVarC.b(ns1Var);
        return new n1(i, (String) objU3, (String) objU, (Long) objU2);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public final y82 getDescriptor() {
        return b;
    }

    @Override // defpackage.l92
    public final void serialize(yb0 yb0Var, Object obj) {
        n1 n1Var = (n1) obj;
        yb0Var.getClass();
        n1Var.getClass();
        ns1 ns1Var = b;
        yx yxVarC = yb0Var.c(ns1Var);
        n1.a(n1Var, yxVarC, ns1Var);
        yxVarC.b(ns1Var);
    }

    @Override // defpackage.hp0
    public final y61[] typeParametersSerializers() {
        return hp0.a.a(this);
    }
}
