package com.vungle.ads.fpd;

import defpackage.an;
import defpackage.co;
import defpackage.fh0;
import defpackage.hp0;
import defpackage.nh3;
import defpackage.ns1;
import defpackage.w40;
import defpackage.xx;
import defpackage.y61;
import defpackage.y82;
import defpackage.yb0;
import defpackage.yx;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class Revenue$$serializer implements hp0 {
    public static final Revenue$$serializer INSTANCE;
    public static final /* synthetic */ y82 descriptor;

    static {
        Revenue$$serializer revenue$$serializer = new Revenue$$serializer();
        INSTANCE = revenue$$serializer;
        ns1 ns1Var = new ns1("com.vungle.ads.fpd.Revenue", revenue$$serializer, 4);
        ns1Var.k("iaa_revenue_usd", true);
        ns1Var.k("iap_revenue_usd", true);
        ns1Var.k("total_revenue_usd", true);
        ns1Var.k("is_user_a_purchaser", true);
        descriptor = ns1Var;
    }

    @Override // defpackage.hp0
    public y61[] childSerializers() {
        fh0 fh0Var = fh0.a;
        return new y61[]{co.s(fh0Var), co.s(fh0Var), co.s(fh0Var), co.s(an.a)};
    }

    @Override // defpackage.b60
    public Revenue deserialize(w40 w40Var) {
        Object objU;
        Object objU2;
        Object objU3;
        int i;
        Object objU4;
        w40Var.getClass();
        y82 descriptor2 = getDescriptor();
        xx xxVarC = w40Var.c(descriptor2);
        if (xxVarC.y()) {
            fh0 fh0Var = fh0.a;
            objU4 = xxVarC.u(descriptor2, 0, fh0Var, null);
            Object objU5 = xxVarC.u(descriptor2, 1, fh0Var, null);
            objU = xxVarC.u(descriptor2, 2, fh0Var, null);
            objU3 = xxVarC.u(descriptor2, 3, an.a, null);
            objU2 = objU5;
            i = 15;
        } else {
            boolean z = true;
            int i2 = 0;
            objU = null;
            Object objU6 = null;
            objU2 = null;
            Object objU7 = null;
            while (z) {
                int i3 = xxVarC.i(descriptor2);
                if (i3 == -1) {
                    z = false;
                } else if (i3 == 0) {
                    objU7 = xxVarC.u(descriptor2, 0, fh0.a, objU7);
                    i2 |= 1;
                } else if (i3 == 1) {
                    objU2 = xxVarC.u(descriptor2, 1, fh0.a, objU2);
                    i2 |= 2;
                } else if (i3 == 2) {
                    objU = xxVarC.u(descriptor2, 2, fh0.a, objU);
                    i2 |= 4;
                } else {
                    if (i3 != 3) {
                        nh3.a(i3);
                        return null;
                    }
                    objU6 = xxVarC.u(descriptor2, 3, an.a, objU6);
                    i2 |= 8;
                }
            }
            objU3 = objU6;
            i = i2;
            objU4 = objU7;
        }
        xxVarC.b(descriptor2);
        return new Revenue(i, (Float) objU4, (Float) objU2, (Float) objU, (Boolean) objU3, null);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public y82 getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.l92
    public void serialize(yb0 yb0Var, Revenue revenue) {
        yb0Var.getClass();
        revenue.getClass();
        y82 descriptor2 = getDescriptor();
        yx yxVarC = yb0Var.c(descriptor2);
        Revenue.write$Self(revenue, yxVarC, descriptor2);
        yxVarC.b(descriptor2);
    }

    @Override // defpackage.hp0
    public y61[] typeParametersSerializers() {
        return hp0.a.a(this);
    }
}
