package com.google.android.play.core.hsdp.service;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.play.core.hsdp.protocol.PrewarmRequest;
import com.google.android.play.core.hsdp.service.HsdpDeepLinkService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzai implements zzr, zzbb {
    public final Context a;
    public final zzbc b;
    public final ConcurrentMap c = new ConcurrentHashMap();
    public zzaf d;

    public zzai(Intent intent, Context context) {
        this.a = context;
        if (com.google.android.gms.internal.playcore_hsdp.zzf.a(context)) {
            this.b = new zzbn(context.getApplicationContext(), "HsdpService", intent, new zzba() { // from class: com.google.android.play.core.hsdp.service.zzv
                @Override // com.google.android.play.core.hsdp.service.zzba
                public final Object a(IBinder iBinder) {
                    return com.google.android.play.core.hsdp.protocol.zzg.J1(iBinder);
                }
            });
        } else {
            t72.a("HSDP service is not available.");
            throw null;
        }
    }

    public static /* synthetic */ void g(zzai zzaiVar) {
        Iterator it = zzaiVar.c.values().iterator();
        while (it.hasNext()) {
            ((zzay) it.next()).d(4);
            it.remove();
        }
        Log.d("HsdpClientImpl", "HSDP overlays: empty");
    }

    public static /* synthetic */ void k(zzai zzaiVar, String str, int i, Runnable runnable) {
        zzay zzayVar = (zzay) zzaiVar.c.get(str);
        if (zzayVar == null || !zzayVar.d(i) || runnable == null) {
            return;
        }
        runnable.run();
    }

    @Override // com.google.android.play.core.hsdp.service.zzr
    public final void a(String str) {
        if (((zzay) this.c.get(str)) == null) {
            Log.w("HsdpClientImpl", "No active overlay for target package: " + str + ". Please call show() first.");
            return;
        }
        final Bundle bundle = new Bundle();
        bundle.putString("callingPackage", this.a.getPackageName());
        bundle.putString("targetPackage", str);
        bundle.putString("sdkVersion", "2.0.0");
        bundle.putLong("requestTimestampMs", SystemClock.elapsedRealtime());
        this.b.b(new Runnable() { // from class: com.google.android.play.core.hsdp.service.zzx
            @Override // java.lang.Runnable
            public final void run() {
                this.a.q(bundle);
            }
        });
    }

    @Override // com.google.android.play.core.hsdp.service.zzr
    public final void b(final String str, final String str2, IBinder iBinder, int i, int i2, boolean z, HsdpDeepLinkService.HsdpDeepLinkServiceListener hsdpDeepLinkServiceListener) {
        zzay zzayVar = (zzay) this.c.putIfAbsent(str, new zzay(str, hsdpDeepLinkServiceListener));
        if (zzayVar != null) {
            zzayVar.b(hsdpDeepLinkServiceListener);
        }
        final Bundle bundle = new Bundle();
        bundle.putBinder("windowToken", iBinder);
        bundle.putInt("clientWindowWidthPx", i);
        bundle.putInt("clientWindowHeightPx", i2);
        bundle.putString("sdkVersion", "2.0.0");
        bundle.putLong("requestTimestampMs", SystemClock.elapsedRealtime());
        bundle.putBoolean("autoTrigger", z);
        this.b.b(new Runnable() { // from class: com.google.android.play.core.hsdp.service.zzu
            @Override // java.lang.Runnable
            public final void run() {
                this.a.v(str, str2, bundle);
            }
        });
    }

    @Override // com.google.android.play.core.hsdp.service.zzr
    public final boolean c(String str) {
        zzay zzayVar = (zzay) this.c.get(str);
        return zzayVar != null && zzayVar.c();
    }

    @Override // com.google.android.play.core.hsdp.service.zzr
    public final void d(final List list, final HsdpDeepLinkService.HsdpPrewarmListener hsdpPrewarmListener) {
        this.b.b(new Runnable() { // from class: com.google.android.play.core.hsdp.service.zzy
            @Override // java.lang.Runnable
            public final void run() {
                this.a.r(list, hsdpPrewarmListener);
            }
        });
    }

    public final void e() {
        this.b.g();
    }

    public final void n() {
        this.d = new zzae(this);
        this.b.a(this);
    }

    public final Handler o() {
        return this.b.zza();
    }

    public final /* synthetic */ void p(String str, Bundle bundle) {
        try {
            com.google.android.play.core.hsdp.protocol.zzh zzhVar = (com.google.android.play.core.hsdp.protocol.zzh) this.b.l();
            if (zzhVar == null) {
                return;
            }
            zzhVar.d0(this.a.getPackageName(), str, bundle, this.d);
        } catch (DeadObjectException e) {
            Log.e("HsdpClientImpl", "hsdpService is dead", e);
        } catch (RemoteException e2) {
            Log.e("HsdpClientImpl", "Failed to call hsdpService.dismiss", e2);
        }
    }

    public final /* synthetic */ void q(Bundle bundle) {
        try {
            com.google.android.play.core.hsdp.protocol.zzh zzhVar = (com.google.android.play.core.hsdp.protocol.zzh) this.b.l();
            if (zzhVar == null) {
                return;
            }
            zzhVar.g1(bundle, this.d);
        } catch (DeadObjectException e) {
            Log.e("HsdpClientImpl", "hsdpService is dead", e);
        } catch (RemoteException e2) {
            Log.e("HsdpClientImpl", "Failed to call hsdpService.endSession", e2);
        }
    }

    public final /* synthetic */ void r(List list, HsdpDeepLinkService.HsdpPrewarmListener hsdpPrewarmListener) {
        try {
            com.google.android.play.core.hsdp.protocol.zzh zzhVar = (com.google.android.play.core.hsdp.protocol.zzh) this.b.l();
            if (zzhVar == null) {
                return;
            }
            String packageName = this.a.getPackageName();
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                HsdpPrewarmRequest hsdpPrewarmRequest = (HsdpPrewarmRequest) it.next();
                arrayList.add(new PrewarmRequest(hsdpPrewarmRequest.d(), zzq.c(hsdpPrewarmRequest.d(), hsdpPrewarmRequest.c(), hsdpPrewarmRequest.b()).toString(), hsdpPrewarmRequest.e(), null));
            }
            zzhVar.q1(packageName, arrayList, new zzaa(this, hsdpPrewarmListener));
        } catch (DeadObjectException e) {
            Log.e("HsdpClientImpl", "hsdpService is dead", e);
        } catch (RemoteException e2) {
            Log.e("HsdpClientImpl", "Failed to call hsdpService.prewarm", e2);
        }
    }

    @Override // com.google.android.play.core.hsdp.service.zzbb
    public final void s() {
        Log.i("HsdpClientImpl", "HSDP bound service connected");
    }

    @Override // com.google.android.play.core.hsdp.service.zzbb
    public final void t() {
        Log.i("HsdpClientImpl", "HSDP bound service disconnected");
        o().post(new Runnable() { // from class: com.google.android.play.core.hsdp.service.zzz
            @Override // java.lang.Runnable
            public final void run() {
                zzai.g(this.a);
            }
        });
    }

    @Override // com.google.android.play.core.hsdp.service.zzr
    public final boolean u() {
        com.google.android.play.core.hsdp.protocol.zzh zzhVar = (com.google.android.play.core.hsdp.protocol.zzh) this.b.l();
        return zzhVar != null && zzhVar.asBinder().isBinderAlive();
    }

    public final /* synthetic */ void v(String str, String str2, Bundle bundle) {
        try {
            com.google.android.play.core.hsdp.protocol.zzh zzhVar = (com.google.android.play.core.hsdp.protocol.zzh) this.b.l();
            if (zzhVar == null) {
                return;
            }
            zzhVar.R0(this.a.getPackageName(), str, str2, bundle, this.d);
        } catch (DeadObjectException e) {
            Log.e("HsdpClientImpl", "hsdpService is dead", e);
        } catch (RemoteException e2) {
            Log.e("HsdpClientImpl", "Failed to call hsdpService.show", e2);
        }
    }
}
