package com.google.android.play.core.hsdp.service;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
abstract class zzag extends com.google.android.play.core.hsdp.protocol.zzk {
    public final /* synthetic */ zzai a;

    public /* synthetic */ zzag(zzai zzaiVar, zzah zzahVar) {
        Objects.requireNonNull(zzaiVar);
        this.a = zzaiVar;
    }

    public abstract void J1();

    public abstract void K1(int i, String str);

    @Override // com.google.android.play.core.hsdp.protocol.zzl
    public final void b(Bundle bundle) {
        int i = bundle.getInt("hsdpPrewarmStatusCode", 1);
        if (!bundle.containsKey("hsdpPrewarmStatusCode")) {
            Log.w("HsdpClientImpl", "HsdpServicePrewarmListener.onStateChange: cannot find status code");
        }
        if (Log.isLoggable("HsdpClientImpl", 3)) {
            Log.d("HsdpClientImpl", "HsdpServicePrewarmListener.onStateChange: " + i);
        }
        String string = bundle.getString("errorMessage", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        if (i != 2) {
            if (i != 6) {
                K1(i, string);
            } else {
                J1();
            }
        }
    }

    @Override // com.google.android.play.core.hsdp.protocol.zzl
    public final void c(Bundle bundle) {
        this.a.e();
    }
}
