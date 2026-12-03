package com.google.android.gms.internal.appset;

import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzo extends zze {
    public final /* synthetic */ TaskCompletionSource a;

    public zzo(zzp zzpVar, TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override // com.google.android.gms.internal.appset.zzf
    public final void L0(Status status, com.google.android.gms.appset.zzc zzcVar) {
        TaskUtil.b(status, zzcVar != null ? new AppSetIdInfo(zzcVar.g(), zzcVar.f()) : null, this.a);
    }
}
