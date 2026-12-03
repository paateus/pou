package com.fyber.inneractive.sdk.player.cache;

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a implements Callable {
    public final /* synthetic */ g a;

    public a(g gVar) {
        this.a = gVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        synchronized (this.a) {
            try {
                g gVar = this.a;
                if (gVar.i == null) {
                    return null;
                }
                gVar.d();
                g gVar2 = this.a;
                int i = gVar2.k;
                if (i >= 2000 && i >= gVar2.j.size()) {
                    this.a.c();
                    this.a.k = 0;
                }
                return null;
            } finally {
            }
        }
    }
}
