package com.fyber.inneractive.sdk.network;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class o1 extends l {
    public final h32 g;

    public o1(l lVar, h32 h32Var) {
        this.g = h32Var;
        this.d = lVar.d;
        this.c = lVar.c;
        this.e = lVar.e;
        this.a = lVar.a;
    }

    @Override // com.fyber.inneractive.sdk.network.l
    public final void a() {
        super.a();
        h32 h32Var = this.g;
        if (h32Var != null) {
            h32Var.close();
        }
    }
}
