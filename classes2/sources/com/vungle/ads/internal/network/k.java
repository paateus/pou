package com.vungle.ads.internal.network;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class k extends i32 {
    public final nd1 a;
    public final long b;

    public k(nd1 nd1Var, long j) {
        this.a = nd1Var;
        this.b = j;
    }

    public final long contentLength() {
        return this.b;
    }

    public final nd1 contentType() {
        return this.a;
    }

    public final xn source() {
        throw new IllegalStateException("Cannot read raw response body of a converted body.");
    }
}
