package com.vungle.ads.internal.network;

import defpackage.co;
import defpackage.hp0;
import defpackage.nh3;
import defpackage.nr2;
import defpackage.ns1;
import defpackage.o91;
import defpackage.rz0;
import defpackage.w40;
import defpackage.xx;
import defpackage.y61;
import defpackage.y82;
import defpackage.yb0;
import defpackage.yx;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class b implements hp0 {
    public static final b a;
    public static final /* synthetic */ ns1 b;

    static {
        b bVar = new b();
        a = bVar;
        ns1 ns1Var = new ns1("com.vungle.ads.internal.network.FailedTpat", bVar, 6);
        ns1Var.k("method", true);
        ns1Var.k("headers", true);
        ns1Var.k("body", true);
        ns1Var.k("retryAttempt", true);
        ns1Var.k("retryCount", false);
        ns1Var.k("tpatKey", true);
        b = ns1Var;
    }

    @Override // defpackage.hp0
    public final y61[] childSerializers() {
        nr2 nr2Var = nr2.a;
        y61 y61VarS = co.s(new o91(nr2Var, nr2Var));
        y61 y61VarS2 = co.s(nr2Var);
        y61 y61VarS3 = co.s(nr2Var);
        rz0 rz0Var = rz0.a;
        return new y61[]{e.a, y61VarS, y61VarS2, rz0Var, rz0Var, y61VarS3};
    }

    @Override // defpackage.b60
    public final Object deserialize(w40 w40Var) {
        Object objO;
        Object objU;
        int i;
        int i2;
        Object objU2;
        Object objU3;
        int i3;
        w40Var.getClass();
        ns1 ns1Var = b;
        xx xxVarC = w40Var.c(ns1Var);
        int i4 = 5;
        Object obj = null;
        if (xxVarC.y()) {
            objO = xxVarC.o(ns1Var, 0, e.a, null);
            nr2 nr2Var = nr2.a;
            objU3 = xxVarC.u(ns1Var, 1, new o91(nr2Var, nr2Var), null);
            objU2 = xxVarC.u(ns1Var, 2, nr2Var, null);
            int iS = xxVarC.s(ns1Var, 3);
            int iS2 = xxVarC.s(ns1Var, 4);
            objU = xxVarC.u(ns1Var, 5, nr2Var, null);
            i = iS;
            i2 = iS2;
            i3 = 63;
        } else {
            boolean z = true;
            int iS3 = 0;
            int iS4 = 0;
            int i5 = 0;
            objO = null;
            Object objU4 = null;
            Object objU5 = null;
            Object objU6 = null;
            while (z) {
                int i6 = xxVarC.i(ns1Var);
                switch (i6) {
                    case com.samsungapps.plasma.k.b /* -1 */:
                        z = false;
                    case 0:
                        objO = xxVarC.o(ns1Var, 0, e.a, objO);
                        i5 |= 1;
                        i4 = 5;
                        obj = null;
                    case 1:
                        nr2 nr2Var2 = nr2.a;
                        objU6 = xxVarC.u(ns1Var, 1, new o91(nr2Var2, nr2Var2), objU6);
                        i5 |= 2;
                        i4 = 5;
                        obj = null;
                    case 2:
                        objU5 = xxVarC.u(ns1Var, 2, nr2.a, objU5);
                        i5 |= 4;
                        obj = null;
                    case 3:
                        iS3 = xxVarC.s(ns1Var, 3);
                        i5 |= 8;
                        obj = null;
                    case 4:
                        iS4 = xxVarC.s(ns1Var, 4);
                        i5 |= 16;
                        obj = null;
                    case 5:
                        objU4 = xxVarC.u(ns1Var, i4, nr2.a, objU4);
                        i5 |= 32;
                        obj = null;
                    default:
                        nh3.a(i6);
                        return obj;
                }
            }
            objU = objU4;
            i = iS3;
            i2 = iS4;
            objU2 = objU5;
            objU3 = objU6;
            i3 = i5;
        }
        xxVarC.b(ns1Var);
        return new d(i3, (g) objO, (Map) objU3, (String) objU2, i, i2, (String) objU);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public final y82 getDescriptor() {
        return b;
    }

    @Override // defpackage.l92
    public final void serialize(yb0 yb0Var, Object obj) {
        d dVar = (d) obj;
        yb0Var.getClass();
        dVar.getClass();
        ns1 ns1Var = b;
        yx yxVarC = yb0Var.c(ns1Var);
        d.a(dVar, yxVarC, ns1Var);
        yxVarC.b(ns1Var);
    }

    @Override // defpackage.hp0
    public final y61[] typeParametersSerializers() {
        return hp0.a.a(this);
    }
}
