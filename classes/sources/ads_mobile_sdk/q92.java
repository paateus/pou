package ads_mobile_sdk;

import android.net.Network;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class q92 extends t71 implements lm0 {
    public final /* synthetic */ long a;
    public final /* synthetic */ Network b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q92(long j, Network network) {
        super(0);
        this.a = j;
        this.b = network;
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String invoke() {
        return "Network available at " + s80.U(this.a) + ": " + this.b;
    }
}
