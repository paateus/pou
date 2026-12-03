package com.vungle.ads.internal.signals;

import com.vungle.ads.internal.model.q3;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ej;
import defpackage.gb1;
import defpackage.hp0;
import defpackage.nh3;
import defpackage.nr2;
import defpackage.ns1;
import defpackage.rz0;
import defpackage.w40;
import defpackage.xx;
import defpackage.y61;
import defpackage.y82;
import defpackage.yb0;
import defpackage.yx;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class a implements hp0 {
    public static final a a;
    public static final /* synthetic */ ns1 b;

    static {
        a aVar = new a();
        a = aVar;
        ns1 ns1Var = new ns1("com.vungle.ads.internal.signals.SessionData", aVar, 12);
        ns1Var.k("103", false);
        ns1Var.k("101", true);
        ns1Var.k("100", true);
        ns1Var.k("106", true);
        ns1Var.k("102", true);
        ns1Var.k("104", true);
        ns1Var.k("105", true);
        ns1Var.k("112", true);
        ns1Var.k("113", true);
        ns1Var.k("114", true);
        ns1Var.k("115", true);
        ns1Var.k("116", true);
        b = ns1Var;
    }

    @Override // defpackage.hp0
    public final y61[] childSerializers() {
        ej ejVar = new ej(k.a);
        ej ejVar2 = new ej(q3.a);
        rz0 rz0Var = rz0.a;
        gb1 gb1Var = gb1.a;
        return new y61[]{rz0Var, nr2.a, gb1Var, ejVar, gb1Var, rz0Var, ejVar2, rz0Var, rz0Var, rz0Var, rz0Var, rz0Var};
    }

    @Override // defpackage.b60
    public final Object deserialize(w40 w40Var) {
        int i;
        int i2;
        Object objO;
        Object objO2;
        int iS;
        int i3;
        int i4;
        int i5;
        int i6;
        int iS2;
        long j;
        String str;
        long j2;
        w40Var.getClass();
        ns1 ns1Var = b;
        xx xxVarC = w40Var.c(ns1Var);
        int i7 = 10;
        Object objO3 = null;
        if (xxVarC.y()) {
            int iS3 = xxVarC.s(ns1Var, 0);
            String strK = xxVarC.k(ns1Var, 1);
            long jG = xxVarC.G(ns1Var, 2);
            objO = xxVarC.o(ns1Var, 3, new ej(k.a), null);
            long jG2 = xxVarC.G(ns1Var, 4);
            int iS4 = xxVarC.s(ns1Var, 5);
            objO2 = xxVarC.o(ns1Var, 6, new ej(q3.a), null);
            int iS5 = xxVarC.s(ns1Var, 7);
            int iS6 = xxVarC.s(ns1Var, 8);
            int iS7 = xxVarC.s(ns1Var, 9);
            i = iS3;
            iS = xxVarC.s(ns1Var, 10);
            i3 = iS7;
            i4 = iS5;
            i5 = iS6;
            i6 = iS4;
            iS2 = xxVarC.s(ns1Var, 11);
            j = jG2;
            str = strK;
            i2 = 4095;
            j2 = jG;
        } else {
            int i8 = 11;
            boolean z = true;
            int iS8 = 0;
            int i9 = 0;
            int iS9 = 0;
            int iS10 = 0;
            int iS11 = 0;
            int iS12 = 0;
            String strK2 = null;
            long jG3 = 0;
            long jG4 = 0;
            int iS13 = 0;
            int iS14 = 0;
            Object objO4 = null;
            while (z) {
                int i10 = xxVarC.i(ns1Var);
                switch (i10) {
                    case com.samsungapps.plasma.k.b /* -1 */:
                        z = false;
                        i7 = 10;
                    case 0:
                        iS8 = xxVarC.s(ns1Var, 0);
                        i9 |= 1;
                        i8 = 11;
                        i7 = 10;
                    case 1:
                        strK2 = xxVarC.k(ns1Var, 1);
                        i9 |= 2;
                        i8 = 11;
                        i7 = 10;
                    case 2:
                        jG4 = xxVarC.G(ns1Var, 2);
                        i9 |= 4;
                        i8 = 11;
                        i7 = 10;
                    case 3:
                        objO4 = xxVarC.o(ns1Var, 3, new ej(k.a), objO4);
                        i9 |= 8;
                        i8 = 11;
                        i7 = 10;
                    case 4:
                        jG3 = xxVarC.G(ns1Var, 4);
                        i9 |= 16;
                        i8 = 11;
                        i7 = 10;
                    case 5:
                        iS11 = xxVarC.s(ns1Var, 5);
                        i9 |= 32;
                        i8 = 11;
                        i7 = 10;
                    case 6:
                        objO3 = xxVarC.o(ns1Var, 6, new ej(q3.a), objO3);
                        i9 |= 64;
                        i8 = 11;
                        i7 = 10;
                    case 7:
                        iS9 = xxVarC.s(ns1Var, 7);
                        i9 |= Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE;
                    case 8:
                        iS10 = xxVarC.s(ns1Var, 8);
                        i9 |= 256;
                    case 9:
                        iS14 = xxVarC.s(ns1Var, 9);
                        i9 |= 512;
                    case 10:
                        iS13 = xxVarC.s(ns1Var, i7);
                        i9 |= 1024;
                    case 11:
                        iS12 = xxVarC.s(ns1Var, i8);
                        i9 |= 2048;
                    default:
                        nh3.a(i10);
                        return null;
                }
            }
            i = iS8;
            i2 = i9;
            objO = objO4;
            objO2 = objO3;
            iS = iS13;
            i3 = iS14;
            i4 = iS9;
            i5 = iS10;
            i6 = iS11;
            iS2 = iS12;
            j = jG3;
            str = strK2;
            j2 = jG4;
        }
        xxVarC.b(ns1Var);
        return new c(i2, i, str, j2, (List) objO, j, i6, (List) objO2, i4, i5, i3, iS, iS2);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public final y82 getDescriptor() {
        return b;
    }

    @Override // defpackage.l92
    public final void serialize(yb0 yb0Var, Object obj) {
        c cVar = (c) obj;
        yb0Var.getClass();
        cVar.getClass();
        ns1 ns1Var = b;
        yx yxVarC = yb0Var.c(ns1Var);
        c.a(cVar, yxVarC, ns1Var);
        yxVarC.b(ns1Var);
    }

    @Override // defpackage.hp0
    public final y61[] typeParametersSerializers() {
        return hp0.a.a(this);
    }
}
