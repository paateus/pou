package com.google.android.play.core.hsdp.service;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzbn implements zzbc {
    public final com.google.android.gms.internal.playcore_hsdp.zzg a;
    public final Context b;
    public final String c;
    public boolean f;
    public final Intent g;
    public final zzba h;
    public ServiceConnection j;
    public IInterface k;
    public final List d = new ArrayList();
    public final List e = new CopyOnWriteArrayList();
    public final IBinder.DeathRecipient i = new IBinder.DeathRecipient() { // from class: com.google.android.play.core.hsdp.service.zzbi
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            zzbn.j(this.a);
        }
    };

    public zzbn(Context context, final String str, Intent intent, zzba zzbaVar) {
        this.b = context;
        this.c = str;
        this.g = intent;
        this.h = zzbaVar;
        this.a = com.google.android.gms.internal.playcore_hsdp.zzj.a(new com.google.android.gms.internal.playcore_hsdp.zzg() { // from class: com.google.android.play.core.hsdp.service.zzbh
            @Override // com.google.android.gms.internal.playcore_hsdp.zzg
            public final Object zza() {
                HandlerThread handlerThread = new HandlerThread(str, 10);
                handlerThread.start();
                return new Handler(handlerThread.getLooper());
            }
        });
    }

    public static /* synthetic */ void h(zzbn zzbnVar) {
        if (zzbnVar.k != null) {
            if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
                Log.i("ServiceConnMgrImpl", "Unbind from service.");
            }
            Context context = zzbnVar.b;
            ServiceConnection serviceConnection = zzbnVar.j;
            serviceConnection.getClass();
            context.unbindService(serviceConnection);
            zzbnVar.f = false;
            zzbnVar.k = null;
            zzbnVar.j = null;
            List list = zzbnVar.d;
            synchronized (list) {
                list.clear();
            }
            Log.i("ServiceConnMgrImpl", "notifyOnDisconnected in unbind()");
            zzbnVar.r();
        }
    }

    public static /* synthetic */ void i(zzbn zzbnVar) {
        if (zzbnVar.k != null) {
            zzbnVar.k = null;
            Log.i("ServiceConnMgrImpl", "notifyOnDisconnected in reportBinderDeath()");
            zzbnVar.r();
        }
    }

    public static /* synthetic */ void j(final zzbn zzbnVar) {
        if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
            Log.i("ServiceConnMgrImpl", "Binder has died: ".concat(zzbnVar.c));
        }
        List list = zzbnVar.d;
        synchronized (list) {
            list.clear();
        }
        zzbnVar.s(new Runnable() { // from class: com.google.android.play.core.hsdp.service.zzbe
            @Override // java.lang.Runnable
            public final void run() {
                zzbn.i(this.a);
            }
        });
    }

    public static /* synthetic */ void k(zzbn zzbnVar, Runnable runnable) {
        if (zzbnVar.k != null || zzbnVar.f) {
            if (!zzbnVar.f) {
                runnable.run();
                return;
            }
            if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
                Log.i("ServiceConnMgrImpl", "Waiting to bind to the service.");
            }
            List list = zzbnVar.d;
            synchronized (list) {
                list.add(runnable);
            }
            return;
        }
        if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
            Log.i("ServiceConnMgrImpl", "Initiate binding to the service.");
        }
        List list2 = zzbnVar.d;
        synchronized (list2) {
            list2.add(runnable);
        }
        zzbl zzblVar = new zzbl(zzbnVar, null);
        zzbnVar.j = zzblVar;
        zzbnVar.f = true;
        if (zzbnVar.b.bindService(zzbnVar.g, zzblVar, 65)) {
            return;
        }
        if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
            Log.i("ServiceConnMgrImpl", "Failed to bind to the service.");
        }
        zzbnVar.f = false;
        List list3 = zzbnVar.d;
        synchronized (list3) {
            list3.clear();
        }
    }

    public static /* bridge */ /* synthetic */ void o(zzbn zzbnVar) {
        Iterator it = zzbnVar.e.iterator();
        while (it.hasNext()) {
            ((zzbb) it.next()).s();
        }
    }

    @Override // com.google.android.play.core.hsdp.service.zzbc
    public final void a(zzbb zzbbVar) {
        this.e.add(zzbbVar);
    }

    @Override // com.google.android.play.core.hsdp.service.zzbc
    public final void b(final Runnable runnable) {
        s(new Runnable() { // from class: com.google.android.play.core.hsdp.service.zzbf
            @Override // java.lang.Runnable
            public final void run() {
                zzbn.k(this.a, runnable);
            }
        });
    }

    @Override // com.google.android.play.core.hsdp.service.zzbc
    public final void g() {
        s(new Runnable() { // from class: com.google.android.play.core.hsdp.service.zzbd
            @Override // java.lang.Runnable
            public final void run() {
                zzbn.h(this.a);
            }
        });
    }

    @Override // com.google.android.play.core.hsdp.service.zzbc
    public final IInterface l() {
        return this.k;
    }

    public final void r() {
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ((zzbb) it.next()).t();
        }
    }

    public final void s(final Runnable runnable) {
        zza().post(new Runnable() { // from class: com.google.android.play.core.hsdp.service.zzbg
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    runnable.run();
                } catch (RuntimeException e) {
                    Log.e("ServiceConnMgrImpl", "error caused by ", e);
                }
            }
        });
    }

    @Override // com.google.android.play.core.hsdp.service.zzbc
    public final Handler zza() {
        return (Handler) this.a.zza();
    }
}
