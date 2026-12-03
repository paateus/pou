package com.fyber.inneractive.sdk.player.controller;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.view.ViewGroup;
import com.fyber.inneractive.sdk.activities.InneractiveFullscreenAdActivity;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.TapAction;
import com.fyber.inneractive.sdk.config.w0;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.flow.v0;
import com.fyber.inneractive.sdk.player.enums.VideoClickOrigin;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.h1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class s extends z {
    public float A;
    public float B;
    public boolean C;
    public boolean D;
    public boolean E;
    public r z;

    public s(com.fyber.inneractive.sdk.player.f fVar, com.fyber.inneractive.sdk.player.ui.s sVar, w0 w0Var, com.fyber.inneractive.sdk.config.global.r rVar, boolean z, String str) {
        super(fVar, sVar, w0Var, rVar, z, str);
        this.B = 0.0f;
        this.C = false;
        this.D = false;
        this.E = false;
        this.A = ((w0) this.b).g.b.intValue() / 100.0f;
        A();
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z
    public boolean B() {
        return false;
    }

    public void G() {
        IAlog.a("%s handle buffering timeout: Skipping to end card", IAlog.a(this));
        if (C()) {
            f(false);
        } else {
            d(false);
        }
    }

    public final void H() {
        Context context;
        if (this.g == null || this.E) {
            return;
        }
        J();
        super.g();
        com.fyber.inneractive.sdk.renderers.s sVar = (com.fyber.inneractive.sdk.renderers.s) ((a0) this.g);
        com.fyber.inneractive.sdk.renderers.t tVar = sVar.a;
        InneractiveUnitController.EventsListener eventsListener = tVar.c;
        if (eventsListener != null) {
            ((InneractiveAdViewEventsListener) eventsListener).onAdExpanded(tVar.a);
        }
        com.fyber.inneractive.sdk.renderers.t tVar2 = sVar.a;
        ViewGroup viewGroup = tVar2.p;
        if (viewGroup != null && tVar2.a != null && (context = viewGroup.getContext()) != null) {
            InneractiveAdSpot inneractiveAdSpot = sVar.a.a;
            Intent intent = new Intent(context, (Class<?>) InneractiveFullscreenAdActivity.class);
            intent.putExtra("spotId", inneractiveAdSpot.getLocalUniqueId());
            if (!(context instanceof Activity)) {
                intent.setFlags(268435456);
            }
            try {
                IAlog.a("%sIAInterstitialUtil: Opening interstitial for spot id: %s", IAlog.a(context), inneractiveAdSpot.getLocalUniqueId());
                context.startActivity(intent);
            } catch (ActivityNotFoundException unused) {
                IAlog.c("%sIAInterstitialUtil: InneractiveFullscreenAdActivity.class not found. Did you declare InneractiveFullscreenAdActivity in your manifest?", IAlog.a(context));
            }
        }
        IAlog.a("%sopening fullscreen", IAlog.a(this));
        this.E = true;
        com.fyber.inneractive.sdk.player.f fVar = this.a;
        if (fVar != null) {
            com.fyber.inneractive.sdk.player.n nVar = (com.fyber.inneractive.sdk.player.n) fVar;
            nVar.a(nVar.q, VideoClickOrigin.InvalidOrigin, com.fyber.inneractive.sdk.model.vast.x.EVENT_FULLSCREEN, com.fyber.inneractive.sdk.model.vast.x.EVENT_EXPAND);
        }
    }

    public void I() {
        com.fyber.inneractive.sdk.player.f fVar;
        q qVar;
        com.fyber.inneractive.sdk.player.ui.s sVar;
        if (this.B < this.A || (fVar = this.a) == null || (qVar = fVar.a) == null || qVar.e == com.fyber.inneractive.sdk.player.enums.b.Completed || (sVar = this.d) == null || sVar.c() || this.a.a.j == null) {
            return;
        }
        if (((w0) this.b).f.a.booleanValue() || this.C) {
            c(IAConfigManager.Q.j.a);
        }
    }

    public final void J() {
        if (this.z != null) {
            IAlog.a("%sCancelling play runnable", IAlog.a(this));
            this.d.removeCallbacks(this.z);
            this.z = null;
        }
    }

    public void K() {
        if (((w0) this.b).f.i != TapAction.FULLSCREEN) {
            this.d.n();
        }
        D();
    }

    @Override // com.fyber.inneractive.sdk.ui.controller.b
    public void a(float f) {
        q qVar;
        this.B = f;
        if (IAlog.a >= 3) {
            IAlog.c("%sonVisibilityChanged called with: %s vfpl = %s vfpa = %s", IAlog.a(this), Float.valueOf(f), Float.valueOf(this.A), Float.valueOf(1.0f - this.A));
        }
        com.fyber.inneractive.sdk.player.f fVar = this.a;
        if (fVar == null || (qVar = fVar.a) == null) {
            return;
        }
        if (qVar.e != com.fyber.inneractive.sdk.player.enums.b.Playing) {
            I();
            return;
        }
        if (f <= this.A) {
            IAlog.e("%sonVisibilityChanged pausing player", IAlog.a(this));
            if (this.a.a.j != null) {
                this.C = false;
                J();
                super.z();
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z
    public void b(h1 h1Var) {
        TapAction tapAction = ((w0) this.b).f.i;
        com.fyber.inneractive.sdk.player.f fVar = this.a;
        if (fVar == null || fVar.a == null || this.B >= this.A) {
            if (tapAction == TapAction.CTR) {
                a(false, VideoClickOrigin.CTA, h1Var);
                return;
            }
            if (tapAction == TapAction.FULLSCREEN) {
                H();
                return;
            }
            if (tapAction != TapAction.DO_NOTHING) {
                IAlog.a("%sonVideoClicked called, but we recieved an unknown tap action %s", IAlog.a(this), tapAction);
                return;
            }
            if (fVar != null) {
                v0 v0Var = fVar.b;
                com.fyber.inneractive.sdk.flow.promo.ignite.e eVar = v0Var != null ? v0Var.h : null;
                boolean z = eVar == null || !eVar.f();
                q qVar = fVar.a;
                if (qVar == null || !z) {
                    return;
                }
                com.fyber.inneractive.sdk.player.enums.b bVar = qVar.e;
                if (bVar == com.fyber.inneractive.sdk.player.enums.b.Completed || bVar == com.fyber.inneractive.sdk.player.enums.b.Prepared) {
                    qVar.a(1, true);
                } else {
                    qVar.j();
                }
            }
        }
    }

    public final void c(int i) {
        q qVar;
        com.fyber.inneractive.sdk.player.f fVar = this.a;
        if (fVar == null || (qVar = fVar.a) == null || qVar.e == com.fyber.inneractive.sdk.player.enums.b.Playing || this.z != null) {
            return;
        }
        IAlog.a("%splayVideo %s", IAlog.a(this), this.d);
        if (i == 0) {
            g(false);
            return;
        }
        r rVar = new r(this);
        this.z = rVar;
        this.d.postDelayed(rVar, i);
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z, com.fyber.inneractive.sdk.ui.controller.b
    public final void destroy() {
        J();
        this.g = null;
        super.destroy();
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z
    public final void f() {
        super.f();
        com.fyber.inneractive.sdk.player.f fVar = this.a;
        if (fVar != null && fVar.a != null) {
            IAlog.a("%sconnectToTextureView playing state = %s", IAlog.a(this), this.a.a.e);
            if (this.a.a.h()) {
                this.d.e(!this.a.g);
                A();
            }
        }
        a(this.B);
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z
    public final void g(boolean z) {
        com.fyber.inneractive.sdk.player.f fVar = this.a;
        if (fVar == null || fVar.a == null) {
            return;
        }
        A();
        super.g(false);
    }

    public final void h(boolean z) {
        com.fyber.inneractive.sdk.player.f fVar;
        q qVar;
        this.D = z;
        if (!z || (fVar = this.a) == null || (qVar = fVar.a) == null || qVar.j != null || !this.d.e || qVar.e == com.fyber.inneractive.sdk.player.enums.b.Completed) {
            return;
        }
        f();
        a(this.B);
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z
    public final int i() {
        return IAConfigManager.Q.u.b.a("VideoAdBufferingTimeout", 5, 1) * 1000;
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z
    public final int o() {
        return 0;
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z
    public final void r() {
        IAlog.a("%s onBufferingTimeout reached", IAlog.a(this));
        if (this.d.e) {
            this.r = true;
            G();
        }
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z
    public final void t() {
        H();
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z
    public final void u() {
        super.u();
        J();
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z
    public final void v() {
        com.fyber.inneractive.sdk.player.f fVar = this.a;
        if (fVar == null || fVar.a == null) {
            return;
        }
        f();
        g(false);
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z
    public final void w() {
        I();
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z
    public final void x() {
        super.x();
        K();
        this.C = true;
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z
    public final void z() {
        J();
        super.z();
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z
    public final void g() {
        J();
        super.g();
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z, com.fyber.inneractive.sdk.player.ui.n
    public final void a(boolean z) {
        if (z) {
            a(this.B);
        }
        super.a(z);
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z, com.fyber.inneractive.sdk.player.controller.b
    public final void b(boolean z) {
        q qVar;
        com.fyber.inneractive.sdk.player.f fVar = this.a;
        if (fVar != null && (qVar = fVar.a) != null && qVar.e != com.fyber.inneractive.sdk.player.enums.b.Completed) {
            K();
        }
        super.b(z);
    }

    @Override // com.fyber.inneractive.sdk.player.controller.z, com.fyber.inneractive.sdk.player.controller.b
    public boolean b() {
        return !(this instanceof c0);
    }
}
