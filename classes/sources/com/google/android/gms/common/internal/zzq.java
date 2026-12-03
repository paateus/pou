package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.stats.ConnectionTracker;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzq extends GmsClientSupervisor {
    public final HashMap g = new HashMap();
    public final Context h;
    public volatile Handler i;
    public final zzp j;
    public final ConnectionTracker k;
    public final long l;
    public final long m;
    public volatile Executor n;

    public zzq(Context context, Looper looper, Executor executor) {
        zzp zzpVar = new zzp(this, null);
        this.j = zzpVar;
        this.h = context.getApplicationContext();
        this.i = new com.google.android.gms.internal.common.zzg(looper, zzpVar);
        this.k = ConnectionTracker.b();
        this.l = 5000L;
        this.m = 300000L;
        this.n = executor;
    }

    @Override // com.google.android.gms.common.internal.GmsClientSupervisor
    public final ConnectionResult d(zzn zznVar, ServiceConnection serviceConnection, String str, Executor executor) {
        ConnectionResult connectionResultS;
        Preconditions.j(serviceConnection, "ServiceConnection must not be null");
        HashMap map = this.g;
        synchronized (map) {
            try {
                zzo zzoVar = (zzo) map.get(zznVar);
                if (executor == null) {
                    executor = this.n;
                }
                if (zzoVar == null) {
                    zzoVar = new zzo(this, zznVar);
                    zzoVar.f(serviceConnection, serviceConnection, str);
                    connectionResultS = zzoVar.s(str, executor);
                    map.put(zznVar, zzoVar);
                } else {
                    this.i.removeMessages(0, zznVar);
                    if (zzoVar.o(serviceConnection)) {
                        String string = zznVar.toString();
                        StringBuilder sb = new StringBuilder(string.length() + 81);
                        sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                        sb.append(string);
                        throw new IllegalStateException(sb.toString());
                    }
                    zzoVar.f(serviceConnection, serviceConnection, str);
                    int iN = zzoVar.n();
                    if (iN == 1) {
                        serviceConnection.onServiceConnected(zzoVar.r(), zzoVar.q());
                    } else if (iN == 2) {
                        connectionResultS = zzoVar.s(str, executor);
                    }
                    connectionResultS = null;
                }
                if (zzoVar.m()) {
                    return ConnectionResult.k;
                }
                if (connectionResultS == null) {
                    connectionResultS = new ConnectionResult(-1);
                }
                return connectionResultS;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.GmsClientSupervisor
    public final void f(zzn zznVar, ServiceConnection serviceConnection, String str) {
        Preconditions.j(serviceConnection, "ServiceConnection must not be null");
        HashMap map = this.g;
        synchronized (map) {
            try {
                zzo zzoVar = (zzo) map.get(zznVar);
                if (zzoVar == null) {
                    String string = zznVar.toString();
                    StringBuilder sb = new StringBuilder(string.length() + 50);
                    sb.append("Nonexistent connection status for service config: ");
                    sb.append(string);
                    throw new IllegalStateException(sb.toString());
                }
                if (!zzoVar.o(serviceConnection)) {
                    String string2 = zznVar.toString();
                    StringBuilder sb2 = new StringBuilder(string2.length() + 76);
                    sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb2.append(string2);
                    throw new IllegalStateException(sb2.toString());
                }
                zzoVar.g(serviceConnection, str);
                if (zzoVar.p()) {
                    this.i.sendMessageDelayed(this.i.obtainMessage(0, zznVar), this.l);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final /* synthetic */ HashMap g() {
        return this.g;
    }

    public final /* synthetic */ Context h() {
        return this.h;
    }

    public final /* synthetic */ Handler i() {
        return this.i;
    }

    public final /* synthetic */ ConnectionTracker j() {
        return this.k;
    }

    public final /* synthetic */ long k() {
        return this.m;
    }
}
