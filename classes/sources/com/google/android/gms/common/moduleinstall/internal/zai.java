package com.google.android.gms.common.moduleinstall.internal;

import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.common.moduleinstall.InstallStatusListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final /* synthetic */ class zai implements RemoteCall {
    public final /* synthetic */ zay a;
    public final /* synthetic */ AtomicReference b;
    public final /* synthetic */ InstallStatusListener c;
    public final /* synthetic */ ApiFeatureRequest d;
    public final /* synthetic */ zaab e;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public final void accept(Object obj, Object obj2) {
        ((zaf) ((zaz) obj).getService()).O1(new zau(this.a, this.b, (TaskCompletionSource) obj2, this.c), this.d, this.e);
    }
}
