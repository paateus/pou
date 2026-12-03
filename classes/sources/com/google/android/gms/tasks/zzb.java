package com.google.android.gms.tasks;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzb extends CancellationToken {
    public final zzw a = new zzw();

    @Override // com.google.android.gms.tasks.CancellationToken
    public final CancellationToken a(OnTokenCanceledListener onTokenCanceledListener) {
        this.a.g(TaskExecutors.a, new zza(this, onTokenCanceledListener));
        return this;
    }

    public final void b() {
        this.a.u(null);
    }
}
