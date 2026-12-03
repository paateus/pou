package com.google.android.gms.location;

import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
class zzao extends com.google.android.gms.internal.location.zzah {
    public final TaskCompletionSource a;

    public zzao(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override // com.google.android.gms.internal.location.zzai
    public final void w1(com.google.android.gms.internal.location.zzaa zzaaVar) {
        TaskUtil.a(zzaaVar.c(), this.a);
    }

    public void m() {
    }
}
