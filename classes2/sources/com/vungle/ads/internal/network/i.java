package com.vungle.ads.internal.network;

import java.io.IOException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class i extends ak0 {
    public final /* synthetic */ j a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j jVar, xn xnVar) {
        super(xnVar);
        this.a = jVar;
    }

    public final long read(pn pnVar, long j) throws IOException {
        pnVar.getClass();
        try {
            return super.read(pnVar, j);
        } catch (IOException e) {
            this.a.a(e);
            throw e;
        }
    }
}
