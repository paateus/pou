package com.fyber.inneractive.sdk.mraid;

import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.util.h1;
import com.fyber.inneractive.sdk.web.h0;
import com.fyber.inneractive.sdk.web.w0;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class w extends f {
    public w(LinkedHashMap linkedHashMap, h0 h0Var, h1 h1Var) {
        super(linkedHashMap, h0Var, h1Var);
    }

    @Override // com.fyber.inneractive.sdk.mraid.f
    public final void a() {
        boolean zEquals = "true".equals(this.b.get("shouldUseCustomClose"));
        if (InneractiveAdManager.isCurrentUserAChild()) {
            zEquals = false;
        }
        h0 h0Var = this.c;
        h0Var.X = zEquals;
        w0 w0Var = h0Var.g;
        if (w0Var != null) {
            ((com.fyber.inneractive.sdk.web.a0) w0Var).b(zEquals);
        }
    }

    @Override // com.fyber.inneractive.sdk.mraid.f
    public final boolean b() {
        return false;
    }
}
