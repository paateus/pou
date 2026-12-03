package com.vungle.ads.internal.model;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.co;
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

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class x2 implements hp0 {
    public static final x2 a;
    public static final /* synthetic */ ns1 b;

    static {
        x2 x2Var = new x2();
        a = x2Var;
        ns1 ns1Var = new ns1("com.vungle.ads.internal.model.DeviceNode", x2Var, 11);
        ns1Var.k("make", false);
        ns1Var.k("model", false);
        ns1Var.k("osv", false);
        ns1Var.k("carrier", true);
        ns1Var.k("os", false);
        ns1Var.k("w", false);
        ns1Var.k("h", false);
        ns1Var.k("ua", true);
        ns1Var.k("ifa", true);
        ns1Var.k("lmt", true);
        ns1Var.k("ext", true);
        b = ns1Var;
    }

    @Override // defpackage.hp0
    public final y61[] childSerializers() {
        nr2 nr2Var = nr2.a;
        y61 y61VarS = co.s(nr2Var);
        rz0 rz0Var = rz0.a;
        return new y61[]{nr2Var, nr2Var, nr2Var, y61VarS, nr2Var, rz0Var, rz0Var, co.s(nr2Var), co.s(nr2Var), co.s(rz0Var), co.s(z2.a)};
    }

    @Override // defpackage.b60
    public final Object deserialize(w40 w40Var) {
        String strK;
        int i;
        Object objU;
        Object objU2;
        Object objU3;
        Object objU4;
        Object objU5;
        int i2;
        int i3;
        String str;
        String str2;
        String str3;
        w40Var.getClass();
        ns1 ns1Var = b;
        xx xxVarC = w40Var.c(ns1Var);
        int i4 = 10;
        int i5 = 9;
        int i6 = 4;
        Object objU6 = null;
        if (xxVarC.y()) {
            strK = xxVarC.k(ns1Var, 0);
            String strK2 = xxVarC.k(ns1Var, 1);
            String strK3 = xxVarC.k(ns1Var, 2);
            nr2 nr2Var = nr2.a;
            objU2 = xxVarC.u(ns1Var, 3, nr2Var, null);
            String strK4 = xxVarC.k(ns1Var, 4);
            int iS = xxVarC.s(ns1Var, 5);
            int iS2 = xxVarC.s(ns1Var, 6);
            objU3 = xxVarC.u(ns1Var, 7, nr2Var, null);
            objU = xxVarC.u(ns1Var, 8, nr2Var, null);
            objU4 = xxVarC.u(ns1Var, 9, rz0.a, null);
            objU5 = xxVarC.u(ns1Var, 10, z2.a, null);
            i2 = iS2;
            i3 = iS;
            str = strK4;
            str2 = strK3;
            str3 = strK2;
            i = 2047;
        } else {
            boolean z = true;
            int i7 = 0;
            int iS3 = 0;
            int iS4 = 0;
            strK = null;
            Object objU7 = null;
            Object objU8 = null;
            Object objU9 = null;
            Object objU10 = null;
            String strK5 = null;
            String strK6 = null;
            String strK7 = null;
            while (z) {
                int i8 = xxVarC.i(ns1Var);
                switch (i8) {
                    case com.samsungapps.plasma.k.b /* -1 */:
                        z = false;
                        i4 = 10;
                    case 0:
                        i7 |= 1;
                        strK = xxVarC.k(ns1Var, 0);
                        i4 = 10;
                        i5 = 9;
                    case 1:
                        strK7 = xxVarC.k(ns1Var, 1);
                        i7 |= 2;
                        i4 = 10;
                        i5 = 9;
                    case 2:
                        strK6 = xxVarC.k(ns1Var, 2);
                        i7 |= 4;
                        i4 = 10;
                        i5 = 9;
                    case 3:
                        objU8 = xxVarC.u(ns1Var, 3, nr2.a, objU8);
                        i7 |= 8;
                        i4 = 10;
                        i5 = 9;
                    case 4:
                        strK5 = xxVarC.k(ns1Var, i6);
                        i7 |= 16;
                    case 5:
                        iS4 = xxVarC.s(ns1Var, 5);
                        i7 |= 32;
                        i6 = 4;
                    case 6:
                        iS3 = xxVarC.s(ns1Var, 6);
                        i7 |= 64;
                        i6 = 4;
                    case 7:
                        objU9 = xxVarC.u(ns1Var, 7, nr2.a, objU9);
                        i7 |= Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE;
                        i6 = 4;
                    case 8:
                        objU7 = xxVarC.u(ns1Var, 8, nr2.a, objU7);
                        i7 |= 256;
                        i6 = 4;
                    case 9:
                        objU6 = xxVarC.u(ns1Var, i5, rz0.a, objU6);
                        i7 |= 512;
                        i6 = 4;
                    case 10:
                        objU10 = xxVarC.u(ns1Var, i4, z2.a, objU10);
                        i7 |= 1024;
                        i6 = 4;
                    default:
                        nh3.a(i8);
                        return null;
                }
            }
            i = i7;
            objU = objU7;
            objU2 = objU8;
            objU3 = objU9;
            objU4 = objU6;
            objU5 = objU10;
            i2 = iS3;
            i3 = iS4;
            str = strK5;
            str2 = strK6;
            str3 = strK7;
        }
        String str4 = strK;
        xxVarC.b(ns1Var);
        return new c3(i, str4, str3, str2, (String) objU2, str, i3, i2, (String) objU3, (String) objU, (Integer) objU4, (b3) objU5);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public final y82 getDescriptor() {
        return b;
    }

    @Override // defpackage.l92
    public final void serialize(yb0 yb0Var, Object obj) {
        c3 c3Var = (c3) obj;
        yb0Var.getClass();
        c3Var.getClass();
        ns1 ns1Var = b;
        yx yxVarC = yb0Var.c(ns1Var);
        c3.a(c3Var, yxVarC, ns1Var);
        yxVarC.b(ns1Var);
    }

    @Override // defpackage.hp0
    public final y61[] typeParametersSerializers() {
        return hp0.a.a(this);
    }
}
