package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.ea4;
import java.io.InputStream;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class og1 extends vz0 implements ea4 {
    private static final og1 DEFAULT_INSTANCE;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    public static final int f = 4;
    public static final int g = 5;
    public static final int h = 6;
    public static final int i = 7;
    public static final int j = 8;
    public static final int k = 9;
    private int gesture_;
    private boolean isGloballyAllowlisted_;
    private boolean isLinkedDevice_;
    private boolean isTestMode_;
    private long networkExtrasExpirationSecs_;
    private String networkExtras_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String deviceIdForDebugging_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String debugAdUnitId_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String uiStorage_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;

    static {
        og1 og1Var = new og1();
        DEFAULT_INSTANCE = og1Var;
        vz0.a((Class<og1>) og1.class, og1Var);
    }

    public static ag F() {
        return (ag) DEFAULT_INSTANCE.h();
    }

    public final boolean A() {
        return this.isLinkedDevice_;
    }

    public final boolean B() {
        return this.isTestMode_;
    }

    public final String C() {
        return this.networkExtras_;
    }

    public final long D() {
        return this.networkExtrasExpirationSecs_;
    }

    public final String E() {
        return this.uiStorage_;
    }

    @Override // ads_mobile_sdk.vz0
    public final Object a(vz0.d dVar, Object obj, Object obj2) {
        int i2 = je.a[dVar.ordinal()];
        if (i2 == 1) {
            return new og1();
        }
        if (i2 == 2) {
            return new ag();
        }
        if (i2 == 3) {
            return vz0.a(DEFAULT_INSTANCE, "\u0004\t\u0000\u0000\u0001\t\t\u0000\u0000\u0000\u0001\u0007\u0002\u0007\u0003\f\u0004\u0208\u0005\u0002\u0006\u0208\u0007\u0208\b\u0208\t\u0007", new Object[]{"isTestMode_", "isLinkedDevice_", "gesture_", "networkExtras_", "networkExtrasExpirationSecs_", "deviceIdForDebugging_", "debugAdUnitId_", "uiStorage_", "isGloballyAllowlisted_"});
        }
        if (i2 == 4) {
            return DEFAULT_INSTANCE;
        }
        if (i2 != 5) {
            return null;
        }
        return vz0.b(og1.class);
    }

    public final void b(String str) {
        Objects.requireNonNull(str);
        this.debugAdUnitId_ = str;
    }

    public final void c(String str) {
        Objects.requireNonNull(str);
        this.deviceIdForDebugging_ = str;
    }

    public final void d(String str) {
        Objects.requireNonNull(str);
        this.networkExtras_ = str;
    }

    public final void e(String str) {
        Objects.requireNonNull(str);
        this.uiStorage_ = str;
    }

    public final vd1 y() {
        int i2 = this.gesture_;
        vd1 vd1Var = i2 != 0 ? i2 != 1 ? i2 != 2 ? null : vd1.FLICK : vd1.SHAKE : vd1.NONE;
        return vd1Var == null ? vd1.UNRECOGNIZED : vd1Var;
    }

    public static og1 w() {
        return DEFAULT_INSTANCE;
    }

    public final String v() {
        return this.debugAdUnitId_;
    }

    public final String x() {
        return this.deviceIdForDebugging_;
    }

    public final boolean z() {
        return this.isGloballyAllowlisted_;
    }

    public static og1 a(InputStream inputStream) {
        return (og1) vz0.a(DEFAULT_INSTANCE, inputStream);
    }
}
