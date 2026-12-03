package com.fyber.inneractive.sdk.flow.promo.store.ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b extends BroadcastReceiver {
    public final WeakReference a;

    public b(c cVar) {
        this.a = new WeakReference(cVar);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        c cVar = (c) this.a.get();
        if (cVar != null) {
            cVar.b();
        }
    }
}
