package com.fyber.inneractive.sdk.player.controller;

import android.view.View;
import com.fyber.inneractive.sdk.config.b1;
import com.fyber.inneractive.sdk.config.enums.Orientation;
import com.fyber.inneractive.sdk.player.enums.VideoClickOrigin;
import com.fyber.inneractive.sdk.ui.IAmraidWebViewController;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.h0;
import com.fyber.inneractive.sdk.util.h1;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class w extends com.fyber.inneractive.sdk.web.g0 {
    public final /* synthetic */ z a;

    public w(z zVar) {
        this.a = zVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fyber.inneractive.sdk.web.w0
    public final com.fyber.inneractive.sdk.util.e0 a(String str, h1 h1Var) {
        z zVar = this.a;
        zVar.getClass();
        IAlog.a("%sweb view callback: onClicked", IAlog.a(zVar));
        this.a.a(b1.COMPANION.a());
        if (this.a.g == null) {
            return new com.fyber.inneractive.sdk.util.e0(h0.FAILED, new Exception("mListener is null, internal SDK fatal error"));
        }
        IAlog.d("AD_CLICKED", new Object[0]);
        com.fyber.inneractive.sdk.player.ui.s sVar = this.a.d;
        if (sVar != null) {
            sVar.g();
        }
        com.fyber.inneractive.sdk.util.e0 e0VarA = this.a.g.a(str, h1Var, false);
        com.fyber.inneractive.sdk.player.f fVar = this.a.a;
        if (fVar != null) {
            com.fyber.inneractive.sdk.player.n nVar = (com.fyber.inneractive.sdk.player.n) fVar;
            com.fyber.inneractive.sdk.flow.endcard.k kVar = nVar.u;
            com.fyber.inneractive.sdk.flow.endcard.b bVarA = kVar.b.a();
            com.fyber.inneractive.sdk.flow.endcard.c cVar = bVarA;
            if (bVarA != 0) {
                boolean zJ = bVarA.j();
                cVar = bVarA;
                if (zJ) {
                    com.fyber.inneractive.sdk.flow.endcard.c cVar2 = (com.fyber.inneractive.sdk.flow.endcard.c) kVar.b.a(com.fyber.inneractive.sdk.model.vast.i.Other);
                    cVar = cVar2;
                    if (cVar2 == null) {
                        com.fyber.inneractive.sdk.flow.endcard.c cVar3 = (com.fyber.inneractive.sdk.flow.endcard.c) kVar.b.a(com.fyber.inneractive.sdk.model.vast.i.Html);
                        cVar = cVar3;
                        if (cVar3 == null) {
                            com.fyber.inneractive.sdk.flow.endcard.c cVar4 = (com.fyber.inneractive.sdk.flow.endcard.c) kVar.b.a(com.fyber.inneractive.sdk.model.vast.i.Iframe);
                            cVar = cVar4;
                            if (cVar4 == null) {
                                cVar = (com.fyber.inneractive.sdk.flow.endcard.c) kVar.b.a(com.fyber.inneractive.sdk.model.vast.i.Static);
                            }
                        }
                    }
                }
            }
            com.fyber.inneractive.sdk.flow.endcard.b bVarA2 = nVar.u.b.a();
            com.fyber.inneractive.sdk.model.vast.x xVar = com.fyber.inneractive.sdk.model.vast.x.EVENT_CLICK;
            com.fyber.inneractive.sdk.flow.endcard.c cVar5 = cVar instanceof com.fyber.inneractive.sdk.response.i ? cVar : null;
            List listA = cVar5 != null ? cVar5.a(xVar) : null;
            if (listA != null && !listA.isEmpty()) {
                fVar.a(cVar, VideoClickOrigin.COMPANION, xVar);
                return e0VarA;
            }
            this.a.getClass();
            if ((bVarA2 instanceof com.fyber.inneractive.sdk.flow.endcard.o) && ((com.fyber.inneractive.sdk.flow.endcard.o) bVarA2).h.b > 0) {
                nVar.a(nVar.q, VideoClickOrigin.COMPANION, xVar);
            }
        }
        return e0VarA;
    }

    @Override // com.fyber.inneractive.sdk.web.a0
    public final void b(boolean z) {
        z zVar = this.a;
        zVar.getClass();
        IAlog.a("%sonCustomCloseButtonAvailableEnabled : %s", IAlog.a(zVar), Boolean.valueOf(z));
        g0 g0Var = this.a.g;
        if (g0Var == null || !z) {
            return;
        }
        g0Var.f();
    }

    @Override // com.fyber.inneractive.sdk.web.a0
    public final void c() {
        z zVar = this.a;
        if (zVar.g != null) {
            com.fyber.inneractive.sdk.player.ui.s sVar = zVar.d;
            this.a.g.a(sVar != null ? sVar.getEndCardView() : null);
        }
    }

    @Override // com.fyber.inneractive.sdk.web.a0
    public final void d() {
        z zVar = this.a;
        if (zVar.g != null) {
            com.fyber.inneractive.sdk.player.ui.s sVar = zVar.d;
            this.a.g.a(sVar != null ? sVar.getEndCardView() : null);
        }
    }

    @Override // com.fyber.inneractive.sdk.web.a0
    public final void e() {
        z zVar = this.a;
        zVar.getClass();
        IAlog.a("%sweb view callback: onClickedAndOpen", IAlog.a(zVar));
        this.a.a(b1.COMPANION.a());
        z zVar2 = this.a;
        if (zVar2.g != null) {
            com.fyber.inneractive.sdk.player.f fVar = zVar2.a;
            if (fVar != null) {
                com.fyber.inneractive.sdk.flow.endcard.b bVarA = ((com.fyber.inneractive.sdk.player.n) fVar).u.b.a();
                if (bVarA instanceof com.fyber.inneractive.sdk.flow.endcard.c) {
                    fVar.a((com.fyber.inneractive.sdk.flow.endcard.c) bVarA, VideoClickOrigin.COMPANION, com.fyber.inneractive.sdk.model.vast.x.EVENT_CLICK);
                }
            }
            IAlog.d("AD_CLICKED", new Object[0]);
            this.a.g.e();
        }
    }

    @Override // com.fyber.inneractive.sdk.web.a0
    public final void onClose() {
        g0 g0Var = this.a.g;
        if (g0Var != null) {
            g0Var.i();
        }
    }

    @Override // com.fyber.inneractive.sdk.web.w0
    public final void a(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        z zVar = this.a;
        zVar.getClass();
        sb.append(IAlog.a(zVar));
        sb.append("web view callback: onSuspiciousNoUserWebActionDetected");
        IAlog.a(sb.toString(), new Object[0]);
        g0 g0Var = this.a.g;
        if (g0Var != null) {
            g0Var.a(str, str2);
        }
    }

    @Override // com.fyber.inneractive.sdk.web.w0
    public final void a() {
        g0 g0Var = this.a.g;
        if (g0Var != null) {
            g0Var.h();
        }
    }

    @Override // com.fyber.inneractive.sdk.web.a0
    public final boolean a(String str) {
        View endCardView = this.a.d.getEndCardView();
        g0 g0Var = this.a.g;
        if (g0Var == null) {
            return false;
        }
        g0Var.a(endCardView, str);
        return true;
    }

    @Override // com.fyber.inneractive.sdk.web.a0
    public final void a(IAmraidWebViewController.MraidVideoFailedToDisplayError mraidVideoFailedToDisplayError) {
        g0 g0Var = this.a.g;
        if (g0Var != null) {
            g0Var.onPlayerError();
        }
    }

    @Override // com.fyber.inneractive.sdk.web.a0
    public final void a(boolean z, Orientation orientation) {
        z zVar = this.a;
        zVar.getClass();
        IAlog.a("%sonOrientationProperties: allowOrientationChange: %s, forceOrientationType: %s", IAlog.a(zVar), Boolean.valueOf(z), orientation.toString());
        g0 g0Var = this.a.g;
        if (g0Var != null) {
            g0Var.a(z, orientation);
        }
    }
}
