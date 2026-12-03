package com.vungle.ads.internal.model;

import defpackage.co;
import defpackage.gb1;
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
public final class d2 implements hp0 {
    public static final d2 a;
    public static final /* synthetic */ ns1 b;

    static {
        d2 d2Var = new d2();
        a = d2Var;
        ns1 ns1Var = new ns1("com.vungle.ads.internal.model.ConfigPayload.ConfigSettings", d2Var, 1);
        ns1Var.k("refresh_interval", true);
        b = ns1Var;
    }

    @Override // defpackage.hp0
    public final y61[] childSerializers() {
        return new y61[]{co.s(gb1.a)};
    }

    @Override // defpackage.b60
    public final Object deserialize(w40 w40Var) {
        Object objU;
        w40Var.getClass();
        ns1 ns1Var = b;
        xx xxVarC = w40Var.c(ns1Var);
        int i = 1;
        if (xxVarC.y()) {
            objU = xxVarC.u(ns1Var, 0, gb1.a, null);
        } else {
            boolean z = true;
            int i2 = 0;
            objU = null;
            while (z) {
                int i3 = xxVarC.i(ns1Var);
                if (i3 == -1) {
                    z = false;
                } else {
                    if (i3 != 0) {
                        nh3.a(i3);
                        return null;
                    }
                    objU = xxVarC.u(ns1Var, 0, gb1.a, objU);
                    i2 = 1;
                }
            }
            i = i2;
        }
        xxVarC.b(ns1Var);
        return new f2(i, (Long) objU);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public final y82 getDescriptor() {
        return b;
    }

    @Override // defpackage.l92
    public final void serialize(yb0 yb0Var, Object obj) {
        f2 f2Var = (f2) obj;
        yb0Var.getClass();
        f2Var.getClass();
        ns1 ns1Var = b;
        yx yxVarC = yb0Var.c(ns1Var);
        f2.a(f2Var, yxVarC, ns1Var);
        yxVarC.b(ns1Var);
    }

    @Override // defpackage.hp0
    public final y61[] typeParametersSerializers() {
        return hp0.a.a(this);
    }
}
