package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import android.os.DeadObjectException;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zaaj implements zabf {
    public final zabi a;
    public boolean b = false;

    public zaaj(zabi zabiVar) {
        this.a = zabiVar;
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final void b() {
        if (this.b) {
            this.b = false;
            this.a.l(new zaai(this, this));
        }
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final void d(int i) {
        this.a.k(null);
        this.a.w.b(i, this.b);
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final boolean f() {
        if (this.b) {
            return false;
        }
        Set set = this.a.v.w;
        if (set == null || set.isEmpty()) {
            this.a.k(null);
            return true;
        }
        this.b = true;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((zada) it.next()).i();
        }
        return false;
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final BaseImplementation.ApiMethodImpl g(BaseImplementation.ApiMethodImpl apiMethodImpl) {
        try {
            this.a.v.x.a(apiMethodImpl);
            zabe zabeVar = this.a.v;
            Api.Client client = (Api.Client) zabeVar.o.get(apiMethodImpl.t());
            Preconditions.j(client, "Appropriate Api was not requested.");
            if (client.isConnected() || !this.a.g.containsKey(apiMethodImpl.t())) {
                apiMethodImpl.v(client);
                return apiMethodImpl;
            }
            apiMethodImpl.x(new Status(17));
            return apiMethodImpl;
        } catch (DeadObjectException unused) {
            this.a.l(new zaah(this, this));
            return apiMethodImpl;
        }
    }

    public final void i() {
        if (this.b) {
            this.b = false;
            this.a.v.x.b();
            f();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final void e() {
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final void a(Bundle bundle) {
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    public final void c(ConnectionResult connectionResult, Api api, boolean z) {
    }
}
