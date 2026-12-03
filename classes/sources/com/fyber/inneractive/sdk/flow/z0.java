package com.fyber.inneractive.sdk.flow;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class z0 {
    public static final z0 c = new z0(null);
    public final int a;
    public final int b;

    public z0(com.fyber.inneractive.sdk.response.e eVar) {
        this.a = -1;
        this.b = -1;
        if (eVar != null) {
            this.a = eVar.L;
            this.b = eVar.K;
        }
    }

    public final boolean a() {
        return this.a >= 0;
    }

    public static z0 a(com.fyber.inneractive.sdk.player.f fVar) {
        if (fVar != null) {
            return fVar.n;
        }
        return c;
    }
}
