package com.google.android.play.core.hsdp.service;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
abstract class zzaf extends com.google.android.play.core.hsdp.protocol.zzi {
    public final /* synthetic */ zzai a;

    public /* synthetic */ zzaf(zzai zzaiVar, zzah zzahVar) {
        Objects.requireNonNull(zzaiVar);
        this.a = zzaiVar;
    }

    public abstract void J1(String str);

    public abstract void K1(String str);

    public abstract void L1(String str, int i, String str2);

    public abstract void M1(String str);

    public abstract void N1(String str);

    @Override // com.google.android.play.core.hsdp.protocol.zzj
    public final void b(Bundle bundle) {
        int i = bundle.getInt("hsdpStatusCode", 1);
        if (!bundle.containsKey("hsdpStatusCode")) {
            Log.w("HsdpClientImpl", "HsdpServiceListener.onStateChange: cannot find status code");
        }
        String string = bundle.getString("targetPackage", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        if (Log.isLoggable("HsdpClientImpl", 4)) {
            Log.i("HsdpClientImpl", "HsdpServiceListener.onStateChange: " + i + " for target package: " + string);
        }
        if (string.isEmpty()) {
            Log.e("HsdpClientImpl", "HsdpServiceListener.onStateChange: cannot find target package");
        }
        switch (i) {
            case 1:
                L1(string, i, bundle.getString("errorMessage", "HSDP service unknown status"));
                break;
            case 2:
                break;
            case 3:
                N1(string);
                break;
            case 4:
                K1(string);
                break;
            case 5:
                M1(string);
                break;
            case 6:
                L1(string, i, bundle.getString("errorMessage", "HSDP service error"));
                break;
            case 7:
                J1(string);
                break;
            case 8:
                L1(string, i, bundle.getString("errorMessage", "HSDP service cancelled"));
                break;
            default:
                Log.w("HsdpClientImpl", "Ignoring HSDP service unsupported status code: " + i + " for target package: " + string);
                break;
        }
    }

    @Override // com.google.android.play.core.hsdp.protocol.zzj
    public final void c(Bundle bundle) {
        this.a.e();
    }
}
