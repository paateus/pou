package com.google.android.play.core.hsdp.service;

import android.os.Bundle;
import android.util.Log;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
abstract class zzm extends com.google.android.play.core.hsdp.protocol.zzd {
    public abstract void J1(int i);

    public abstract void K1();

    @Override // com.google.android.play.core.hsdp.protocol.zze
    public final void c(Bundle bundle) {
        int i = bundle.getInt("statusCode", 9270);
        if (i == 9272) {
            K1();
        } else if (i != 9281) {
            J1(i);
        } else {
            Log.i("HpoaClientImpl", "onStateChange: HPOA_SERVICE_NO_OP");
        }
    }
}
