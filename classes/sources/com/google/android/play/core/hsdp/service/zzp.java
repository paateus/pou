package com.google.android.play.core.hsdp.service;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.play.core.hsdp.service.HsdpDeepLinkService;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzp implements zze {
    public final zzbc a;
    public final Activity b;

    public zzp(Intent intent, Activity activity) {
        this.b = activity;
        if (com.google.android.gms.internal.playcore_hsdp.zzf.a(activity)) {
            this.a = new zzbn(activity.getApplicationContext(), "HpoaService", intent, new zzba() { // from class: com.google.android.play.core.hsdp.service.zzg
                @Override // com.google.android.play.core.hsdp.service.zzba
                public final Object a(IBinder iBinder) {
                    return com.google.android.play.core.hsdp.protocol.zzb.J1(iBinder);
                }
            });
        } else {
            this.a = null;
        }
    }

    public static /* bridge */ /* synthetic */ void c(zzp zzpVar, String str, String str2, Map map) {
        Activity activity = zzpVar.b;
        Intent intentB = zzq.b(str, str2, activity.getPackageName(), map);
        intentB.addFlags(536870912);
        if (activity.getPackageManager().resolveActivity(intentB, 65536) != null) {
            activity.startActivityForResult(intentB, 0);
        } else {
            activity.startActivity(zzq.a(str, str2, map));
        }
    }

    @Override // com.google.android.play.core.hsdp.service.zze
    public final void a(String str, int i, int i2, HsdpDeepLinkService.HsdpDeepLinkServiceListener hsdpDeepLinkServiceListener, Map map) {
        Activity activity = this.b;
        String packageName = activity.getPackageName();
        IBinder windowToken = activity.getWindow().getDecorView().getWindowToken();
        if (windowToken == null) {
            t72.a("Window token is null, cannot open HPOA service.");
            return;
        }
        final zzk zzkVar = new zzk(this, str, packageName, windowToken, i, i2, hsdpDeepLinkServiceListener, map);
        zzbc zzbcVar = this.a;
        if (zzbcVar == null) {
            Log.e("HpoaClientImpl", "HPOA service is not available");
            return;
        }
        final Bundle bundle = new Bundle();
        bundle.putString("appId", str);
        bundle.putString("callerId", packageName);
        bundle.putBinder("windowToken", windowToken);
        zzbcVar.b(new Runnable() { // from class: com.google.android.play.core.hsdp.service.zzh
            @Override // java.lang.Runnable
            public final void run() {
                Bundle bundle2 = bundle;
                zzp zzpVar = this.a;
                com.google.android.play.core.hsdp.protocol.zzd zzdVar = zzkVar;
                try {
                    zzbc zzbcVar2 = zzpVar.a;
                    if (zzbcVar2 == null) {
                        throw null;
                    }
                    com.google.android.play.core.hsdp.protocol.zzc zzcVar = (com.google.android.play.core.hsdp.protocol.zzc) zzbcVar2.l();
                    if (zzcVar == null) {
                        return;
                    }
                    zzcVar.T0(bundle2, zzdVar);
                } catch (RemoteException e) {
                    Log.e("HpoaClientImpl", "Failed to call hpoaService.startSession", e);
                }
            }
        });
    }

    public final void b() {
        zzbc zzbcVar = this.a;
        if (zzbcVar != null) {
            zzbcVar.g();
        }
    }
}
