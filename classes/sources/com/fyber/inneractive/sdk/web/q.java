package com.fyber.inneractive.sdk.web;

import com.fyber.inneractive.sdk.util.IAlog;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class q implements Runnable {
    public final /* synthetic */ h0 a;

    public q(h0 h0Var) {
        this.a = h0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            h0 h0Var = this.a;
            if (h0Var.V != null) {
                IAlog.a("%sunregistering orientation broadcast receiver", IAlog.a(h0Var));
                this.a.V.a();
            }
        } catch (IllegalArgumentException e) {
            if (e.getMessage() != null && !e.getMessage().contains("Receiver not registered")) {
                throw e;
            }
        }
        this.a.V = null;
    }
}
