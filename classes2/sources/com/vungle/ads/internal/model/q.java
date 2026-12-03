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
public final class q implements hp0 {
    public static final q a;
    public static final /* synthetic */ ns1 b;

    static {
        q qVar = new q();
        a = qVar;
        ns1 ns1Var = new ns1("com.vungle.ads.internal.model.AdPayload.PlacementAdUnit", qVar, 3);
        ns1Var.k("placement_reference_id", true);
        ns1Var.k("ad_markup", true);
        ns1Var.k("csb", true);
        b = ns1Var;
    }

    @Override // defpackage.hp0
    public final y61[] childSerializers() {
        return new y61[]{co.s(nr2.a), co.s(g.a), co.s(j.a)};
    }

    @Override // defpackage.b60
    public final Object deserialize(w40 w40Var) {
        Object objU;
        Object objU2;
        Object objU3;
        int i;
        w40Var.getClass();
        ns1 ns1Var = b;
        xx xxVarC = w40Var.c(ns1Var);
        if (xxVarC.y()) {
            objU = xxVarC.u(ns1Var, 0, nr2.a, null);
            objU3 = xxVarC.u(ns1Var, 1, g.a, null);
            objU2 = xxVarC.u(ns1Var, 2, j.a, null);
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
                    objU = xxVarC.u(ns1Var, 0, nr2.a, objU);
                    i2 |= 1;
                } else if (i3 == 1) {
                    objU5 = xxVarC.u(ns1Var, 1, g.a, objU5);
                    i2 |= 2;
                } else {
                    if (i3 != 2) {
                        nh3.a(i3);
                        return null;
                    }
                    objU4 = xxVarC.u(ns1Var, 2, j.a, objU4);
                    i2 |= 4;
                }
            }
            objU2 = objU4;
            objU3 = objU5;
            i = i2;
        }
        xxVarC.b(ns1Var);
        return new s(i, (String) objU, (i) objU3, (l) objU2);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public final y82 getDescriptor() {
        return b;
    }

    @Override // defpackage.l92
    public final void serialize(yb0 yb0Var, Object obj) {
        s sVar = (s) obj;
        yb0Var.getClass();
        sVar.getClass();
        ns1 ns1Var = b;
        yx yxVarC = yb0Var.c(ns1Var);
        s.a(sVar, yxVarC, ns1Var);
        yxVarC.b(ns1Var);
    }

    @Override // defpackage.hp0
    public final y61[] typeParametersSerializers() {
        return hp0.a.a(this);
    }
}
