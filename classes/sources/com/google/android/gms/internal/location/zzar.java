package com.google.android.gms.internal.location;

import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzar extends com.google.android.gms.location.zzaz {
    public final ListenerHolder a;

    public zzar(ListenerHolder listenerHolder) {
        this.a = listenerHolder;
    }

    @Override // com.google.android.gms.location.zzba
    public final void D(LocationResult locationResult) {
        this.a.c(new zzap(this, locationResult));
    }

    @Override // com.google.android.gms.location.zzba
    public final void b0(LocationAvailability locationAvailability) {
        this.a.c(new zzaq(this, locationAvailability));
    }

    public final synchronized void m() {
        this.a.a();
    }
}
