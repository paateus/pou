package com.fyber.inneractive.sdk.web;

import com.fyber.inneractive.sdk.util.h1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class h implements f {
    public final String a;
    public final h1 b;
    public final /* synthetic */ i c;

    public h(i iVar, String str, h1 h1Var) {
        this.c = iVar;
        this.b = h1Var;
        this.a = str;
    }

    @Override // com.fyber.inneractive.sdk.web.f
    public final String a() {
        return null;
    }

    @Override // com.fyber.inneractive.sdk.web.f
    public final String c() {
        return "open";
    }

    @Override // com.fyber.inneractive.sdk.web.f
    public final void d() {
        i iVar = this.c;
        String str = this.a;
        h1 h1Var = this.b;
        w0 w0Var = iVar.g;
        if (w0Var != null) {
            com.fyber.inneractive.sdk.util.h0 h0Var = w0Var.a(str, h1Var).a;
        }
    }

    public final String toString() {
        return "action: open url: " + this.a;
    }

    @Override // com.fyber.inneractive.sdk.web.f
    public final void b() {
    }
}
