package com.fyber.inneractive.sdk.ignite;

import com.fyber.inneractive.sdk.util.IAlog;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class f implements Runnable {
    public final /* synthetic */ k a;

    public f(k kVar) {
        this.a = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k kVar = this.a;
        if (kVar.f) {
            return;
        }
        try {
            kVar.e = k.a(kVar.a(), "aud");
        } catch (Exception e) {
            IAlog.b("%s: Unable to resolve Ignite aud: %s", "IgniteBuildTokenClaimsResolver", e.getMessage());
        }
    }
}
