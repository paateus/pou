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
public final class d0 implements hp0 {
    public static final d0 a;
    public static final /* synthetic */ ns1 b;

    static {
        d0 d0Var = new d0();
        a = d0Var;
        ns1 ns1Var = new ns1("com.vungle.ads.internal.model.AdPayload.WebViewSettings", d0Var, 3);
        ns1Var.k("allow_file_access_from_file_urls", true);
        ns1Var.k("allow_universal_access_from_file_urls", true);
        ns1Var.k("layer_type", true);
        b = ns1Var;
    }

    @Override // defpackage.hp0
    public final y61[] childSerializers() {
        an anVar = an.a;
        return new y61[]{co.s(anVar), co.s(anVar), co.s(rz0.a)};
    }

    @Override // defpackage.b60
    public final Object deserialize(w40 w40Var) {
        Object objU;
        Object objU2;
        int i;
        Object objU3;
        w40Var.getClass();
        ns1 ns1Var = b;
        xx xxVarC = w40Var.c(ns1Var);
        if (xxVarC.y()) {
            an anVar = an.a;
            objU3 = xxVarC.u(ns1Var, 0, anVar, null);
            objU = xxVarC.u(ns1Var, 1, anVar, null);
            objU2 = xxVarC.u(ns1Var, 2, rz0.a, null);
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
                    objU5 = xxVarC.u(ns1Var, 0, an.a, objU5);
                    i2 |= 1;
                } else if (i3 == 1) {
                    objU = xxVarC.u(ns1Var, 1, an.a, objU);
                    i2 |= 2;
                } else {
                    if (i3 != 2) {
                        nh3.a(i3);
                        return null;
                    }
                    objU4 = xxVarC.u(ns1Var, 2, rz0.a, objU4);
                    i2 |= 4;
                }
            }
            objU2 = objU4;
            i = i2;
            objU3 = objU5;
        }
        xxVarC.b(ns1Var);
        return new f0(i, (Boolean) objU3, (Boolean) objU, (Integer) objU2);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public final y82 getDescriptor() {
        return b;
    }

    @Override // defpackage.l92
    public final void serialize(yb0 yb0Var, Object obj) {
        f0 f0Var = (f0) obj;
        yb0Var.getClass();
        f0Var.getClass();
        ns1 ns1Var = b;
        yx yxVarC = yb0Var.c(ns1Var);
        f0.a(f0Var, yxVarC, ns1Var);
        yxVarC.b(ns1Var);
    }

    @Override // defpackage.hp0
    public final y61[] typeParametersSerializers() {
        return hp0.a.a(this);
    }
}
