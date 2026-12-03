package com.vungle.ads.internal;

import com.vungle.ads.internal.util.PathProvider;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class u1 extends r1 {
    public final /* synthetic */ ServiceLocator b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(ServiceLocator serviceLocator) {
        super(false);
        this.b = serviceLocator;
    }

    @Override // com.vungle.ads.internal.r1
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final com.vungle.ads.internal.downloader.i a() {
        return new com.vungle.ads.internal.downloader.i(((com.vungle.ads.internal.executor.d) ((com.vungle.ads.internal.executor.a) this.b.a(com.vungle.ads.internal.executor.a.class))).f, (PathProvider) this.b.a(PathProvider.class));
    }
}
