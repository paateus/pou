package com.google.android.gms.common.api.internal;

import android.app.Activity;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zacc extends zap {
    public TaskCompletionSource f;

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void g() {
        super.g();
        this.f.d(new CancellationException("Host activity was destroyed before Google Play services could be made available."));
    }

    @Override // com.google.android.gms.common.api.internal.zap
    public final void m(ConnectionResult connectionResult, int i) {
        String strH = connectionResult.h();
        if (strH == null) {
            strH = "Error connecting to Google Play services";
        }
        this.f.b(new ApiException(new Status(connectionResult, strH, connectionResult.g())));
    }

    @Override // com.google.android.gms.common.api.internal.zap
    public final void n() {
        Activity activityC = this.a.c();
        if (activityC == null) {
            this.f.d(new ApiException(new Status(8)));
            return;
        }
        int iH = this.e.h(activityC);
        TaskCompletionSource taskCompletionSource = this.f;
        if (iH == 0) {
            taskCompletionSource.e(null);
        } else {
            if (taskCompletionSource.a().o()) {
                return;
            }
            s(new ConnectionResult(iH, null), 0);
        }
    }
}
