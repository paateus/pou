package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.StrictMode;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.stats.ConnectionTracker;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzo implements ServiceConnection, zzr {
    public final Map a;
    public int b;
    public boolean c;
    public IBinder d;
    public final zzn e;
    public ComponentName f;
    public final /* synthetic */ zzq g;

    public zzo(zzq zzqVar, zzn zznVar) {
        java.util.Objects.requireNonNull(zzqVar);
        this.g = zzqVar;
        this.e = zznVar;
        this.a = new HashMap();
        this.b = 2;
    }

    public final void d(String str) {
        zzn zznVar = this.e;
        zzq zzqVar = this.g;
        zzqVar.i().removeMessages(1, zznVar);
        zzqVar.j().c(zzqVar.h(), this);
        this.c = false;
        this.b = 2;
    }

    public final void f(ServiceConnection serviceConnection, ServiceConnection serviceConnection2, String str) {
        this.a.put(serviceConnection, serviceConnection2);
    }

    public final void g(ServiceConnection serviceConnection, String str) {
        this.a.remove(serviceConnection);
    }

    public final boolean m() {
        return this.c;
    }

    public final int n() {
        return this.b;
    }

    public final boolean o(ServiceConnection serviceConnection) {
        return this.a.containsKey(serviceConnection);
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        zzq zzqVar = this.g;
        synchronized (zzqVar.g()) {
            try {
                zzqVar.i().removeMessages(1, this.e);
                this.d = iBinder;
                this.f = componentName;
                Iterator it = this.a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.b = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        zzq zzqVar = this.g;
        synchronized (zzqVar.g()) {
            try {
                zzqVar.i().removeMessages(1, this.e);
                this.d = null;
                this.f = componentName;
                Iterator it = this.a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.b = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean p() {
        return this.a.isEmpty();
    }

    public final IBinder q() {
        return this.d;
    }

    public final ComponentName r() {
        return this.f;
    }

    public final /* synthetic */ ConnectionResult s(String str, Executor executor) throws RemoteException {
        try {
            Intent intentA = zzah.a(this.g.h(), this.e);
            this.b = 3;
            StrictMode.VmPolicy vmPolicyA = com.google.android.gms.common.util.zzd.a();
            try {
                zzq zzqVar = this.g;
                ConnectionTracker connectionTrackerJ = zzqVar.j();
                Context contextH = zzqVar.h();
                zzn zznVar = this.e;
                boolean zD = connectionTrackerJ.d(contextH, str, intentA, this, 4225, executor);
                this.c = zD;
                if (zD) {
                    zzqVar.i().sendMessageDelayed(zzqVar.i().obtainMessage(1, zznVar), zzqVar.k());
                    ConnectionResult connectionResult = ConnectionResult.k;
                    StrictMode.setVmPolicy(vmPolicyA);
                    return connectionResult;
                }
                this.b = 2;
                try {
                    zzqVar.j().c(zzqVar.h(), this);
                } catch (IllegalArgumentException unused) {
                }
                ConnectionResult connectionResult2 = new ConnectionResult(16);
                StrictMode.setVmPolicy(vmPolicyA);
                return connectionResult2;
            } catch (Throwable th) {
                StrictMode.setVmPolicy(vmPolicyA);
                throw th;
            }
        } catch (zzaf e) {
            return e.a;
        }
    }
}
