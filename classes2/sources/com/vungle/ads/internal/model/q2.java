package com.vungle.ads.internal.model;

import defpackage.an;
import defpackage.co;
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
public final class q2 implements hp0 {
    public static final q2 a;
    public static final /* synthetic */ ns1 b;

    static {
        q2 q2Var = new q2();
        a = q2Var;
        ns1 ns1Var = new ns1("com.vungle.ads.internal.model.ConfigPayload.LogMetricsSettings", q2Var, 2);
        ns1Var.k("error_log_level", true);
        ns1Var.k("metrics_is_enabled", true);
        b = ns1Var;
    }

    @Override // defpackage.hp0
    public final y61[] childSerializers() {
        return new y61[]{co.s(rz0.a), co.s(an.a)};
    }

    @Override // defpackage.b60
    public final Object deserialize(w40 w40Var) {
        Object objU;
        Object objU2;
        int i;
        w40Var.getClass();
        ns1 ns1Var = b;
        xx xxVarC = w40Var.c(ns1Var);
        if (xxVarC.y()) {
            objU = xxVarC.u(ns1Var, 0, rz0.a, null);
            objU2 = xxVarC.u(ns1Var, 1, an.a, null);
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            objU = null;
            Object objU3 = null;
            while (z) {
                int i3 = xxVarC.i(ns1Var);
                if (i3 == -1) {
                    z = false;
                } else if (i3 == 0) {
                    objU = xxVarC.u(ns1Var, 0, rz0.a, objU);
                    i2 |= 1;
                } else {
                    if (i3 != 1) {
                        nh3.a(i3);
                        return null;
                    }
                    objU3 = xxVarC.u(ns1Var, 1, an.a, objU3);
                    i2 |= 2;
                }
            }
            objU2 = objU3;
            i = i2;
        }
        xxVarC.b(ns1Var);
        return new s2(i, (Integer) objU, (Boolean) objU2);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public final y82 getDescriptor() {
        return b;
    }

    @Override // defpackage.l92
    public final void serialize(yb0 yb0Var, Object obj) {
        s2 s2Var = (s2) obj;
        yb0Var.getClass();
        s2Var.getClass();
        ns1 ns1Var = b;
        yx yxVarC = yb0Var.c(ns1Var);
        s2.a(s2Var, yxVarC, ns1Var);
        yxVarC.b(ns1Var);
    }

    @Override // defpackage.hp0
    public final y61[] typeParametersSerializers() {
        return hp0.a.a(this);
    }
}
