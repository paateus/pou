package com.google.android.play.core.hsdp.service;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import java.util.Iterator;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzbl implements ServiceConnection {
    public final /* synthetic */ zzbn a;

    public /* synthetic */ zzbl(zzbn zzbnVar, zzbm zzbmVar) {
        Objects.requireNonNull(zzbnVar);
        this.a = zzbnVar;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
            Log.i("ServiceConnMgrImpl", "onServiceConnected: ".concat(String.valueOf(componentName)));
        }
        this.a.s(new Runnable() { // from class: com.google.android.play.core.hsdp.service.zzbj
            @Override // java.lang.Runnable
            public final void run() throws RemoteException {
                IInterface iInterface;
                zzbl zzblVar = this.a;
                zzbn zzbnVar = zzblVar.a;
                zzbnVar.k = (IInterface) zzbnVar.h.a(iBinder);
                Log.i("ServiceConnMgrImpl", "notifyOnConnected");
                zzbn.o(zzbnVar);
                if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
                    Log.i("ServiceConnMgrImpl", "linkToDeath");
                }
                try {
                    iInterface = zzbnVar.k;
                } catch (RemoteException e) {
                    Log.e("ServiceConnMgrImpl", "linkToDeath failed", e);
                }
                if (iInterface == null) {
                    throw null;
                }
                iInterface.asBinder().linkToDeath(zzbnVar.i, 0);
                zzbn zzbnVar2 = zzblVar.a;
                zzbnVar2.f = false;
                synchronized (zzbnVar2.d) {
                    try {
                        Iterator it = zzbnVar2.d.iterator();
                        while (it.hasNext()) {
                            ((Runnable) it.next()).run();
                        }
                        zzbnVar2.d.clear();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
            Log.i("ServiceConnMgrImpl", "onServiceDisconnected: ".concat(String.valueOf(componentName)));
        }
        this.a.s(new Runnable() { // from class: com.google.android.play.core.hsdp.service.zzbk
            @Override // java.lang.Runnable
            public final void run() {
                zzbn zzbnVar = this.a.a;
                if (zzbnVar.k != null) {
                    if (Log.isLoggable("ServiceConnMgrImpl", 4)) {
                        Log.i("ServiceConnMgrImpl", "unlinkToDeath");
                    }
                    IInterface iInterface = zzbnVar.k;
                    iInterface.getClass();
                    iInterface.asBinder().unlinkToDeath(zzbnVar.i, 0);
                    zzbnVar.k = null;
                    Log.i("ServiceConnMgrImpl", "notifyOnDisconnected in onServiceDisconnected()");
                    zzbnVar.r();
                }
                zzbnVar.f = false;
            }
        });
    }
}
