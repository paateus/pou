package com.unity3d.ads.core.data.repository;

import defpackage.hk2;
import defpackage.kg1;
import defpackage.qn;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidAdRevenueRepository implements AdRevenueRepository {
    private final kg1 adRevenueEvents = hk2.a(0, 64, qn.b);

    @Override // com.unity3d.ads.core.data.repository.AdRevenueRepository
    public kg1 getAdRevenueEvents() {
        return this.adRevenueEvents;
    }
}
