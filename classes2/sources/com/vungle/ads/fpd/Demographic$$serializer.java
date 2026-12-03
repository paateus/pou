package com.vungle.ads.fpd;

import com.fyber.inneractive.sdk.external.InneractiveMediationDefs;
import defpackage.co;
import defpackage.hp0;
import defpackage.nh3;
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
public final class Demographic$$serializer implements hp0 {
    public static final Demographic$$serializer INSTANCE;
    public static final /* synthetic */ y82 descriptor;

    static {
        Demographic$$serializer demographic$$serializer = new Demographic$$serializer();
        INSTANCE = demographic$$serializer;
        ns1 ns1Var = new ns1("com.vungle.ads.fpd.Demographic", demographic$$serializer, 2);
        ns1Var.k("age_range", true);
        ns1Var.k(InneractiveMediationDefs.KEY_GENDER, true);
        descriptor = ns1Var;
    }

    @Override // defpackage.hp0
    public y61[] childSerializers() {
        rz0 rz0Var = rz0.a;
        return new y61[]{co.s(rz0Var), co.s(rz0Var)};
    }

    @Override // defpackage.b60
    public Demographic deserialize(w40 w40Var) {
        Object objU;
        int i;
        Object objU2;
        w40Var.getClass();
        y82 descriptor2 = getDescriptor();
        xx xxVarC = w40Var.c(descriptor2);
        if (xxVarC.y()) {
            rz0 rz0Var = rz0.a;
            objU2 = xxVarC.u(descriptor2, 0, rz0Var, null);
            objU = xxVarC.u(descriptor2, 1, rz0Var, null);
            i = 3;
        } else {
            boolean z = true;
            int i2 = 0;
            objU = null;
            Object objU3 = null;
            while (z) {
                int i3 = xxVarC.i(descriptor2);
                if (i3 == -1) {
                    z = false;
                } else if (i3 == 0) {
                    objU3 = xxVarC.u(descriptor2, 0, rz0.a, objU3);
                    i2 |= 1;
                } else {
                    if (i3 != 1) {
                        nh3.a(i3);
                        return null;
                    }
                    objU = xxVarC.u(descriptor2, 1, rz0.a, objU);
                    i2 |= 2;
                }
            }
            i = i2;
            objU2 = objU3;
        }
        xxVarC.b(descriptor2);
        return new Demographic(i, (Integer) objU2, (Integer) objU, null);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public y82 getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.l92
    public void serialize(yb0 yb0Var, Demographic demographic) {
        yb0Var.getClass();
        demographic.getClass();
        y82 descriptor2 = getDescriptor();
        yx yxVarC = yb0Var.c(descriptor2);
        Demographic.write$Self(demographic, yxVarC, descriptor2);
        yxVarC.b(descriptor2);
    }

    @Override // defpackage.hp0
    public y61[] typeParametersSerializers() {
        return hp0.a.a(this);
    }
}
