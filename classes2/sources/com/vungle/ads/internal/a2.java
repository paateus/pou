package com.vungle.ads.internal;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class a2 extends r1 {
    public final /* synthetic */ ServiceLocator b;

    public a2(ServiceLocator serviceLocator) {
        this.b = serviceLocator;
    }

    @Override // com.vungle.ads.internal.r1
    public final Object a() {
        return new com.vungle.ads.internal.task.r((com.vungle.ads.internal.task.d) this.b.a(com.vungle.ads.internal.task.d.class), ((com.vungle.ads.internal.executor.d) ((com.vungle.ads.internal.executor.a) this.b.a(com.vungle.ads.internal.executor.a.class))).c, new com.vungle.ads.internal.task.h());
    }
}
