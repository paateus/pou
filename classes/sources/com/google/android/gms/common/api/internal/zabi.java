package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zabi implements zaca, zau {
    public final Lock a;
    public final Condition b;
    public final Context c;
    public final GoogleApiAvailabilityLight d;
    public final zabh e;
    public final Map f;
    public final ClientSettings h;
    public final Map i;
    public final Api.AbstractClientBuilder r;
    public volatile zabf s;
    public int u;
    public final zabe v;
    public final zabz w;
    public final Map g = new HashMap();
    public ConnectionResult t = null;

    public zabi(Context context, zabe zabeVar, Lock lock, Looper looper, GoogleApiAvailabilityLight googleApiAvailabilityLight, Map map, ClientSettings clientSettings, Map map2, Api.AbstractClientBuilder abstractClientBuilder, ArrayList arrayList, zabz zabzVar) {
        this.c = context;
        this.a = lock;
        this.d = googleApiAvailabilityLight;
        this.f = map;
        this.h = clientSettings;
        this.i = map2;
        this.r = abstractClientBuilder;
        this.v = zabeVar;
        this.w = zabzVar;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((zat) arrayList.get(i)).a(this);
        }
        this.e = new zabh(this, looper);
        this.b = lock.newCondition();
        this.s = new zaax(this);
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final void a() {
        this.s.b();
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final boolean b() {
        return this.s instanceof zaaj;
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final BaseImplementation.ApiMethodImpl c(BaseImplementation.ApiMethodImpl apiMethodImpl) {
        apiMethodImpl.n();
        return this.s.g(apiMethodImpl);
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final void d() {
        if (this.s instanceof zaaj) {
            ((zaaj) this.s).i();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final void e() {
        if (this.s.f()) {
            this.g.clear();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    public final void f(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mState=").println(this.s);
        for (Api api : this.i.keySet()) {
            String strValueOf = String.valueOf(str);
            printWriter.append((CharSequence) str).append((CharSequence) api.d()).println(":");
            ((Api.Client) Preconditions.i((Api.Client) this.f.get(api.b()))).dump(strValueOf.concat("  "), fileDescriptor, printWriter, strArr);
        }
    }

    public final void i() {
        this.a.lock();
        try {
            this.v.t();
            this.s = new zaaj(this);
            this.s.e();
            this.b.signalAll();
        } finally {
            this.a.unlock();
        }
    }

    public final void j() throws Throwable {
        zabi zabiVar;
        this.a.lock();
        try {
            zabiVar = this;
            try {
                zabiVar.s = new zaaw(zabiVar, this.h, this.i, this.d, this.r, this.a, this.c);
                zabiVar.s.e();
                zabiVar.b.signalAll();
                zabiVar.a.unlock();
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                zabiVar.a.unlock();
                throw th2;
            }
        } catch (Throwable th3) {
            th = th3;
            zabiVar = this;
        }
    }

    public final void k(ConnectionResult connectionResult) {
        this.a.lock();
        try {
            this.t = connectionResult;
            this.s = new zaax(this);
            this.s.e();
            this.b.signalAll();
        } finally {
            this.a.unlock();
        }
    }

    public final void l(zabg zabgVar) {
        zabh zabhVar = this.e;
        zabhVar.sendMessage(zabhVar.obtainMessage(1, zabgVar));
    }

    public final void m(RuntimeException runtimeException) {
        zabh zabhVar = this.e;
        zabhVar.sendMessage(zabhVar.obtainMessage(2, runtimeException));
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        this.a.lock();
        try {
            this.s.a(bundle);
        } finally {
            this.a.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnectionSuspended(int i) {
        this.a.lock();
        try {
            this.s.d(i);
        } finally {
            this.a.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zau
    public final void x0(ConnectionResult connectionResult, Api api, boolean z) {
        this.a.lock();
        try {
            this.s.c(connectionResult, api, z);
        } finally {
            this.a.unlock();
        }
    }
}
