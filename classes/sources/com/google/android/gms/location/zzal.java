package com.google.android.gms.location;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ApiExceptionUtil;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzal extends com.google.android.gms.internal.location.zzah {
    public final /* synthetic */ TaskCompletionSource a;

    public zzal(FusedLocationProviderClient fusedLocationProviderClient, TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override // com.google.android.gms.internal.location.zzai
    public final void w1(com.google.android.gms.internal.location.zzaa zzaaVar) {
        Status statusC = zzaaVar.c();
        if (statusC == null) {
            this.a.d(new ApiException(new Status(8, "Got null status from location service")));
            return;
        }
        int iG = statusC.g();
        TaskCompletionSource taskCompletionSource = this.a;
        if (iG == 0) {
            taskCompletionSource.c(Boolean.TRUE);
        } else {
            taskCompletionSource.d(ApiExceptionUtil.a(statusC));
        }
    }

    @Override // com.google.android.gms.internal.location.zzai
    public final void m() {
    }
}
