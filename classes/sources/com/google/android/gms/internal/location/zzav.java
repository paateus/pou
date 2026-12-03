package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.content.Context;
import android.location.Location;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzav {
    public final zzbg a;
    public final Context b;
    public boolean c = false;
    public final Map d = new HashMap();
    public final Map e = new HashMap();
    public final Map f = new HashMap();

    public zzav(Context context, zzbg zzbgVar) {
        this.b = context;
        this.a = zzbgVar;
    }

    public final Location a(String str) {
        ((zzh) this.a).a.checkConnected();
        return ((zzh) this.a).a().i0(str);
    }

    public final Location b() {
        ((zzh) this.a).a.checkConnected();
        return ((zzh) this.a).a().v();
    }

    public final LocationAvailability c() {
        ((zzh) this.a).a.checkConnected();
        return ((zzh) this.a).a().H(this.b.getPackageName());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d(LocationRequest locationRequest, ListenerHolder listenerHolder, zzai zzaiVar) {
        zzau zzauVar;
        zzau zzauVar2;
        ((zzh) this.a).a.checkConnected();
        ListenerHolder.ListenerKey listenerKeyB = listenerHolder.b();
        if (listenerKeyB == null) {
            zzauVar2 = null;
        } else {
            synchronized (this.d) {
                try {
                    zzauVar = (zzau) this.d.get(listenerKeyB);
                    if (zzauVar == null) {
                        zzauVar = new zzau(listenerHolder);
                    }
                    this.d.put(listenerKeyB, zzauVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
            zzauVar2 = zzauVar;
        }
        if (zzauVar2 == null) {
            return;
        }
        ((zzh) this.a).a().B(new zzbc(1, zzba.b(null, locationRequest), zzauVar2, null, null, zzaiVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(zzba zzbaVar, ListenerHolder listenerHolder, zzai zzaiVar) {
        zzar zzarVar;
        ((zzh) this.a).a.checkConnected();
        ListenerHolder.ListenerKey listenerKeyB = listenerHolder.b();
        if (listenerKeyB == null) {
            zzarVar = null;
        } else {
            synchronized (this.f) {
                try {
                    zzar zzarVar2 = (zzar) this.f.get(listenerKeyB);
                    if (zzarVar2 == null) {
                        zzarVar2 = new zzar(listenerHolder);
                    }
                    zzarVar = zzarVar2;
                    this.f.put(listenerKeyB, zzarVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        zzar zzarVar3 = zzarVar;
        if (zzarVar3 == null) {
            return;
        }
        ((zzh) this.a).a().B(new zzbc(1, zzbaVar, null, null, zzarVar3, zzaiVar));
    }

    public final void f(zzba zzbaVar, PendingIntent pendingIntent, zzai zzaiVar) {
        ((zzh) this.a).a.checkConnected();
        ((zzh) this.a).a().B(zzbc.f(zzbaVar, pendingIntent, zzaiVar));
    }

    public final void g(LocationRequest locationRequest, PendingIntent pendingIntent, zzai zzaiVar) {
        ((zzh) this.a).a.checkConnected();
        ((zzh) this.a).a().B(zzbc.f(zzba.b(null, locationRequest), pendingIntent, zzaiVar));
    }

    public final void h(ListenerHolder.ListenerKey listenerKey, zzai zzaiVar) {
        ((zzh) this.a).a.checkConnected();
        Preconditions.j(listenerKey, "Invalid null listener key");
        synchronized (this.d) {
            try {
                zzau zzauVar = (zzau) this.d.remove(listenerKey);
                if (zzauVar != null) {
                    zzauVar.m();
                    ((zzh) this.a).a().B(zzbc.b(zzauVar, zzaiVar));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(ListenerHolder.ListenerKey listenerKey, zzai zzaiVar) {
        ((zzh) this.a).a.checkConnected();
        Preconditions.j(listenerKey, "Invalid null listener key");
        synchronized (this.f) {
            try {
                zzar zzarVar = (zzar) this.f.remove(listenerKey);
                if (zzarVar != null) {
                    zzarVar.m();
                    ((zzh) this.a).a().B(zzbc.g(zzarVar, zzaiVar));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(PendingIntent pendingIntent, zzai zzaiVar) {
        ((zzh) this.a).a.checkConnected();
        ((zzh) this.a).a().B(new zzbc(2, null, null, pendingIntent, null, zzaiVar));
    }

    public final void k(boolean z) {
        ((zzh) this.a).a.checkConnected();
        ((zzh) this.a).a().H1(z);
        this.c = z;
    }

    public final void l(Location location) {
        ((zzh) this.a).a.checkConnected();
        ((zzh) this.a).a().N0(location);
    }

    public final void m(zzai zzaiVar) {
        ((zzh) this.a).a.checkConnected();
        ((zzh) this.a).a().a1(zzaiVar);
    }

    public final void n() {
        synchronized (this.d) {
            try {
                for (zzau zzauVar : this.d.values()) {
                    if (zzauVar != null) {
                        ((zzh) this.a).a().B(zzbc.b(zzauVar, null));
                    }
                }
                this.d.clear();
            } finally {
            }
        }
        synchronized (this.f) {
            try {
                for (zzar zzarVar : this.f.values()) {
                    if (zzarVar != null) {
                        ((zzh) this.a).a().B(zzbc.g(zzarVar, null));
                    }
                }
                this.f.clear();
            } finally {
            }
        }
        synchronized (this.e) {
            try {
                for (zzas zzasVar : this.e.values()) {
                    if (zzasVar != null) {
                        ((zzh) this.a).a().z0(new zzl(2, null, zzasVar, null));
                    }
                }
                this.e.clear();
            } finally {
            }
        }
    }

    public final void o() {
        if (this.c) {
            k(false);
        }
    }
}
