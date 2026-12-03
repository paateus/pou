package com.google.android.play.core.hsdp.service;

import android.os.Bundle;
import com.google.android.play.core.hsdp.service.HsdpDeepLinkService;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
class zzas implements HsdpDeepLinkService.HsdpDeepLinkServiceListener {
    public final HsdpDeepLinkService.HsdpDeepLinkServiceListener a;

    public zzas(HsdpDeepLinkService.HsdpDeepLinkServiceListener hsdpDeepLinkServiceListener) {
        this.a = hsdpDeepLinkServiceListener;
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpDeepLinkService.HsdpDeepLinkServiceListener
    public void onAffordanceEnded() {
        this.a.onAffordanceEnded();
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpDeepLinkService.HsdpDeepLinkServiceListener
    public void onAffordanceStarted() {
        this.a.onAffordanceStarted();
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpDeepLinkService.HsdpDeepLinkServiceListener
    public void onDeepLinkStarted() {
        this.a.onDeepLinkStarted();
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpDeepLinkService.HsdpDeepLinkServiceListener
    public void onDismissed(Bundle bundle) {
        this.a.onDismissed(bundle);
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpDeepLinkService.HsdpDeepLinkServiceListener
    public void onError(Bundle bundle) {
        this.a.onError(bundle);
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpDeepLinkService.HsdpDeepLinkServiceListener
    public void onShown(Bundle bundle) {
        this.a.onShown(bundle);
    }
}
