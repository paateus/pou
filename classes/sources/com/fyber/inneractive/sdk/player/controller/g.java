package com.fyber.inneractive.sdk.player.controller;

import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.Skip;
import com.fyber.inneractive.sdk.config.enums.TapAction;
import com.fyber.inneractive.sdk.config.w0;
import com.fyber.inneractive.sdk.config.x0;
import com.fyber.inneractive.sdk.config.y0;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.flow.z0;
import com.fyber.inneractive.sdk.player.enums.VideoClickOrigin;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.h1;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class g extends z implements com.fyber.inneractive.sdk.flow.promo.store.loader.b {
    public final boolean z;

    public g(com.fyber.inneractive.sdk.player.f fVar, com.fyber.inneractive.sdk.player.ui.s sVar, x0 x0Var, com.fyber.inneractive.sdk.config.global.r rVar, boolean z, String str) {
        super(fVar, sVar, x0Var, rVar, z, str);
        this.z = false;
        com.fyber.inneractive.sdk.player.f fVar2 = this.a;
        com.fyber.inneractive.sdk.flow.promo.store.b bVar = fVar2 != null ? ((com.fyber.inneractive.sdk.player.n) fVar2).w : null;
        if (bVar != null) {
            bVar.f = this;
        }
        this.z = false;
    }

    public static boolean c(int i) {
        return i > -1 && i <= 8;
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z
    public final boolean B() {
        return !this.z;
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z
    public final void F() {
        q qVar;
        super.F();
        com.fyber.inneractive.sdk.player.f fVar = this.a;
        if (fVar == null || (qVar = fVar.a) == null || qVar.e != com.fyber.inneractive.sdk.player.enums.b.Completed || !this.z) {
            return;
        }
        this.d.m();
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z, com.fyber.inneractive.sdk.player.ui.n
    public final void a() {
        if (!this.h) {
            f();
            return;
        }
        if (this.d.c()) {
            return;
        }
        this.d.a(false);
        Runnable runnable = this.j;
        if (runnable != null) {
            this.d.removeCallbacks(runnable);
            this.j = null;
        }
        F();
        E();
        this.k = false;
        this.h = true;
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z
    public final void b(h1 h1Var) {
        com.fyber.inneractive.sdk.player.ui.s sVar;
        TapAction tapAction = ((w0) this.b).f.i;
        if (tapAction == TapAction.CTR) {
            a(false, VideoClickOrigin.VIDEO, h1Var);
            return;
        }
        if (tapAction != TapAction.FULLSCREEN && tapAction != TapAction.DO_NOTHING) {
            IAlog.a("% sonVideoClicked called, but we recieved an unknown tap action %s", IAlog.a(this), tapAction);
            return;
        }
        if (((com.fyber.inneractive.sdk.config.global.features.u) this.c.a(com.fyber.inneractive.sdk.config.global.features.u.class)).c().equals(com.fyber.inneractive.sdk.config.global.features.t.OPEN) || ((this.t != com.fyber.inneractive.sdk.ignite.r.NONE && IAConfigManager.Q.F.o()) || ((sVar = this.d) != null && sVar.b()))) {
            a(false, VideoClickOrigin.VIDEO, h1Var);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z
    public final void f() {
        super.f();
        A();
        g(false);
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z
    public final int i() {
        return IAConfigManager.Q.u.b.a("VideoFullscreenBufferingTimeout", 12, 1) * 1000;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0029  */
    @Override // com.fyber.inneractive.sdk.player.controller.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int o() {
        com.fyber.inneractive.sdk.config.global.features.c cVar;
        int iIntValue;
        int iMin;
        y0 y0Var;
        com.fyber.inneractive.sdk.config.global.r rVar = this.c;
        if (rVar != null) {
            com.fyber.inneractive.sdk.config.global.features.c cVar2 = (com.fyber.inneractive.sdk.config.global.features.c) rVar.a(com.fyber.inneractive.sdk.config.global.features.c.class);
            cVar2.getClass();
            cVar = new ArrayList(cVar2.c.values()).size() > 0 ? (com.fyber.inneractive.sdk.config.global.features.c) this.c.a(com.fyber.inneractive.sdk.config.global.features.c.class) : null;
        }
        int iIntValue2 = 5;
        if (cVar != null) {
            Integer numA = cVar.a("skip_time_sec");
            iIntValue = numA != null ? numA.intValue() : 5;
            if (iIntValue < 0 || iIntValue > 8) {
                iIntValue = 5;
            }
        } else {
            iIntValue = -1;
        }
        z0 z0VarA = z0.a(this.a);
        com.fyber.inneractive.sdk.config.r rVar2 = IAConfigManager.Q.u.b;
        x0 x0Var = this.b;
        Skip skip = this.x;
        boolean zIsCurrentUserAChild = InneractiveAdManager.isCurrentUserAChild();
        com.fyber.inneractive.sdk.config.o oVarA = rVar2.a("vast_configuration");
        oVarA.getClass();
        int i = oVarA.a.containsKey("skip_d") ? Integer.parseInt((String) oVarA.a.get("skip_d")) : -1;
        int iMax = Math.max(i, -1);
        if (skip == null && x0Var != null && (y0Var = ((w0) x0Var).f) != null) {
            skip = y0Var.h;
        }
        if (z0VarA.a()) {
            int i2 = z0VarA.a;
            if (zIsCurrentUserAChild) {
                if (c(iIntValue)) {
                    iIntValue2 = iIntValue;
                } else if (c(iMax)) {
                    iIntValue2 = iMax;
                } else if (skip != null && c(skip.value().intValue())) {
                    iIntValue2 = skip.value().intValue();
                }
                iMin = Math.min(i2, iIntValue2);
            } else {
                iMin = i2;
            }
            return iMax > -1 ? Math.min(iMin, iMax) : iMin;
        }
        if (zIsCurrentUserAChild) {
            if (c(iIntValue)) {
                return iIntValue;
            }
            if (!c(iMax)) {
                if (c(skip.value().intValue())) {
                    return skip.value().intValue();
                }
                return 5;
            }
        } else if (iMax <= -1 || iMax > 5) {
            if (skip == Skip.DEFAULT) {
                return 99999;
            }
            return skip.value().intValue();
        }
        return iMax;
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z
    public final void r() {
        g0 g0Var = this.g;
        if (g0Var != null) {
            g0Var.g();
        }
        this.r = true;
        IAlog.a("%s onBufferingTimeout reached. Skipping to end card", IAlog.a(this));
        if (C()) {
            f(false);
        } else {
            d(false);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z
    public final void t() {
        g0 g0Var = this.g;
        if (g0Var != null) {
            g0Var.i();
        }
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z
    public final void v() {
        this.d.g(true);
        D();
        h();
        f();
        g(true);
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z
    public final void x() {
        super.x();
        if (this.z) {
            this.d.m();
        }
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z, com.fyber.inneractive.sdk.player.ui.n
    public final void a(boolean z) {
        e(z);
        super.a(z);
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.store.loader.b
    public final void a(h1 h1Var) {
        a(11, h1Var);
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z, com.fyber.inneractive.sdk.player.controller.b
    public final void b(boolean z) {
        super.b(z);
        if (this.z) {
            this.d.m();
            this.d.g(false);
            this.f = 0;
        }
        D();
        this.d.e(false);
    }
}
