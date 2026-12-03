package com.fyber.inneractive.sdk.web;

import android.media.MediaScannerConnection;
import android.text.TextUtils;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class v implements com.fyber.inneractive.sdk.network.f0 {
    public final /* synthetic */ h0 a;

    public v(h0 h0Var) {
        this.a = h0Var;
    }

    @Override // com.fyber.inneractive.sdk.network.f0
    public final void a(Object obj, Exception exc, boolean z) {
        String str = (String) obj;
        if (exc != null || TextUtils.isEmpty(str)) {
            com.fyber.inneractive.sdk.util.r.b.post(new u(this));
            return;
        }
        h0 h0Var = this.a;
        if (com.fyber.inneractive.sdk.util.o.a(h0Var.b) != null) {
            z zVar = new z(str);
            MediaScannerConnection mediaScannerConnection = new MediaScannerConnection(com.fyber.inneractive.sdk.util.o.a(h0Var.b).getApplicationContext(), zVar);
            zVar.b = mediaScannerConnection;
            mediaScannerConnection.connect();
        }
    }
}
