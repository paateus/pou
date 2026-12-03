package com.vungle.ads.internal.model;

import defpackage.co;
import defpackage.ej;
import defpackage.hp0;
import defpackage.nh3;
import defpackage.nr2;
import defpackage.ns1;
import defpackage.rz0;
import defpackage.w40;
import defpackage.xx;
import defpackage.y61;
import defpackage.y82;
import defpackage.yb0;
import defpackage.yx;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class n0 implements hp0 {
    public static final n0 a;
    public static final /* synthetic */ ns1 b;

    static {
        n0 n0Var = new n0();
        a = n0Var;
        ns1 ns1Var = new ns1("com.vungle.ads.internal.model.BidPayload", n0Var, 4);
        ns1Var.k("version", true);
        ns1Var.k("adunit", true);
        ns1Var.k("impression", true);
        ns1Var.k("ad", true);
        b = ns1Var;
    }

    @Override // defpackage.hp0
    public final y61[] childSerializers() {
        y61 y61VarS = co.s(rz0.a);
        nr2 nr2Var = nr2.a;
        return new y61[]{y61VarS, co.s(nr2Var), co.s(new ej(nr2Var)), co.s(c.a)};
    }

    @Override // defpackage.b60
    public final Object deserialize(w40 w40Var) {
        Object objU;
        Object objU2;
        Object objU3;
        Object objU4;
        int i;
        w40Var.getClass();
        ns1 ns1Var = b;
        xx xxVarC = w40Var.c(ns1Var);
        if (xxVarC.y()) {
            objU = xxVarC.u(ns1Var, 0, rz0.a, null);
            nr2 nr2Var = nr2.a;
            objU4 = xxVarC.u(ns1Var, 1, nr2Var, null);
            objU3 = xxVarC.u(ns1Var, 2, new ej(nr2Var), null);
            objU2 = xxVarC.u(ns1Var, 3, c.a, null);
            i = 15;
        } else {
            boolean z = true;
            int i2 = 0;
            objU = null;
            Object objU5 = null;
            Object objU6 = null;
            Object objU7 = null;
            while (z) {
                int i3 = xxVarC.i(ns1Var);
                if (i3 == -1) {
                    z = false;
                } else if (i3 == 0) {
                    objU = xxVarC.u(ns1Var, 0, rz0.a, objU);
                    i2 |= 1;
                } else if (i3 == 1) {
                    objU7 = xxVarC.u(ns1Var, 1, nr2.a, objU7);
                    i2 |= 2;
                } else if (i3 == 2) {
                    objU6 = xxVarC.u(ns1Var, 2, new ej(nr2.a), objU6);
                    i2 |= 4;
                } else {
                    if (i3 != 3) {
                        nh3.a(i3);
                        return null;
                    }
                    objU5 = xxVarC.u(ns1Var, 3, c.a, objU5);
                    i2 |= 8;
                }
            }
            objU2 = objU5;
            objU3 = objU6;
            objU4 = objU7;
            i = i2;
        }
        xxVarC.b(ns1Var);
        return new q0(i, (Integer) objU, (String) objU4, (List) objU3, (i0) objU2);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public final y82 getDescriptor() {
        return b;
    }

    @Override // defpackage.l92
    public final void serialize(yb0 yb0Var, Object obj) {
        q0 q0Var = (q0) obj;
        yb0Var.getClass();
        q0Var.getClass();
        ns1 ns1Var = b;
        yx yxVarC = yb0Var.c(ns1Var);
        q0.a(q0Var, yxVarC, ns1Var);
        yxVarC.b(ns1Var);
    }

    @Override // defpackage.hp0
    public final y61[] typeParametersSerializers() {
        return hp0.a.a(this);
    }
}
