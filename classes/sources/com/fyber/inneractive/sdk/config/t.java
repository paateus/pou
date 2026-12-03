package com.fyber.inneractive.sdk.config;

import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class t implements Runnable {
    public final /* synthetic */ v a;

    public t(v vVar) {
        this.a = vVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v vVar = this.a;
        Iterator it = vVar.c.iterator();
        while (it.hasNext()) {
            ((u) it.next()).onGlobalConfigChanged(vVar, vVar.b);
        }
    }
}
