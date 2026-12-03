package com.vungle.ads.internal.model;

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
public final class j2 implements hp0 {
    public static final j2 a;
    public static final /* synthetic */ ns1 b;

    static {
        j2 j2Var = new j2();
        a = j2Var;
        ns1 ns1Var = new ns1("com.vungle.ads.internal.model.ConfigPayload.GDPRSettings", j2Var, 6);
        ns1Var.k("is_country_data_protected", true);
        ns1Var.k("consent_title", true);
        ns1Var.k("consent_message", true);
        ns1Var.k("consent_message_version", true);
        ns1Var.k("button_accept", true);
        ns1Var.k("button_deny", true);
        b = ns1Var;
    }

    @Override // defpackage.hp0
    public final y61[] childSerializers() {
        y61 y61VarS = co.s(an.a);
        nr2 nr2Var = nr2.a;
        return new y61[]{y61VarS, co.s(nr2Var), co.s(nr2Var), co.s(nr2Var), co.s(nr2Var), co.s(nr2Var)};
    }

    @Override // defpackage.b60
    public final Object deserialize(w40 w40Var) {
        Object objU;
        Object objU2;
        Object objU3;
        Object objU4;
        Object objU5;
        Object objU6;
        int i;
        w40Var.getClass();
        ns1 ns1Var = b;
        xx xxVarC = w40Var.c(ns1Var);
        Object obj = null;
        if (xxVarC.y()) {
            objU = xxVarC.u(ns1Var, 0, an.a, null);
            nr2 nr2Var = nr2.a;
            objU6 = xxVarC.u(ns1Var, 1, nr2Var, null);
            objU5 = xxVarC.u(ns1Var, 2, nr2Var, null);
            objU3 = xxVarC.u(ns1Var, 3, nr2Var, null);
            objU4 = xxVarC.u(ns1Var, 4, nr2Var, null);
            objU2 = xxVarC.u(ns1Var, 5, nr2Var, null);
            i = 63;
        } else {
            boolean z = true;
            int i2 = 0;
            objU = null;
            Object objU7 = null;
            Object objU8 = null;
            Object objU9 = null;
            Object objU10 = null;
            Object objU11 = null;
            while (z) {
                int i3 = xxVarC.i(ns1Var);
                switch (i3) {
                    case com.samsungapps.plasma.k.b /* -1 */:
                        z = false;
                        continue;
                    case 0:
                        objU = xxVarC.u(ns1Var, 0, an.a, objU);
                        i2 |= 1;
                        break;
                    case 1:
                        objU11 = xxVarC.u(ns1Var, 1, nr2.a, objU11);
                        i2 |= 2;
                        break;
                    case 2:
                        objU10 = xxVarC.u(ns1Var, 2, nr2.a, objU10);
                        i2 |= 4;
                        break;
                    case 3:
                        objU8 = xxVarC.u(ns1Var, 3, nr2.a, objU8);
                        i2 |= 8;
                        break;
                    case 4:
                        objU9 = xxVarC.u(ns1Var, 4, nr2.a, objU9);
                        i2 |= 16;
                        break;
                    case 5:
                        objU7 = xxVarC.u(ns1Var, 5, nr2.a, objU7);
                        i2 |= 32;
                        break;
                    default:
                        nh3.a(i3);
                        return obj;
                }
                obj = null;
            }
            objU2 = objU7;
            objU3 = objU8;
            objU4 = objU9;
            objU5 = objU10;
            objU6 = objU11;
            i = i2;
        }
        xxVarC.b(ns1Var);
        return new l2(i, (Boolean) objU, (String) objU6, (String) objU5, (String) objU3, (String) objU4, (String) objU2);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public final y82 getDescriptor() {
        return b;
    }

    @Override // defpackage.l92
    public final void serialize(yb0 yb0Var, Object obj) {
        l2 l2Var = (l2) obj;
        yb0Var.getClass();
        l2Var.getClass();
        ns1 ns1Var = b;
        yx yxVarC = yb0Var.c(ns1Var);
        l2.a(l2Var, yxVarC, ns1Var);
        yxVarC.b(ns1Var);
    }

    @Override // defpackage.hp0
    public final y61[] typeParametersSerializers() {
        return hp0.a.a(this);
    }
}
