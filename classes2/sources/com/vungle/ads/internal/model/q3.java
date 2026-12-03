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
public final class q3 implements hp0 {
    public static final q3 a;
    public static final /* synthetic */ ns1 b;

    static {
        q3 q3Var = new q3();
        a = q3Var;
        ns1 ns1Var = new ns1("com.vungle.ads.internal.model.UnclosedAd", q3Var, 2);
        ns1Var.k("107", false);
        ns1Var.k("101", true);
        b = ns1Var;
    }

    @Override // defpackage.hp0
    public final y61[] childSerializers() {
        nr2 nr2Var = nr2.a;
        return new y61[]{nr2Var, nr2Var};
    }

    @Override // defpackage.b60
    public final Object deserialize(w40 w40Var) {
        String strK;
        String strK2;
        int i;
        w40Var.getClass();
        ns1 ns1Var = b;
        xx xxVarC = w40Var.c(ns1Var);
        if (xxVarC.y()) {
            strK = xxVarC.k(ns1Var, 0);
            strK2 = xxVarC.k(ns1Var, 1);
            i = 3;
        } else {
            String strK3 = null;
            String strK4 = null;
            boolean z = true;
            int i2 = 0;
            while (z) {
                int i3 = xxVarC.i(ns1Var);
                if (i3 == -1) {
                    z = false;
                } else if (i3 == 0) {
                    strK3 = xxVarC.k(ns1Var, 0);
                    i2 |= 1;
                } else {
                    if (i3 != 1) {
                        nh3.a(i3);
                        return null;
                    }
                    strK4 = xxVarC.k(ns1Var, 1);
                    i2 |= 2;
                }
            }
            strK = strK3;
            strK2 = strK4;
            i = i2;
        }
        xxVarC.b(ns1Var);
        return new s3(i, strK, strK2);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public final y82 getDescriptor() {
        return b;
    }

    @Override // defpackage.l92
    public final void serialize(yb0 yb0Var, Object obj) {
        s3 s3Var = (s3) obj;
        yb0Var.getClass();
        s3Var.getClass();
        ns1 ns1Var = b;
        yx yxVarC = yb0Var.c(ns1Var);
        s3.a(s3Var, yxVarC, ns1Var);
        yxVarC.b(ns1Var);
    }

    @Override // defpackage.hp0
    public final y61[] typeParametersSerializers() {
        return hp0.a.a(this);
    }
}
