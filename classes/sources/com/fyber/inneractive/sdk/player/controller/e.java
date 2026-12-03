package com.fyber.inneractive.sdk.player.controller;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class e implements Runnable {
    public final /* synthetic */ f a;

    public e(f fVar) {
        this.a = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.fyber.inneractive.sdk.player.exoplayer2.g gVar = this.a.s;
        if (gVar != null) {
            gVar.a(gVar.a(), -9223372036854775807L);
            this.a.s.d.f.sendEmptyMessage(5);
            com.fyber.inneractive.sdk.player.exoplayer2.g gVar2 = this.a.s;
            gVar2.d.d();
            gVar2.c.removeCallbacksAndMessages(null);
            this.a.s = null;
        }
    }
}
