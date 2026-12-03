package com.fyber.inneractive.sdk.config;

import android.content.Context;
import android.text.TextUtils;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.util.IAlog;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class r0 implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ z b;

    public r0(Context context, z zVar) {
        this.a = context;
        this.b = zVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (InneractiveAdManager.isCurrentUserAChild()) {
            return;
        }
        try {
            s0.a(this.a, this.b);
            y yVar = x.a.b;
            if (TextUtils.isEmpty(yVar != null ? yVar.a : null)) {
                q.a(this.a, this.b);
            }
        } catch (Throwable th) {
            IAlog.a("SDK internal error: Make sure that Google Play Services for Mobile Ads is added to the compile dependencies of your project", th, new Object[0]);
        }
    }
}
