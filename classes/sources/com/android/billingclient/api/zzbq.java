package com.android.billingclient.api;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzbq extends ResultReceiver {
    public final /* synthetic */ InAppMessageResponseListener a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbq(a aVar, Handler handler, InAppMessageResponseListener inAppMessageResponseListener) {
        super(handler);
        this.a = inAppMessageResponseListener;
        Objects.requireNonNull(aVar);
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) {
        this.a.onInAppMessageResponse(InAppMessageResult.a(bundle));
    }
}
