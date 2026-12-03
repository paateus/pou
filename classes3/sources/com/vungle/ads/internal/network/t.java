package com.vungle.ads.internal.network;

import defpackage.nd1;
import defpackage.pn;
import defpackage.u22;
import defpackage.wn;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class t extends u22 {
    public final /* synthetic */ u22 a;
    public final /* synthetic */ pn b;

    public t(u22 u22Var, pn pnVar) {
        this.a = u22Var;
        this.b = pnVar;
    }

    @Override // defpackage.u22
    public final long contentLength() {
        return this.b.size();
    }

    @Override // defpackage.u22
    public final nd1 contentType() {
        return this.a.contentType();
    }

    @Override // defpackage.u22
    public final void writeTo(wn wnVar) {
        wnVar.getClass();
        wnVar.i0(this.b.a0());
    }
}
