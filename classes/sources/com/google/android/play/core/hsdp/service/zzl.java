package com.google.android.play.core.hsdp.service;

import android.util.Log;
import com.google.android.play.core.hsdp.service.HsdpDeepLinkService;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzl extends zzm {
    public final /* synthetic */ HsdpDeepLinkService.AffordanceListener a;
    public final /* synthetic */ zzp b;

    @Override // com.google.android.play.core.hsdp.service.zzm
    public final void J1(int i) {
        Log.e("HpoaClientImpl", "HPOA error: " + i);
        if (i == 9278) {
            this.a.onError("HPOA internal error");
        } else if (i == 9279) {
            this.a.onError("HPOA authentication error");
        } else {
            HsdpDeepLinkService.AffordanceListener affordanceListener = this.a;
            if (i == 9280) {
                affordanceListener.onError("HPOA invalid parameter");
            } else {
                affordanceListener.onError("HPOA unknown error");
            }
        }
        this.b.b();
    }

    @Override // com.google.android.play.core.hsdp.service.zzm
    public final void K1() {
        this.a.onStop();
        this.b.b();
    }
}
