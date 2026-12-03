package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.Preconditions;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zaal implements BaseGmsClient.ConnectionProgressReportCallbacks {
    public final WeakReference a;
    public final Api b;
    public final boolean c;

    public zaal(zaaw zaawVar, Api api, boolean z) {
        this.a = new WeakReference(zaawVar);
        this.b = api;
        this.c = z;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.ConnectionProgressReportCallbacks
    public final void a(ConnectionResult connectionResult) {
        zaaw zaawVar = (zaaw) this.a.get();
        if (zaawVar == null) {
            return;
        }
        Preconditions.m(Looper.myLooper() == zaawVar.a.v.h(), "onReportServiceBinding must be called on the GoogleApiClient handler thread");
        zaawVar.b.lock();
        try {
            if (zaawVar.n(0)) {
                if (!connectionResult.l()) {
                    zaawVar.l(connectionResult, this.b, this.c);
                }
                if (zaawVar.o()) {
                    zaawVar.m();
                }
            }
        } finally {
            zaawVar.b.unlock();
        }
    }
}
