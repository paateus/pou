package com.fyber.inneractive.sdk.player.exoplayer2.upstream;

import android.content.Context;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class o implements g {
    public final Context a;
    public final m b;
    public final g c;

    public o(Context context, m mVar, q qVar) {
        this.a = context.getApplicationContext();
        this.b = mVar;
        this.c = qVar;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.upstream.g
    public final h a() {
        return new n(this.a, this.b, this.c.a());
    }
}
