package com.vungle.ads.internal.model;

import defpackage.co;
import defpackage.hp0;
import defpackage.nh3;
import defpackage.nr2;
import defpackage.ns1;
import defpackage.o91;
import defpackage.w40;
import defpackage.xx;
import defpackage.y61;
import defpackage.y82;
import defpackage.yb0;
import defpackage.yx;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class t implements hp0 {
    public static final t a;
    public static final /* synthetic */ ns1 b;

    static {
        t tVar = new t();
        a = tVar;
        ns1 ns1Var = new ns1("com.vungle.ads.internal.model.AdPayload.TemplateSettings", tVar, 2);
        ns1Var.k("normal_replacements", true);
        ns1Var.k("cacheable_replacements", true);
        b = ns1Var;
    }

    @Override // defpackage.hp0
    public final y61[] childSerializers() {
        nr2 nr2Var = nr2.a;
        return new y61[]{co.s(new o91(nr2Var, nr2Var)), co.s(new o91(nr2Var, m.a))};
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
            nr2 nr2Var = nr2.a;
            objU = xxVarC.u(ns1Var, 0, new o91(nr2Var, nr2Var), null);
            objU2 = xxVarC.u(ns1Var, 1, new o91(nr2Var, m.a), null);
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
                    nr2 nr2Var2 = nr2.a;
                    objU = xxVarC.u(ns1Var, 0, new o91(nr2Var2, nr2Var2), objU);
                    i2 |= 1;
                } else {
                    if (i3 != 1) {
                        nh3.a(i3);
                        return null;
                    }
                    objU3 = xxVarC.u(ns1Var, 1, new o91(nr2.a, m.a), objU3);
                    i2 |= 2;
                }
            }
            objU2 = objU3;
            i = i2;
        }
        xxVarC.b(ns1Var);
        return new v(i, (Map) objU, (Map) objU2);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public final y82 getDescriptor() {
        return b;
    }

    @Override // defpackage.l92
    public final void serialize(yb0 yb0Var, Object obj) {
        v vVar = (v) obj;
        yb0Var.getClass();
        vVar.getClass();
        ns1 ns1Var = b;
        yx yxVarC = yb0Var.c(ns1Var);
        v.a(vVar, yxVarC, ns1Var);
        yxVarC.b(ns1Var);
    }

    @Override // defpackage.hp0
    public final y61[] typeParametersSerializers() {
        return hp0.a.a(this);
    }
}
