package com.fyber.inneractive.sdk.util.viewtime;

import com.fyber.inneractive.sdk.config.global.r;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.flow.z;
import com.fyber.inneractive.sdk.network.u;
import com.fyber.inneractive.sdk.network.w;
import com.fyber.inneractive.sdk.response.e;
import com.fyber.inneractive.sdk.util.c0;
import java.util.Locale;
import org.json.JSONArray;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class c extends a {
    public final z b;
    public final com.fyber.inneractive.sdk.util.a c;
    public boolean d;

    public c(z zVar, com.fyber.inneractive.sdk.util.a aVar, boolean z) {
        this.b = zVar;
        this.c = aVar;
        this.d = z;
    }

    public final void a(boolean z) {
        Object objA;
        r rVar;
        long j = this.a;
        String str = String.format(Locale.US, "%d.%03d", Integer.valueOf((int) (j / 1000)), Integer.valueOf((int) (j % 1000)));
        u uVar = u.VAST_WATCHED_DURATION_AND_SKIP_ACTION;
        z zVar = this.b;
        InneractiveAdRequest inneractiveAdRequest = zVar != null ? zVar.a : null;
        e eVar = zVar != null ? zVar.b : null;
        JSONArray jSONArrayB = (zVar == null || (rVar = zVar.c) == null) ? null : rVar.b();
        w wVar = new w(eVar);
        wVar.c = uVar;
        wVar.a = inneractiveAdRequest;
        wVar.d = jSONArrayB;
        Boolean boolValueOf = Boolean.valueOf(this.d);
        if (z) {
            com.fyber.inneractive.sdk.util.a aVar = this.c;
            aVar.getClass();
            objA = c0.a(System.currentTimeMillis(), aVar.d, aVar.f);
        } else {
            objA = -1;
        }
        wVar.a("duration", str, "is_skip_clickable", boolValueOf, "skip_action_latency", objA);
        wVar.a((String) null);
    }
}
