package com.fyber.inneractive.sdk.player;

import android.app.Application;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.config.w0;
import com.fyber.inneractive.sdk.config.x0;
import com.fyber.inneractive.sdk.config.y0;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.flow.v0;
import com.fyber.inneractive.sdk.util.IAlog;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b {
    public final v0 a;
    public n b;

    public b(v0 v0Var) {
        this.a = v0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final a a() {
        y0 y0Var;
        UnitDisplayType unitDisplayType;
        if (this.b == null) {
            Application application = com.fyber.inneractive.sdk.util.o.a;
            v0 v0Var = this.a;
            com.fyber.inneractive.sdk.response.g gVar = (com.fyber.inneractive.sdk.response.g) v0Var.b;
            x0 x0Var = v0Var.d;
            InneractiveAdRequest inneractiveAdRequest = v0Var.a;
            if (x0Var != null) {
                IAConfigManager iAConfigManager = IAConfigManager.Q;
                Boolean boolC = ((com.fyber.inneractive.sdk.config.global.features.m) iAConfigManager.N.a(com.fyber.inneractive.sdk.config.global.features.m.class)).c("enable");
                boolean zBooleanValue = boolC != null ? boolC.booleanValue() : false;
                IAlog.a("OMSDK AB %s", String.valueOf(zBooleanValue));
                com.fyber.inneractive.sdk.measurement.e eVar = (zBooleanValue && (y0Var = ((w0) this.a.d).f) != null && ((unitDisplayType = y0Var.j) == UnitDisplayType.INTERSTITIAL || unitDisplayType == UnitDisplayType.REWARDED)) ? iAConfigManager.L : null;
                this.b = new n(application, gVar, x0Var, inneractiveAdRequest, v0Var, eVar);
            }
        }
        return this.b;
    }
}
