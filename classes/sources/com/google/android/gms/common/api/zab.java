package com.google.android.gms.common.api;

import com.google.android.gms.common.api.PendingResult;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zab implements PendingResult.StatusListener {
    public final /* synthetic */ Batch a;

    @Override // com.google.android.gms.common.api.PendingResult.StatusListener
    public final void a(Status status) {
        synchronized (this.a.u) {
            try {
                if (this.a.h()) {
                    return;
                }
                if (status.k()) {
                    this.a.s = true;
                } else if (!status.l()) {
                    this.a.r = true;
                }
                Batch batch = this.a;
                batch.q--;
                Batch batch2 = this.a;
                if (batch2.q == 0) {
                    if (batch2.s) {
                        super/*com.google.android.gms.common.api.internal.BasePendingResult*/.d();
                    } else {
                        Status status2 = batch2.r ? new Status(13) : Status.k;
                        Batch batch3 = this.a;
                        batch3.j(new BatchResult(status2, batch3.t));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
