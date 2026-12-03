package com.google.android.play.core.hsdp.service;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.play.core.hsdp.service.HsdpDeepLinkService;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzk extends zzn {
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ IBinder c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ HsdpDeepLinkService.HsdpDeepLinkServiceListener f;
    public final /* synthetic */ Map g;
    public final /* synthetic */ zzp h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzk(zzp zzpVar, String str, String str2, IBinder iBinder, int i, int i2, HsdpDeepLinkService.HsdpDeepLinkServiceListener hsdpDeepLinkServiceListener, Map map) {
        super(null);
        this.a = str;
        this.b = str2;
        this.c = iBinder;
        this.d = i;
        this.e = i2;
        this.f = hsdpDeepLinkServiceListener;
        this.g = map;
        Objects.requireNonNull(zzpVar);
        this.h = zzpVar;
    }

    @Override // com.google.android.play.core.hsdp.service.zzn
    public final void J1() {
        zzp.c(this.h, this.a, this.b, this.g);
    }

    @Override // com.google.android.play.core.hsdp.service.zzn
    public final void K1() {
        Log.i("HpoaClientImpl", "HPOA UI detached");
        this.f.onAffordanceEnded();
    }

    @Override // com.google.android.play.core.hsdp.service.zzn
    public final void L1(int i) {
        Log.e("HpoaClientImpl", "HPOA error: " + i);
        Bundle bundle = new Bundle();
        if (i == 9278) {
            bundle.putString("errorMessage", "HPOA internal error");
        } else if (i == 9279) {
            bundle.putString("errorMessage", "HPOA authentication error");
        } else if (i == 9280) {
            bundle.putString("errorMessage", "HPOA invalid parameter");
        } else {
            bundle.putString("errorMessage", "HPOA unknown error");
        }
        this.f.onError(bundle);
        this.h.b();
    }

    @Override // com.google.android.play.core.hsdp.service.zzn
    public final void M1() {
        Log.i("HpoaClientImpl", "HPOA service requests to be disconnected");
        final zzp zzpVar = this.h;
        zzbc zzbcVar = zzpVar.a;
        if (zzbcVar == null) {
            Log.e("HpoaClientImpl", "HPOA service is not available");
            return;
        }
        String str = this.b;
        String str2 = this.a;
        final Bundle bundle = new Bundle();
        bundle.putString("appId", str2);
        bundle.putString("callerId", str);
        zzbcVar.b(new Runnable() { // from class: com.google.android.play.core.hsdp.service.zzj
            @Override // java.lang.Runnable
            public final void run() {
                zzp zzpVar2 = zzpVar;
                Bundle bundle2 = bundle;
                try {
                    zzbc zzbcVar2 = zzpVar2.a;
                    if (zzbcVar2 == null) {
                        throw null;
                    }
                    com.google.android.play.core.hsdp.protocol.zzc zzcVar = (com.google.android.play.core.hsdp.protocol.zzc) zzbcVar2.l();
                    if (zzcVar == null) {
                        return;
                    }
                    zzcVar.b(bundle2);
                } catch (RemoteException e) {
                    Log.e("HpoaClientImpl", "Failed to call hpoaService.endSession", e);
                }
            }
        });
    }

    @Override // com.google.android.play.core.hsdp.service.zzn
    public final void N1() {
        Log.i("HpoaClientImpl", "HPOA session ended");
        this.h.b();
    }

    @Override // com.google.android.play.core.hsdp.service.zzn
    public final void O1() {
        Log.i("HpoaClientImpl", "HPOA session started");
        final zzp zzpVar = this.h;
        zzbc zzbcVar = zzpVar.a;
        if (zzbcVar == null) {
            Log.e("HpoaClientImpl", "HPOA service is not available");
            return;
        }
        int i = this.e;
        int i2 = this.d;
        IBinder iBinder = this.c;
        String str = this.b;
        String str2 = this.a;
        final Bundle bundle = new Bundle();
        bundle.putString("appId", str2);
        bundle.putString("callerId", str);
        bundle.putBinder("windowToken", iBinder);
        bundle.putInt("clientWindowWidthPx", i2);
        bundle.putInt("clientWindowHeightPx", i);
        zzbcVar.b(new Runnable() { // from class: com.google.android.play.core.hsdp.service.zzi
            @Override // java.lang.Runnable
            public final void run() {
                zzp zzpVar2 = zzpVar;
                Bundle bundle2 = bundle;
                try {
                    zzbc zzbcVar2 = zzpVar2.a;
                    if (zzbcVar2 == null) {
                        throw null;
                    }
                    com.google.android.play.core.hsdp.protocol.zzc zzcVar = (com.google.android.play.core.hsdp.protocol.zzc) zzbcVar2.l();
                    if (zzcVar == null) {
                        return;
                    }
                    zzcVar.e0(bundle2);
                } catch (RemoteException e) {
                    Log.e("HpoaClientImpl", "Failed to call hpoaService.show", e);
                }
            }
        });
    }

    @Override // com.google.android.play.core.hsdp.service.zzn
    public final void P1() {
        Log.i("HpoaClientImpl", "HPOA UI to be added");
    }

    @Override // com.google.android.play.core.hsdp.service.zzn
    public final void Q1() {
        Log.i("HpoaClientImpl", "HPOA UI to be removed");
    }

    @Override // com.google.android.play.core.hsdp.service.zzn
    public final void m() {
        Log.i("HpoaClientImpl", "HPOA UI attached");
        this.f.onAffordanceStarted();
    }
}
