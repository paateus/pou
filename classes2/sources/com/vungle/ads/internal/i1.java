package com.vungle.ads.internal;

import android.view.View;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class i1 implements y0 {
    public final /* synthetic */ n1 a;

    public i1(n1 n1Var) {
        this.a = n1Var;
    }

    @Override // com.vungle.ads.internal.y0
    public final void onImpression(View view) throws Throwable {
        boolean z = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a("NativeAdInternal", "ImpressionTracker checked the native ad view become visible.");
        n1 n1Var = this.a;
        n1Var.getClass();
        n1.a(n1Var, "checkpoint.0");
        n1Var.a(11, (Map) null);
        n1 n1Var2 = this.a;
        long j = n1Var2.r.get() ? 3L : 2L;
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        i2 i2Var = new i2(Sdk.SDKMetric.SDKMetricType.AD_VISIBILITY);
        i2Var.c = Long.valueOf(j);
        AnalyticsClient.a(analyticsClient, i2Var, n1Var2.m, 4);
        com.vungle.ads.internal.util.t.a("NativeAdInternal", "Log metric AD_VISIBILITY: " + j);
    }

    @Override // com.vungle.ads.internal.y0
    public final void onViewInvisible(View view) throws Throwable {
        if (this.a.r.getAndSet(true)) {
            return;
        }
        boolean z = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a("NativeAdInternal", "ImpressionTracker checked the native ad view invisible on play, log AD_VISIBILITY_INVISIBLE.");
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        i2 i2Var = new i2(Sdk.SDKMetric.SDKMetricType.AD_VISIBILITY);
        i2Var.c = 1L;
        AnalyticsClient.a(analyticsClient, i2Var, this.a.m, 4);
    }
}
