package com.vungle.ads;

import android.content.Context;
import com.vungle.ads.internal.ServiceLocator;
import com.vungle.ads.internal.executor.a;
import defpackage.lm0;
import defpackage.t71;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class VungleBannerView$willPresentAdView$$inlined$inject$1 extends t71 implements lm0 {
    public final /* synthetic */ Context a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VungleBannerView$willPresentAdView$$inlined$inject$1(Context context) {
        super(0);
        this.a = context;
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [com.vungle.ads.internal.executor.a, java.lang.Object] */
    @Override // defpackage.lm0
    public final a invoke() {
        return ServiceLocator.d.a(this.a).getService(a.class);
    }
}
