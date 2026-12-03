package com.vungle.ads.fpd;

import com.samsungapps.plasma.k;
import defpackage.co;
import defpackage.hp0;
import defpackage.nh3;
import defpackage.nr2;
import defpackage.ns1;
import defpackage.o91;
import defpackage.w40;
import defpackage.xx;
import defpackage.y61;
import defpackage.y82;
import defpackage.yb0;
import defpackage.yx;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class FirstPartyData$$serializer implements hp0 {
    public static final FirstPartyData$$serializer INSTANCE;
    public static final /* synthetic */ y82 descriptor;

    static {
        FirstPartyData$$serializer firstPartyData$$serializer = new FirstPartyData$$serializer();
        INSTANCE = firstPartyData$$serializer;
        ns1 ns1Var = new ns1("com.vungle.ads.fpd.FirstPartyData", firstPartyData$$serializer, 6);
        ns1Var.k("model_version", true);
        ns1Var.k("session_context", true);
        ns1Var.k("demographic", true);
        ns1Var.k("location", true);
        ns1Var.k("revenue", true);
        ns1Var.k("custom_data", true);
        descriptor = ns1Var;
    }

    @Override // defpackage.hp0
    public y61[] childSerializers() {
        nr2 nr2Var = nr2.a;
        return new y61[]{nr2Var, co.s(SessionContext$$serializer.INSTANCE), co.s(Demographic$$serializer.INSTANCE), co.s(Location$$serializer.INSTANCE), co.s(Revenue$$serializer.INSTANCE), co.s(new o91(nr2Var, nr2Var))};
    }

    @Override // defpackage.b60
    public FirstPartyData deserialize(w40 w40Var) {
        String strK;
        Object objU;
        Object objU2;
        Object objU3;
        Object objU4;
        Object objU5;
        int i;
        w40Var.getClass();
        y82 descriptor2 = getDescriptor();
        xx xxVarC = w40Var.c(descriptor2);
        int i2 = 0;
        FirstPartyData firstPartyData = null;
        if (xxVarC.y()) {
            strK = xxVarC.k(descriptor2, 0);
            objU5 = xxVarC.u(descriptor2, 1, SessionContext$$serializer.INSTANCE, null);
            objU4 = xxVarC.u(descriptor2, 2, Demographic$$serializer.INSTANCE, null);
            objU2 = xxVarC.u(descriptor2, 3, Location$$serializer.INSTANCE, null);
            objU3 = xxVarC.u(descriptor2, 4, Revenue$$serializer.INSTANCE, null);
            nr2 nr2Var = nr2.a;
            objU = xxVarC.u(descriptor2, 5, new o91(nr2Var, nr2Var), null);
            i = 63;
        } else {
            int i3 = 1;
            int i4 = 0;
            strK = null;
            Object objU6 = null;
            Object objU7 = null;
            Object objU8 = null;
            Object objU9 = null;
            Object objU10 = null;
            while (i3 != 0) {
                int i5 = xxVarC.i(descriptor2);
                switch (i5) {
                    case k.b /* -1 */:
                        i3 = i2;
                    case 0:
                        strK = xxVarC.k(descriptor2, i2);
                        i4 |= 1;
                        firstPartyData = null;
                    case 1:
                        objU10 = xxVarC.u(descriptor2, 1, SessionContext$$serializer.INSTANCE, objU10);
                        i4 |= 2;
                        i2 = 0;
                        firstPartyData = null;
                    case 2:
                        objU9 = xxVarC.u(descriptor2, 2, Demographic$$serializer.INSTANCE, objU9);
                        i4 |= 4;
                        i2 = 0;
                        firstPartyData = null;
                    case 3:
                        objU7 = xxVarC.u(descriptor2, 3, Location$$serializer.INSTANCE, objU7);
                        i4 |= 8;
                        i2 = 0;
                        firstPartyData = null;
                    case 4:
                        objU8 = xxVarC.u(descriptor2, 4, Revenue$$serializer.INSTANCE, objU8);
                        i4 |= 16;
                        i2 = 0;
                        firstPartyData = null;
                    case 5:
                        nr2 nr2Var2 = nr2.a;
                        objU6 = xxVarC.u(descriptor2, 5, new o91(nr2Var2, nr2Var2), objU6);
                        i4 |= 32;
                        i2 = 0;
                        firstPartyData = null;
                    default:
                        nh3.a(i5);
                        return firstPartyData;
                }
            }
            objU = objU6;
            objU2 = objU7;
            objU3 = objU8;
            objU4 = objU9;
            objU5 = objU10;
            i = i4;
        }
        String str = strK;
        xxVarC.b(descriptor2);
        return new FirstPartyData(i, str, (SessionContext) objU5, (Demographic) objU4, (Location) objU2, (Revenue) objU3, (Map) objU, null);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public y82 getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.l92
    public void serialize(yb0 yb0Var, FirstPartyData firstPartyData) {
        yb0Var.getClass();
        firstPartyData.getClass();
        y82 descriptor2 = getDescriptor();
        yx yxVarC = yb0Var.c(descriptor2);
        FirstPartyData.write$Self(firstPartyData, yxVarC, descriptor2);
        yxVarC.b(descriptor2);
    }

    @Override // defpackage.hp0
    public y61[] typeParametersSerializers() {
        return hp0.a.a(this);
    }
}
