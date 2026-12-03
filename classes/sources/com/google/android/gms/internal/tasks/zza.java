package com.google.android.gms.internal.tasks;

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zza extends Handler {
    public final Looper a;

    public zza() {
        this.a = Looper.getMainLooper();
    }

    public zza(Looper looper) {
        super(looper);
        this.a = Looper.getMainLooper();
    }
}
