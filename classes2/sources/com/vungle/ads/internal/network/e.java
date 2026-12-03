package com.vungle.ads.internal.network;

import defpackage.hc0;
import defpackage.hp0;
import defpackage.w40;
import defpackage.y61;
import defpackage.y82;
import defpackage.yb0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class e implements hp0 {
    public static final e a = new e();
    public static final /* synthetic */ hc0 b;

    static {
        hc0 hc0Var = new hc0("com.vungle.ads.internal.network.HttpMethod", 2);
        hc0Var.k("GET", false);
        hc0Var.k("POST", false);
        b = hc0Var;
    }

    @Override // defpackage.hp0
    public final y61[] childSerializers() {
        return new y61[0];
    }

    @Override // defpackage.b60
    public final Object deserialize(w40 w40Var) {
        w40Var.getClass();
        return g.values()[w40Var.v(b)];
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public final y82 getDescriptor() {
        return b;
    }

    @Override // defpackage.l92
    public final void serialize(yb0 yb0Var, Object obj) {
        g gVar = (g) obj;
        yb0Var.getClass();
        gVar.getClass();
        yb0Var.t(b, gVar.ordinal());
    }

    @Override // defpackage.hp0
    public final y61[] typeParametersSerializers() {
        return hp0.a.a(this);
    }
}
