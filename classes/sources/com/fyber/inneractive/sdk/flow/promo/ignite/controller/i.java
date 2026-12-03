package com.fyber.inneractive.sdk.flow.promo.ignite.controller;

import com.fyber.inneractive.sdk.util.IAlog;
import defpackage.rd3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class i implements rd3 {
    public final /* synthetic */ String a = null;
    public final /* synthetic */ m b;

    public i(m mVar) {
        this.b = mVar;
    }

    @Override // defpackage.rd3
    public final void a() {
        IAlog.a("%s: onCancelError: onReconnectSuccess", m.I);
        this.b.a(false, this.a);
    }

    @Override // defpackage.rd3
    public final void a(String str) {
        IAlog.a("%s: onCancelError: onReconnectFailed: error: %s", m.I, str);
    }
}
