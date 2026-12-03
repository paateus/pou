package com.vungle.ads.internal.downloader;

import defpackage.lm0;
import defpackage.nn0;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final /* synthetic */ class p extends nn0 implements lm0 {
    public p(Object obj) {
        super(0, obj, t.class, "getOrCreateDownloader", "getOrCreateDownloader()Lcom/vungle/ads/internal/downloader/AssetDownloader;", 0);
    }

    @Override // defpackage.lm0
    public final Object invoke() {
        i iVar;
        t tVar = (t) this.receiver;
        i iVar2 = tVar.g;
        if (iVar2 != null) {
            return iVar2;
        }
        ReentrantLock reentrantLock = tVar.c;
        reentrantLock.lock();
        try {
            if (tVar.e) {
                iVar = null;
            } else {
                i iVar3 = tVar.g;
                if (iVar3 == null) {
                    iVar3 = new i(((com.vungle.ads.internal.executor.d) tVar.a).f, tVar.b);
                    tVar.g = iVar3;
                }
                iVar = iVar3;
            }
            return iVar;
        } finally {
            reentrantLock.unlock();
        }
    }
}
