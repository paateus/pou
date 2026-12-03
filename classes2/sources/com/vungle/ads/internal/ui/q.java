package com.vungle.ads.internal.ui;

import defpackage.bn0;
import defpackage.j03;
import defpackage.t71;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class q extends t71 implements bn0 {
    public final /* synthetic */ x a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(x xVar) {
        super(2);
        this.a = xVar;
    }

    @Override // defpackage.bn0
    public final Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String str = (String) obj2;
        str.getClass();
        this.a.a(str, iIntValue);
        return j03.a;
    }
}
