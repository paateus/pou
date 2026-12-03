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
public final class v0 implements hp0 {
    public static final v0 a;
    public static final /* synthetic */ ns1 b;

    static {
        v0 v0Var = new v0();
        a = v0Var;
        ns1 ns1Var = new ns1("com.vungle.ads.internal.model.CommonRequestBody.CCPA", v0Var, 1);
        ns1Var.k("status", false);
        b = ns1Var;
    }

    @Override // defpackage.hp0
    public final y61[] childSerializers() {
        return new y61[]{nr2.a};
    }

    @Override // defpackage.b60
    public final Object deserialize(w40 w40Var) {
        String strK;
        w40Var.getClass();
        ns1 ns1Var = b;
        xx xxVarC = w40Var.c(ns1Var);
        int i = 1;
        if (xxVarC.y()) {
            strK = xxVarC.k(ns1Var, 0);
        } else {
            String strK2 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int i3 = xxVarC.i(ns1Var);
                if (i3 == -1) {
                    z = false;
                } else {
                    if (i3 != 0) {
                        nh3.a(i3);
                        return null;
                    }
                    strK2 = xxVarC.k(ns1Var, 0);
                    i2 = 1;
                }
            }
            strK = strK2;
            i = i2;
        }
        xxVarC.b(ns1Var);
        return new x0(i, strK);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public final y82 getDescriptor() {
        return b;
    }

    @Override // defpackage.l92
    public final void serialize(yb0 yb0Var, Object obj) {
        x0 x0Var = (x0) obj;
        yb0Var.getClass();
        x0Var.getClass();
        ns1 ns1Var = b;
        yx yxVarC = yb0Var.c(ns1Var);
        x0.a(x0Var, yxVarC, ns1Var);
        yxVarC.b(ns1Var);
    }

    @Override // defpackage.hp0
    public final y61[] typeParametersSerializers() {
        return hp0.a.a(this);
    }
}
