package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zax implements zabz {
    public final /* synthetic */ zaaa a;

    public /* synthetic */ zax(zaaa zaaaVar, zaw zawVar) {
        this.a = zaaaVar;
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    public final void a(Bundle bundle) {
        this.a.u.lock();
        try {
            zaaa.u(this.a, bundle);
            this.a.r = ConnectionResult.k;
            zaaa.v(this.a);
        } finally {
            this.a.u.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    public final void b(int i, boolean z) {
        this.a.u.lock();
        try {
            zaaa zaaaVar = this.a;
            if (zaaaVar.t || zaaaVar.s == null || !zaaaVar.s.l()) {
                this.a.t = false;
                zaaa.t(this.a, i, z);
            } else {
                this.a.t = true;
                this.a.e.onConnectionSuspended(i);
            }
            this.a.u.unlock();
        } catch (Throwable th) {
            this.a.u.unlock();
            throw th;
        }
    }

    @Override // com.google.android.gms.common.api.internal.zabz
    public final void c(ConnectionResult connectionResult) {
        this.a.u.lock();
        try {
            this.a.r = connectionResult;
            zaaa.v(this.a);
        } finally {
            this.a.u.unlock();
        }
    }
}
