package com.fyber.inneractive.sdk.web;

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class s0 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ v0 a;

    public s0(v0 v0Var) {
        this.a = v0Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        m mVar;
        m mVar2 = this.a.b;
        if (mVar2 == null) {
            return false;
        }
        mVar2.getViewTreeObserver().removeOnPreDrawListener(this);
        this.a.k();
        v0 v0Var = this.a;
        v0Var.a(new com.fyber.inneractive.sdk.mraid.b0(v0Var.G));
        v0 v0Var2 = this.a;
        if (v0Var2.G == b0.INTERSTITIAL && (mVar = v0Var2.b) != null) {
            mVar.a("if (window.showInterstitial) { showInterstitial(); }");
        }
        this.a.j();
        v0 v0Var3 = this.a;
        v0Var3.a(com.fyber.inneractive.sdk.util.o.a(v0Var3.b), true);
        this.a.n();
        com.fyber.inneractive.sdk.util.r.b.postDelayed(this.a.L, 250L);
        return false;
    }
}
