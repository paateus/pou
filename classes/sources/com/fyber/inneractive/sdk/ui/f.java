package com.fyber.inneractive.sdk.ui;

import com.fyber.inneractive.sdk.web.m;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class f implements Runnable {
    public final /* synthetic */ IAmraidWebViewController a;

    public f(IAmraidWebViewController iAmraidWebViewController) {
        this.a = iAmraidWebViewController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m mVar = this.a.b;
        if (mVar != null) {
            try {
                mVar.invalidate();
            } catch (Throwable unused) {
            }
        }
    }
}
