package com.google.android.gms.location;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzbt implements BaseImplementation.ResultHolder<LocationSettingsResult> {
    public final TaskCompletionSource a;

    public zzbt(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override // com.google.android.gms.common.api.internal.BaseImplementation.ResultHolder
    public final /* bridge */ /* synthetic */ void a(Object obj) {
        LocationSettingsResult locationSettingsResult = (LocationSettingsResult) obj;
        Status statusC = locationSettingsResult.c();
        if (statusC.l()) {
            this.a.c(new LocationSettingsResponse(locationSettingsResult));
            return;
        }
        boolean zJ = statusC.j();
        TaskCompletionSource taskCompletionSource = this.a;
        if (zJ) {
            taskCompletionSource.b(new ResolvableApiException(statusC));
        } else {
            taskCompletionSource.b(new ApiException(statusC));
        }
    }
}
