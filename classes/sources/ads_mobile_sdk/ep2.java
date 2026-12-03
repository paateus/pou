package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import ads_mobile_sdk.yh1;
import defpackage.ea4;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ep2 extends vz0 implements ea4 {
    private static final ep2 DEFAULT_INSTANCE;
    public static final int c = 1;
    public static final int d = 2;
    private yh1.f androidLifecycleEvents_ = vz0.k();
    private long clickTimestampMs_;

    static {
        ep2 ep2Var = new ep2();
        DEFAULT_INSTANCE = ep2Var;
        vz0.a((Class<ep2>) ep2.class, ep2Var);
    }

    public static c5 v() {
        return (c5) DEFAULT_INSTANCE.h();
    }

    @Override // ads_mobile_sdk.vz0
    public final Object a(vz0.d dVar, Object obj, Object obj2) {
        int i = o4.a[dVar.ordinal()];
        if (i == 1) {
            return new ep2();
        }
        if (i == 2) {
            return new c5();
        }
        if (i == 3) {
            return vz0.a(DEFAULT_INSTANCE, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\u0002", new Object[]{"androidLifecycleEvents_", li.class, "clickTimestampMs_"});
        }
        if (i == 4) {
            return DEFAULT_INSTANCE;
        }
        if (i != 5) {
            return null;
        }
        return vz0.b(ep2.class);
    }

    public final void a(li liVar) {
        Objects.requireNonNull(liVar);
        yh1.f fVar = this.androidLifecycleEvents_;
        if (!fVar.b()) {
            this.androidLifecycleEvents_ = vz0.a(fVar);
        }
        this.androidLifecycleEvents_.add(liVar);
    }
}
