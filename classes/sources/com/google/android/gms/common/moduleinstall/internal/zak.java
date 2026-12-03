package com.google.android.gms.common.moduleinstall.internal;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.moduleinstall.ModuleInstallResponse;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final /* synthetic */ class zak implements SuccessContinuation {
    public final /* synthetic */ AtomicReference a;

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task a(Object obj) {
        Api.ClientKey clientKey = zay.k;
        AtomicReference atomicReference = this.a;
        return atomicReference.get() != null ? Tasks.b((ModuleInstallResponse) atomicReference.get()) : Tasks.a(new ApiException(Status.m));
    }
}
