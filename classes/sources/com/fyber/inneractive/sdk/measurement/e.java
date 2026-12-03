package com.fyber.inneractive.sdk.measurement;

import android.content.Context;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.network.f0;
import com.fyber.inneractive.sdk.network.v0;
import com.fyber.inneractive.sdk.util.IAlog;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class e {
    public String b;
    public String c;
    public String d;
    public to1 e;
    public boolean a = false;
    public final com.fyber.inneractive.sdk.measurement.tracker.f f = new com.fyber.inneractive.sdk.measurement.tracker.f();
    public final a g = new a(this);
    public final b h = new b(this);
    public final c i = new c(this);

    public static void a(e eVar, Context context) {
        eVar.getClass();
        a(context, "https://cdn2.inner-active.mobi/client/ia-js-tags/omsdk/" + fm1.b() + ".js", "omid-latest.js", eVar.g);
        a(context, "https://cdn2.inner-active.mobi/client/ia-js-tags/omsdk/omid-session-client-" + fm1.b() + ".js", "omid-session-client-latest.js", eVar.h);
        a(context, "https://cdn2.inner-active.mobi/client/ia-js-tags/omsdk/dt-omsdk-mraid-video-tracker.js", "dt-omsdk-mraid-video-tracker.js", eVar.i);
    }

    public static void a(Context context, String str, String str2, f0 f0Var) {
        IAlog.d("%s- Loading URL: %s", IAlog.a(e.class), str);
        IAConfigManager.Q.s.a(new v0(f0Var, context, new com.fyber.inneractive.sdk.cache.g(str, str2)));
    }
}
