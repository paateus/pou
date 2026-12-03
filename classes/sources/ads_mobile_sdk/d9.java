package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.ea4;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d9 extends vz0 implements ea4 {
    private static final d9 DEFAULT_INSTANCE;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    public static final int f = 4;
    private int bitField0_;
    private long createTimeMs_;
    private int status_;
    private String filename_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String checksum_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;

    static {
        d9 d9Var = new d9();
        DEFAULT_INSTANCE = d9Var;
        vz0.a((Class<d9>) d9.class, d9Var);
    }

    public static c2 z() {
        return (c2) DEFAULT_INSTANCE.h();
    }

    @Override // ads_mobile_sdk.vz0
    public final Object a(vz0.d dVar, Object obj, Object obj2) {
        int i = m.a[dVar.ordinal()];
        if (i == 1) {
            return new d9();
        }
        if (i == 2) {
            return new c2();
        }
        if (i == 3) {
            return vz0.a(DEFAULT_INSTANCE, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001\u1208\u0000\u0002\u1002\u0001\u0003\u1208\u0002\u0004\u100c\u0003", new Object[]{"bitField0_", "filename_", "createTimeMs_", "checksum_", "status_"});
        }
        if (i == 4) {
            return DEFAULT_INSTANCE;
        }
        if (i != 5) {
            return null;
        }
        return vz0.b(d9.class);
    }

    public final void b(String str) {
        Objects.requireNonNull(str);
        this.bitField0_ |= 4;
        this.checksum_ = str;
    }

    public final void c(String str) {
        Objects.requireNonNull(str);
        this.bitField0_ |= 1;
        this.filename_ = str;
    }

    public final b9 y() {
        int i = this.status_;
        b9 b9Var = i != 0 ? i != 1 ? i != 2 ? null : b9.READ : b9.AVAILABLE : b9.UNSPECIFIED;
        return b9Var == null ? b9.UNRECOGNIZED : b9Var;
    }

    public final String v() {
        return this.checksum_;
    }

    public final long w() {
        return this.createTimeMs_;
    }

    public final String x() {
        return this.filename_;
    }
}
