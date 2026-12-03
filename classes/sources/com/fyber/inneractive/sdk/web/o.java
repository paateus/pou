package com.fyber.inneractive.sdk.web;

import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class o implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ h0 a;

    public o(h0 h0Var) {
        this.a = h0Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        m mVar = this.a.b;
        if (mVar == null) {
            return false;
        }
        mVar.getViewTreeObserver().removeOnPreDrawListener(this);
        h0 h0Var = this.a;
        h0Var.a(h0Var.b.getContext(), true);
        return false;
    }
}
