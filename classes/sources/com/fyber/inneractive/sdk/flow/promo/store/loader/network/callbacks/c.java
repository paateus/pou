package com.fyber.inneractive.sdk.flow.promo.store.loader.network.callbacks;

import com.fyber.inneractive.sdk.flow.promo.store.loader.h;
import com.fyber.inneractive.sdk.network.f0;
import com.fyber.inneractive.sdk.util.IAlog;
import com.google.android.gms.ads.RequestConfiguration;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class c implements f0 {
    public final h a;
    public boolean b = false;
    public final String c;

    public c(h hVar, String str) {
        this.a = hVar;
        this.c = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0077  */
    @Override // com.fyber.inneractive.sdk.network.f0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Exception exc, boolean z) {
        boolean z2;
        String str = (String) obj;
        if (this.b) {
            IAlog.a("StorePromoTemplateCallback: onNetworkResult: the cached response was applied and this one being cached", new Object[0]);
            return;
        }
        IAlog.a("StorePromoTemplateCallback: onNetworkResult: fromCache: " + z, new Object[0]);
        this.b = true;
        if (str != null && exc == null) {
            h hVar = this.a;
            hVar.getClass();
            IAlog.a("StorePromoResourcesLoader: onTemplateDownloaded", new Object[0]);
            hVar.d.c = str;
            hVar.a(null, false, null, null);
            return;
        }
        String str2 = "Unable download store promo template, error: " + (exc != null ? exc.getMessage() != null ? exc.getMessage() : exc.toString() : RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        h hVar2 = this.a;
        com.fyber.inneractive.sdk.flow.promo.store.events.a aVar = com.fyber.inneractive.sdk.flow.promo.store.events.a.DOWNLOAD_RESOURCE_ERROR;
        String str3 = this.c;
        if (com.fyber.inneractive.sdk.flow.promo.store.loader.network.b.TEMPLATE_FAILURE == com.fyber.inneractive.sdk.flow.promo.store.loader.network.b.SCREENSHOT_FAILURE) {
            int i = hVar2.f;
            int i2 = hVar2.g + 1;
            hVar2.g = i2;
            z2 = i - i2 < 2;
        }
        hVar2.a(aVar, z2, str2, str3);
    }
}
