package com.fyber.inneractive.sdk.mraid;

import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.h1;
import com.fyber.inneractive.sdk.web.h0;
import com.fyber.inneractive.sdk.web.w0;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class q extends e {
    public q(LinkedHashMap linkedHashMap, h0 h0Var, h1 h1Var) {
        super(linkedHashMap, h0Var, h1Var);
    }

    @Override // com.fyber.inneractive.sdk.mraid.f
    public final void a() {
        com.fyber.inneractive.sdk.util.e0 e0Var;
        String str = (String) this.b.get("url");
        IAlog.e("IAmraidActionOpen: opening Internal Browser For Url: %s", str);
        h0 h0Var = this.c;
        if (h0Var != null) {
            h1 h1Var = this.d;
            w0 w0Var = h0Var.g;
            if (w0Var != null) {
                e0Var = ((com.fyber.inneractive.sdk.web.a0) w0Var).a(str, h1Var);
            } else {
                com.fyber.inneractive.sdk.util.h0 h0Var2 = com.fyber.inneractive.sdk.util.h0.FAILED;
                Exception exc = new Exception("No webview listener available");
                if (com.fyber.inneractive.sdk.util.o.a(h0Var.b) != null) {
                    com.fyber.inneractive.sdk.util.o.a(h0Var.b).getClass();
                }
                e0Var = new com.fyber.inneractive.sdk.util.e0(h0Var2, exc);
            }
            if (e0Var.a == com.fyber.inneractive.sdk.util.h0.FAILED) {
                h0 h0Var3 = this.c;
                k kVar = k.OPEN;
                Throwable th = e0Var.b;
                h0Var3.a(kVar, th == null ? "unknown error" : th.getMessage());
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.mraid.e
    public final String c() {
        return (String) this.b.get("url");
    }

    @Override // com.fyber.inneractive.sdk.mraid.e
    public final void d() {
        h0 h0Var = this.c;
        if (h0Var != null) {
            h0Var.a(k.OPEN, "No native click was detected in a timely fashion");
        }
    }
}
