package com.vungle.ads.internal.signals;

import defpackage.co;
import defpackage.gb1;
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

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class k implements hp0 {
    public static final k a;
    public static final /* synthetic */ ns1 b;

    static {
        k kVar = new k();
        a = kVar;
        ns1 ns1Var = new ns1("com.vungle.ads.internal.signals.SignaledAd", kVar, 5);
        ns1Var.k("500", true);
        ns1Var.k("109", false);
        ns1Var.k("107", true);
        ns1Var.k("110", true);
        ns1Var.k("108", true);
        b = ns1Var;
    }

    @Override // defpackage.hp0
    public final y61[] childSerializers() {
        nr2 nr2Var = nr2.a;
        y61 y61VarS = co.s(nr2Var);
        y61 y61VarS2 = co.s(nr2Var);
        gb1 gb1Var = gb1.a;
        return new y61[]{y61VarS, gb1Var, y61VarS2, gb1Var, rz0.a};
    }

    @Override // defpackage.b60
    public final Object deserialize(w40 w40Var) {
        Object objU;
        long jG;
        int i;
        Object objU2;
        int iS;
        long j;
        w40Var.getClass();
        ns1 ns1Var = b;
        xx xxVarC = w40Var.c(ns1Var);
        Object obj = null;
        if (xxVarC.y()) {
            nr2 nr2Var = nr2.a;
            objU2 = xxVarC.u(ns1Var, 0, nr2Var, null);
            long jG2 = xxVarC.G(ns1Var, 1);
            objU = xxVarC.u(ns1Var, 2, nr2Var, null);
            long jG3 = xxVarC.G(ns1Var, 3);
            i = 31;
            iS = xxVarC.s(ns1Var, 4);
            jG = jG2;
            j = jG3;
        } else {
            boolean z = true;
            objU = null;
            Object objU3 = null;
            long jG4 = 0;
            jG = 0;
            int iS2 = 0;
            int i2 = 0;
            while (z) {
                Object obj2 = obj;
                int i3 = xxVarC.i(ns1Var);
                if (i3 == -1) {
                    z = false;
                } else if (i3 != 0) {
                    if (i3 == 1) {
                        jG = xxVarC.G(ns1Var, 1);
                        i2 |= 2;
                    } else if (i3 == 2) {
                        objU = xxVarC.u(ns1Var, 2, nr2.a, objU);
                        i2 |= 4;
                    } else if (i3 == 3) {
                        jG4 = xxVarC.G(ns1Var, 3);
                        i2 |= 8;
                    } else {
                        if (i3 != 4) {
                            nh3.a(i3);
                            return obj2;
                        }
                        iS2 = xxVarC.s(ns1Var, 4);
                        i2 |= 16;
                    }
                    obj = obj2;
                } else {
                    objU3 = xxVarC.u(ns1Var, 0, nr2.a, objU3);
                    i2 |= 1;
                }
                obj = obj2;
            }
            i = i2;
            objU2 = objU3;
            long j2 = jG4;
            iS = iS2;
            j = j2;
        }
        xxVarC.b(ns1Var);
        return new m(i, (String) objU2, jG, (String) objU, j, iS);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public final y82 getDescriptor() {
        return b;
    }

    @Override // defpackage.l92
    public final void serialize(yb0 yb0Var, Object obj) {
        m mVar = (m) obj;
        yb0Var.getClass();
        mVar.getClass();
        ns1 ns1Var = b;
        yx yxVarC = yb0Var.c(ns1Var);
        m.a(mVar, yxVarC, ns1Var);
        yxVarC.b(ns1Var);
    }

    @Override // defpackage.hp0
    public final y61[] typeParametersSerializers() {
        return hp0.a.a(this);
    }
}
