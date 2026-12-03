package com.unity3d.ads.core.domain.billing;

import com.android.billingclient.api.BillingClient;
import defpackage.l32;
import defpackage.n32;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class IsBillingClientAvailable {
    public final boolean invoke() {
        Object objB;
        try {
            objB = l32.b(BillingClient.class);
        } catch (Throwable th) {
            l32.a aVar = l32.b;
            objB = l32.b(n32.a(th));
        }
        return l32.h(objB);
    }
}
