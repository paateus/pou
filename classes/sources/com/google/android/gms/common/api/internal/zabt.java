package com.google.android.gms.common.api.internal;

import android.util.Log;
import com.google.android.gms.common.ConnectionResult;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zabt implements Runnable {
    public final /* synthetic */ ConnectionResult a;
    public final /* synthetic */ zabu b;

    public zabt(zabu zabuVar, ConnectionResult connectionResult) {
        this.b = zabuVar;
        this.a = connectionResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zabu zabuVar = this.b;
        zabq zabqVar = (zabq) zabuVar.f.j.get(zabuVar.b);
        if (zabqVar == null) {
            return;
        }
        if (!this.a.l()) {
            zabqVar.F(this.a, null);
            return;
        }
        this.b.e = true;
        boolean zRequiresSignIn = this.b.a.requiresSignIn();
        zabu zabuVar2 = this.b;
        if (zRequiresSignIn) {
            zabuVar2.i();
            return;
        }
        try {
            zabuVar2.a.getRemoteService(null, zabuVar2.a.m());
        } catch (SecurityException e) {
            Log.e("GoogleApiManager", "Failed to get service from broker. ", e);
            this.b.a.disconnect("Failed to get service from broker.");
            zabqVar.F(new ConnectionResult(10), null);
        }
    }
}
