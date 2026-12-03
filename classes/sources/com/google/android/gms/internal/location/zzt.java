package com.google.android.gms.internal.location;

import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.internal.ListenerHolders;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzt extends zzx {
    public final /* synthetic */ LocationRequest s;
    public final /* synthetic */ LocationCallback t;
    public final /* synthetic */ Looper u;

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl
    public final /* bridge */ /* synthetic */ void r(Api.AnyClient anyClient) {
        ((zzaz) anyClient).h(zzba.b(null, this.s), ListenerHolders.a(this.t, zzbj.a(this.u), LocationCallback.class.getSimpleName()), new zzy(this));
    }
}
