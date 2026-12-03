package com.fyber.inneractive.sdk.web;

import com.fyber.inneractive.sdk.util.IAlog;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class r implements com.fyber.inneractive.sdk.util.backpresshandler.e {
    public final /* synthetic */ h0 a;

    public r(h0 h0Var) {
        this.a = h0Var;
    }

    @Override // com.fyber.inneractive.sdk.util.backpresshandler.e
    public final boolean a() {
        h0 h0Var = this.a;
        if (!h0Var.p()) {
            return false;
        }
        IAlog.e("back button pressed while ad is expanded, ad will be collapsed.", new Object[0]);
        h0Var.o();
        return true;
    }
}
