package com.fyber.inneractive.sdk.factories;

import com.fyber.inneractive.sdk.util.IAlog;
import java.util.HashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class f {
    public final HashMap a = new HashMap();

    public final void a(com.fyber.inneractive.sdk.response.a aVar, e eVar) {
        boolean zContainsKey = this.a.containsKey(aVar);
        HashMap map = this.a;
        if (zContainsKey) {
            IAlog.f("Handler already exists for ad type %s! : %s", aVar, map.get(aVar));
        } else {
            map.put(aVar, eVar);
        }
    }
}
