package com.vungle.ads.internal.network;

import com.vungle.ads.UserAgentError;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.j2;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class w implements k00 {
    public final /* synthetic */ VungleApiClient a;
    public final /* synthetic */ j2 b;

    public w(VungleApiClient vungleApiClient, j2 j2Var) {
        this.a = vungleApiClient;
        this.b = j2Var;
    }

    public final void accept(Object obj) throws Throwable {
        String str;
        String property = (String) obj;
        if ((property == null || property.length() == 0) && ((str = this.a.i) == null || str.length() == 0)) {
            ((com.vungle.ads.internal.platform.c) this.a.b).getClass();
            property = System.getProperty("http.agent");
        }
        if (property == null || property.length() == 0) {
            boolean z = u.a;
            t.b("VungleApiClient", "All UA sources failed, logging USER_AGENT_ERROR");
            new UserAgentError().logErrorNoReturnValue$vungle_ads_release();
        } else {
            this.b.d();
            AnalyticsClient.a(AnalyticsClient.INSTANCE, this.b, (com.vungle.ads.internal.util.s) null, 6);
            this.a.i = property;
        }
    }
}
