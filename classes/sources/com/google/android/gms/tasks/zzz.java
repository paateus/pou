package com.google.android.gms.tasks;

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzz implements Runnable {
    public final /* synthetic */ zzw a;
    public final /* synthetic */ Callable b;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.a.r(this.b.call());
        } catch (Exception e) {
            this.a.q(e);
        } catch (Throwable th) {
            this.a.q(new RuntimeException(th));
        }
    }
}
