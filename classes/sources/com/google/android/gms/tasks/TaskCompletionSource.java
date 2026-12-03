package com.google.android.gms.tasks;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class TaskCompletionSource<TResult> {
    public final zzw a = new zzw();

    public Task a() {
        return this.a;
    }

    public void b(Exception exc) {
        this.a.q(exc);
    }

    public void c(Object obj) {
        this.a.r(obj);
    }

    public boolean d(Exception exc) {
        return this.a.t(exc);
    }

    public boolean e(Object obj) {
        return this.a.u(obj);
    }
}
