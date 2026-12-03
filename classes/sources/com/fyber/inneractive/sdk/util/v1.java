package com.fyber.inneractive.sdk.util;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class v1 extends Handler {
    public final WeakReference a;

    public v1(x1 x1Var) {
        super(Looper.getMainLooper());
        this.a = new WeakReference(x1Var);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        super.handleMessage(message);
        x1 x1Var = (x1) this.a.get();
        if (x1Var == null || message.what != 1932593528 || x1Var.d) {
            return;
        }
        x1Var.a(message.getWhen());
    }
}
