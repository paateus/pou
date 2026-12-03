package com.fyber.inneractive.sdk.player.exoplayer2.extractor.ogg;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class l {
    public f a;
    public com.fyber.inneractive.sdk.player.exoplayer2.extractor.r b;
    public com.fyber.inneractive.sdk.player.exoplayer2.extractor.j c;
    public h d;
    public long e;
    public long f;
    public long g;
    public int h;
    public int i;
    public j j;
    public long k;
    public boolean l;
    public boolean m;

    public abstract long a(com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar);

    public void a(boolean z) {
        if (z) {
            this.j = new j();
            this.f = 0L;
            this.h = 0;
        } else {
            this.h = 1;
        }
        this.e = -1L;
        this.g = 0L;
    }

    public abstract boolean a(com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar, long j, j jVar);

    public void a(long j) {
        this.g = j;
    }
}
