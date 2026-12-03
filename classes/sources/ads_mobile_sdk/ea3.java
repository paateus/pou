package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import ads_mobile_sdk.yh1;
import defpackage.ea4;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ea3 extends vz0 implements ea4 {
    private static final ea3 DEFAULT_INSTANCE;
    public static final int c = 1;
    private yh1.f evictions_ = vz0.k();

    static {
        ea3 ea3Var = new ea3();
        DEFAULT_INSTANCE = ea3Var;
        vz0.a((Class<ea3>) ea3.class, ea3Var);
    }

    public static x4 v() {
        return (x4) DEFAULT_INSTANCE.h();
    }

    @Override // ads_mobile_sdk.vz0
    public final Object a(vz0.d dVar, Object obj, Object obj2) {
        int i = d2.a[dVar.ordinal()];
        if (i == 1) {
            return new ea3();
        }
        if (i == 2) {
            return new x4();
        }
        if (i == 3) {
            return vz0.a(DEFAULT_INSTANCE, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"evictions_", ba3.class});
        }
        if (i == 4) {
            return DEFAULT_INSTANCE;
        }
        if (i != 5) {
            return null;
        }
        return vz0.b(ea3.class);
    }

    public final void a(ba3 ba3Var) {
        Objects.requireNonNull(ba3Var);
        yh1.f fVar = this.evictions_;
        if (!fVar.b()) {
            this.evictions_ = vz0.a(fVar);
        }
        this.evictions_.add(ba3Var);
    }
}
