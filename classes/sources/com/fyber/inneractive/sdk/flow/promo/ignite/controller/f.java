package com.fyber.inneractive.sdk.flow.promo.ignite.controller;

import com.fyber.inneractive.sdk.ignite.o;
import com.fyber.inneractive.sdk.util.IAlog;
import org.json.JSONException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class f implements Runnable {
    public final /* synthetic */ m a;

    public f(m mVar) {
        this.a = mVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        m mVar = this.a;
        if (!mVar.v.get() || mVar.u.get()) {
            return;
        }
        IAlog.a("%s : install stalled - no progress for %d msec", m.I, 20000L);
        mVar.a(mVar.m, o.INSTALL_STALLED.a(), (String) null);
    }
}
