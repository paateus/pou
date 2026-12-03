package com.vungle.ads.internal;

import com.vungle.ads.internal.util.PathProvider;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class z1 extends r1 {
    public final /* synthetic */ ServiceLocator b;

    public z1(ServiceLocator serviceLocator) {
        this.b = serviceLocator;
    }

    @Override // com.vungle.ads.internal.r1
    public final Object a() {
        ServiceLocator serviceLocator = this.b;
        return new com.vungle.ads.internal.task.o(serviceLocator.a, (PathProvider) serviceLocator.a(PathProvider.class));
    }
}
