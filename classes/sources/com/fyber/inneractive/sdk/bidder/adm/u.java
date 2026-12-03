package com.fyber.inneractive.sdk.bidder.adm;

import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.flow.e0;
import org.json.JSONException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class u implements Runnable {
    public final /* synthetic */ e0 a;
    public final /* synthetic */ Exception b;

    public u(e0 e0Var, Exception exc) {
        this.a = e0Var;
        this.b = exc;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        e0 e0Var = this.a;
        if (e0Var != null) {
            e0Var.a(this.b, InneractiveErrorCode.INVALID_INPUT, new com.fyber.inneractive.sdk.response.e[0]);
        }
    }
}
