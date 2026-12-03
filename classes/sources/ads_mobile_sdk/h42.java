package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.ea4;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class h42 extends vz0 implements ea4 {
    private static final h42 DEFAULT_INSTANCE;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    public static final int f = 4;
    public static final int g = 5;
    public static final int h = 6;
    public static final int i = 7;
    public static final int j = 8;
    public static final int k = 9;
    private int bitField0_;
    private boolean disableImageLoading_;
    private boolean isBannerAllowed_;
    private boolean isNativeAllowed_;
    private boolean multipleImages_;
    private String nativeMediaOrientation_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private int preferredAdChoicesPosition_;
    private j42 sdkCustomClickGesture_;
    private boolean useCustomMute_;
    private l42 videoOptions_;

    static {
        h42 h42Var = new h42();
        DEFAULT_INSTANCE = h42Var;
        vz0.a((Class<h42>) h42.class, h42Var);
    }

    public static b6 v() {
        return (b6) DEFAULT_INSTANCE.h();
    }

    @Override // ads_mobile_sdk.vz0
    public final Object a(vz0.d dVar, Object obj, Object obj2) {
        int i2 = l5.a[dVar.ordinal()];
        if (i2 == 1) {
            return new h42();
        }
        if (i2 == 2) {
            return new b6();
        }
        if (i2 == 3) {
            return vz0.a(DEFAULT_INSTANCE, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001\u1009\u0000\u0002\u1007\u0001\u0003\u1007\u0002\u0004\u1004\u0003\u0005\u1007\u0004\u0006\u1008\u0005\u0007\u1007\u0006\b\u1007\u0007\t\u1009\b", new Object[]{"bitField0_", "videoOptions_", "multipleImages_", "useCustomMute_", "preferredAdChoicesPosition_", "disableImageLoading_", "nativeMediaOrientation_", "isBannerAllowed_", "isNativeAllowed_", "sdkCustomClickGesture_"});
        }
        if (i2 == 4) {
            return DEFAULT_INSTANCE;
        }
        if (i2 != 5) {
            return null;
        }
        return vz0.b(h42.class);
    }

    public final void b(String str) {
        Objects.requireNonNull(str);
        this.bitField0_ |= 32;
        this.nativeMediaOrientation_ = str;
    }

    public final void a(l42 l42Var) {
        Objects.requireNonNull(l42Var);
        this.videoOptions_ = l42Var;
        this.bitField0_ |= 1;
    }

    public final void a(j42 j42Var) {
        Objects.requireNonNull(j42Var);
        this.sdkCustomClickGesture_ = j42Var;
        this.bitField0_ |= 256;
    }
}
