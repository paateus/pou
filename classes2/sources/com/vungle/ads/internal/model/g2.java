package com.vungle.ads.internal.model;

import defpackage.co;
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
public final class g2 implements hp0 {
    public static final g2 a;
    public static final /* synthetic */ ns1 b;

    static {
        g2 g2Var = new g2();
        a = g2Var;
        ns1 ns1Var = new ns1("com.vungle.ads.internal.model.ConfigPayload.Endpoints", g2Var, 5);
        ns1Var.k("ads", true);
        ns1Var.k("ri", true);
        ns1Var.k("error_logs", true);
        ns1Var.k("metrics", true);
        ns1Var.k("csb", true);
        b = ns1Var;
    }

    @Override // defpackage.hp0
    public final y61[] childSerializers() {
        nr2 nr2Var = nr2.a;
        return new y61[]{co.s(nr2Var), co.s(nr2Var), co.s(nr2Var), co.s(nr2Var), co.s(nr2Var)};
    }

    @Override // defpackage.b60
    public final Object deserialize(w40 w40Var) {
        Object objU;
        Object objU2;
        Object objU3;
        int i;
        Object objU4;
        Object objU5;
        w40Var.getClass();
        ns1 ns1Var = b;
        xx xxVarC = w40Var.c(ns1Var);
        Object obj = null;
        if (xxVarC.y()) {
            nr2 nr2Var = nr2.a;
            objU5 = xxVarC.u(ns1Var, 0, nr2Var, null);
            objU4 = xxVarC.u(ns1Var, 1, nr2Var, null);
            Object objU6 = xxVarC.u(ns1Var, 2, nr2Var, null);
            objU3 = xxVarC.u(ns1Var, 3, nr2Var, null);
            objU = xxVarC.u(ns1Var, 4, nr2Var, null);
            objU2 = objU6;
            i = 31;
        } else {
            boolean z = true;
            int i2 = 0;
            objU = null;
            Object objU7 = null;
            objU2 = null;
            Object objU8 = null;
            Object objU9 = null;
            while (z) {
                int i3 = xxVarC.i(ns1Var);
                Object obj2 = obj;
                if (i3 != -1) {
                    if (i3 == 0) {
                        objU9 = xxVarC.u(ns1Var, 0, nr2.a, objU9);
                        i2 |= 1;
                    } else if (i3 == 1) {
                        objU8 = xxVarC.u(ns1Var, 1, nr2.a, objU8);
                        i2 |= 2;
                    } else if (i3 == 2) {
                        objU2 = xxVarC.u(ns1Var, 2, nr2.a, objU2);
                        i2 |= 4;
                    } else if (i3 == 3) {
                        objU7 = xxVarC.u(ns1Var, 3, nr2.a, objU7);
                        i2 |= 8;
                    } else {
                        if (i3 != 4) {
                            nh3.a(i3);
                            return obj2;
                        }
                        objU = xxVarC.u(ns1Var, 4, nr2.a, objU);
                        i2 |= 16;
                    }
                    obj = obj2;
                } else {
                    obj = obj2;
                    z = false;
                }
            }
            objU3 = objU7;
            i = i2;
            objU4 = objU8;
            objU5 = objU9;
        }
        xxVarC.b(ns1Var);
        return new i2(i, (String) objU5, (String) objU4, (String) objU2, (String) objU3, (String) objU);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public final y82 getDescriptor() {
        return b;
    }

    @Override // defpackage.l92
    public final void serialize(yb0 yb0Var, Object obj) {
        i2 i2Var = (i2) obj;
        yb0Var.getClass();
        i2Var.getClass();
        ns1 ns1Var = b;
        yx yxVarC = yb0Var.c(ns1Var);
        i2.a(i2Var, yxVarC, ns1Var);
        yxVarC.b(ns1Var);
    }

    @Override // defpackage.hp0
    public final y61[] typeParametersSerializers() {
        return hp0.a.a(this);
    }
}
