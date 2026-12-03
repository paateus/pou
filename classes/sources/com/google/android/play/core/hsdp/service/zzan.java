package com.google.android.play.core.hsdp.service;

import android.app.Activity;
import android.os.Bundle;
import com.google.android.play.core.hsdp.service.HsdpDeepLinkService;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzan extends zzas {
    public final /* synthetic */ Activity b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Map e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzan(zzat zzatVar, HsdpDeepLinkService.HsdpDeepLinkServiceListener hsdpDeepLinkServiceListener, Activity activity, String str, String str2, Map map) {
        super(hsdpDeepLinkServiceListener);
        this.b = activity;
        this.c = str;
        this.d = str2;
        this.e = map;
        Objects.requireNonNull(zzatVar);
    }

    @Override // com.google.android.play.core.hsdp.service.zzas, com.google.android.play.core.hsdp.service.HsdpDeepLinkService.HsdpDeepLinkServiceListener
    public final void onAffordanceEnded() {
        throw new UnsupportedOperationException("HPOA service should not be called in service based HSDP.");
    }

    @Override // com.google.android.play.core.hsdp.service.zzas, com.google.android.play.core.hsdp.service.HsdpDeepLinkService.HsdpDeepLinkServiceListener
    public final void onAffordanceStarted() {
        throw new UnsupportedOperationException("HPOA service should not be called in service based HSDP.");
    }

    @Override // com.google.android.play.core.hsdp.service.zzas, com.google.android.play.core.hsdp.service.HsdpDeepLinkService.HsdpDeepLinkServiceListener
    public final void onDeepLinkStarted() {
        throw new UnsupportedOperationException("HSDP Activity should not be started in service based HSDP.");
    }

    @Override // com.google.android.play.core.hsdp.service.zzas, com.google.android.play.core.hsdp.service.HsdpDeepLinkService.HsdpDeepLinkServiceListener
    public final void onError(Bundle bundle) {
        final Activity activity = this.b;
        final String str = this.c;
        final String str2 = this.d;
        final Map map = this.e;
        activity.runOnUiThread(new Runnable() { // from class: com.google.android.play.core.hsdp.service.zzam
            @Override // java.lang.Runnable
            public final void run() {
                activity.startActivityForResult(zzq.a(str, str2, map), 0);
            }
        });
        super.onError(bundle);
    }
}
