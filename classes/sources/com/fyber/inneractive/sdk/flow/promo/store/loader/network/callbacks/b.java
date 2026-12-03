package com.fyber.inneractive.sdk.flow.promo.store.loader.network.callbacks;

import com.fyber.inneractive.sdk.flow.promo.store.loader.h;
import com.fyber.inneractive.sdk.network.f0;
import com.fyber.inneractive.sdk.util.IAlog;
import com.google.android.gms.ads.RequestConfiguration;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b implements f0 {
    public final h a;
    public final com.fyber.inneractive.sdk.flow.promo.store.model.b b;
    public final String c;
    public final int d;

    public b(com.fyber.inneractive.sdk.flow.promo.store.model.b bVar, String str, h hVar) {
        this.b = bVar;
        this.c = str;
        this.a = hVar;
        this.d = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00a2  */
    @Override // com.fyber.inneractive.sdk.network.f0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Exception exc, boolean z) {
        boolean z2;
        String str = (String) obj;
        if (str != null && exc == null) {
            h hVar = this.a;
            com.fyber.inneractive.sdk.flow.promo.store.model.b bVar = this.b;
            int i = this.d;
            hVar.getClass();
            IAlog.a("StorePromoResourcesLoader: onAssetDownloaded: type: %s, sortIndex: %s", bVar, Integer.valueOf(i));
            com.fyber.inneractive.sdk.flow.promo.store.model.c cVar = hVar.d;
            cVar.a.add(new com.fyber.inneractive.sdk.flow.promo.store.model.a(str, bVar, i));
            if (bVar == com.fyber.inneractive.sdk.flow.promo.store.model.b.SCREENSHOT) {
                cVar.i++;
            }
            hVar.a(null, false, null, null);
            return;
        }
        com.fyber.inneractive.sdk.flow.promo.store.events.a aVar = exc instanceof com.fyber.inneractive.sdk.flow.promo.store.loader.network.exception.a ? com.fyber.inneractive.sdk.flow.promo.store.events.a.FILE_SIZE_EXCEEDS_LIMIT : com.fyber.inneractive.sdk.flow.promo.store.events.a.DOWNLOAD_RESOURCE_ERROR;
        String str2 = "Unable download store promo asset type: " + this.b + ", error: " + (exc != null ? exc.getMessage() != null ? exc.getMessage() : exc.toString() : RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        h hVar2 = this.a;
        String str3 = this.c;
        int i2 = a.a[this.b.ordinal()];
        if ((i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? com.fyber.inneractive.sdk.flow.promo.store.loader.network.b.UNKNOWN_FAILURE : com.fyber.inneractive.sdk.flow.promo.store.loader.network.b.RATING_ICON_FAILURE : com.fyber.inneractive.sdk.flow.promo.store.loader.network.b.VIDEO_FAILURE : com.fyber.inneractive.sdk.flow.promo.store.loader.network.b.SCREENSHOT_FAILURE : com.fyber.inneractive.sdk.flow.promo.store.loader.network.b.APP_ICON_FAILURE) == com.fyber.inneractive.sdk.flow.promo.store.loader.network.b.SCREENSHOT_FAILURE) {
            int i3 = hVar2.f;
            int i4 = hVar2.g + 1;
            hVar2.g = i4;
            z2 = i3 - i4 < 2;
        }
        hVar2.a(aVar, z2, str2, str3);
    }

    public b(com.fyber.inneractive.sdk.flow.promo.store.model.b bVar, String str, h hVar, int i) {
        this.b = bVar;
        this.c = str;
        this.a = hVar;
        this.d = i;
    }
}
