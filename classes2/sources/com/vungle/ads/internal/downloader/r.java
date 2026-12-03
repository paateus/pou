package com.vungle.ads.internal.downloader;

import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.u;
import defpackage.j03;
import defpackage.l32;
import defpackage.nm0;
import defpackage.t71;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class r extends t71 implements nm0 {
    public final /* synthetic */ String a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(String str) {
        super(1);
        this.a = str;
    }

    @Override // defpackage.nm0
    public final Object invoke(Object obj) {
        Object objJ = ((l32) obj).j();
        String str = this.a;
        if (l32.h(objJ)) {
            AnalyticsClient.a(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.VM_TEMPLATE_PRE_DOWNLOAD_STATUS, 1L, null, str, 4);
            boolean z = u.a;
            com.vungle.ads.internal.util.t.a("TemplateDownloadManager", "Pre-download succeeded: " + str);
        }
        String str2 = this.a;
        Throwable thE = l32.e(objJ);
        if (thE != null) {
            AnalyticsClient.a(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.VM_TEMPLATE_PRE_DOWNLOAD_STATUS, 2L, null, str2, 4);
            boolean z2 = u.a;
            com.vungle.ads.internal.util.t.b("TemplateDownloadManager", "Pre-download failed: " + str2 + ", error: " + thE.getMessage());
        }
        return j03.a;
    }
}
