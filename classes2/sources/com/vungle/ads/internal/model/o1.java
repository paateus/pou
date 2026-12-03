package com.vungle.ads.internal.model;

import defpackage.co;
import defpackage.ej;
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
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class o1 implements hp0 {
    public static final o1 a;
    public static final /* synthetic */ ns1 b;

    static {
        o1 o1Var = new o1();
        a = o1Var;
        ns1 ns1Var = new ns1("com.vungle.ads.internal.model.CommonRequestBody.RequestParam", o1Var, 7);
        ns1Var.k("placements", true);
        ns1Var.k("ad_size", true);
        ns1Var.k("ad_start_time", true);
        ns1Var.k("app_id", true);
        ns1Var.k("placement_reference_id", true);
        ns1Var.k("user", true);
        ns1Var.k("csb", true);
        b = ns1Var;
    }

    @Override // defpackage.hp0
    public final y61[] childSerializers() {
        nr2 nr2Var = nr2.a;
        return new y61[]{co.s(new ej(nr2Var)), co.s(s0.a), co.s(gb1.a), co.s(nr2Var), co.s(nr2Var), co.s(nr2Var), co.s(b1.a)};
    }

    @Override // defpackage.b60
    public final Object deserialize(w40 w40Var) {
        Object objU;
        Object objU2;
        Object objU3;
        Object objU4;
        Object objU5;
        Object objU6;
        Object objU7;
        int i;
        w40Var.getClass();
        ns1 ns1Var = b;
        xx xxVarC = w40Var.c(ns1Var);
        int i2 = 6;
        boolean z = false;
        Object objU8 = null;
        if (xxVarC.y()) {
            nr2 nr2Var = nr2.a;
            objU = xxVarC.u(ns1Var, 0, new ej(nr2Var), null);
            objU2 = xxVarC.u(ns1Var, 1, s0.a, null);
            objU7 = xxVarC.u(ns1Var, 2, gb1.a, null);
            objU5 = xxVarC.u(ns1Var, 3, nr2Var, null);
            objU6 = xxVarC.u(ns1Var, 4, nr2Var, null);
            objU4 = xxVarC.u(ns1Var, 5, nr2Var, null);
            objU3 = xxVarC.u(ns1Var, 6, b1.a, null);
            i = 127;
        } else {
            boolean z2 = true;
            int i3 = 0;
            objU = null;
            Object objU9 = null;
            Object objU10 = null;
            Object objU11 = null;
            Object objU12 = null;
            Object objU13 = null;
            while (z2) {
                int i4 = xxVarC.i(ns1Var);
                switch (i4) {
                    case com.samsungapps.plasma.k.b /* -1 */:
                        z2 = z;
                        i2 = 6;
                    case 0:
                        objU = xxVarC.u(ns1Var, 0, new ej(nr2.a), objU);
                        i3 |= 1;
                        z = false;
                        i2 = 6;
                    case 1:
                        objU8 = xxVarC.u(ns1Var, 1, s0.a, objU8);
                        i3 |= 2;
                        z = false;
                    case 2:
                        objU13 = xxVarC.u(ns1Var, 2, gb1.a, objU13);
                        i3 |= 4;
                        z = false;
                    case 3:
                        objU11 = xxVarC.u(ns1Var, 3, nr2.a, objU11);
                        i3 |= 8;
                        z = false;
                    case 4:
                        objU12 = xxVarC.u(ns1Var, 4, nr2.a, objU12);
                        i3 |= 16;
                        z = false;
                    case 5:
                        objU10 = xxVarC.u(ns1Var, 5, nr2.a, objU10);
                        i3 |= 32;
                        z = false;
                    case 6:
                        objU9 = xxVarC.u(ns1Var, i2, b1.a, objU9);
                        i3 |= 64;
                        z = false;
                    default:
                        nh3.a(i4);
                        return null;
                }
            }
            objU2 = objU8;
            objU3 = objU9;
            objU4 = objU10;
            objU5 = objU11;
            objU6 = objU12;
            objU7 = objU13;
            i = i3;
        }
        xxVarC.b(ns1Var);
        return new q1(i, (List) objU, (u0) objU2, (Long) objU7, (String) objU5, (String) objU6, (String) objU4, (d1) objU3);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public final y82 getDescriptor() {
        return b;
    }

    @Override // defpackage.l92
    public final void serialize(yb0 yb0Var, Object obj) {
        q1 q1Var = (q1) obj;
        yb0Var.getClass();
        q1Var.getClass();
        ns1 ns1Var = b;
        yx yxVarC = yb0Var.c(ns1Var);
        q1.a(q1Var, yxVarC, ns1Var);
        yxVarC.b(ns1Var);
    }

    @Override // defpackage.hp0
    public final y61[] typeParametersSerializers() {
        return hp0.a.a(this);
    }
}
