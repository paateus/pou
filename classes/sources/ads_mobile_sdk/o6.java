package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import ads_mobile_sdk.yh1;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.ea4;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class o6 extends vz0 implements ea4 {
    private static final o6 DEFAULT_INSTANCE;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    public static final int f = 4;
    public static final int g = 5;
    public static final int h = 6;
    public static final int i = 7;
    public static final int j = 8;
    public static final int k = 9;
    public static final int l = 10;
    public static final int m = 11;
    public static final int n = 12;
    public static final int o = 13;
    private int adBounceCount_;
    private long adClosedTimestampMs_;
    private long adDurationInMs_;
    private long adStartTimestampMs_;
    private long appKillTimestampMs_;
    private int bitField0_;
    private boolean isAdQuit_;
    private boolean isOsKill_;
    private long totalDurationSpentOutsideAppInMs_;
    private int appBackgroundTimestampsMsMemoizedSerializedSize = -1;
    private int appForegroundTimestampsMsMemoizedSerializedSize = -1;
    private int adClickTimestampsMsMemoizedSerializedSize = -1;
    private String gwsQueryId_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private yh1.e appBackgroundTimestampsMs_ = vz0.j();
    private yh1.e appForegroundTimestampsMs_ = vz0.j();
    private yh1.e adClickTimestampsMs_ = vz0.j();
    private yh1.f adQualityUrls_ = vz0.k();

    static {
        o6 o6Var = new o6();
        DEFAULT_INSTANCE = o6Var;
        vz0.a((Class<o6>) o6.class, o6Var);
    }

    @Override // ads_mobile_sdk.vz0
    public final Object a(vz0.d dVar, Object obj, Object obj2) {
        int i2 = de.a[dVar.ordinal()];
        if (i2 == 1) {
            return new o6();
        }
        if (i2 == 2) {
            return new vf();
        }
        if (i2 == 3) {
            return vz0.a(DEFAULT_INSTANCE, "\u0004\r\u0000\u0001\u0001\r\r\u0000\u0004\u0000\u0001\u0208\u0002\u1002\u0000\u0003\u1004\u0001\u0004\u1007\u0002\u0005\u1007\u0003\u0006\u1002\u0004\u0007\u0002\b\u1002\u0005\t\u1002\u0006\n%\u000b%\f%\r\u021a", new Object[]{"bitField0_", "gwsQueryId_", "adDurationInMs_", "adBounceCount_", "isAdQuit_", "isOsKill_", "totalDurationSpentOutsideAppInMs_", "adStartTimestampMs_", "appKillTimestampMs_", "adClosedTimestampMs_", "appBackgroundTimestampsMs_", "appForegroundTimestampsMs_", "adClickTimestampsMs_", "adQualityUrls_"});
        }
        if (i2 == 4) {
            return DEFAULT_INSTANCE;
        }
        if (i2 != 5) {
            return null;
        }
        return vz0.b(o6.class);
    }

    public final void b(String str) {
        Objects.requireNonNull(str);
        this.gwsQueryId_ = str;
    }

    public final int w() {
        return this.appBackgroundTimestampsMs_.size();
    }

    public final int y() {
        return this.appForegroundTimestampsMs_.size();
    }

    public static o6 A() {
        return DEFAULT_INSTANCE;
    }

    public final String B() {
        return this.gwsQueryId_;
    }

    public final boolean C() {
        return this.isAdQuit_;
    }

    public final yh1.f v() {
        return this.adQualityUrls_;
    }

    public final List x() {
        return this.appBackgroundTimestampsMs_;
    }

    public final long z() {
        return this.appKillTimestampMs_;
    }
}
