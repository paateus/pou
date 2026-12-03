package com.fyber.inneractive.sdk.renderers;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveContentController;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.external.MediaView;
import com.fyber.inneractive.sdk.external.NativeAdContent;
import com.fyber.inneractive.sdk.external.NativeAdUnitController;
import com.fyber.inneractive.sdk.external.NativeAdVideoContentController;
import com.fyber.inneractive.sdk.external.VideoContentListener;
import com.fyber.inneractive.sdk.flow.v0;
import com.fyber.inneractive.sdk.flow.y0;
import com.fyber.inneractive.sdk.player.enums.VideoClickOrigin;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.h1;
import com.fyber.inneractive.sdk.util.m0;
import com.fyber.inneractive.sdk.util.o0;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class h0 extends t implements b0 {
    public com.fyber.inneractive.sdk.flow.nativead.trackers.a w;
    public WeakReference x;

    static {
        IAlog.a(h0.class);
    }

    @Override // com.fyber.inneractive.sdk.flow.d0
    public final boolean C() {
        return false;
    }

    @Override // com.fyber.inneractive.sdk.flow.d0
    public final boolean D() {
        return true;
    }

    @Override // com.fyber.inneractive.sdk.renderers.t
    public final void I() {
        com.fyber.inneractive.sdk.flow.z zVar;
        com.fyber.inneractive.sdk.player.n nVar;
        InneractiveAdSpot inneractiveAdSpot = this.a;
        if (inneractiveAdSpot == null || inneractiveAdSpot.getAdContent() == null || (zVar = this.b) == null || ((v0) zVar).k) {
            return;
        }
        IAlog.a("%sTracking impression", IAlog.a(this));
        com.fyber.inneractive.sdk.flow.nativead.trackers.a aVar = new com.fyber.inneractive.sdk.flow.nativead.trackers.a((y0) this.a.getAdContent());
        this.w = aVar;
        aVar.a(this);
        i0 i0Var = this.q;
        if (i0Var != null && (nVar = i0Var.c) != null) {
            if (nVar.x.compareAndSet(false, true)) {
                nVar.a(nVar.q, VideoClickOrigin.InvalidOrigin, com.fyber.inneractive.sdk.model.vast.x.EVENT_IMPRESSION, com.fyber.inneractive.sdk.model.vast.x.EVENT_START);
            } else {
                IAlog.a("%sreportPlayStartEvents called, but start events was already reported", IAlog.a(nVar));
            }
        }
        super.I();
    }

    @Override // com.fyber.inneractive.sdk.renderers.t, com.fyber.inneractive.sdk.interfaces.d
    public final void a(ViewGroup viewGroup) {
        com.fyber.inneractive.sdk.player.ui.u uVar;
        com.fyber.inneractive.sdk.player.n nVar;
        InneractiveAdSpot inneractiveAdSpot = this.a;
        if (inneractiveAdSpot == null) {
            IAlog.f("%sYou must set the spot to render before calling renderAd", IAlog.a(this));
            return;
        }
        this.p = viewGroup;
        InneractiveUnitController selectedUnitController = inneractiveAdSpot.getSelectedUnitController();
        if (a(selectedUnitController)) {
            this.n = a(selectedUnitController.getSelectedContentController());
        } else {
            IAlog.f("%sWrong type of unit controller found. Expecting InneractiveAdViewUnitController", IAlog.a(this));
        }
        com.fyber.inneractive.sdk.flow.z zVar = this.b;
        Float fValueOf = null;
        com.fyber.inneractive.sdk.player.t tVar = zVar != null ? ((v0) zVar).j : null;
        Context context = viewGroup.getContext();
        i0 i0VarA = a(tVar);
        this.q = i0VarA;
        if (i0VarA == null) {
            IAlog.f("%s : can't render - video renderer is missing", IAlog.a(this));
            return;
        }
        com.fyber.inneractive.sdk.player.ui.m mVarA = i0VarA.a(context, ((v0) this.b).c);
        this.m = mVarA;
        if (mVarA instanceof com.fyber.inneractive.sdk.player.ui.u) {
            uVar = (com.fyber.inneractive.sdk.player.ui.u) mVarA;
            uVar.getViewTreeObserver().addOnWindowFocusChangeListener(this);
        } else {
            uVar = null;
        }
        this.x = new WeakReference(uVar);
        this.k = (com.fyber.inneractive.sdk.player.controller.s) this.q.a(this.a, (v0) this.b);
        viewGroup.addView((View) this.m, new ViewGroup.LayoutParams(-1, -1));
        com.fyber.inneractive.sdk.player.controller.s sVar = (com.fyber.inneractive.sdk.player.controller.s) this.k;
        s sVar2 = this.v;
        sVar.getClass();
        sVar.g = sVar2;
        com.fyber.inneractive.sdk.player.controller.s sVar3 = (com.fyber.inneractive.sdk.player.controller.s) this.k;
        this.q.b();
        sVar3.b(false);
        this.q.a(this.o);
        InneractiveAdSpot inneractiveAdSpot2 = this.a;
        if (inneractiveAdSpot2 != null && (inneractiveAdSpot2.getAdContent() instanceof y0)) {
            y0 y0Var = (y0) this.a.getAdContent();
            i0 i0Var = this.q;
            com.fyber.inneractive.sdk.player.controller.q qVar = (i0Var == null || (nVar = i0Var.c) == null) ? null : nVar.a;
            if (qVar != null && qVar.e() > 0 && qVar.f() > 0) {
                fValueOf = Float.valueOf(qVar.f() / qVar.e());
            }
            y0Var.q = fValueOf;
        }
        o0 o0Var = m0.a;
        ViewGroup viewGroup2 = this.p;
        o0Var.getClass();
        o0Var.a(viewGroup2.getContext(), viewGroup2, this);
    }

    @Override // com.fyber.inneractive.sdk.renderers.b0
    public final void b(ViewGroup viewGroup) {
        com.fyber.inneractive.sdk.player.ui.m mVar;
        a(viewGroup);
        ImageView imageViewC = c(viewGroup);
        if (imageViewC == null || (mVar = this.m) == null) {
            return;
        }
        ((com.fyber.inneractive.sdk.player.ui.e) mVar).setWatermarkView(imageViewC);
    }

    @Override // com.fyber.inneractive.sdk.renderers.t, com.fyber.inneractive.sdk.flow.d0, com.fyber.inneractive.sdk.external.InneractiveAdRenderer
    public final void destroy() {
        com.fyber.inneractive.sdk.flow.nativead.trackers.a aVar = this.w;
        if (aVar != null) {
            aVar.a();
            this.w = null;
        }
        WeakReference weakReference = this.x;
        com.fyber.inneractive.sdk.player.ui.u uVar = weakReference != null ? (com.fyber.inneractive.sdk.player.ui.u) weakReference.get() : null;
        if (uVar != null) {
            uVar.getViewTreeObserver().removeOnWindowFocusChangeListener(this);
        }
        m0.a.a(this.p);
        super.destroy();
    }

    @Override // com.fyber.inneractive.sdk.flow.d0, com.fyber.inneractive.sdk.external.InneractiveAdRenderer
    public final void initialize(InneractiveAdSpot inneractiveAdSpot) {
        super.initialize(inneractiveAdSpot);
        if (inneractiveAdSpot.getAdContent() instanceof y0) {
            this.b = ((y0) inneractiveAdSpot.getAdContent()).t;
        }
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        m0.a.b(c((View) this.p).getApplicationContext());
        WeakReference weakReference = this.x;
        com.fyber.inneractive.sdk.player.ui.u uVar = weakReference != null ? (com.fyber.inneractive.sdk.player.ui.u) weakReference.get() : null;
        if (uVar != null) {
            com.fyber.inneractive.sdk.util.r.b.postDelayed(new com.fyber.inneractive.sdk.player.ui.d(uVar, z), 500L);
        }
    }

    @Override // com.fyber.inneractive.sdk.renderers.t, com.fyber.inneractive.sdk.flow.d0
    public final View x() {
        InneractiveAdSpot inneractiveAdSpot = this.a;
        MediaView mediaView = (inneractiveAdSpot == null || !(inneractiveAdSpot.getAdContent() instanceof y0)) ? null : ((y0) this.a.getAdContent()).o;
        return mediaView != null ? mediaView : this.p;
    }

    @Override // com.fyber.inneractive.sdk.flow.nativead.trackers.c
    public final void b() {
        com.fyber.inneractive.sdk.flow.nativead.trackers.a aVar = this.w;
        if (aVar != null) {
            aVar.a();
            this.w = null;
        }
    }

    @Override // com.fyber.inneractive.sdk.renderers.t, com.fyber.inneractive.sdk.interfaces.d
    public final boolean a(com.fyber.inneractive.sdk.flow.z zVar) {
        return zVar instanceof NativeAdContent;
    }

    @Override // com.fyber.inneractive.sdk.renderers.t
    public final boolean a(InneractiveUnitController inneractiveUnitController) {
        return inneractiveUnitController instanceof NativeAdUnitController;
    }

    @Override // com.fyber.inneractive.sdk.renderers.t
    public final VideoContentListener a(InneractiveContentController inneractiveContentController) {
        if (!(inneractiveContentController instanceof NativeAdVideoContentController)) {
            IAlog.f("%s: Content controller expected to be NativeAdVideoContentController but it: %s", IAlog.a(this), inneractiveContentController);
            return null;
        }
        return (VideoContentListener) ((NativeAdVideoContentController) inneractiveContentController).getEventsListener();
    }

    @Override // com.fyber.inneractive.sdk.renderers.t
    public final i0 a(com.fyber.inneractive.sdk.player.t tVar) {
        if (tVar != null) {
            return new c0(tVar);
        }
        return null;
    }

    @Override // com.fyber.inneractive.sdk.flow.nativead.k
    public final void a(String str, boolean z, com.fyber.inneractive.sdk.util.g gVar, com.fyber.inneractive.sdk.click.o oVar) {
        com.fyber.inneractive.sdk.flow.z zVar;
        InneractiveAdSpot inneractiveAdSpot = this.a;
        if (inneractiveAdSpot != null && inneractiveAdSpot.getAdContent() != null && (zVar = this.b) != null && !((v0) zVar).k) {
            com.fyber.inneractive.sdk.ui.controller.b bVar = this.k;
            if (bVar instanceof com.fyber.inneractive.sdk.player.controller.c0) {
                ((com.fyber.inneractive.sdk.player.controller.c0) bVar).F.set(true);
            }
            com.fyber.inneractive.sdk.util.r.b.post(new g0(this));
        }
        com.fyber.inneractive.sdk.util.r.b.post(new com.fyber.inneractive.sdk.flow.a0(this, c((View) this.p), str, new h1(), gVar, z, oVar));
    }
}
