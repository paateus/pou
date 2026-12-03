package com.vungle.ads.internal;

import defpackage.bn0;
import defpackage.j03;
import defpackage.t71;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class j1 extends t71 implements bn0 {
    public final /* synthetic */ n1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(n1 n1Var) {
        super(2);
        this.a = n1Var;
    }

    @Override // defpackage.bn0
    public final Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        if (iIntValue > 0 && iIntValue2 > 0) {
            this.a.z = iIntValue / iIntValue2;
        }
        return j03.a;
    }
}
