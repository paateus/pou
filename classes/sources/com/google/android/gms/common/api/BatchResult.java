package com.google.android.gms.common.api;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class BatchResult implements Result {
    public final Status a;
    public final PendingResult[] b;

    public BatchResult(Status status, PendingResult[] pendingResultArr) {
        this.a = status;
        this.b = pendingResultArr;
    }

    @Override // com.google.android.gms.common.api.Result
    public Status c() {
        return this.a;
    }
}
