package com.google.android.gms.common.api.internal;

import android.os.Message;
import android.util.Log;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zabc extends com.google.android.gms.internal.base.zau {
    public final /* synthetic */ zabe b;

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int i = message.what;
        if (i == 1) {
            zabe.s(this.b);
        } else {
            if (i == 2) {
                zabe.r(this.b);
                return;
            }
            Log.w("GoogleApiClientImpl", "Unknown message id: " + i);
        }
    }
}
