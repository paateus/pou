package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import ads_mobile_sdk.yh1;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ia1 extends vz0 implements ea4 {
    private static final ia1 DEFAULT_INSTANCE;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    public static final int f = 13;
    public static final int g = 4;
    public static final int h = 5;
    public static final int i = 6;
    public static final int j = 12;
    public static final int k = 15;
    public static final int l = 7;
    public static final int m = 8;
    public static final int n = 14;
    public static final int o = 9;
    public static final int p = 10;
    public static final int q = 11;
    private int bitField0_;
    private int bucketSize_;
    private int elementMaxLength_;
    private boolean excludeFalse_;
    private boolean excludeTrue_;
    private int maxLength_;
    private int maxSize_;
    private double multiplyingFactor_;
    private int round_;
    private int type_;
    private yh1.f path_ = vz0.k();
    private String urlKey_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String arraySeparator_ = ",";
    private String keyValueSeparator_ = "=";
    private String itemSeparator_ = "&";
    private String captureGroup_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;

    static {
        ia1 ia1Var = new ia1();
        DEFAULT_INSTANCE = ia1Var;
        vz0.a((Class<ia1>) ia1.class, ia1Var);
    }

    public final boolean A() {
        return this.excludeTrue_;
    }

    public final String B() {
        return this.itemSeparator_;
    }

    public final String C() {
        return this.keyValueSeparator_;
    }

    public final int D() {
        return this.maxLength_;
    }

    public final int E() {
        return this.maxSize_;
    }

    public final double F() {
        return this.multiplyingFactor_;
    }

    public final yh1.f G() {
        return this.path_;
    }

    public final int H() {
        return this.round_;
    }

    public final lj3 I() {
        int i2 = this.type_;
        lj3 lj3Var = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? null : lj3.NUMBER : lj3.BOOLEAN : lj3.STRING : lj3.SIGNAL_TYPE_UNKNOWN;
        return lj3Var == null ? lj3.UNRECOGNIZED : lj3Var;
    }

    public final String J() {
        return this.urlKey_;
    }

    public final boolean K() {
        return (this.bitField0_ & 64) != 0;
    }

    public final boolean L() {
        return (this.bitField0_ & 8192) != 0;
    }

    public final boolean M() {
        return (this.bitField0_ & 4) != 0;
    }

    public final boolean N() {
        return (this.bitField0_ & 256) != 0;
    }

    public final boolean O() {
        return (this.bitField0_ & 128) != 0;
    }

    public final boolean P() {
        return (this.bitField0_ & 32) != 0;
    }

    @Override // ads_mobile_sdk.vz0
    public final Object a(vz0.d dVar, Object obj, Object obj2) {
        int i2 = c6.a[dVar.ordinal()];
        if (i2 == 1) {
            return new ia1();
        }
        if (i2 == 2) {
            return new k8();
        }
        if (i2 == 3) {
            return vz0.a(DEFAULT_INSTANCE, "\u0004\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0001\u0000\u0001\u021a\u0002\u1208\u0000\u0003\u100c\u0001\u0004\u1007\u0003\u0005\u1007\u0004\u0006\u100b\u0005\u0007\u100b\b\b\u1208\t\t\u1208\u000b\n\u1208\f\u000b\u1208\r\f\u100b\u0006\r\u100b\u0002\u000e\u100b\n\u000f\u1000\u0007", new Object[]{"bitField0_", "path_", "urlKey_", "type_", "excludeTrue_", "excludeFalse_", "round_", "maxSize_", "arraySeparator_", "keyValueSeparator_", "itemSeparator_", "captureGroup_", "bucketSize_", "maxLength_", "elementMaxLength_", "multiplyingFactor_"});
        }
        if (i2 == 4) {
            return DEFAULT_INSTANCE;
        }
        if (i2 != 5) {
            return null;
        }
        return vz0.b(ia1.class);
    }

    public final String v() {
        return this.arraySeparator_;
    }

    public final int w() {
        return this.bucketSize_;
    }

    public final String x() {
        return this.captureGroup_;
    }

    public final int y() {
        return this.elementMaxLength_;
    }

    public final boolean z() {
        return this.excludeFalse_;
    }
}
