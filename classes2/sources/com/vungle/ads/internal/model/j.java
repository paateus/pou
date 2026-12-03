package com.vungle.ads.internal.model;

import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import defpackage.co;
import defpackage.ej;
import defpackage.h80;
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
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class j implements hp0 {
    public static final j a;
    public static final /* synthetic */ ns1 b;

    static {
        j jVar = new j();
        a = jVar;
        ns1 ns1Var = new ns1("com.vungle.ads.internal.model.AdPayload.CSBResponse", jVar, 3);
        ns1Var.k(InAppPurchaseMetaData.KEY_PRICE, true);
        ns1Var.k("nurls", true);
        ns1Var.k("lurls", true);
        b = ns1Var;
    }

    @Override // defpackage.hp0
    public final y61[] childSerializers() {
        y61 y61VarS = co.s(h80.a);
        nr2 nr2Var = nr2.a;
        return new y61[]{y61VarS, co.s(new ej(nr2Var)), co.s(new ej(nr2Var))};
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
            objU = xxVarC.u(ns1Var, 0, h80.a, null);
            nr2 nr2Var = nr2.a;
            objU3 = xxVarC.u(ns1Var, 1, new ej(nr2Var), null);
            objU2 = xxVarC.u(ns1Var, 2, new ej(nr2Var), null);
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
                    objU = xxVarC.u(ns1Var, 0, h80.a, objU);
                    i2 |= 1;
                } else if (i3 == 1) {
                    objU5 = xxVarC.u(ns1Var, 1, new ej(nr2.a), objU5);
                    i2 |= 2;
                } else {
                    if (i3 != 2) {
                        nh3.a(i3);
                        return null;
                    }
                    objU4 = xxVarC.u(ns1Var, 2, new ej(nr2.a), objU4);
                    i2 |= 4;
                }
            }
            objU2 = objU4;
            objU3 = objU5;
            i = i2;
        }
        xxVarC.b(ns1Var);
        return new l(i, (Double) objU, (List) objU3, (List) objU2);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public final y82 getDescriptor() {
        return b;
    }

    @Override // defpackage.l92
    public final void serialize(yb0 yb0Var, Object obj) {
        l lVar = (l) obj;
        yb0Var.getClass();
        lVar.getClass();
        ns1 ns1Var = b;
        yx yxVarC = yb0Var.c(ns1Var);
        l.a(lVar, yxVarC, ns1Var);
        yxVarC.b(ns1Var);
    }

    @Override // defpackage.hp0
    public final y61[] typeParametersSerializers() {
        return hp0.a.a(this);
    }
}
