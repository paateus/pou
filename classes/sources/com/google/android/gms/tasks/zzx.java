package com.google.android.gms.tasks;

import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final /* synthetic */ class zzx implements Runnable {
    public final /* synthetic */ TaskCompletionSource a;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.d(new TimeoutException());
    }
}
