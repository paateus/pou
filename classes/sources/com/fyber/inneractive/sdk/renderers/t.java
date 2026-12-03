package com.fyber.inneractive.sdk.renderers;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveAdViewUnitController;
import com.fyber.inneractive.sdk.external.InneractiveAdViewVideoContentController;
import com.fyber.inneractive.sdk.external.InneractiveContentController;
import com.fyber.inneractive.sdk.external.InneractiveNativeVideoContentController;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.external.VideoContentListener;
import com.fyber.inneractive.sdk.flow.v0;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.m0;
import com.fyber.inneractive.sdk.util.n0;
import com.fyber.inneractive.sdk.util.o0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class t extends e implements com.fyber.inneractive.sdk.interfaces.d, InneractiveNativeVideoContentController.Renderer, n0 {
    public FrameLayout l;
    public com.fyber.inneractive.sdk.player.ui.m m;
    public VideoContentListener n;
    public ViewGroup p;
    public i0 q;
    public r t;
    public final q o = new q(this);
    public float r = 0.0f;
    public final Rect s = new Rect();
    public boolean u = false;
    public final s v = new s(this);

    public void I() {
        com.fyber.inneractive.sdk.flow.z zVar = this.b;
        if (zVar != null) {
            v0 v0Var = (v0) zVar;
            if (v0Var.k) {
                return;
            }
            v0Var.k = true;
            E();
        }
    }

    public void a(ViewGroup viewGroup) {
        com.fyber.inneractive.sdk.flow.z zVar;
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
        this.u = false;
        this.l = new FrameLayout(viewGroup.getContext());
        com.fyber.inneractive.sdk.flow.z zVar2 = this.b;
        com.fyber.inneractive.sdk.player.t tVar = zVar2 != null ? ((v0) zVar2).j : null;
        Context context = viewGroup.getContext();
        i0 i0VarA = a(tVar);
        this.q = i0VarA;
        if (i0VarA == null || (zVar = this.b) == null) {
            return;
        }
        this.m = i0VarA.a(context, ((v0) zVar).c);
        this.k = (com.fyber.inneractive.sdk.player.controller.s) this.q.a(this.a, (v0) this.b);
        ViewGroup viewGroup2 = this.p;
        if (viewGroup2 != null) {
            viewGroup2.addView(this.l, new ViewGroup.LayoutParams(-1, -2));
            this.p.setLayoutTransition(null);
        }
        this.l.addView((View) this.m, new FrameLayout.LayoutParams(-2, -2, 17));
        com.fyber.inneractive.sdk.player.controller.s sVar = (com.fyber.inneractive.sdk.player.controller.s) this.k;
        s sVar2 = this.v;
        sVar.getClass();
        sVar.g = sVar2;
        com.fyber.inneractive.sdk.player.controller.s sVar3 = (com.fyber.inneractive.sdk.player.controller.s) this.k;
        this.q.b();
        sVar3.b(false);
        this.q.a(this.o);
        ViewGroup viewGroup3 = this.p;
        if (viewGroup3 != null) {
            o0 o0Var = m0.a;
            o0Var.getClass();
            o0Var.a(viewGroup3.getContext(), viewGroup3, this);
        }
    }

    @Override // com.fyber.inneractive.sdk.interfaces.d
    public final boolean b(View view) {
        return view != null && view.equals(this.p);
    }

    @Override // com.fyber.inneractive.sdk.interfaces.d
    public final int d() {
        return 0;
    }

    @Override // com.fyber.inneractive.sdk.flow.d0, com.fyber.inneractive.sdk.external.InneractiveAdRenderer
    public void destroy() {
        this.n = null;
        s();
        super.destroy();
    }

    @Override // com.fyber.inneractive.sdk.interfaces.d
    public final void l() {
        com.fyber.inneractive.sdk.ui.controller.b bVar = this.k;
        if (bVar != null) {
            ((com.fyber.inneractive.sdk.player.controller.s) bVar).b(false);
        }
    }

    @Override // com.fyber.inneractive.sdk.interfaces.d
    public final int n() {
        return 0;
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveNativeVideoContentController.Renderer
    public final void pauseVideo() {
        com.fyber.inneractive.sdk.ui.controller.b bVar = this.k;
        if (bVar != null) {
            ((com.fyber.inneractive.sdk.player.controller.s) bVar).z();
        }
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveNativeVideoContentController.Renderer
    public final void playVideo() {
        com.fyber.inneractive.sdk.ui.controller.b bVar = this.k;
        if (bVar != null) {
            ((com.fyber.inneractive.sdk.player.controller.s) bVar).c(0);
        }
    }

    @Override // com.fyber.inneractive.sdk.interfaces.d
    public final void q() {
        com.fyber.inneractive.sdk.player.controller.q qVar;
        com.fyber.inneractive.sdk.ui.controller.b bVar = this.k;
        if (bVar != null) {
            com.fyber.inneractive.sdk.player.controller.s sVar = (com.fyber.inneractive.sdk.player.controller.s) bVar;
            IAlog.a("%sfullscreenExited called", IAlog.a(sVar));
            sVar.E = false;
            sVar.h(sVar.D);
            com.fyber.inneractive.sdk.player.f fVar = sVar.a;
            if (fVar == null || (qVar = fVar.a) == null) {
                return;
            }
            sVar.a(qVar.e);
            sVar.a(sVar.a.a.b());
        }
    }

    @Override // com.fyber.inneractive.sdk.interfaces.d
    public final void s() {
        ViewGroup viewGroup;
        r rVar = this.t;
        if (rVar != null && (viewGroup = this.p) != null) {
            viewGroup.removeCallbacks(rVar);
            this.t = null;
        }
        m0.a.a(this.p);
        IAlog.a("%sunbind called. root is %s", IAlog.a(this), this.p);
        if (this.k != null) {
            IAlog.a("%sdestroying video ui controller", IAlog.a(this));
            com.fyber.inneractive.sdk.player.controller.s sVar = (com.fyber.inneractive.sdk.player.controller.s) this.k;
            sVar.getClass();
            sVar.g = null;
            ((com.fyber.inneractive.sdk.player.controller.s) this.k).destroy();
            this.k = null;
        }
        if (this.m != null) {
            ViewGroup viewGroup2 = this.p;
            if (viewGroup2 != null) {
                viewGroup2.setLayoutTransition(null);
                this.p.removeView(this.l);
            }
            this.m.destroy();
            this.m = null;
        }
        this.l = null;
        this.q = null;
        this.p = null;
    }

    @Override // com.fyber.inneractive.sdk.flow.d0
    public final Context w() {
        return c((View) this.p);
    }

    @Override // com.fyber.inneractive.sdk.flow.d0
    public View x() {
        return this.l;
    }

    @Override // com.fyber.inneractive.sdk.interfaces.d
    public final void p() {
    }

    public boolean a(com.fyber.inneractive.sdk.flow.z zVar) {
        return zVar instanceof v0;
    }

    @Override // com.fyber.inneractive.sdk.interfaces.d
    public final void a(int i) {
    }

    public boolean a(InneractiveUnitController inneractiveUnitController) {
        return inneractiveUnitController instanceof InneractiveAdViewUnitController;
    }

    public VideoContentListener a(InneractiveContentController inneractiveContentController) {
        if (inneractiveContentController instanceof InneractiveAdViewVideoContentController) {
            return (VideoContentListener) ((InneractiveAdViewVideoContentController) inneractiveContentController).getEventsListener();
        }
        IAlog.f("%sContent controller expected to be InneractiveFullscreenVideoContentController and is %s", IAlog.a(this), inneractiveContentController != null ? inneractiveContentController.getClass().getSimpleName() : "null");
        return null;
    }

    @Override // com.fyber.inneractive.sdk.util.n0
    public final void a(float f, Rect rect) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        if (this.r == f && this.s.equals(rect)) {
            return;
        }
        this.r = f;
        this.s.set(rect);
        com.fyber.inneractive.sdk.ui.controller.b bVar = this.k;
        if (bVar != null) {
            ((com.fyber.inneractive.sdk.player.controller.s) bVar).D = false;
            ((com.fyber.inneractive.sdk.player.ui.e) this.m).f();
            ((com.fyber.inneractive.sdk.player.controller.s) this.k).a(f);
        }
        r rVar = this.t;
        if (f <= 0.0f) {
            if (rVar == null || (viewGroup = this.p) == null) {
                return;
            }
            viewGroup.removeCallbacks(rVar);
            this.t = null;
            return;
        }
        if (rVar != null && (viewGroup2 = this.p) != null) {
            viewGroup2.removeCallbacks(rVar);
            this.t = null;
        }
        r rVar2 = new r(this);
        this.t = rVar2;
        ViewGroup viewGroup3 = this.p;
        if (viewGroup3 != null) {
            viewGroup3.postDelayed(rVar2, 100L);
        }
    }

    public i0 a(com.fyber.inneractive.sdk.player.t tVar) {
        if (tVar == null || tVar.f == null) {
            return null;
        }
        return new a(tVar);
    }
}
