package com.vungle.ads.internal.model;

import defpackage.an;
import defpackage.co;
import defpackage.h80;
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
public final class b1 implements hp0 {
    public static final b1 a;
    public static final /* synthetic */ ns1 b;

    static {
        b1 b1Var = new b1();
        a = b1Var;
        ns1 ns1Var = new ns1("com.vungle.ads.internal.model.CommonRequestBody.CSBParam", b1Var, 7);
        ns1Var.k("bidfloor", false);
        ns1Var.k("phase", false);
        ns1Var.k("is_vx_winner", false);
        ns1Var.k("parent_auction_id", false);
        ns1Var.k("creative_id", false);
        ns1Var.k("ad_unit_id", false);
        ns1Var.k("ext", true);
        b = ns1Var;
    }

    @Override // defpackage.hp0
    public final y61[] childSerializers() {
        nr2 nr2Var = nr2.a;
        return new y61[]{h80.a, rz0.a, an.a, nr2Var, nr2Var, nr2Var, co.s(nr2Var)};
    }

    @Override // defpackage.b60
    public final Object deserialize(w40 w40Var) {
        int iS;
        Object objU;
        String str;
        String str2;
        String str3;
        boolean z;
        int i;
        double d;
        w40Var.getClass();
        ns1 ns1Var = b;
        xx xxVarC = w40Var.c(ns1Var);
        Object obj = null;
        if (xxVarC.y()) {
            double dB = xxVarC.B(ns1Var, 0);
            iS = xxVarC.s(ns1Var, 1);
            boolean z2 = xxVarC.z(ns1Var, 2);
            String strK = xxVarC.k(ns1Var, 3);
            String strK2 = xxVarC.k(ns1Var, 4);
            String strK3 = xxVarC.k(ns1Var, 5);
            objU = xxVarC.u(ns1Var, 6, nr2.a, null);
            str = strK3;
            str2 = strK;
            str3 = strK2;
            z = z2;
            i = 127;
            d = dB;
        } else {
            boolean z3 = true;
            iS = 0;
            boolean z4 = false;
            int i2 = 0;
            String strK4 = null;
            String strK5 = null;
            double dB2 = 0.0d;
            Object objU2 = null;
            String strK6 = null;
            while (z3) {
                int i3 = xxVarC.i(ns1Var);
                switch (i3) {
                    case com.samsungapps.plasma.k.b /* -1 */:
                        z3 = false;
                        continue;
                    case 0:
                        dB2 = xxVarC.B(ns1Var, 0);
                        i2 |= 1;
                        break;
                    case 1:
                        iS = xxVarC.s(ns1Var, 1);
                        i2 |= 2;
                        break;
                    case 2:
                        z4 = xxVarC.z(ns1Var, 2);
                        i2 |= 4;
                        break;
                    case 3:
                        strK4 = xxVarC.k(ns1Var, 3);
                        i2 |= 8;
                        break;
                    case 4:
                        strK5 = xxVarC.k(ns1Var, 4);
                        i2 |= 16;
                        break;
                    case 5:
                        strK6 = xxVarC.k(ns1Var, 5);
                        i2 |= 32;
                        break;
                    case 6:
                        objU2 = xxVarC.u(ns1Var, 6, nr2.a, objU2);
                        i2 |= 64;
                        break;
                    default:
                        nh3.a(i3);
                        return obj;
                }
                obj = null;
            }
            objU = objU2;
            str = strK6;
            str2 = strK4;
            str3 = strK5;
            z = z4;
            i = i2;
            d = dB2;
        }
        int i4 = iS;
        xxVarC.b(ns1Var);
        return new d1(i, d, i4, z, str2, str3, str, (String) objU);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public final y82 getDescriptor() {
        return b;
    }

    @Override // defpackage.l92
    public final void serialize(yb0 yb0Var, Object obj) {
        d1 d1Var = (d1) obj;
        yb0Var.getClass();
        d1Var.getClass();
        ns1 ns1Var = b;
        yx yxVarC = yb0Var.c(ns1Var);
        d1.a(d1Var, yxVarC, ns1Var);
        yxVarC.b(ns1Var);
    }

    @Override // defpackage.hp0
    public final y61[] typeParametersSerializers() {
        return hp0.a.a(this);
    }
}
