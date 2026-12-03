package com.fyber.inneractive.sdk.flow.promo.store.loader;

import com.google.android.gms.ads.RequestConfiguration;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d implements Runnable {
    public final /* synthetic */ String a;
    public final /* synthetic */ e b;

    public d(e eVar, String str) {
        this.b = eVar;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g gVar = this.b.a;
        String str = this.a;
        com.fyber.inneractive.sdk.flow.promo.c cVar = gVar.a;
        if (cVar != null) {
            try {
                cVar.loadDataWithBaseURL(null, str, "text/html", "UTF-8", null);
            } catch (Throwable th) {
                if (gVar.e != null) {
                    gVar.e.a(com.fyber.inneractive.sdk.network.events.b.WEB_VIEW_CRASH_ERROR, "Unable to load data: " + th.getMessage(), RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                }
            }
        }
    }
}
