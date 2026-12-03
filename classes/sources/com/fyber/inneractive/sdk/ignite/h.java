package com.fyber.inneractive.sdk.ignite;

import com.fyber.inneractive.sdk.network.f0;
import com.fyber.inneractive.sdk.util.IAlog;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class h implements f0 {
    public final /* synthetic */ String a;

    public h(String str) {
        this.a = str;
    }

    @Override // com.fyber.inneractive.sdk.network.f0
    public final void a(Object obj, Exception exc, boolean z) {
        String str = (String) obj;
        IAlog.a("%sHit Request: Hitting URL finished: %s", "IgniteAdapter: ", this.a);
        if (exc == null) {
            IAlog.a("%sHit Request: Hitting URL response code: %s", "IgniteAdapter: ", str);
        } else {
            IAlog.a("%sHit Request: Hitting URL failed: %s", "IgniteAdapter: ", exc);
        }
    }
}
