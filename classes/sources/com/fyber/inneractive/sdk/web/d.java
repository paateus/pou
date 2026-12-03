package com.fyber.inneractive.sdk.web;

import com.fyber.inneractive.sdk.util.IAlog;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d implements Runnable {
    public final /* synthetic */ i a;

    public d(v0 v0Var) {
        this.a = v0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i iVar = this.a;
        boolean z = iVar.k;
        f fVar = iVar.l;
        if (z) {
            IAlog.a("No user web action detected for : %s blocking.", fVar);
            i iVar2 = this.a;
            String strC = iVar2.l.c();
            String strA = this.a.l.a();
            w0 w0Var = iVar2.g;
            if (w0Var != null) {
                w0Var.a(strC, strA);
            }
            IAlog.d("AD_AUTO_CLICK_DETECTED", new Object[0]);
            this.a.l.b();
            this.a.i();
        } else {
            IAlog.a("User web action detected for: %s", fVar);
            this.a.l.d();
        }
        this.a.l = null;
    }
}
