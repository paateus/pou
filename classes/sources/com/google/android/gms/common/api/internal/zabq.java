package com.google.android.gms.common.api.internal;

import android.content.res.Resources;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.ArrayUtils;
import com.google.android.gms.tasks.TaskCompletionSource;
import defpackage.fj;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zabq implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener, zau {
    public final Api.Client b;
    public final ApiKey c;
    public final zaad d;
    public final int g;
    public final zact h;
    public boolean i;
    public final /* synthetic */ GoogleApiManager u;
    public final Queue a = new LinkedList();
    public final Set e = new HashSet();
    public final Map f = new HashMap();
    public final List r = new ArrayList();
    public ConnectionResult s = null;
    public int t = 0;

    public zabq(GoogleApiManager googleApiManager, GoogleApi googleApi) {
        this.u = googleApiManager;
        Api.Client clientO = googleApi.o(googleApiManager.n.getLooper(), this);
        this.b = clientO;
        this.c = googleApi.k();
        this.d = new zaad();
        this.g = googleApi.n();
        if (clientO.requiresSignIn()) {
            this.h = googleApi.p(googleApiManager.e, googleApiManager.n);
        } else {
            this.h = null;
        }
    }

    public static /* bridge */ /* synthetic */ void A(zabq zabqVar, zabs zabsVar) {
        Feature[] featureArrG;
        if (zabqVar.r.remove(zabsVar)) {
            zabqVar.u.n.removeMessages(15, zabsVar);
            zabqVar.u.n.removeMessages(16, zabsVar);
            Feature feature = zabsVar.b;
            ArrayList arrayList = new ArrayList(zabqVar.a.size());
            for (zai zaiVar : zabqVar.a) {
                if ((zaiVar instanceof zac) && (featureArrG = ((zac) zaiVar).g(zabqVar)) != null && ArrayUtils.b(featureArrG, feature)) {
                    arrayList.add(zaiVar);
                }
            }
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                zai zaiVar2 = (zai) arrayList.get(i);
                zabqVar.a.remove(zaiVar2);
                zaiVar2.b(new UnsupportedApiCallException(feature));
            }
        }
    }

    public static /* bridge */ /* synthetic */ void z(zabq zabqVar, zabs zabsVar) {
        if (zabqVar.r.contains(zabsVar) && !zabqVar.i) {
            if (zabqVar.b.isConnected()) {
                zabqVar.g();
            } else {
                zabqVar.C();
            }
        }
    }

    public final void B() {
        Preconditions.d(this.u.n);
        this.s = null;
    }

    public final void C() {
        Preconditions.d(this.u.n);
        if (this.b.isConnected() || this.b.isConnecting()) {
            return;
        }
        try {
            GoogleApiManager googleApiManager = this.u;
            int iB = googleApiManager.g.b(googleApiManager.e, this.b);
            if (iB != 0) {
                ConnectionResult connectionResult = new ConnectionResult(iB, null);
                Log.w("GoogleApiManager", "The service for " + this.b.getClass().getName() + " is not available: " + connectionResult.toString());
                F(connectionResult, null);
                return;
            }
            GoogleApiManager googleApiManager2 = this.u;
            Api.Client client = this.b;
            zabu zabuVar = new zabu(googleApiManager2, client, this.c);
            if (client.requiresSignIn()) {
                ((zact) Preconditions.i(this.h)).M1(zabuVar);
            }
            try {
                this.b.connect(zabuVar);
            } catch (SecurityException e) {
                F(new ConnectionResult(10), e);
            }
        } catch (IllegalStateException e2) {
            F(new ConnectionResult(10), e2);
        }
    }

    public final void D(zai zaiVar) {
        Preconditions.d(this.u.n);
        if (this.b.isConnected()) {
            if (m(zaiVar)) {
                j();
                return;
            } else {
                this.a.add(zaiVar);
                return;
            }
        }
        this.a.add(zaiVar);
        ConnectionResult connectionResult = this.s;
        if (connectionResult == null || !connectionResult.k()) {
            C();
        } else {
            F(this.s, null);
        }
    }

    public final void E() {
        this.t++;
    }

    public final void F(ConnectionResult connectionResult, Exception exc) {
        Preconditions.d(this.u.n);
        zact zactVar = this.h;
        if (zactVar != null) {
            zactVar.N1();
        }
        B();
        this.u.g.c();
        d(connectionResult);
        if ((this.b instanceof com.google.android.gms.common.internal.service.zap) && connectionResult.g() != 24) {
            this.u.b = true;
            GoogleApiManager googleApiManager = this.u;
            googleApiManager.n.sendMessageDelayed(googleApiManager.n.obtainMessage(19), 300000L);
        }
        if (connectionResult.g() == 4) {
            e(GoogleApiManager.q);
            return;
        }
        if (this.a.isEmpty()) {
            this.s = connectionResult;
            return;
        }
        GoogleApiManager googleApiManager2 = this.u;
        if (exc != null) {
            Preconditions.d(googleApiManager2.n);
            f(null, exc, false);
            return;
        }
        boolean z = googleApiManager2.o;
        ApiKey apiKey = this.c;
        if (!z) {
            e(GoogleApiManager.f(apiKey, connectionResult));
            return;
        }
        f(GoogleApiManager.f(apiKey, connectionResult), null, true);
        if (this.a.isEmpty() || n(connectionResult) || this.u.e(connectionResult, this.g)) {
            return;
        }
        if (connectionResult.g() == 18) {
            this.i = true;
        }
        if (!this.i) {
            e(GoogleApiManager.f(this.c, connectionResult));
            return;
        }
        GoogleApiManager googleApiManager3 = this.u;
        googleApiManager3.n.sendMessageDelayed(Message.obtain(googleApiManager3.n, 9, this.c), 5000L);
    }

    public final void G(ConnectionResult connectionResult) {
        Preconditions.d(this.u.n);
        Api.Client client = this.b;
        client.disconnect("onSignInFailed for " + client.getClass().getName() + " with " + String.valueOf(connectionResult));
        F(connectionResult, null);
    }

    public final void H(zal zalVar) {
        Preconditions.d(this.u.n);
        this.e.add(zalVar);
    }

    public final void I() {
        Preconditions.d(this.u.n);
        if (this.i) {
            C();
        }
    }

    public final void J() {
        Preconditions.d(this.u.n);
        e(GoogleApiManager.p);
        this.d.f();
        for (ListenerHolder.ListenerKey listenerKey : (ListenerHolder.ListenerKey[]) this.f.keySet().toArray(new ListenerHolder.ListenerKey[0])) {
            D(new zah(listenerKey, new TaskCompletionSource()));
        }
        d(new ConnectionResult(4));
        if (this.b.isConnected()) {
            this.b.onUserSignOut(new zabp(this));
        }
    }

    public final void K() {
        Preconditions.d(this.u.n);
        if (this.i) {
            l();
            GoogleApiManager googleApiManager = this.u;
            e(googleApiManager.f.h(googleApiManager.e) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.") : new Status(22, "API failed to connect while resuming due to an unknown error."));
            this.b.disconnect("Timing out connection while resuming.");
        }
    }

    public final boolean N() {
        return this.b.isConnected();
    }

    public final boolean a() {
        return this.b.requiresSignIn();
    }

    public final boolean b() {
        return o(true);
    }

    public final Feature c(Feature[] featureArr) {
        if (featureArr != null && featureArr.length != 0) {
            Feature[] availableFeatures = this.b.getAvailableFeatures();
            if (availableFeatures == null) {
                availableFeatures = new Feature[0];
            }
            fj fjVar = new fj(availableFeatures.length);
            for (Feature feature : availableFeatures) {
                fjVar.put(feature.g(), Long.valueOf(feature.h()));
            }
            for (Feature feature2 : featureArr) {
                Long l = (Long) fjVar.get(feature2.g());
                if (l == null || l.longValue() < feature2.h()) {
                    return feature2;
                }
            }
        }
        return null;
    }

    public final void d(ConnectionResult connectionResult) {
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ((zal) it.next()).b(this.c, connectionResult, Objects.a(connectionResult, ConnectionResult.k) ? this.b.getEndpointPackageName() : null);
        }
        this.e.clear();
    }

    public final void e(Status status) {
        Preconditions.d(this.u.n);
        f(status, null, false);
    }

    public final void f(Status status, Exception exc, boolean z) {
        Preconditions.d(this.u.n);
        if ((status == null) == (exc == null)) {
            kn.a("Status XOR exception should be null");
            return;
        }
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            zai zaiVar = (zai) it.next();
            if (!z || zaiVar.a == 2) {
                if (status != null) {
                    zaiVar.a(status);
                } else {
                    zaiVar.b(exc);
                }
                it.remove();
            }
        }
    }

    public final void g() {
        ArrayList arrayList = new ArrayList(this.a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            zai zaiVar = (zai) arrayList.get(i);
            if (!this.b.isConnected()) {
                return;
            }
            if (m(zaiVar)) {
                this.a.remove(zaiVar);
            }
        }
    }

    public final void h() {
        B();
        d(ConnectionResult.k);
        l();
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            zaci zaciVar = (zaci) it.next();
            if (c(zaciVar.a.c()) != null) {
                it.remove();
            } else {
                try {
                    zaciVar.a.d(this.b, new TaskCompletionSource());
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    this.b.disconnect("DeadObjectException thrown while calling register listener method.");
                } catch (RemoteException unused2) {
                    it.remove();
                }
            }
        }
        g();
        j();
    }

    public final void i(int i) {
        B();
        this.i = true;
        this.d.e(i, this.b.getLastDisconnectMessage());
        ApiKey apiKey = this.c;
        GoogleApiManager googleApiManager = this.u;
        googleApiManager.n.sendMessageDelayed(Message.obtain(googleApiManager.n, 9, apiKey), 5000L);
        ApiKey apiKey2 = this.c;
        GoogleApiManager googleApiManager2 = this.u;
        googleApiManager2.n.sendMessageDelayed(Message.obtain(googleApiManager2.n, 11, apiKey2), 120000L);
        this.u.g.c();
        Iterator it = this.f.values().iterator();
        while (it.hasNext()) {
            ((zaci) it.next()).c.run();
        }
    }

    public final void j() {
        this.u.n.removeMessages(12, this.c);
        ApiKey apiKey = this.c;
        GoogleApiManager googleApiManager = this.u;
        googleApiManager.n.sendMessageDelayed(googleApiManager.n.obtainMessage(12, apiKey), this.u.a);
    }

    public final void k(zai zaiVar) {
        zaiVar.d(this.d, a());
        try {
            zaiVar.c(this);
        } catch (DeadObjectException unused) {
            onConnectionSuspended(1);
            this.b.disconnect("DeadObjectException thrown while running ApiCallRunner.");
        }
    }

    public final void l() {
        if (this.i) {
            GoogleApiManager googleApiManager = this.u;
            googleApiManager.n.removeMessages(11, this.c);
            GoogleApiManager googleApiManager2 = this.u;
            googleApiManager2.n.removeMessages(9, this.c);
            this.i = false;
        }
    }

    public final boolean m(zai zaiVar) throws Resources.NotFoundException {
        if (!(zaiVar instanceof zac)) {
            k(zaiVar);
            return true;
        }
        zac zacVar = (zac) zaiVar;
        Feature featureC = c(zacVar.g(this));
        if (featureC == null) {
            k(zaiVar);
            return true;
        }
        Log.w("GoogleApiManager", this.b.getClass().getName() + " could not execute call because it requires feature (" + featureC.g() + ", " + featureC.h() + ").");
        if (!this.u.o || !zacVar.f(this)) {
            zacVar.b(new UnsupportedApiCallException(featureC));
            return true;
        }
        zabs zabsVar = new zabs(this.c, featureC, null);
        int iIndexOf = this.r.indexOf(zabsVar);
        List list = this.r;
        if (iIndexOf >= 0) {
            zabs zabsVar2 = (zabs) list.get(iIndexOf);
            this.u.n.removeMessages(15, zabsVar2);
            GoogleApiManager googleApiManager = this.u;
            googleApiManager.n.sendMessageDelayed(Message.obtain(googleApiManager.n, 15, zabsVar2), 5000L);
            return false;
        }
        list.add(zabsVar);
        GoogleApiManager googleApiManager2 = this.u;
        googleApiManager2.n.sendMessageDelayed(Message.obtain(googleApiManager2.n, 15, zabsVar), 5000L);
        GoogleApiManager googleApiManager3 = this.u;
        googleApiManager3.n.sendMessageDelayed(Message.obtain(googleApiManager3.n, 16, zabsVar), 120000L);
        ConnectionResult connectionResult = new ConnectionResult(2, null);
        if (n(connectionResult)) {
            return false;
        }
        this.u.e(connectionResult, this.g);
        return false;
    }

    public final boolean n(ConnectionResult connectionResult) {
        synchronized (GoogleApiManager.r) {
            try {
                GoogleApiManager googleApiManager = this.u;
                if (googleApiManager.k == null || !googleApiManager.l.contains(this.c)) {
                    return false;
                }
                this.u.k.s(connectionResult, this.g);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean o(boolean z) {
        Preconditions.d(this.u.n);
        if (!this.b.isConnected() || !this.f.isEmpty()) {
            return false;
        }
        if (!this.d.g()) {
            this.b.disconnect("Timing out service connection.");
            return true;
        }
        if (!z) {
            return false;
        }
        j();
        return false;
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        if (Looper.myLooper() == this.u.n.getLooper()) {
            h();
        } else {
            this.u.n.post(new zabm(this));
        }
    }

    @Override // com.google.android.gms.common.api.internal.OnConnectionFailedListener
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        F(connectionResult, null);
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnectionSuspended(int i) {
        if (Looper.myLooper() == this.u.n.getLooper()) {
            i(i);
        } else {
            this.u.n.post(new zabn(this, i));
        }
    }

    public final int p() {
        return this.g;
    }

    public final int q() {
        return this.t;
    }

    public final ConnectionResult r() {
        Preconditions.d(this.u.n);
        return this.s;
    }

    public final Api.Client t() {
        return this.b;
    }

    public final Map v() {
        return this.f;
    }

    @Override // com.google.android.gms.common.api.internal.zau
    public final void x0(ConnectionResult connectionResult, Api api, boolean z) {
        throw null;
    }
}
