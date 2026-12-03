package com.vungle.ads.internal.model;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.an;
import defpackage.co;
import defpackage.ej;
import defpackage.g12;
import defpackage.gb1;
import defpackage.hp0;
import defpackage.l61;
import defpackage.nh3;
import defpackage.nr2;
import defpackage.ns1;
import defpackage.o91;
import defpackage.q10;
import defpackage.w40;
import defpackage.xx;
import defpackage.y61;
import defpackage.y82;
import defpackage.yb0;
import defpackage.yx;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class c implements hp0 {
    public static final c a;
    public static final /* synthetic */ ns1 b;

    static {
        c cVar = new c();
        a = cVar;
        ns1 ns1Var = new ns1("com.vungle.ads.internal.model.AdPayload", cVar, 7);
        ns1Var.k("ads", true);
        ns1Var.k("config", true);
        ns1Var.k("expiryWindowStart", true);
        ns1Var.k("mraidFiles", true);
        ns1Var.k("incentivizedTextSettings", true);
        ns1Var.k("assetsFullyDownloaded", true);
        ns1Var.k("indexFilePath", true);
        b = ns1Var;
    }

    @Override // defpackage.hp0
    public final y61[] childSerializers() {
        y61 y61VarS = co.s(new ej(q.a));
        y61 y61VarS2 = co.s(v1.a);
        y61 y61VarS3 = co.s(gb1.a);
        l61 l61VarB = g12.b(ConcurrentHashMap.class);
        nr2 nr2Var = nr2.a;
        return new y61[]{y61VarS, y61VarS2, y61VarS3, new q10(l61VarB, null, new y61[]{nr2Var, nr2Var}), new o91(nr2Var, nr2Var), an.a, co.s(nr2Var)};
    }

    @Override // defpackage.b60
    public final Object deserialize(w40 w40Var) {
        Object objU;
        Object objU2;
        boolean z;
        Object objO;
        Object objO2;
        int i;
        Object objU3;
        Object objU4;
        w40Var.getClass();
        ns1 ns1Var = b;
        xx xxVarC = w40Var.c(ns1Var);
        int i2 = 6;
        int i3 = 5;
        char c = 3;
        if (xxVarC.y()) {
            objU = xxVarC.u(ns1Var, 0, new ej(q.a), null);
            objU4 = xxVarC.u(ns1Var, 1, v1.a, null);
            objU3 = xxVarC.u(ns1Var, 2, gb1.a, null);
            l61 l61VarB = g12.b(ConcurrentHashMap.class);
            nr2 nr2Var = nr2.a;
            objO = xxVarC.o(ns1Var, 3, new q10(l61VarB, null, new y61[]{nr2Var, nr2Var}), null);
            objO2 = xxVarC.o(ns1Var, 4, new o91(nr2Var, nr2Var), null);
            boolean z2 = xxVarC.z(ns1Var, 5);
            objU2 = xxVarC.u(ns1Var, 6, nr2Var, null);
            i = Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE;
            z = z2;
        } else {
            boolean z3 = true;
            boolean z4 = false;
            int i4 = 0;
            objU = null;
            Object objU5 = null;
            Object objU6 = null;
            Object objU7 = null;
            Object objO3 = null;
            Object objO4 = null;
            while (z3) {
                int i5 = xxVarC.i(ns1Var);
                switch (i5) {
                    case com.samsungapps.plasma.k.b /* -1 */:
                        z3 = false;
                        i3 = 5;
                    case 0:
                        objU = xxVarC.u(ns1Var, 0, new ej(q.a), objU);
                        i4 |= 1;
                        i2 = 6;
                        i3 = 5;
                        c = 3;
                    case 1:
                        objU6 = xxVarC.u(ns1Var, 1, v1.a, objU6);
                        i4 |= 2;
                        i2 = 6;
                        c = c;
                        i3 = 5;
                    case 2:
                        objU5 = xxVarC.u(ns1Var, 2, gb1.a, objU5);
                        i4 |= 4;
                        i2 = 6;
                        i3 = 5;
                    case 3:
                        l61 l61VarB2 = g12.b(ConcurrentHashMap.class);
                        nr2 nr2Var2 = nr2.a;
                        objO3 = xxVarC.o(ns1Var, 3, new q10(l61VarB2, null, new y61[]{nr2Var2, nr2Var2}), objO3);
                        i4 |= 8;
                        c = 3;
                        i2 = 6;
                        i3 = 5;
                    case 4:
                        nr2 nr2Var3 = nr2.a;
                        objO4 = xxVarC.o(ns1Var, 4, new o91(nr2Var3, nr2Var3), objO4);
                        i4 |= 16;
                        i2 = 6;
                        c = 3;
                    case 5:
                        z4 = xxVarC.z(ns1Var, i3);
                        i4 |= 32;
                        c = 3;
                    case 6:
                        objU7 = xxVarC.u(ns1Var, i2, nr2.a, objU7);
                        i4 |= 64;
                        c = 3;
                    default:
                        nh3.a(i5);
                        return null;
                }
            }
            objU2 = objU7;
            z = z4;
            objO = objO3;
            objO2 = objO4;
            i = i4;
            objU3 = objU5;
            objU4 = objU6;
        }
        xxVarC.b(ns1Var);
        return new i0(i, (List) objU, (w2) objU4, (Long) objU3, (ConcurrentHashMap) objO, (Map) objO2, z, (String) objU2);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public final y82 getDescriptor() {
        return b;
    }

    @Override // defpackage.l92
    public final void serialize(yb0 yb0Var, Object obj) {
        i0 i0Var = (i0) obj;
        yb0Var.getClass();
        i0Var.getClass();
        ns1 ns1Var = b;
        yx yxVarC = yb0Var.c(ns1Var);
        i0.a(i0Var, yxVarC, ns1Var);
        yxVarC.b(ns1Var);
    }

    @Override // defpackage.hp0
    public final y61[] typeParametersSerializers() {
        return hp0.a.a(this);
    }
}
