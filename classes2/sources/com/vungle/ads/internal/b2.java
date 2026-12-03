package com.vungle.ads.internal;

import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.persistence.FilePreferences;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class b2 extends r1 {
    public final /* synthetic */ ServiceLocator b;

    public b2(ServiceLocator serviceLocator) {
        this.b = serviceLocator;
    }

    @Override // com.vungle.ads.internal.r1
    public final Object a() {
        ServiceLocator serviceLocator = this.b;
        return new VungleApiClient(serviceLocator.a, (com.vungle.ads.internal.platform.f) serviceLocator.a(com.vungle.ads.internal.platform.f.class), (FilePreferences) this.b.a(FilePreferences.class));
    }
}
