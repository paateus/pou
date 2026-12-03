package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Api.AnyClient;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.tasks.TaskCompletionSource;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class UnregisterListenerMethod<A extends Api.AnyClient, L> {
    public final ListenerHolder.ListenerKey a;

    public UnregisterListenerMethod(ListenerHolder.ListenerKey listenerKey) {
        this.a = listenerKey;
    }

    public ListenerHolder.ListenerKey a() {
        return this.a;
    }

    public abstract void b(Api.AnyClient anyClient, TaskCompletionSource taskCompletionSource);
}
