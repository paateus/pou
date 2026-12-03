package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.data.DataHolder;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class DataHolderResult implements Result, Releasable {
    public final Status a;
    public final DataHolder b;

    @Override // com.google.android.gms.common.api.Result
    public Status c() {
        return this.a;
    }

    @Override // com.google.android.gms.common.api.Releasable
    public void d() {
        DataHolder dataHolder = this.b;
        if (dataHolder != null) {
            dataHolder.close();
        }
    }
}
