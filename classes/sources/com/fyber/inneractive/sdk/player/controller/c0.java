package com.fyber.inneractive.sdk.player.controller;

import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.w0;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.h1;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class c0 extends s {
    public final AtomicBoolean F;

    public c0(com.fyber.inneractive.sdk.player.f fVar, com.fyber.inneractive.sdk.player.ui.s sVar, w0 w0Var, com.fyber.inneractive.sdk.config.global.r rVar) {
        super(fVar, sVar, w0Var, rVar, false, null);
        this.F = new AtomicBoolean(false);
        this.A = 0.5f;
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z
    public final boolean C() {
        return false;
    }

    @Override // com.fyber.inneractive.sdk.player.controller.s
    public final void G() {
        com.fyber.inneractive.sdk.measurement.f fVar;
        q qVar;
        IAlog.a("%s handle buffering timeout: video paused on last shown frame", IAlog.a(this));
        com.fyber.inneractive.sdk.player.f fVar2 = this.a;
        if (fVar2 != null && (qVar = fVar2.a) != null) {
            qVar.k();
            this.a.a.i();
        }
        com.fyber.inneractive.sdk.player.f fVar3 = this.a;
        if (fVar3 == null || (fVar = fVar3.e) == null || fVar.c == null) {
            return;
        }
        IAlog.a("%s pause", "OMVideo");
        try {
            fVar.c.j();
        } catch (Throwable th) {
            fVar.a(th);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.controller.s
    public final void I() {
        com.fyber.inneractive.sdk.player.ui.s sVar;
        com.fyber.inneractive.sdk.player.f fVar = this.a;
        q qVar = fVar != null ? fVar.a : null;
        if (this.B < this.A || qVar == null || qVar.e == com.fyber.inneractive.sdk.player.enums.b.Completed || qVar.j == null || (sVar = this.d) == null || !sVar.hasWindowFocus()) {
            return;
        }
        c(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    @Override // com.fyber.inneractive.sdk.player.controller.s, com.fyber.inneractive.sdk.ui.controller.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(float f) {
        boolean z;
        com.fyber.inneractive.sdk.player.f fVar;
        q qVar;
        if (f >= 0.01f) {
            z = this.F.compareAndSet(false, true);
        }
        e(z);
        if (f >= this.A && (fVar = this.a) != null && (qVar = fVar.a) != null && !qVar.n && !((w0) this.b).f.d.booleanValue() && !IAConfigManager.Q.l) {
            this.a.a.d(false);
            this.d.setMuteButtonState(p());
        }
        super.a(f);
        if (z) {
            IAlog.a("%sVisibility requirement met. visibleViewArea: %.1f%%", IAlog.a(this), Float.valueOf(f * 100.0f));
            ((com.fyber.inneractive.sdk.renderers.s) ((a0) this.g)).a.I();
        }
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z
    public final boolean e() {
        return false;
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z
    public final com.fyber.inneractive.sdk.web.a0 k() {
        return null;
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z
    public final com.fyber.inneractive.sdk.flow.promo.store.b n() {
        return null;
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z
    public final void D() {
    }

    @Override // com.fyber.inneractive.sdk.player.controller.s
    public final void K() {
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z
    public final void h() {
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z
    public final void s() {
    }

    @Override // com.fyber.inneractive.sdk.player.controller.s, com.fyber.inneractive.sdk.player.controller.z
    public final void b(h1 h1Var) {
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z
    public final void f(boolean z) {
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z, com.fyber.inneractive.sdk.player.controller.b
    public final void a(com.fyber.inneractive.sdk.flow.endcard.b bVar) {
    }
}
