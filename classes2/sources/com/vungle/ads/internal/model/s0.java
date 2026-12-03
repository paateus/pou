package com.vungle.ads.internal.model;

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
public final class s0 implements hp0 {
    public static final s0 a;
    public static final /* synthetic */ ns1 b;

    static {
        s0 s0Var = new s0();
        a = s0Var;
        ns1 ns1Var = new ns1("com.vungle.ads.internal.model.CommonRequestBody.AdSizeParam", s0Var, 2);
        ns1Var.k("w", false);
        ns1Var.k("h", false);
        b = ns1Var;
    }

    @Override // defpackage.hp0
    public final y61[] childSerializers() {
        rz0 rz0Var = rz0.a;
        return new y61[]{rz0Var, rz0Var};
    }

    @Override // defpackage.b60
    public final Object deserialize(w40 w40Var) {
        int iS;
        int iS2;
        int i;
        w40Var.getClass();
        ns1 ns1Var = b;
        xx xxVarC = w40Var.c(ns1Var);
        if (xxVarC.y()) {
            iS = xxVarC.s(ns1Var, 0);
            iS2 = xxVarC.s(ns1Var, 1);
            i = 3;
        } else {
            boolean z = true;
            iS = 0;
            int iS3 = 0;
            int i2 = 0;
            while (z) {
                int i3 = xxVarC.i(ns1Var);
                if (i3 == -1) {
                    z = false;
                } else if (i3 == 0) {
                    iS = xxVarC.s(ns1Var, 0);
                    i2 |= 1;
                } else {
                    if (i3 != 1) {
                        nh3.a(i3);
                        return null;
                    }
                    iS3 = xxVarC.s(ns1Var, 1);
                    i2 |= 2;
                }
            }
            iS2 = iS3;
            i = i2;
        }
        xxVarC.b(ns1Var);
        return new u0(i, iS, iS2);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public final y82 getDescriptor() {
        return b;
    }

    @Override // defpackage.l92
    public final void serialize(yb0 yb0Var, Object obj) {
        u0 u0Var = (u0) obj;
        yb0Var.getClass();
        u0Var.getClass();
        ns1 ns1Var = b;
        yx yxVarC = yb0Var.c(ns1Var);
        u0.a(u0Var, yxVarC, ns1Var);
        yxVarC.b(ns1Var);
    }

    @Override // defpackage.hp0
    public final y61[] typeParametersSerializers() {
        return hp0.a.a(this);
    }
}
