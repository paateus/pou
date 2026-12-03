package com.vungle.ads.internal.model;

import defpackage.co;
import defpackage.hp0;
import defpackage.nh3;
import defpackage.ns1;
import defpackage.rz0;
import defpackage.w40;
import defpackage.xx;
import defpackage.y61;
import defpackage.y82;
import defpackage.yb0;
import defpackage.yx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class n3 implements hp0 {
    public static final n3 a;
    public static final /* synthetic */ ns1 b;

    static {
        n3 n3Var = new n3();
        a = n3Var;
        ns1 ns1Var = new ns1("com.vungle.ads.internal.model.RtbToken", n3Var, 5);
        ns1Var.k("device", false);
        ns1Var.k("user", true);
        ns1Var.k("ext", true);
        ns1Var.k("request", true);
        ns1Var.k("ordinal_view", false);
        b = ns1Var;
    }

    @Override // defpackage.hp0
    public final y61[] childSerializers() {
        return new y61[]{x2.a, co.s(r1.a), co.s(l1.a), co.s(k3.a), rz0.a};
    }

    @Override // defpackage.b60
    public final Object deserialize(w40 w40Var) {
        int iS;
        Object objO;
        Object objU;
        Object objU2;
        Object objU3;
        int i;
        w40Var.getClass();
        ns1 ns1Var = b;
        xx xxVarC = w40Var.c(ns1Var);
        Object obj = null;
        if (xxVarC.y()) {
            objO = xxVarC.o(ns1Var, 0, x2.a, null);
            objU3 = xxVarC.u(ns1Var, 1, r1.a, null);
            objU2 = xxVarC.u(ns1Var, 2, l1.a, null);
            objU = xxVarC.u(ns1Var, 3, k3.a, null);
            i = 31;
            iS = xxVarC.s(ns1Var, 4);
        } else {
            boolean z = true;
            iS = 0;
            int i2 = 0;
            objO = null;
            Object objU4 = null;
            Object objU5 = null;
            Object objU6 = null;
            while (z) {
                int i3 = xxVarC.i(ns1Var);
                Object obj2 = obj;
                if (i3 != -1) {
                    if (i3 == 0) {
                        objO = xxVarC.o(ns1Var, 0, x2.a, objO);
                        i2 |= 1;
                    } else if (i3 == 1) {
                        objU6 = xxVarC.u(ns1Var, 1, r1.a, objU6);
                        i2 |= 2;
                    } else if (i3 == 2) {
                        objU5 = xxVarC.u(ns1Var, 2, l1.a, objU5);
                        i2 |= 4;
                    } else if (i3 == 3) {
                        objU4 = xxVarC.u(ns1Var, 3, k3.a, objU4);
                        i2 |= 8;
                    } else {
                        if (i3 != 4) {
                            nh3.a(i3);
                            return obj2;
                        }
                        iS = xxVarC.s(ns1Var, 4);
                        i2 |= 16;
                    }
                    obj = obj2;
                } else {
                    obj = obj2;
                    z = false;
                }
            }
            objU = objU4;
            objU2 = objU5;
            objU3 = objU6;
            i = i2;
        }
        xxVarC.b(ns1Var);
        return new p3(i, (c3) objO, (t1) objU3, (n1) objU2, (m3) objU, iS);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public final y82 getDescriptor() {
        return b;
    }

    @Override // defpackage.l92
    public final void serialize(yb0 yb0Var, Object obj) {
        p3 p3Var = (p3) obj;
        yb0Var.getClass();
        p3Var.getClass();
        ns1 ns1Var = b;
        yx yxVarC = yb0Var.c(ns1Var);
        p3.a(p3Var, yxVarC, ns1Var);
        yxVarC.b(ns1Var);
    }

    @Override // defpackage.hp0
    public final y61[] typeParametersSerializers() {
        return hp0.a.a(this);
    }
}
