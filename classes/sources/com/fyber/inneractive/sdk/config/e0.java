package com.fyber.inneractive.sdk.config;

import android.content.Context;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class e0 implements Runnable {
    public final /* synthetic */ IAConfigManager a;
    public final /* synthetic */ Context b;

    public e0(IAConfigManager iAConfigManager, Context context) {
        this.a = iAConfigManager;
        this.b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            ag3 ag3Var = fm1.a;
            com.fyber.inneractive.sdk.util.r.b.post(new d0(this));
        } catch (Throwable unused) {
        }
    }
}
