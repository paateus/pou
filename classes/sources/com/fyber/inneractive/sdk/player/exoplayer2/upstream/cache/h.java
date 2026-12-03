package com.fyber.inneractive.sdk.player.exoplayer2.upstream.cache;

import java.util.TreeSet;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class h {
    public final int a;
    public final String b;
    public final TreeSet c = new TreeSet();
    public long d;

    public h(int i, String str, long j) {
        this.a = i;
        this.b = str;
        this.d = j;
    }

    public final m a(long j) {
        m mVar = new m(this.b, j, -1L, -9223372036854775807L, null);
        m mVar2 = (m) this.c.floor(mVar);
        if (mVar2 != null && mVar2.b + mVar2.c > j) {
            return mVar2;
        }
        m mVar3 = (m) this.c.ceiling(mVar);
        String str = this.b;
        return mVar3 == null ? new m(str, j, -1L, -9223372036854775807L, null) : new m(str, j, mVar3.b - j, -9223372036854775807L, null);
    }
}
