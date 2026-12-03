package com.unity3d.ads.adplayer;

import defpackage.a20;
import defpackage.h20;
import defpackage.i20;
import defpackage.o20;
import defpackage.p20;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AdPlayerScope implements o20 {
    private final /* synthetic */ o20 $$delegate_0;
    private final h20 defaultDispatcher;
    private final i20 sdkErrorHandler;

    public AdPlayerScope(h20 h20Var, i20 i20Var) {
        h20Var.getClass();
        i20Var.getClass();
        this.$$delegate_0 = p20.a(h20Var.plus(i20Var));
        this.defaultDispatcher = h20Var;
        this.sdkErrorHandler = i20Var;
    }

    @Override // defpackage.o20
    public a20 getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }
}
