package com.vungle.ads.internal.model;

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
public final class k0 implements hp0 {
    public static final k0 a;
    public static final /* synthetic */ ns1 b;

    static {
        k0 k0Var = new k0();
        a = k0Var;
        ns1 ns1Var = new ns1("com.vungle.ads.internal.model.AppNode", k0Var, 3);
        ns1Var.k("bundle", false);
        ns1Var.k("ver", false);
        ns1Var.k("id", false);
        b = ns1Var;
    }

    @Override // defpackage.hp0
    public final y61[] childSerializers() {
        nr2 nr2Var = nr2.a;
        return new y61[]{nr2Var, nr2Var, nr2Var};
    }

    @Override // defpackage.b60
    public final Object deserialize(w40 w40Var) {
        String strK;
        String strK2;
        String strK3;
        int i;
        w40Var.getClass();
        ns1 ns1Var = b;
        xx xxVarC = w40Var.c(ns1Var);
        if (xxVarC.y()) {
            strK = xxVarC.k(ns1Var, 0);
            strK3 = xxVarC.k(ns1Var, 1);
            strK2 = xxVarC.k(ns1Var, 2);
            i = 7;
        } else {
            String strK4 = null;
            String strK5 = null;
            String strK6 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int i3 = xxVarC.i(ns1Var);
                if (i3 == -1) {
                    z = false;
                } else if (i3 == 0) {
                    strK4 = xxVarC.k(ns1Var, 0);
                    i2 |= 1;
                } else if (i3 == 1) {
                    strK6 = xxVarC.k(ns1Var, 1);
                    i2 |= 2;
                } else {
                    if (i3 != 2) {
                        nh3.a(i3);
                        return null;
                    }
                    strK5 = xxVarC.k(ns1Var, 2);
                    i2 |= 4;
                }
            }
            strK = strK4;
            strK2 = strK5;
            strK3 = strK6;
            i = i2;
        }
        xxVarC.b(ns1Var);
        return new m0(i, strK, strK3, strK2);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public final y82 getDescriptor() {
        return b;
    }

    @Override // defpackage.l92
    public final void serialize(yb0 yb0Var, Object obj) {
        m0 m0Var = (m0) obj;
        yb0Var.getClass();
        m0Var.getClass();
        ns1 ns1Var = b;
        yx yxVarC = yb0Var.c(ns1Var);
        m0.a(m0Var, yxVarC, ns1Var);
        yxVarC.b(ns1Var);
    }

    @Override // defpackage.hp0
    public final y61[] typeParametersSerializers() {
        return hp0.a.a(this);
    }
}
