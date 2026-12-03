package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.ConnectionResult;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zaam extends zabg {
    public final /* synthetic */ ConnectionResult b;
    public final /* synthetic */ zaao c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zaam(zaao zaaoVar, zabf zabfVar, ConnectionResult connectionResult) {
        super(zabfVar);
        this.c = zaaoVar;
        this.b = connectionResult;
    }

    @Override // com.google.android.gms.common.api.internal.zabg
    public final void a() {
        this.c.c.k(this.b);
    }
}
