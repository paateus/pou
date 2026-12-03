package com.google.android.play.core.hsdp.service;

import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final /* synthetic */ class zzf implements Runnable {
    public final /* synthetic */ zzp a;
    public final /* synthetic */ Bundle b;
    public final /* synthetic */ com.google.android.play.core.hsdp.protocol.zzd c;

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundle = this.b;
        zzp zzpVar = this.a;
        com.google.android.play.core.hsdp.protocol.zzd zzdVar = this.c;
        try {
            zzbc zzbcVar = zzpVar.a;
            if (zzbcVar == null) {
                throw null;
            }
            com.google.android.play.core.hsdp.protocol.zzc zzcVar = (com.google.android.play.core.hsdp.protocol.zzc) zzbcVar.l();
            if (zzcVar == null) {
                return;
            }
            zzcVar.f0(bundle, zzdVar);
        } catch (RemoteException e) {
            Log.e("HpoaClientImpl", "Failed to call hpoaService.endSessionWithCallback", e);
        }
    }
}
