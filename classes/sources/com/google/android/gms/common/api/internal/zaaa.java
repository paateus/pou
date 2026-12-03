package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import defpackage.fj;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.Lock;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zaaa implements zaca {
    public final Context a;
    public final zabe b;
    public final Looper c;
    public final zabi d;
    public final zabi e;
    public final Map f;
    public final Api.Client h;
    public Bundle i;
    public final Lock u;
    public final Set g = Collections.newSetFromMap(new WeakHashMap());
    public ConnectionResult r = null;
    public ConnectionResult s = null;
    public boolean t = false;
    public int v = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public zaaa(Context context, zabe zabeVar, Lock lock, Looper looper, GoogleApiAvailabilityLight googleApiAvailabilityLight, Map map, Map map2, ClientSettings clientSettings, Api.AbstractClientBuilder abstractClientBuilder, Api.Client client, ArrayList arrayList, ArrayList arrayList2, Map map3, Map map4) {
        this.a = context;
        this.b = zabeVar;
        this.u = lock;
        this.c = looper;
        this.h = client;
        this.d = new zabi(context, zabeVar, lock, looper, googleApiAvailabilityLight, map2, null, map4, null, arrayList2, new zax(this, null));
        this.e = new zabi(context, zabeVar, lock, looper, googleApiAvailabilityLight, map, clientSettings, map3, abstractClientBuilder, arrayList, new zaz(this, 0 == true ? 1 : 0));
        fj fjVar = new fj();
        Iterator it = map2.keySet().iterator();
        while (it.hasNext()) {
            fjVar.put((Api.AnyClientKey) it.next(), this.d);
        }
        Iterator it2 = map.keySet().iterator();
        while (it2.hasNext()) {
            fjVar.put((Api.AnyClientKey) it2.next(), this.e);
        }
        this.f = Collections.unmodifiableMap(fjVar);
    }

    public static boolean k(ConnectionResult connectionResult) {
        return connectionResult != null && connectionResult.l();
    }

    public static zaaa m(Context context, zabe zabeVar, Lock lock, Looper looper, GoogleApiAvailabilityLight googleApiAvailabilityLight, Map map, ClientSettings clientSettings, Map map2, Api.AbstractClientBuilder abstractClientBuilder, ArrayList arrayList) {
        fj fjVar = new fj();
        fj fjVar2 = new fj();
        Api.Client client = null;
        for (Map.Entry entry : map.entrySet()) {
            Api.Client client2 = (Api.Client) entry.getValue();
            if (true == client2.providesSignIn()) {
                client = client2;
            }
            if (client2.requiresSignIn()) {
                fjVar.put((Api.AnyClientKey) entry.getKey(), client2);
            } else {
                fjVar2.put((Api.AnyClientKey) entry.getKey(), client2);
            }
        }
        Preconditions.m(!fjVar.isEmpty(), "CompositeGoogleApiClient should not be used without any APIs that require sign-in.");
        fj fjVar3 = new fj();
        fj fjVar4 = new fj();
        for (Api api : map2.keySet()) {
            Api.AnyClientKey anyClientKeyB = api.b();
            if (fjVar.containsKey(anyClientKeyB)) {
                fjVar3.put(api, (Boolean) map2.get(api));
            } else {
                if (!fjVar2.containsKey(anyClientKeyB)) {
                    t72.a("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                    return null;
                }
                fjVar4.put(api, (Boolean) map2.get(api));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            zat zatVar = (zat) arrayList.get(i);
            if (fjVar3.containsKey(zatVar.a)) {
                arrayList2.add(zatVar);
            } else {
                if (!fjVar4.containsKey(zatVar.a)) {
                    t72.a("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                    return null;
                }
                arrayList3.add(zatVar);
            }
        }
        return new zaaa(context, zabeVar, lock, looper, googleApiAvailabilityLight, fjVar, fjVar2, clientSettings, abstractClientBuilder, client, arrayList2, arrayList3, fjVar3, fjVar4);
    }

    public static /* bridge */ /* synthetic */ void t(zaaa zaaaVar, int i, boolean z) {
        zaaaVar.b.b(i, z);
        zaaaVar.s = null;
        zaaaVar.r = null;
    }

    public static /* bridge */ /* synthetic */ void u(zaaa zaaaVar, Bundle bundle) {
        Bundle bundle2 = zaaaVar.i;
        if (bundle2 == null) {
            zaaaVar.i = bundle;
        } else if (bundle != null) {
            bundle2.putAll(bundle);
        }
    }

    public static /* bridge */ /* synthetic */ void v(zaaa zaaaVar) {
        ConnectionResult connectionResult;
        if (!k(zaaaVar.r)) {
            if (zaaaVar.r != null && k(zaaaVar.s)) {
                zaaaVar.e.e();
                zaaaVar.g((ConnectionResult) Preconditions.i(zaaaVar.r));
                return;
            }
            ConnectionResult connectionResult2 = zaaaVar.r;
            if (connectionResult2 == null || (connectionResult = zaaaVar.s) == null) {
                return;
            }
            if (zaaaVar.e.u < zaaaVar.d.u) {
                connectionResult2 = connectionResult;
            }
            zaaaVar.g(connectionResult2);
            return;
        }
        if (k(zaaaVar.s) || zaaaVar.i()) {
            int i = zaaaVar.v;
            if (i == 1) {
                zaaaVar.h();
            } else if (i != 2) {
                Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
            } else {
                ((zabe) Preconditions.i(zaaaVar.b)).a(zaaaVar.i);
                zaaaVar.h();
            }
            zaaaVar.v = 0;
            return;
        }
        ConnectionResult connectionResult3 = zaaaVar.s;
        if (connectionResult3 != null) {
            if (zaaaVar.v == 1) {
                zaaaVar.h();
            } else {
                zaaaVar.g(connectionResult3);
                zaaaVar.d.e();
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final void a() {
        this.v = 2;
        this.t = false;
        this.s = null;
        this.r = null;
        this.d.a();
        this.e.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    @Override // com.google.android.gms.common.api.internal.zaca
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b() {
        this.u.lock();
        try {
            boolean z = false;
            if (this.d.b()) {
                if (this.e.b() || i()) {
                    z = true;
                } else if (this.v == 1) {
                }
            }
            return z;
        } finally {
            this.u.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final BaseImplementation.ApiMethodImpl c(BaseImplementation.ApiMethodImpl apiMethodImpl) {
        if (!j(apiMethodImpl)) {
            return this.d.c(apiMethodImpl);
        }
        if (!i()) {
            return this.e.c(apiMethodImpl);
        }
        apiMethodImpl.x(new Status(4, (String) null, x()));
        return apiMethodImpl;
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final void d() {
        this.d.d();
        this.e.d();
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final void e() {
        this.s = null;
        this.r = null;
        this.v = 0;
        this.d.e();
        this.e.e();
        h();
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final void f(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.e.f(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.d.f(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
    }

    public final void g(ConnectionResult connectionResult) {
        int i = this.v;
        if (i == 1) {
            h();
        } else if (i != 2) {
            Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
        } else {
            this.b.c(connectionResult);
            h();
        }
        this.v = 0;
    }

    public final void h() {
        Iterator it = this.g.iterator();
        while (it.hasNext()) {
            ((SignInConnectionListener) it.next()).a();
        }
        this.g.clear();
    }

    public final boolean i() {
        ConnectionResult connectionResult = this.s;
        return connectionResult != null && connectionResult.g() == 4;
    }

    public final boolean j(BaseImplementation.ApiMethodImpl apiMethodImpl) {
        zabi zabiVar = (zabi) this.f.get(apiMethodImpl.t());
        Preconditions.j(zabiVar, "GoogleApiClient is not configured to use the API required for this call.");
        return zabiVar.equals(this.e);
    }

    public final PendingIntent x() {
        Api.Client client = this.h;
        if (client == null) {
            return null;
        }
        return PendingIntent.getActivity(this.a, System.identityHashCode(this.b), client.getSignInIntent(), com.google.android.gms.internal.base.zap.a | 134217728);
    }
}
