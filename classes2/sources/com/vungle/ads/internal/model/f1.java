package com.vungle.ads.internal.model;

import defpackage.gb1;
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
public final class f1 implements hp0 {
    public static final f1 a;
    public static final /* synthetic */ ns1 b;

    static {
        f1 f1Var = new f1();
        a = f1Var;
        ns1 ns1Var = new ns1("com.vungle.ads.internal.model.CommonRequestBody.GDPR", f1Var, 4);
        ns1Var.k("consent_status", false);
        ns1Var.k("consent_source", false);
        ns1Var.k("consent_timestamp", false);
        ns1Var.k("consent_message_version", false);
        b = ns1Var;
    }

    @Override // defpackage.hp0
    public final y61[] childSerializers() {
        nr2 nr2Var = nr2.a;
        return new y61[]{nr2Var, nr2Var, gb1.a, nr2Var};
    }

    @Override // defpackage.b60
    public final Object deserialize(w40 w40Var) {
        String str;
        String strK;
        int i;
        String str2;
        long j;
        w40Var.getClass();
        ns1 ns1Var = b;
        xx xxVarC = w40Var.c(ns1Var);
        if (xxVarC.y()) {
            String strK2 = xxVarC.k(ns1Var, 0);
            String strK3 = xxVarC.k(ns1Var, 1);
            long jG = xxVarC.G(ns1Var, 2);
            str = strK2;
            strK = xxVarC.k(ns1Var, 3);
            i = 15;
            str2 = strK3;
            j = jG;
        } else {
            String strK4 = null;
            boolean z = true;
            int i2 = 0;
            long jG2 = 0;
            String strK5 = null;
            String strK6 = null;
            while (z) {
                int i3 = xxVarC.i(ns1Var);
                if (i3 == -1) {
                    z = false;
                } else if (i3 == 0) {
                    strK5 = xxVarC.k(ns1Var, 0);
                    i2 |= 1;
                } else if (i3 == 1) {
                    strK4 = xxVarC.k(ns1Var, 1);
                    i2 |= 2;
                } else if (i3 == 2) {
                    jG2 = xxVarC.G(ns1Var, 2);
                    i2 |= 4;
                } else {
                    if (i3 != 3) {
                        nh3.a(i3);
                        return null;
                    }
                    strK6 = xxVarC.k(ns1Var, 3);
                    i2 |= 8;
                }
            }
            str = strK5;
            strK = strK6;
            i = i2;
            str2 = strK4;
            j = jG2;
        }
        xxVarC.b(ns1Var);
        return new h1(i, str, str2, j, strK);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public final y82 getDescriptor() {
        return b;
    }

    @Override // defpackage.l92
    public final void serialize(yb0 yb0Var, Object obj) {
        h1 h1Var = (h1) obj;
        yb0Var.getClass();
        h1Var.getClass();
        ns1 ns1Var = b;
        yx yxVarC = yb0Var.c(ns1Var);
        h1.a(h1Var, yxVarC, ns1Var);
        yxVarC.b(ns1Var);
    }

    @Override // defpackage.hp0
    public final y61[] typeParametersSerializers() {
        return hp0.a.a(this);
    }
}
