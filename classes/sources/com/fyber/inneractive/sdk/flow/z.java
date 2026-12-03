package com.fyber.inneractive.sdk.flow;

import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.util.IAlog;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class z {
    public InneractiveAdRequest a;
    public com.fyber.inneractive.sdk.response.e b;
    public final com.fyber.inneractive.sdk.config.global.r c;
    public final com.fyber.inneractive.sdk.config.x0 d;
    public boolean e = false;
    public boolean f = false;
    public boolean g = false;

    public z(com.fyber.inneractive.sdk.config.x0 x0Var, com.fyber.inneractive.sdk.config.global.r rVar) {
        this.d = x0Var;
        this.c = rVar;
    }

    public com.fyber.inneractive.sdk.flow.promo.ignite.e a() {
        return null;
    }

    public boolean b() {
        com.fyber.inneractive.sdk.config.x0 x0Var = this.d;
        if (x0Var == null) {
            IAlog.f("%s : isFullscreenAd() called with unit config null", IAlog.a(this));
            return false;
        }
        return false;
    }

    public abstract boolean c();

    public boolean d() {
        return false;
    }

    public abstract void destroy();

    public abstract boolean isVideoAd();

    public void a(String str) {
    }

    public boolean a(boolean z, com.fyber.inneractive.sdk.util.g gVar) {
        return false;
    }

    public void e() {
    }
}
