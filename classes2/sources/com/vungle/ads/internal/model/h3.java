package com.vungle.ads.internal.model;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.an;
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
public final class h3 implements hp0 {
    public static final h3 a;
    public static final /* synthetic */ ns1 b;

    static {
        h3 h3Var = new h3();
        a = h3Var;
        ns1 ns1Var = new ns1("com.vungle.ads.internal.model.Placement", h3Var, 3);
        ns1Var.k("placement_ref_id", false);
        ns1Var.k("is_hb", true);
        ns1Var.k(HandleInvocationsFromAdViewer.KEY_AD_TYPE, true);
        b = ns1Var;
    }

    @Override // defpackage.hp0
    public final y61[] childSerializers() {
        nr2 nr2Var = nr2.a;
        return new y61[]{nr2Var, an.a, co.s(nr2Var)};
    }

    @Override // defpackage.b60
    public final Object deserialize(w40 w40Var) {
        String strK;
        Object objU;
        boolean z;
        int i;
        w40Var.getClass();
        ns1 ns1Var = b;
        xx xxVarC = w40Var.c(ns1Var);
        if (xxVarC.y()) {
            strK = xxVarC.k(ns1Var, 0);
            z = xxVarC.z(ns1Var, 1);
            objU = xxVarC.u(ns1Var, 2, nr2.a, null);
            i = 7;
        } else {
            boolean z2 = true;
            boolean z3 = false;
            int i2 = 0;
            strK = null;
            Object objU2 = null;
            while (z2) {
                int i3 = xxVarC.i(ns1Var);
                if (i3 == -1) {
                    z2 = false;
                } else if (i3 == 0) {
                    strK = xxVarC.k(ns1Var, 0);
                    i2 |= 1;
                } else if (i3 == 1) {
                    z3 = xxVarC.z(ns1Var, 1);
                    i2 |= 2;
                } else {
                    if (i3 != 2) {
                        nh3.a(i3);
                        return null;
                    }
                    objU2 = xxVarC.u(ns1Var, 2, nr2.a, objU2);
                    i2 |= 4;
                }
            }
            objU = objU2;
            z = z3;
            i = i2;
        }
        xxVarC.b(ns1Var);
        return new j3(i, strK, z, (String) objU);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public final y82 getDescriptor() {
        return b;
    }

    @Override // defpackage.l92
    public final void serialize(yb0 yb0Var, Object obj) {
        j3 j3Var = (j3) obj;
        yb0Var.getClass();
        j3Var.getClass();
        ns1 ns1Var = b;
        yx yxVarC = yb0Var.c(ns1Var);
        j3.a(j3Var, yxVarC, ns1Var);
        yxVarC.b(ns1Var);
    }

    @Override // defpackage.hp0
    public final y61[] typeParametersSerializers() {
        return hp0.a.a(this);
    }
}
