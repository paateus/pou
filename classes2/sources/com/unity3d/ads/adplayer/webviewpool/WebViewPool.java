package com.unity3d.ads.adplayer.webviewpool;

import defpackage.r10;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public interface WebViewPool {
    Object acquireForShow(r10 r10Var);

    Object acquireFreshEntry(r10 r10Var);

    Object enqueueRecycled(PoolEntry poolEntry, r10 r10Var);

    Object initialize(int i, r10 r10Var);

    Object release(PoolEntry poolEntry, r10 r10Var);

    Object resetEntry(PoolEntry poolEntry, r10 r10Var);
}
