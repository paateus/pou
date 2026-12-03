package com.google.android.gms.internal.play_billing;

import android.os.SystemClock;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzbe extends zzbq {
    @Override // com.google.android.gms.internal.play_billing.zzbq
    public final long a() {
        return SystemClock.elapsedRealtime() * 1000000;
    }
}
