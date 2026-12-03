package com.google.android.gms.internal.location;

import android.location.Location;
import com.google.android.gms.common.api.internal.ListenerHolder;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzau extends com.google.android.gms.location.zzbc {
    public final ListenerHolder a;

    public zzau(ListenerHolder listenerHolder) {
        this.a = listenerHolder;
    }

    @Override // com.google.android.gms.location.zzbd
    public final synchronized void i(Location location) {
        this.a.c(new zzat(this, location));
    }

    public final synchronized void m() {
        this.a.a();
    }
}
