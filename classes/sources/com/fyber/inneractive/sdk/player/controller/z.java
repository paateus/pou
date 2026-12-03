package com.fyber.inneractive.sdk.player.controller;

import android.app.Application;
import android.content.Context;
import android.media.AudioManager;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.fyber.inneractive.sdk.R;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.b1;
import com.fyber.inneractive.sdk.config.c1;
import com.fyber.inneractive.sdk.config.enums.Skip;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.config.w0;
import com.fyber.inneractive.sdk.config.x0;
import com.fyber.inneractive.sdk.config.y0;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.flow.v0;
import com.fyber.inneractive.sdk.flow.z0;
import com.fyber.inneractive.sdk.player.enums.VideoClickOrigin;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.h0;
import com.fyber.inneractive.sdk.util.h1;
import com.unity3d.services.core.device.MimeTypes;
import defpackage.vl0;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class z implements b, p, o, com.fyber.inneractive.sdk.player.ui.n {
    public final com.fyber.inneractive.sdk.player.f a;
    public final x0 b;
    public final com.fyber.inneractive.sdk.config.global.r c;
    public final com.fyber.inneractive.sdk.player.ui.s d;
    public x e;
    public g0 g;
    public Runnable j;
    public boolean k;
    public u m;
    public final boolean n;
    public com.fyber.inneractive.sdk.player.ui.g u;
    public final String v;
    public int f = 0;
    public boolean h = false;
    public float i = -0.1f;
    public boolean l = false;
    public boolean o = false;
    public boolean p = false;
    public boolean q = false;
    public boolean r = false;
    public boolean s = false;
    public com.fyber.inneractive.sdk.ignite.r t = com.fyber.inneractive.sdk.ignite.r.NONE;
    public boolean w = false;
    public boolean y = false;
    public final Skip x = null;

    public z(com.fyber.inneractive.sdk.player.f fVar, com.fyber.inneractive.sdk.player.ui.s sVar, x0 x0Var, com.fyber.inneractive.sdk.config.global.r rVar, boolean z, String str) {
        q qVar;
        this.a = fVar;
        this.b = x0Var;
        this.c = rVar;
        this.d = sVar;
        this.n = z;
        this.v = str;
        sVar.setListener(this);
        if (fVar == null || (qVar = fVar.a) == null) {
            return;
        }
        if (!qVar.b.contains(this)) {
            qVar.b.add(this);
        }
        q qVar2 = fVar.a;
        if (qVar2.c.contains(this)) {
            return;
        }
        qVar2.c.add(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A() {
        q qVar;
        int ringerMode;
        int streamVolume;
        com.fyber.inneractive.sdk.player.f fVar;
        q qVar2;
        q qVar3;
        AudioManager audioManager;
        com.fyber.inneractive.sdk.player.f fVar2 = this.a;
        if (fVar2 == null || (qVar = fVar2.a) == null || qVar.n) {
            return;
        }
        try {
            audioManager = (AudioManager) this.d.getContext().getSystemService(MimeTypes.BASE_TYPE_AUDIO);
            ringerMode = audioManager.getRingerMode();
        } catch (Throwable unused) {
            ringerMode = 0;
        }
        try {
            streamVolume = audioManager.getStreamVolume(2);
        } catch (Throwable unused2) {
            streamVolume = 0;
            if (((w0) this.b).f.d.booleanValue()) {
                fVar = this.a;
                if (fVar != null) {
                    qVar2.b(false);
                }
                this.d.setMuteButtonState(true);
            }
            this.d.setMuteButtonState(p());
        }
        if (!((w0) this.b).f.d.booleanValue() || IAConfigManager.Q.l || p()) {
            fVar = this.a;
            if (fVar != null && (qVar2 = fVar.a) != null) {
                qVar2.b(false);
            }
            this.d.setMuteButtonState(true);
        } else if (streamVolume > 0 && ringerMode == 2) {
            com.fyber.inneractive.sdk.player.f fVar3 = this.a;
            if (fVar3 != null && (qVar3 = fVar3.a) != null) {
                qVar3.d(false);
            }
            this.d.setMuteButtonState(false);
        }
        this.d.setMuteButtonState(p());
    }

    public abstract boolean B();

    public boolean C() {
        com.fyber.inneractive.sdk.player.f fVar;
        q qVar;
        y0 y0Var;
        x0 x0Var = this.b;
        boolean z = (x0Var == null || (y0Var = ((w0) x0Var).f) == null || y0Var.j != UnitDisplayType.REWARDED) ? false : true;
        boolean zA = z0.a(this.a).a();
        if ((!InneractiveAdManager.isCurrentUserAChild() && !zA) || !z || this.d == null || (fVar = this.a) == null || (qVar = fVar.a) == null) {
            return false;
        }
        int iB = qVar.b() / 1000;
        return (this.a.a.c() / 1000) - iB <= 0 || iB < l();
    }

    public void D() {
        Boolean boolC;
        com.fyber.inneractive.sdk.config.global.r rVar = this.c;
        com.fyber.inneractive.sdk.config.global.features.u uVar = rVar != null ? (com.fyber.inneractive.sdk.config.global.features.u) rVar.a(com.fyber.inneractive.sdk.config.global.features.u.class) : null;
        boolean zBooleanValue = (uVar == null || (boolC = uVar.c("show_cta")) == null) ? true : boolC.booleanValue();
        g0 g0Var = this.g;
        if (g0Var != null) {
            this.t = g0Var.o();
        }
        com.fyber.inneractive.sdk.ignite.r rVar2 = this.t;
        this.d.a(rVar2 == com.fyber.inneractive.sdk.ignite.r.NONE ? zBooleanValue : true, rVar2);
    }

    public final void E() {
        boolean z;
        g0 g0Var;
        com.fyber.inneractive.sdk.flow.promo.store.controller.b bVar;
        com.fyber.inneractive.sdk.flow.promo.store.controller.c cVar;
        boolean z2;
        com.fyber.inneractive.sdk.flow.promo.store.ui.c cVar2;
        v0 v0Var;
        this.d.i();
        com.fyber.inneractive.sdk.flow.endcard.k kVarJ = j();
        com.fyber.inneractive.sdk.flow.endcard.b bVarA = kVarJ != null ? kVarJ.a() : null;
        if (z0.a(this.a).a >= 0) {
            z = false;
        } else {
            com.fyber.inneractive.sdk.player.f fVar = this.a;
            com.fyber.inneractive.sdk.flow.promo.ignite.e eVar = (fVar == null || (v0Var = fVar.b) == null) ? null : v0Var.h;
            if (eVar != null) {
                if (!eVar.i.b) {
                    com.fyber.inneractive.sdk.flow.promo.controller.a aVar = eVar.h;
                    if (aVar != null && aVar.d() != null) {
                        aVar.d().c();
                    }
                    eVar.g();
                    eVar.d.clear();
                }
                z = false;
            }
            z = true;
        }
        if (bVarA == null) {
            if (e() || (g0Var = this.g) == null) {
                return;
            }
            g0Var.i();
            return;
        }
        a(bVarA);
        com.fyber.inneractive.sdk.flow.promo.store.b bVarN = n();
        if (bVarN == null) {
            return;
        }
        if (!z) {
            com.fyber.inneractive.sdk.flow.promo.controller.a aVar2 = bVarN.h;
            if (aVar2 != null && aVar2.d() != null) {
                aVar2.d().c();
            }
            bVarN.e();
            return;
        }
        com.fyber.inneractive.sdk.player.ui.s sVar = this.d;
        com.fyber.inneractive.sdk.flow.promo.controller.a aVar3 = bVarN.h;
        if (aVar3 == null || (cVar = (bVar = (com.fyber.inneractive.sdk.flow.promo.store.controller.b) aVar3).c) == null || !(z2 = cVar.c)) {
            bVarN.i.a();
            com.fyber.inneractive.sdk.flow.promo.store.events.a aVar4 = bVarN.h == null ? com.fyber.inneractive.sdk.flow.promo.store.events.a.CONTROLLER_NOT_INITIALIZED : com.fyber.inneractive.sdk.flow.promo.store.events.a.TEMPLATE_NOT_LOADED;
            bVarN.g();
            bVarN.a(aVar4.name(), (String) null, (String) null);
            new IllegalStateException(aVar4.name());
            return;
        }
        bVar.i = kVarJ;
        if (cVar == null || !z2 || (cVar2 = bVar.d) == null || bVar.g || cVar2.a()) {
            new Throwable("Store Promo wasn't shown");
            return;
        }
        com.fyber.inneractive.sdk.flow.promo.store.ui.c cVar3 = bVar.d;
        if (cVar3.b == null || cVar3.a == null) {
            IAlog.f("StorePromoView: show: missing container or content", new Object[0]);
            return;
        }
        cVar3.b();
        com.fyber.inneractive.sdk.util.v.a(cVar3.b);
        sVar.addView(cVar3.b);
        cVar3.a.setAnimation(cVar3.c);
        cVar3.b.setVisibility(0);
        com.fyber.inneractive.sdk.flow.promo.a aVar5 = cVar3.f;
        if (aVar5 != null) {
            aVar5.a(true);
        }
    }

    public void F() {
        boolean z;
        q qVar;
        q qVar2;
        com.fyber.inneractive.sdk.player.f fVar = this.a;
        if (fVar != null && (((qVar2 = fVar.a) != null && qVar2.e == com.fyber.inneractive.sdk.player.enums.b.Completed) || this.q)) {
            fVar.a();
        }
        boolean zA = IAConfigManager.Q.u.b.a("endcard").a();
        com.fyber.inneractive.sdk.player.ui.s sVar = this.d;
        com.fyber.inneractive.sdk.player.f fVar2 = this.a;
        sVar.e((fVar2 == null || (qVar = fVar2.a) == null || qVar.e != com.fyber.inneractive.sdk.player.enums.b.Completed) && !(((z = this.q) && !zA) || this.r || (z && zA)));
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(int i, h1 h1Var) {
        q qVar;
        q qVar2;
        com.fyber.inneractive.sdk.flow.endcard.c cVar;
        IAlog.a("onClicked called with %d", Integer.valueOf(i));
        switch (i) {
            case 1:
                boolean zP = p();
                com.fyber.inneractive.sdk.player.f fVar = this.a;
                if (zP) {
                    if (fVar != null && (qVar2 = fVar.a) != null) {
                        qVar2.d(true);
                    }
                    this.d.setMuteButtonState(false);
                    com.fyber.inneractive.sdk.player.f fVar2 = this.a;
                    if (fVar2 != null) {
                        com.fyber.inneractive.sdk.player.n nVar = (com.fyber.inneractive.sdk.player.n) fVar2;
                        nVar.a(nVar.q, VideoClickOrigin.MUTE, com.fyber.inneractive.sdk.model.vast.x.EVENT_UNMUTE);
                    }
                } else {
                    if (fVar != null && (qVar = fVar.a) != null) {
                        qVar.b(true);
                    }
                    this.d.setMuteButtonState(true);
                    com.fyber.inneractive.sdk.player.f fVar3 = this.a;
                    if (fVar3 != null) {
                        com.fyber.inneractive.sdk.player.n nVar2 = (com.fyber.inneractive.sdk.player.n) fVar3;
                        nVar2.a(nVar2.q, VideoClickOrigin.MUTE, com.fyber.inneractive.sdk.model.vast.x.EVENT_MUTE);
                    }
                }
                this.d.setMuteButtonState(p());
                break;
            case 2:
                v();
                break;
            case 3:
                a(b1.CTA_BUTTON.a());
                a(false, VideoClickOrigin.CTA, h1Var);
                break;
            case 4:
                a(b1.COMPANION.a());
                com.fyber.inneractive.sdk.player.f fVar4 = this.a;
                String str = null;
                if (fVar4 != null) {
                    com.fyber.inneractive.sdk.player.n nVar3 = (com.fyber.inneractive.sdk.player.n) fVar4;
                    com.fyber.inneractive.sdk.flow.endcard.b bVarA = nVar3.u.b.a();
                    if (bVarA instanceof com.fyber.inneractive.sdk.flow.endcard.c) {
                        cVar = (com.fyber.inneractive.sdk.flow.endcard.c) bVarA;
                        String str2 = cVar.g.g;
                        if (TextUtils.isEmpty(str2)) {
                            com.fyber.inneractive.sdk.model.vast.b bVar = nVar3.q;
                            if (bVar != null) {
                                str = bVar.b;
                            }
                        } else {
                            str = str2;
                        }
                    } else {
                        cVar = null;
                    }
                }
                com.fyber.inneractive.sdk.player.ui.s sVar = this.d;
                if (sVar != null) {
                    sVar.g();
                }
                g0 g0Var = this.g;
                if (g0Var != null) {
                    g0Var.a(str, h1Var, false);
                }
                if (fVar4 != null && cVar != null) {
                    fVar4.a(cVar, VideoClickOrigin.COMPANION, com.fyber.inneractive.sdk.model.vast.x.EVENT_CLICK);
                    break;
                }
                break;
            case 5:
                t();
                break;
            case 6:
                if (!C()) {
                    d(true);
                    break;
                } else {
                    f(true);
                    break;
                }
            case 7:
                b(h1Var);
                break;
            case 8:
                a(b1.COMPANION.a());
                a(true, VideoClickOrigin.COMPANION, h1Var);
                break;
            case 9:
                com.fyber.inneractive.sdk.player.f fVar5 = this.a;
                if (fVar5 != null && !this.d.h) {
                    fVar5.g = true;
                    g(false);
                    break;
                }
                break;
            case 10:
                a(b1.APP_INFO.a());
                a(false, VideoClickOrigin.APP_INFO, h1Var);
                break;
            case 11:
                a(b1.STORE_PROMO.a());
                a(false, VideoClickOrigin.STORE_PROMO, h1Var);
                break;
        }
    }

    public abstract void b(h1 h1Var);

    @Override // com.fyber.inneractive.sdk.player.controller.b
    public void b(boolean z) {
        IAlog.a("%sinitUI", IAlog.a(this));
        com.fyber.inneractive.sdk.player.f fVar = this.a;
        if (fVar == null || fVar.a == null) {
            return;
        }
        this.d.setUnitConfig(this.b);
        this.d.a(this.n, this.a.a.f(), this.a.a.e());
        if (B()) {
            this.f = o();
        } else {
            this.d.g(false);
        }
        if (!z) {
            a(this.a.a.b());
            a(this.a.a.e, false);
        }
        this.d.setMuteButtonState(p());
    }

    @Override // com.fyber.inneractive.sdk.player.ui.n
    public void c() {
        IAlog.a("%sonVideoViewDetachedFromWindow", IAlog.a(this));
        g();
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(boolean z) {
        com.fyber.inneractive.sdk.player.f fVar;
        q qVar;
        q qVar2;
        y0 y0Var;
        int iB;
        com.fyber.inneractive.sdk.measurement.f fVar2;
        q qVar3;
        x0 x0Var;
        y0 y0Var2;
        boolean z2 = true;
        this.q = true;
        c1 c1Var = IAConfigManager.Q.x;
        if (z && c1Var != null && (x0Var = this.b) != null && (y0Var2 = ((w0) x0Var).f) != null) {
            c1Var.a(y0Var2.j, "LAST_VAST_SKIPED", "1");
        }
        com.fyber.inneractive.sdk.player.f fVar3 = this.a;
        if (fVar3 != null && (qVar3 = fVar3.a) != null) {
            qVar3.k();
            this.a.a.i();
        }
        com.fyber.inneractive.sdk.player.f fVar4 = this.a;
        if (fVar4 != null && z && (fVar2 = fVar4.e) != null && fVar2.c != null) {
            IAlog.a("%s skipped", "OMVideo");
            try {
                fVar2.c.l();
            } catch (Throwable th) {
                fVar2.a(th);
            }
        }
        if (!this.d.c()) {
            this.d.a(false);
            Runnable runnable = this.j;
            if (runnable != null) {
                this.d.removeCallbacks(runnable);
                this.j = null;
            }
            this.k = false;
            this.h = true;
            x0 x0Var2 = this.b;
            if (x0Var2 != null && (y0Var = ((w0) x0Var2).f) != null && y0Var.j == UnitDisplayType.REWARDED && this.g != null) {
                com.fyber.inneractive.sdk.player.f fVar5 = this.a;
                q qVar4 = fVar5 != null ? fVar5.a : null;
                if ((fVar5 != null ? fVar5.a : null) != null) {
                    iB = (fVar5 != null ? fVar5.a : null).b();
                } else {
                    iB = -1;
                }
                boolean z3 = this.q;
                if (!z3 || this.a == null || qVar4 == null) {
                    this.g.a(iB, z3);
                } else {
                    int iB2 = qVar4.b();
                    int iC = qVar4.c() - iB2;
                    int iL = l() * 1000;
                    if (iC <= 0 || iB2 >= iL) {
                        this.g.a(iB, this.q);
                    } else {
                        this.y = true;
                    }
                }
            }
        }
        if (z) {
            boolean zA = IAConfigManager.Q.u.b.a("endcard").a();
            z0 z0VarA = z0.a(this.a);
            boolean z4 = z0VarA.a >= 0 && z0VarA.b <= -1;
            if (!zA && !z4) {
                z2 = false;
            }
            com.fyber.inneractive.sdk.player.f fVar6 = this.a;
            if ((fVar6 != null && (qVar2 = fVar6.a) != null && qVar2.e == com.fyber.inneractive.sdk.player.enums.b.Completed) || ((this.q && !z2) || this.r)) {
                E();
            }
        }
        g0 g0Var = this.g;
        if (g0Var != null && (this.f <= 0 || this.h || ((fVar = this.a) != null && (qVar = fVar.a) != null && qVar.e == com.fyber.inneractive.sdk.player.enums.b.Completed))) {
            g0Var.a(z);
        }
        g();
    }

    @Override // com.fyber.inneractive.sdk.ui.controller.b
    public void destroy() {
        q qVar;
        Application application;
        u uVar = this.m;
        if (uVar != null && (application = com.fyber.inneractive.sdk.util.o.a) != null) {
            application.unregisterActivityLifecycleCallbacks(uVar);
        }
        IAlog.a("%sdestroy called", IAlog.a(this));
        com.fyber.inneractive.sdk.player.f fVar = this.a;
        if (fVar != null && (qVar = fVar.a) != null) {
            qVar.b.remove(this);
            this.a.a.c.remove(this);
        }
        g();
        Runnable runnable = this.j;
        if (runnable != null) {
            this.d.removeCallbacks(runnable);
            this.j = null;
        }
        this.g = null;
    }

    public final void e(boolean z) {
        q qVar;
        com.fyber.inneractive.sdk.player.f fVar = this.a;
        if (fVar == null || (qVar = fVar.a) == null) {
            return;
        }
        com.fyber.inneractive.sdk.player.enums.b bVar = qVar.e;
        if (z && bVar != com.fyber.inneractive.sdk.player.enums.b.Completed && !this.d.c()) {
            g(false);
            return;
        }
        if (!z && bVar == com.fyber.inneractive.sdk.player.enums.b.Paused && this.d.c()) {
            int iB = qVar.b();
            int iC = qVar.c();
            if (iB <= 0 || iB > iC) {
                return;
            }
            qVar.a(iB - 1, false);
            qVar.a(iB, false);
        }
    }

    public void f() {
        q qVar;
        q qVar2;
        com.fyber.inneractive.sdk.measurement.f fVar;
        if (this.u == null) {
            com.fyber.inneractive.sdk.player.ui.g gVar = new com.fyber.inneractive.sdk.player.ui.g(this.d);
            this.u = gVar;
            gVar.setId(R.id.ia_inn_texture_view);
            com.fyber.inneractive.sdk.player.f fVar2 = this.a;
            if (fVar2 != null && (fVar = fVar2.e) != null) {
                com.fyber.inneractive.sdk.player.ui.s sVar = this.d;
                View[] trackingFriendlyView = sVar.getTrackingFriendlyView();
                k3 k3Var = fVar.a;
                if (k3Var != null) {
                    try {
                        k3Var.d(sVar);
                    } catch (Throwable th) {
                        fVar.a(th);
                    }
                }
                if (fVar.a != null && trackingFriendlyView != null) {
                    for (View view : trackingFriendlyView) {
                        if (view != null) {
                            try {
                                fVar.a.a(view, vl0.VIDEO_CONTROLS, (String) null);
                            } catch (Throwable th2) {
                                fVar.a(th2);
                            }
                        }
                    }
                }
                View[] trackingFriendlyViewObstructionPurposeOther = this.d.getTrackingFriendlyViewObstructionPurposeOther();
                if (fVar.a != null) {
                    for (View view2 : trackingFriendlyViewObstructionPurposeOther) {
                        if (view2 != null) {
                            try {
                                fVar.a.a(view2, vl0.OTHER, (String) null);
                            } catch (Throwable th3) {
                                fVar.a(th3);
                            }
                        }
                    }
                }
                if (this.d.getWatermarkView() != null) {
                    View watermarkView = this.d.getWatermarkView();
                    k3 k3Var2 = fVar.a;
                    if (k3Var2 != null) {
                        k3Var2.a(watermarkView, vl0.NOT_VISIBLE, com.fyber.inneractive.sdk.measurement.tracker.d.Watermark.name());
                    }
                }
            }
        }
        IAlog.a("%sconnectToTextureView called %s", IAlog.a(this), this.d.getTextureHost());
        if (this.u != null && this.d.getTextureHost().equals(this.u.getParent())) {
            IAlog.a("%sconnectToTextureView called but already connected", IAlog.a(this));
            return;
        }
        com.fyber.inneractive.sdk.player.f fVar3 = this.a;
        if (fVar3 != null && (qVar2 = fVar3.a) != null) {
            qVar2.a(this.u);
        }
        com.fyber.inneractive.sdk.player.ui.g gVar2 = this.u;
        if (gVar2 != null && gVar2.getParent() == null) {
            IAlog.a("%supdateView adding texture to parent", IAlog.a(this));
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 17;
            this.d.getTextureHost().addView(this.u, layoutParams);
        }
        this.l = false;
        x xVar = new x(this);
        this.e = xVar;
        com.fyber.inneractive.sdk.player.f fVar4 = this.a;
        if (fVar4 == null || (qVar = fVar4.a) == null) {
            return;
        }
        qVar.d = xVar;
    }

    public void g(boolean z) {
        q qVar;
        com.fyber.inneractive.sdk.player.f fVar = this.a;
        if (fVar != null) {
            if (!fVar.g) {
                F();
                return;
            }
            if (z && (qVar = fVar.a) != null) {
                qVar.a(0, true);
                return;
            }
            v0 v0Var = fVar.b;
            com.fyber.inneractive.sdk.flow.promo.ignite.e eVar = v0Var != null ? v0Var.h : null;
            boolean z2 = eVar == null || !eVar.f();
            q qVar2 = fVar.a;
            if (qVar2 == null || !z2) {
                return;
            }
            com.fyber.inneractive.sdk.player.enums.b bVar = qVar2.e;
            if (bVar == com.fyber.inneractive.sdk.player.enums.b.Completed || bVar == com.fyber.inneractive.sdk.player.enums.b.Prepared) {
                qVar2.a(1, true);
            } else {
                qVar2.j();
            }
        }
    }

    public void h() {
        if (B()) {
            com.fyber.inneractive.sdk.config.global.r rVar = this.c;
            String str = null;
            com.fyber.inneractive.sdk.config.global.features.d dVar = rVar != null ? (com.fyber.inneractive.sdk.config.global.features.d) rVar.a(com.fyber.inneractive.sdk.config.global.features.d.class) : null;
            if (dVar != null) {
                dVar.d(IAConfigManager.Q.p);
                com.fyber.inneractive.sdk.model.vast.a aVar = dVar.e;
                if (aVar != null && aVar.d) {
                    str = aVar.b;
                }
            }
            if (!TextUtils.isEmpty(this.v) || str == null) {
                com.fyber.inneractive.sdk.player.ui.s sVar = this.d;
                sVar.setSkipText(sVar.getContext().getString(R.string.ia_video_skip_text));
            } else {
                this.d.setSkipText(str);
            }
            this.d.h();
            this.f = 0;
            g0 g0Var = this.g;
            if (g0Var != null) {
                g0Var.c();
            }
        }
    }

    public abstract int i();

    public final com.fyber.inneractive.sdk.flow.endcard.k j() {
        com.fyber.inneractive.sdk.player.f fVar = this.a;
        if (fVar != null) {
            return ((com.fyber.inneractive.sdk.player.n) fVar).u;
        }
        return null;
    }

    public com.fyber.inneractive.sdk.web.a0 k() {
        return new w(this);
    }

    public final int l() {
        int i;
        try {
            i = Integer.parseInt(IAConfigManager.Q.u.b.a("max_rv_tsec", Integer.toString(30)));
        } catch (Throwable unused) {
            i = 30;
        }
        if (i < 1) {
            return 30;
        }
        return i;
    }

    public final float m() {
        try {
            return ((AudioManager) this.d.getContext().getSystemService(MimeTypes.BASE_TYPE_AUDIO)).getStreamVolume(3);
        } catch (Throwable unused) {
            return 1.0f;
        }
    }

    public com.fyber.inneractive.sdk.flow.promo.store.b n() {
        com.fyber.inneractive.sdk.player.f fVar = this.a;
        if (fVar != null) {
            return ((com.fyber.inneractive.sdk.player.n) fVar).w;
        }
        return null;
    }

    public abstract int o();

    public final boolean p() {
        q qVar;
        com.fyber.inneractive.sdk.player.f fVar = this.a;
        return (fVar == null || (qVar = fVar.a) == null || (!qVar.g() && ((double) m()) != 0.0d)) ? false : true;
    }

    public final void q() {
        this.d.a(true);
        this.d.e(false);
        Runnable runnable = this.j;
        if (runnable == null) {
            if (runnable == null) {
                this.j = new t(this);
            }
            int i = i();
            IAlog.a("%s Starting buffering timeout with %d", IAlog.a(this), Integer.valueOf(i));
            this.d.postDelayed(this.j, i);
        }
    }

    public abstract void r();

    public void s() {
        if (C()) {
            f(false);
        } else {
            d(false);
        }
    }

    public abstract void t();

    public void u() {
        Runnable runnable = this.j;
        if (runnable != null) {
            this.d.removeCallbacks(runnable);
            this.j = null;
        }
        this.d.a(false);
        F();
    }

    public abstract void v();

    /* JADX WARN: Removed duplicated region for block: B:23:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void x() {
        q qVar;
        this.d.a(false);
        this.d.e(false);
        Runnable runnable = this.j;
        if (runnable != null) {
            this.d.removeCallbacks(runnable);
            this.j = null;
        }
        com.fyber.inneractive.sdk.player.f fVar = this.a;
        if (fVar != null && B() && !this.h && com.fyber.inneractive.sdk.player.f.a(fVar)) {
            if (this.f <= 0) {
                this.d.g(true);
                h();
            } else {
                com.fyber.inneractive.sdk.player.f fVar2 = this.a;
                if (fVar2 == null || (qVar = fVar2.a) == null) {
                    if (!this.p) {
                        this.d.g(true);
                        b(this.f);
                        this.p = true;
                    }
                } else if (this.f >= qVar.c() / 1000) {
                    this.d.g(false);
                }
            }
        }
        g0 g0Var = this.g;
        if (g0Var != null && !this.k) {
            this.k = true;
            g0Var.j();
        }
        this.q = false;
    }

    public final void y() {
        com.fyber.inneractive.sdk.player.ui.g gVar;
        com.fyber.inneractive.sdk.player.ui.s sVar = this.d;
        if (sVar != null) {
            sVar.o();
        }
        com.fyber.inneractive.sdk.player.f fVar = this.a;
        if (fVar != null && fVar.a != null && (gVar = this.u) != null) {
            gVar.invalidate();
            this.u.requestLayout();
        }
        com.fyber.inneractive.sdk.player.ui.s sVar2 = this.d;
        if (sVar2 != null) {
            sVar2.invalidate();
            this.d.requestLayout();
        }
    }

    public void z() {
        q qVar;
        com.fyber.inneractive.sdk.player.f fVar = this.a;
        if (fVar == null || (qVar = fVar.a) == null) {
            return;
        }
        if (qVar.e == com.fyber.inneractive.sdk.player.enums.b.Paused) {
            IAlog.a("%spauseVideo called in bad state! %s", IAlog.a(this), qVar.e);
            return;
        }
        IAlog.a("%spauseVideo %s", IAlog.a(this), this.d);
        TextureView textureView = qVar.j;
        if (textureView == null || textureView.getParent() == null || textureView.getParent() != this.d.getTextureHost()) {
            return;
        }
        qVar.i();
    }

    public void w() {
    }

    @Override // com.fyber.inneractive.sdk.player.controller.p
    public final void c(boolean z) {
    }

    public boolean e() {
        String str;
        com.fyber.inneractive.sdk.flow.endcard.k kVarJ = j();
        if (kVarJ != null) {
            com.fyber.inneractive.sdk.response.g gVar = kVarJ.a.d;
            if (!((gVar == null || (str = gVar.B) == null || !TextUtils.equals(str, "1")) ? false : true)) {
                return true;
            }
        }
        return false;
    }

    public void g() {
        if (this.u != null) {
            IAlog.a("%sdestroyTextureView", IAlog.a(this));
        }
    }

    @Override // com.fyber.inneractive.sdk.player.controller.b
    public boolean b() {
        com.fyber.inneractive.sdk.player.f fVar = this.a;
        if (fVar == null) {
            return false;
        }
        if (this.h || fVar.a == null) {
            return true;
        }
        com.fyber.inneractive.sdk.player.ui.s sVar = this.d;
        if (sVar == null || !sVar.a()) {
            return com.fyber.inneractive.sdk.player.f.a(this.a) && !this.h && this.f == 0;
        }
        return true;
    }

    public final void b(int i) {
        if (this.d != null) {
            com.fyber.inneractive.sdk.config.global.r rVar = this.c;
            String str = null;
            com.fyber.inneractive.sdk.config.global.features.d dVar = rVar != null ? (com.fyber.inneractive.sdk.config.global.features.d) rVar.a(com.fyber.inneractive.sdk.config.global.features.d.class) : null;
            if (dVar != null) {
                dVar.d(IAConfigManager.Q.p);
                com.fyber.inneractive.sdk.model.vast.a aVar = dVar.e;
                if (aVar != null && aVar.d) {
                    str = aVar.c;
                }
            }
            if (TextUtils.isEmpty(this.v) && str != null) {
                this.d.setSkipText(str.replaceFirst("\\[TIME\\]", Integer.toString(i)));
            } else {
                this.d.setSkipText(String.valueOf(i));
            }
        }
    }

    public final void b(com.fyber.inneractive.sdk.flow.promo.observer.a aVar) {
        com.fyber.inneractive.sdk.flow.promo.ignite.e eVar;
        com.fyber.inneractive.sdk.player.f fVar = this.a;
        if (fVar == null) {
            IAlog.f("Unable to unregister observer, flow manager is unavailable", new Object[0]);
            return;
        }
        com.fyber.inneractive.sdk.flow.promo.store.b bVar = ((com.fyber.inneractive.sdk.player.n) fVar).w;
        if (bVar != null) {
            bVar.d.remove(aVar);
        }
        v0 v0Var = this.a.b;
        if (v0Var != null && (eVar = v0Var.h) != null) {
            eVar.d.remove(aVar);
        } else {
            IAlog.f("Unable to remove ignite promo observer, ignite promo manager is unavailable", new Object[0]);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void f(boolean z) {
        com.fyber.inneractive.sdk.config.global.features.c cVar;
        Context context = this.d.getContext();
        com.fyber.inneractive.sdk.config.global.r rVar = this.c;
        if (rVar != null) {
            com.fyber.inneractive.sdk.config.global.features.c cVar2 = (com.fyber.inneractive.sdk.config.global.features.c) rVar.a(com.fyber.inneractive.sdk.config.global.features.c.class);
            cVar2.getClass();
            cVar = new ArrayList(cVar2.c.values()).size() > 0 ? (com.fyber.inneractive.sdk.config.global.features.c) this.c.a(com.fyber.inneractive.sdk.config.global.features.c.class) : null;
        }
        new f0(context, cVar, new v(this, z)).b.show();
    }

    @Override // com.fyber.inneractive.sdk.player.controller.p
    public final void a(com.fyber.inneractive.sdk.player.mediaplayer.o oVar) {
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b6  */
    @Override // com.fyber.inneractive.sdk.player.controller.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(com.fyber.inneractive.sdk.flow.endcard.b bVar) {
        com.fyber.inneractive.sdk.web.v0 v0Var;
        IAlog.a("IAVideoUIControllerBase: showEndCard: dismiss time: %d sec.", Integer.valueOf(bVar.f));
        if (bVar instanceof com.fyber.inneractive.sdk.flow.endcard.c) {
            com.fyber.inneractive.sdk.flow.endcard.c cVar = (com.fyber.inneractive.sdk.flow.endcard.c) bVar;
            com.fyber.inneractive.sdk.player.ui.b bVar2 = new com.fyber.inneractive.sdk.player.ui.b(a(cVar.d()));
            if (bVar2.a) {
                com.fyber.inneractive.sdk.web.a0 a0VarK = k();
                com.fyber.inneractive.sdk.flow.endcard.a aVar = (com.fyber.inneractive.sdk.flow.endcard.a) cVar.f();
                if ((aVar instanceof com.fyber.inneractive.sdk.flow.endcard.u) && (v0Var = ((com.fyber.inneractive.sdk.flow.endcard.u) aVar).e().a) != null) {
                    v0Var.setListener(a0VarK);
                }
                this.d.e(false);
                this.d.a(cVar, bVar2);
                ViewGroup viewGroup = this.d.m;
                if (viewGroup != null) {
                    viewGroup.setVisibility(4);
                    return;
                }
                return;
            }
            return;
        }
        if (bVar instanceof com.fyber.inneractive.sdk.flow.endcard.o) {
            com.fyber.inneractive.sdk.flow.endcard.o oVar = (com.fyber.inneractive.sdk.flow.endcard.o) bVar;
            com.fyber.inneractive.sdk.player.ui.b bVar3 = new com.fyber.inneractive.sdk.player.ui.b(a(oVar.d()));
            if (bVar3.a) {
                com.fyber.inneractive.sdk.web.a0 a0VarK2 = k();
                com.fyber.inneractive.sdk.web.v0 v0Var2 = ((com.fyber.inneractive.sdk.flow.endcard.p) oVar.f()).e().a;
                if (v0Var2 != null) {
                    v0Var2.setListener(a0VarK2);
                }
                this.d.a(oVar, bVar3);
                return;
            }
            return;
        }
        if (bVar instanceof com.fyber.inneractive.sdk.flow.endcard.d) {
            com.fyber.inneractive.sdk.flow.endcard.d dVar = (com.fyber.inneractive.sdk.flow.endcard.d) bVar;
            com.fyber.inneractive.sdk.player.ui.c cVarD = dVar.d();
            String str = this.v;
            if (str == null) {
                com.fyber.inneractive.sdk.config.global.r rVar = this.c;
                if (rVar != null) {
                    com.fyber.inneractive.sdk.config.global.features.d dVar2 = (com.fyber.inneractive.sdk.config.global.features.d) rVar.a(com.fyber.inneractive.sdk.config.global.features.d.class);
                    dVar2.d(IAConfigManager.Q.p);
                    com.fyber.inneractive.sdk.model.vast.a aVar2 = dVar2.e;
                    str = (aVar2 == null || !aVar2.d) ? null : aVar2.a;
                }
            }
            cVarD.c = str;
            com.fyber.inneractive.sdk.player.ui.b bVar4 = new com.fyber.inneractive.sdk.player.ui.b(a(cVarD));
            if (bVar4.a) {
                this.d.e(false);
                this.d.a(dVar, bVar4);
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.player.controller.p
    public final void d() {
        if (this.o && !this.l) {
            this.l = true;
        }
    }

    public final com.fyber.inneractive.sdk.player.ui.c a(com.fyber.inneractive.sdk.player.ui.c cVar) {
        String string;
        cVar.h = this.a != null && com.fyber.inneractive.sdk.player.f.a(this.c, this.t);
        com.fyber.inneractive.sdk.config.global.r rVar = this.c;
        com.fyber.inneractive.sdk.config.global.features.o oVar = rVar != null ? (com.fyber.inneractive.sdk.config.global.features.o) rVar.a(com.fyber.inneractive.sdk.config.global.features.o.class) : null;
        if (oVar != null) {
            string = oVar.a("app_info_button_text", "App Info");
            if (string != null && string.length() > 30) {
                string = string.substring(0, 30);
            }
        } else {
            string = this.d.getContext().getString(R.string.ia_video_app_info_text);
        }
        cVar.i = string;
        cVar.g = this.t;
        return cVar;
    }

    @Override // com.fyber.inneractive.sdk.player.controller.p
    public final void a(com.fyber.inneractive.sdk.player.enums.b bVar) {
        IAlog.a("%sonPlayerStateChanged with %s", IAlog.a(this), bVar);
        a(bVar, true);
    }

    public final void a(com.fyber.inneractive.sdk.player.enums.b bVar, boolean z) {
        g0 g0Var;
        int iB;
        com.fyber.inneractive.sdk.player.ui.s sVar;
        switch (y.a[bVar.ordinal()]) {
            case 1:
                boolean z2 = this.w;
                if (z2) {
                    IAlog.a("IAVideoUIControllerBase playerStateUpdated=%s mBuffering=%s", bVar, String.valueOf(z2));
                    q();
                    break;
                }
                break;
            case 2:
                if (this.o) {
                    F();
                    w();
                    break;
                }
                break;
            case 3:
                if (this.o) {
                    this.w = true;
                    q();
                    break;
                }
                break;
            case 4:
                if (this.w) {
                    this.w = false;
                }
                if (this.o) {
                    x();
                    break;
                }
                break;
            case 5:
                u();
                break;
            case 6:
                if (this.o || (!e() && !this.s)) {
                    this.s = true;
                    if (!this.d.c()) {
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
                    if (z && (g0Var = this.g) != null) {
                        boolean z3 = this.q;
                        com.fyber.inneractive.sdk.player.f fVar = this.a;
                        if ((fVar != null ? fVar.a : null) != null) {
                            iB = (fVar != null ? fVar.a : null).b();
                        } else {
                            iB = -1;
                        }
                        g0Var.a(iB, z3);
                        break;
                    }
                }
                break;
            case 7:
                if (this.o || ((sVar = this.d) != null && sVar.isShown())) {
                    s();
                    break;
                }
                break;
        }
    }

    @Override // com.fyber.inneractive.sdk.player.controller.o
    public final void a(int i) {
        x0 x0Var;
        y0 y0Var;
        q qVar;
        q qVar2;
        q qVar3;
        com.fyber.inneractive.sdk.player.f fVar = this.a;
        if (fVar == null || fVar.a == null) {
            return;
        }
        float fM = m();
        com.fyber.inneractive.sdk.player.f fVar2 = this.a;
        if (fVar2 != null && (qVar = fVar2.a) != null && qVar.h()) {
            float f = this.i;
            if (fM != f) {
                if (fM > 0.0f && f >= 0.0f && p()) {
                    com.fyber.inneractive.sdk.player.f fVar3 = this.a;
                    if (fVar3 != null && (qVar3 = fVar3.a) != null) {
                        qVar3.d(true);
                    }
                    this.d.setMuteButtonState(false);
                } else if (fM == 0.0d) {
                    com.fyber.inneractive.sdk.player.f fVar4 = this.a;
                    if (fVar4 != null && (qVar2 = fVar4.a) != null) {
                        qVar2.b(true);
                    }
                    this.d.setMuteButtonState(true);
                }
            }
            this.d.setMuteButtonState(p());
        }
        this.i = fM;
        int iC = this.a.a.c();
        int iB = this.a.a.b();
        int i2 = iB / 1000;
        int i3 = iC / 1000;
        int i4 = i3 - i2;
        if (i4 < 0 || (!this.a.a.h() && iB == iC)) {
            i4 = 0;
        }
        g0 g0Var = this.g;
        if (g0Var != null) {
            g0Var.onProgress(iC, iB);
        }
        if (this.d.l()) {
            return;
        }
        this.d.setRemainingTime(Integer.toString(i4));
        if (this.f < i3) {
            com.fyber.inneractive.sdk.player.f fVar5 = this.a;
            if (B() && !this.h && com.fyber.inneractive.sdk.player.f.a(fVar5)) {
                int i5 = this.f;
                if (i2 < i5) {
                    b(i5 - i2);
                } else {
                    this.f = 0;
                    h();
                }
                this.d.g(true);
            } else {
                this.d.g(false);
            }
        } else {
            this.d.g(false);
            b(i4);
        }
        if (this.a.a.e != com.fyber.inneractive.sdk.player.enums.b.Paused) {
            this.d.a(iC, iB);
            int iL = l();
            if (i3 <= iL || i2 <= iL || (x0Var = this.b) == null || (y0Var = ((w0) x0Var).f) == null || y0Var.j != UnitDisplayType.REWARDED) {
                return;
            }
            h();
            this.d.g(true);
        }
    }

    public final void a(String str) {
        y0 y0Var;
        c1 c1Var = IAConfigManager.Q.x;
        x0 x0Var = this.b;
        if (x0Var == null || (y0Var = ((w0) x0Var).f) == null) {
            return;
        }
        c1Var.a(y0Var.j, "LAST_VAST_CLICKED_TYPE", str);
    }

    public void a(boolean z) {
        com.fyber.inneractive.sdk.player.f fVar;
        q qVar;
        x xVar;
        com.fyber.inneractive.sdk.player.ui.s sVar;
        int iB;
        Application application;
        if (this.o == z || (fVar = this.a) == null || fVar.a == null) {
            return;
        }
        IAlog.a("%sonVisibilityChanged: %s my video view is%s", IAlog.a(this), Boolean.valueOf(z), this.d);
        if (z) {
            this.o = true;
            com.fyber.inneractive.sdk.player.enums.b bVar = this.a.a.e;
            if (bVar != com.fyber.inneractive.sdk.player.enums.b.Completed && !this.d.c()) {
                if (bVar != com.fyber.inneractive.sdk.player.enums.b.Error) {
                    if (bVar == com.fyber.inneractive.sdk.player.enums.b.Idle) {
                        this.a.getClass();
                    } else {
                        if (bVar == com.fyber.inneractive.sdk.player.enums.b.Start_in_progress || bVar == com.fyber.inneractive.sdk.player.enums.b.Playing) {
                            x();
                        }
                        com.fyber.inneractive.sdk.player.f fVar2 = this.a;
                        if (!fVar2.j) {
                            com.fyber.inneractive.sdk.player.n nVar = (com.fyber.inneractive.sdk.player.n) fVar2;
                            nVar.a(nVar.q, VideoClickOrigin.InvalidOrigin, com.fyber.inneractive.sdk.model.vast.x.EVENT_CREATIVE_VIEW);
                            fVar2.j = true;
                        }
                        f();
                        if (this.m != null || (application = com.fyber.inneractive.sdk.util.o.a) == null) {
                            return;
                        }
                        u uVar = new u(this);
                        this.m = uVar;
                        application.registerActivityLifecycleCallbacks(uVar);
                        return;
                    }
                }
                s();
                return;
            }
            if (!this.s) {
                this.s = true;
                if (!this.y) {
                    if (!this.d.c()) {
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
                    g0 g0Var = this.g;
                    if (g0Var != null) {
                        boolean z2 = this.q;
                        com.fyber.inneractive.sdk.player.f fVar3 = this.a;
                        if ((fVar3 != null ? fVar3.a : null) != null) {
                            iB = (fVar3 != null ? fVar3.a : null).b();
                        } else {
                            iB = -1;
                        }
                        g0Var.a(iB, z2);
                    }
                }
            }
            com.fyber.inneractive.sdk.player.ui.s sVar2 = this.d;
            if (sVar2 != null) {
                sVar2.k();
                return;
            }
            return;
        }
        this.o = false;
        com.fyber.inneractive.sdk.player.f fVar4 = this.a;
        if (fVar4 != null && (qVar = fVar4.a) != null && (xVar = qVar.d) != null && xVar == this.e) {
            IAlog.a("%sonVisibilityChanged pausing video", IAlog.a(this));
            z();
            if (this.a.a.e == com.fyber.inneractive.sdk.player.enums.b.Completed || ((sVar = this.d) != null && sVar.c())) {
                this.d.j();
            }
        }
        com.fyber.inneractive.sdk.player.ui.s sVar3 = this.d;
        if (sVar3 == null || !sVar3.h) {
            g();
        }
    }

    public void a() {
    }

    public final boolean a(boolean z, VideoClickOrigin videoClickOrigin, h1 h1Var) {
        com.fyber.inneractive.sdk.util.g gVar;
        com.fyber.inneractive.sdk.player.ui.s sVar = this.d;
        if (sVar != null) {
            sVar.g();
        }
        g0 g0Var = this.g;
        boolean z2 = false;
        if (g0Var != null) {
            if (z) {
                com.fyber.inneractive.sdk.player.f fVar = this.a;
                if (fVar != null) {
                    com.fyber.inneractive.sdk.model.vast.b bVar = ((com.fyber.inneractive.sdk.player.n) fVar).q;
                    g0Var.a(bVar != null ? bVar.b : null, h1Var, true);
                    com.fyber.inneractive.sdk.player.n nVar = (com.fyber.inneractive.sdk.player.n) this.a;
                    nVar.a(nVar.q, videoClickOrigin, com.fyber.inneractive.sdk.model.vast.x.EVENT_CLICK);
                }
            } else {
                int i = y.b[videoClickOrigin.ordinal()];
                if (i == 1) {
                    gVar = com.fyber.inneractive.sdk.util.g.STORE_PROMO_CTA;
                } else if (i == 2) {
                    gVar = com.fyber.inneractive.sdk.util.g.VIDEO_CLICK;
                } else if (i != 3) {
                    gVar = com.fyber.inneractive.sdk.util.g.VIDEO_CTA;
                } else {
                    gVar = com.fyber.inneractive.sdk.util.g.VIDEO_APP_INFO;
                }
                com.fyber.inneractive.sdk.util.e0 e0VarA = this.g.a(h1Var, gVar);
                com.fyber.inneractive.sdk.player.f fVar2 = this.a;
                if (fVar2 != null) {
                    com.fyber.inneractive.sdk.player.n nVar2 = (com.fyber.inneractive.sdk.player.n) fVar2;
                    nVar2.a(nVar2.q, videoClickOrigin, com.fyber.inneractive.sdk.model.vast.x.EVENT_CLICK);
                    com.fyber.inneractive.sdk.measurement.f fVar3 = this.a.e;
                    if (fVar3 != null && fVar3.c != null) {
                        IAlog.a("%s click", "OMVideo");
                        try {
                            fVar3.c.a(sz0.b);
                        } catch (Throwable th) {
                            fVar3.a(th);
                        }
                    }
                }
                if (e0VarA.a != h0.FAILED) {
                    z2 = true;
                }
            }
        }
        if (videoClickOrigin == VideoClickOrigin.VIDEO) {
            a(b1.VIDEO.a());
        }
        return z2;
    }

    public final void a(com.fyber.inneractive.sdk.flow.promo.observer.a aVar) {
        com.fyber.inneractive.sdk.flow.promo.ignite.e eVar;
        com.fyber.inneractive.sdk.player.f fVar = this.a;
        if (fVar == null) {
            IAlog.f("Unable to register observer flow manager is missing", new Object[0]);
            return;
        }
        com.fyber.inneractive.sdk.flow.promo.store.b bVar = ((com.fyber.inneractive.sdk.player.n) fVar).w;
        if (bVar != null) {
            bVar.d.add(aVar);
        }
        v0 v0Var = this.a.b;
        if (v0Var != null && (eVar = v0Var.h) != null) {
            eVar.d.add(aVar);
        } else {
            IAlog.f("Unable to add ignite promo observer, ignite promo manager is unavailable", new Object[0]);
        }
    }
}
