package com.vungle.ads.fpd;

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
public final class SessionContext$$serializer implements hp0 {
    public static final SessionContext$$serializer INSTANCE;
    public static final /* synthetic */ y82 descriptor;

    static {
        SessionContext$$serializer sessionContext$$serializer = new SessionContext$$serializer();
        INSTANCE = sessionContext$$serializer;
        ns1 ns1Var = new ns1("com.vungle.ads.fpd.SessionContext", sessionContext$$serializer, 1);
        ns1Var.k("level_percentile", true);
        descriptor = ns1Var;
    }

    @Override // defpackage.hp0
    public y61[] childSerializers() {
        return new y61[]{co.s(fh0.a)};
    }

    @Override // defpackage.b60
    public SessionContext deserialize(w40 w40Var) {
        Object objU;
        w40Var.getClass();
        y82 descriptor2 = getDescriptor();
        xx xxVarC = w40Var.c(descriptor2);
        int i = 1;
        if (xxVarC.y()) {
            objU = xxVarC.u(descriptor2, 0, fh0.a, null);
        } else {
            boolean z = true;
            int i2 = 0;
            objU = null;
            while (z) {
                int i3 = xxVarC.i(descriptor2);
                if (i3 == -1) {
                    z = false;
                } else {
                    if (i3 != 0) {
                        nh3.a(i3);
                        return null;
                    }
                    objU = xxVarC.u(descriptor2, 0, fh0.a, objU);
                    i2 = 1;
                }
            }
            i = i2;
        }
        xxVarC.b(descriptor2);
        return new SessionContext(i, (Float) objU, null);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public y82 getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.l92
    public void serialize(yb0 yb0Var, SessionContext sessionContext) {
        yb0Var.getClass();
        sessionContext.getClass();
        y82 descriptor2 = getDescriptor();
        yx yxVarC = yb0Var.c(descriptor2);
        SessionContext.write$Self(sessionContext, yxVarC, descriptor2);
        yxVarC.b(descriptor2);
    }

    @Override // defpackage.hp0
    public y61[] typeParametersSerializers() {
        return hp0.a.a(this);
    }
}
