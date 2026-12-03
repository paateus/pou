package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import ads_mobile_sdk.yh1;
import defpackage.ea4;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class j9 extends vz0 implements ea4 {
    private static final j9 DEFAULT_INSTANCE;
    public static final int c = 1;
    public static final int d = 2;
    private int bitField0_;
    private long lastAccessTimeMs_;
    private yh1.f responses_ = vz0.k();

    static {
        j9 j9Var = new j9();
        DEFAULT_INSTANCE = j9Var;
        vz0.a((Class<j9>) j9.class, j9Var);
    }

    @Override // ads_mobile_sdk.vz0
    public final Object a(vz0.d dVar, Object obj, Object obj2) {
        int i = h8.a[dVar.ordinal()];
        if (i == 1) {
            return new j9();
        }
        if (i == 2) {
            return new x9();
        }
        if (i == 3) {
            return vz0.a(DEFAULT_INSTANCE, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002\u1002\u0000", new Object[]{"bitField0_", "responses_", d9.class, "lastAccessTimeMs_"});
        }
        if (i == 4) {
            return DEFAULT_INSTANCE;
        }
        if (i != 5) {
            return null;
        }
        return vz0.b(j9.class);
    }

    public final int x() {
        return this.responses_.size();
    }

    public static j9 v() {
        return DEFAULT_INSTANCE;
    }

    public final long w() {
        return this.lastAccessTimeMs_;
    }

    public final List y() {
        return this.responses_;
    }

    public final void a(int i, d9 d9Var) {
        Objects.requireNonNull(d9Var);
        yh1.f fVar = this.responses_;
        if (!fVar.b()) {
            this.responses_ = vz0.a(fVar);
        }
        this.responses_.set(i, d9Var);
    }

    public final void a(d9 d9Var) {
        Objects.requireNonNull(d9Var);
        yh1.f fVar = this.responses_;
        if (!fVar.b()) {
            this.responses_ = vz0.a(fVar);
        }
        this.responses_.add(d9Var);
    }
}
