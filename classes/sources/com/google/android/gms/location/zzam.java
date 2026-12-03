package com.google.android.gms.location;

import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzam extends zzao {
    public final zzan b;

    public zzam(TaskCompletionSource taskCompletionSource, zzan zzanVar) {
        super(taskCompletionSource);
        this.b = zzanVar;
    }

    @Override // com.google.android.gms.location.zzao, com.google.android.gms.internal.location.zzai
    public final void m() {
        this.b.zza();
    }
}
