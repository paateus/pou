package com.fyber.inneractive.sdk.flow;

import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveAdViewUnitController;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.fyber.inneractive.sdk.external.NativeAdUnitController;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class q implements com.fyber.inneractive.sdk.interfaces.a, com.fyber.inneractive.sdk.interfaces.b {
    public com.fyber.inneractive.sdk.interfaces.c a;
    public p b;
    public com.fyber.inneractive.sdk.config.global.r c;
    public com.fyber.inneractive.sdk.network.m d;
    public final String e;
    public boolean f = false;

    public q(String str) {
        this.e = str;
    }

    @Override // com.fyber.inneractive.sdk.interfaces.a
    public void a(InneractiveAdRequest inneractiveAdRequest) {
        z zVar;
        com.fyber.inneractive.sdk.response.e eVar;
        u0 u0Var;
        IAlog.e("%sgot onAdLoaded!", d());
        com.fyber.inneractive.sdk.interfaces.c cVar = this.a;
        if (cVar != null) {
            p pVar = this.b;
            if (pVar == null || (zVar = ((m) cVar).c) == null) {
                IAlog.b("%sgot onAdLoaded! but content or listener is null", d());
            } else {
                g0 g0Var = (g0) pVar;
                boolean z = g0Var.a.n.get();
                j0 j0Var = g0Var.a;
                if (z) {
                    IAlog.a("%s: onAdLoaded: spot is already destroyed", j0.a(j0Var));
                    j0 j0Var2 = g0Var.a;
                    r rVar = j0Var2.l;
                    j0Var2.a(zVar);
                } else {
                    if (j0Var.j || (u0Var = j0Var.f) == null || !u0Var.supportsRefresh()) {
                        j0 j0Var3 = g0Var.a;
                        j0Var3.e = zVar;
                        zVar.a = inneractiveAdRequest;
                        Iterator it = j0Var3.g.iterator();
                        while (it.hasNext()) {
                            u0 u0Var2 = (u0) it.next();
                            if (u0Var2.supports(j0Var3)) {
                                j0Var3.f = u0Var2;
                                j0 j0Var4 = g0Var.a;
                                InneractiveAdSpot.RequestListener requestListener = j0Var4.b;
                                if (requestListener != null) {
                                    if (requestListener instanceof InneractiveAdSpot.NativeAdRequestListener) {
                                        InneractiveAdSpot.NativeAdRequestListener nativeAdRequestListener = (InneractiveAdSpot.NativeAdRequestListener) requestListener;
                                        u0 u0Var3 = j0Var4.f;
                                        if ((zVar instanceof y0) && (u0Var3 instanceof NativeAdUnitController)) {
                                            y0 y0Var = (y0) zVar;
                                            y0Var.w = (NativeAdUnitController) u0Var3;
                                            nativeAdRequestListener.onInneractiveSuccessfulNativeAdRequest(j0Var4, y0Var);
                                        } else {
                                            IAlog.b("%s: Invalid native response: controller or/and content mismatch", IAlog.a(j0Var4));
                                            nativeAdRequestListener.onInneractiveFailedAdRequest(j0Var4, InneractiveErrorCode.ERROR_CONFIGURATION_MISMATCH);
                                        }
                                    } else {
                                        requestListener.onInneractiveSuccessfulAdRequest(j0Var4);
                                    }
                                }
                                g0Var.a.j = false;
                            }
                        }
                        g0Var.a.e.destroy();
                        IAlog.a("%sCannot find appropriate unit controller for unit: %s", j0.a(g0Var.a), g0Var.a.e.d);
                        o oVar = g0Var.a.h;
                        com.fyber.inneractive.sdk.response.e eVarC = oVar != null ? oVar.c() : null;
                        g0Var.a(inneractiveAdRequest, eVarC, new InneractiveInfrastructureError(InneractiveErrorCode.INVALID_INPUT, k.COULD_NOT_SELECT_UNIT_CONTROLLER, new Exception("Cannot find appropriate unit controller for unit: " + g0Var.a.e.d)));
                        j0 j0Var5 = g0Var.a;
                        j0Var5.e = null;
                        j0Var5.j = false;
                    } else {
                        boolean zCanRefreshAd = g0Var.a.f.canRefreshAd();
                        j0 j0Var6 = g0Var.a;
                        if (zCanRefreshAd) {
                            j0Var6.e = zVar;
                            zVar.a = inneractiveAdRequest;
                            i0 i0Var = j0Var6.i;
                            if (i0Var != null) {
                                i0Var.onAdRefreshed(j0Var6);
                            } else {
                                u0 u0Var4 = j0Var6.f;
                                if (u0Var4 instanceof InneractiveAdViewUnitController) {
                                    ((InneractiveAdViewUnitController) u0Var4).onAdRefreshed(j0Var6);
                                }
                            }
                        } else {
                            IAlog.a("%sad loaded successfully, but the selected unit controller has rejected the refresh!", j0.a(j0Var6));
                            j0 j0Var7 = g0Var.a;
                            j0Var7.i.onAdRefreshFailed(j0Var7, InneractiveErrorCode.CANCELLED);
                        }
                    }
                    String str = g0Var.a.a;
                    com.fyber.inneractive.sdk.metrics.d dVar = com.fyber.inneractive.sdk.metrics.d.d;
                    dVar.a(str).e();
                    dVar.a(str).b();
                    j0 j0Var8 = g0Var.a;
                    z zVar2 = j0Var8.e;
                    if (zVar2 != null && (eVar = zVar2.b) != null && eVar.n != null) {
                        z zVar3 = j0Var8.e;
                        com.fyber.inneractive.sdk.response.e eVar2 = zVar3.b;
                        new com.fyber.inneractive.sdk.metrics.c(eVar2, j0Var8.c, j0Var8.a, eVar2.n, zVar3.c.b()).a();
                    }
                }
            }
            this.a = null;
        }
        b(inneractiveAdRequest);
    }

    public final com.fyber.inneractive.sdk.response.e c() {
        com.fyber.inneractive.sdk.interfaces.c cVar = this.a;
        if (cVar == null) {
            return null;
        }
        m mVar = (m) cVar;
        z zVar = mVar.c;
        return zVar != null ? zVar.b : mVar.b;
    }

    public String d() {
        return IAlog.a(this);
    }

    public void b(InneractiveAdRequest inneractiveAdRequest) {
    }

    public final void a(InneractiveAdRequest inneractiveAdRequest, com.fyber.inneractive.sdk.response.e eVar, InneractiveInfrastructureError inneractiveInfrastructureError) {
        if (IAlog.a <= 3) {
            Thread.dumpStack();
        }
        IAlog.e("%sgot onAdRequestFailed! with: %s", d(), inneractiveInfrastructureError.getErrorCode());
        if (this.b != null) {
            if (eVar != null && eVar.i != null) {
                inneractiveInfrastructureError.setCause(new Exception(eVar.i + ": " + eVar.j));
            }
            ((g0) this.b).a(inneractiveAdRequest, eVar, inneractiveInfrastructureError);
        }
    }

    public void a(InneractiveAdRequest inneractiveAdRequest, com.fyber.inneractive.sdk.response.e eVar) {
    }

    @Override // com.fyber.inneractive.sdk.interfaces.a
    public final void a(InneractiveInfrastructureError inneractiveInfrastructureError) {
        z zVar;
        IAlog.e("%sgot onFailedLoading! with: %s", d(), inneractiveInfrastructureError);
        com.fyber.inneractive.sdk.interfaces.c cVar = this.a;
        InneractiveAdRequest inneractiveAdRequest = (cVar == null || (zVar = ((m) cVar).c) == null) ? null : zVar.a;
        com.fyber.inneractive.sdk.response.e eVarC = c();
        IAlog.e("%sgot handleFailedLoading! with: %s", d(), inneractiveInfrastructureError);
        p pVar = this.b;
        if (pVar != null) {
            ((g0) pVar).a(inneractiveAdRequest, eVarC, inneractiveInfrastructureError);
        }
        if (inneractiveInfrastructureError.getFyberMarketplaceAdLoadFailureReason() != k.NATIVE_AD_PARSING_ERROR) {
            a(inneractiveAdRequest, eVarC);
        }
    }

    public void a(boolean z) {
        this.f = true;
        com.fyber.inneractive.sdk.interfaces.c cVar = this.a;
        if (cVar == null || !z) {
            return;
        }
        cVar.cancel();
        z zVar = ((m) this.a).c;
        if (zVar != null) {
            zVar.destroy();
        }
        this.a = null;
    }
}
