package com.vungle.ads.fpd;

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
public final class Location$$serializer implements hp0 {
    public static final Location$$serializer INSTANCE;
    public static final /* synthetic */ y82 descriptor;

    static {
        Location$$serializer location$$serializer = new Location$$serializer();
        INSTANCE = location$$serializer;
        descriptor = new ns1("com.vungle.ads.fpd.Location", location$$serializer, 0);
    }

    @Override // defpackage.hp0
    public y61[] childSerializers() {
        return new y61[0];
    }

    @Override // defpackage.b60
    public Location deserialize(w40 w40Var) {
        int i;
        w40Var.getClass();
        y82 descriptor2 = getDescriptor();
        xx xxVarC = w40Var.c(descriptor2);
        if (xxVarC.y() || (i = xxVarC.i(descriptor2)) == -1) {
            xxVarC.b(descriptor2);
            return new Location(0, null);
        }
        nh3.a(i);
        return null;
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public y82 getDescriptor() {
        return descriptor;
    }

    @Override // defpackage.l92
    public void serialize(yb0 yb0Var, Location location) {
        yb0Var.getClass();
        location.getClass();
        y82 descriptor2 = getDescriptor();
        yx yxVarC = yb0Var.c(descriptor2);
        Location.write$Self(location, yxVarC, descriptor2);
        yxVarC.b(descriptor2);
    }

    @Override // defpackage.hp0
    public y61[] typeParametersSerializers() {
        return hp0.a.a(this);
    }
}
