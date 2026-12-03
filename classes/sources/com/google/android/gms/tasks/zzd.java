package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzd implements zzq {
    public final Executor a;
    public final Continuation b;
    public final zzw c;

    public zzd(Executor executor, Continuation continuation, zzw zzwVar) {
        this.a = executor;
        this.b = continuation;
        this.c = zzwVar;
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void b(Task task) {
        this.a.execute(new zzc(this, task));
    }

    @Override // com.google.android.gms.tasks.zzq
    public final void m() {
        throw new UnsupportedOperationException();
    }
}
