package com.google.android.gms.common.api;

import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zag<R extends Result> extends BasePendingResult<R> {
    public final Result q;

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public final Result f(Status status) {
        return this.q;
    }
}
