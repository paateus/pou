package com.unity3d.ads.core.domain;

import defpackage.a20;
import defpackage.h;
import defpackage.i20;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class CleanUpWhenOpportunityExpires$special$$inlined$CoroutineExceptionHandler$1 extends h implements i20 {
    final /* synthetic */ CleanUpWhenOpportunityExpires this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CleanUpWhenOpportunityExpires$special$$inlined$CoroutineExceptionHandler$1(i20.b bVar, CleanUpWhenOpportunityExpires cleanUpWhenOpportunityExpires) {
        super(bVar);
        this.this$0 = cleanUpWhenOpportunityExpires;
    }

    @Override // defpackage.i20
    public void handleException(a20 a20Var, Throwable th) {
        this.this$0.logger.debug("CleanUpExpiredOpportunity: " + th.getMessage());
    }
}
