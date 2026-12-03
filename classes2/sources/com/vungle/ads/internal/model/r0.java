package com.vungle.ads.internal.model;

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
public final class r0 implements hp0 {
    public static final r0 a;
    public static final /* synthetic */ ns1 b;

    static {
        r0 r0Var = new r0();
        a = r0Var;
        ns1 ns1Var = new ns1("com.vungle.ads.internal.model.CommonRequestBody", r0Var, 5);
        ns1Var.k("device", false);
        ns1Var.k("app", true);
        ns1Var.k("user", true);
        ns1Var.k("ext", true);
        ns1Var.k("request", true);
        b = ns1Var;
    }

    @Override // defpackage.hp0
    public final y61[] childSerializers() {
        return new y61[]{x2.a, co.s(k0.a), co.s(r1.a), co.s(l1.a), co.s(o1.a)};
    }

    @Override // defpackage.b60
    public final Object deserialize(w40 w40Var) {
        Object objO;
        Object objU;
        Object objU2;
        Object objU3;
        Object objU4;
        int i;
        w40Var.getClass();
        ns1 ns1Var = b;
        xx xxVarC = w40Var.c(ns1Var);
        Object obj = null;
        if (xxVarC.y()) {
            objO = xxVarC.o(ns1Var, 0, x2.a, null);
            objU4 = xxVarC.u(ns1Var, 1, k0.a, null);
            objU3 = xxVarC.u(ns1Var, 2, r1.a, null);
            objU = xxVarC.u(ns1Var, 3, l1.a, null);
            objU2 = xxVarC.u(ns1Var, 4, o1.a, null);
            i = 31;
        } else {
            boolean z = true;
            int i2 = 0;
            objO = null;
            Object objU5 = null;
            Object objU6 = null;
            Object objU7 = null;
            Object objU8 = null;
            while (z) {
                int i3 = xxVarC.i(ns1Var);
                Object obj2 = obj;
                if (i3 != -1) {
                    if (i3 == 0) {
                        objO = xxVarC.o(ns1Var, 0, x2.a, objO);
                        i2 |= 1;
                    } else if (i3 == 1) {
                        objU8 = xxVarC.u(ns1Var, 1, k0.a, objU8);
                        i2 |= 2;
                    } else if (i3 == 2) {
                        objU7 = xxVarC.u(ns1Var, 2, r1.a, objU7);
                        i2 |= 4;
                    } else if (i3 == 3) {
                        objU5 = xxVarC.u(ns1Var, 3, l1.a, objU5);
                        i2 |= 8;
                    } else {
                        if (i3 != 4) {
                            nh3.a(i3);
                            return obj2;
                        }
                        objU6 = xxVarC.u(ns1Var, 4, o1.a, objU6);
                        i2 |= 16;
                    }
                    obj = obj2;
                } else {
                    obj = obj2;
                    z = false;
                }
            }
            objU = objU5;
            objU2 = objU6;
            objU3 = objU7;
            objU4 = objU8;
            i = i2;
        }
        xxVarC.b(ns1Var);
        return new u1(i, (c3) objO, (m0) objU4, (t1) objU3, (n1) objU, (q1) objU2);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public final y82 getDescriptor() {
        return b;
    }

    @Override // defpackage.l92
    public final void serialize(yb0 yb0Var, Object obj) {
        u1 u1Var = (u1) obj;
        yb0Var.getClass();
        u1Var.getClass();
        ns1 ns1Var = b;
        yx yxVarC = yb0Var.c(ns1Var);
        u1.a(u1Var, yxVarC, ns1Var);
        yxVarC.b(ns1Var);
    }

    @Override // defpackage.hp0
    public final y61[] typeParametersSerializers() {
        return hp0.a.a(this);
    }
}
