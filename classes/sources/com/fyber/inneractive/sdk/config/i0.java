package com.fyber.inneractive.sdk.config;

import com.fyber.inneractive.sdk.util.IAlog;
import com.google.android.gms.ads.RequestConfiguration;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class i0 implements com.fyber.inneractive.sdk.network.f0 {
    public final /* synthetic */ IAConfigManager a;

    public i0(IAConfigManager iAConfigManager) {
        this.a = iAConfigManager;
    }

    @Override // com.fyber.inneractive.sdk.network.f0
    public final void a(Object obj, Exception exc, boolean z) throws NumberFormatException {
        com.fyber.inneractive.sdk.config.global.l lVar = (com.fyber.inneractive.sdk.config.global.l) obj;
        if (lVar != null) {
            IAlog.a("calling mergeRemoteFeaturesConfig fromCache: %b", Boolean.valueOf(z));
            IAConfigManager iAConfigManager = this.a;
            iAConfigManager.z.a = lVar;
            if (!z) {
                iAConfigManager.N.a(true, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                IAConfigManager.Q.F.a(iAConfigManager.N);
            }
            IAConfigManager iAConfigManager2 = this.a;
            iAConfigManager2.J.f = iAConfigManager2.N;
            return;
        }
        if (exc != null) {
            if (exc instanceof com.fyber.inneractive.sdk.network.g) {
                IAlog.a("remote features config not modified", new Object[0]);
                IAConfigManager iAConfigManager3 = this.a;
                iAConfigManager3.N.a(true, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                IAConfigManager.Q.F.a(iAConfigManager3.N);
                return;
            }
            IAlog.a("Config manager: Error getting or parsing remote config. Resetting configurable features", new Object[0]);
            IAConfigManager iAConfigManager4 = this.a;
            IAConfigManager iAConfigManager5 = IAConfigManager.Q;
            iAConfigManager4.getClass();
            new com.fyber.inneractive.sdk.network.w(com.fyber.inneractive.sdk.network.t.FATAL_FEATURES_CONFIG_ERROR).a("exception", exc.getClass().getName(), "message", exc.getLocalizedMessage()).a((String) null);
        }
    }
}
