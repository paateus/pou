package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import ads_mobile_sdk.yh1;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.ea4;
import java.util.Objects;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class wt extends vz0 implements ea4 {
    private static final wt DEFAULT_INSTANCE;
    public static final int c = 5;
    public static final int d = 4;
    private static final yh1.d.a dEPRECATEDAdapterBehavior_converter_ = new dh();
    public static final int e = 2;
    public static final int f = 3;
    public static final int g = 6;
    public static final int h = 7;
    public static final int i = 8;
    public static final int j = 9;
    public static final int k = 10;
    private int adapterBehaviorBitmap_;
    private vt adapterVersion_;
    private int bitField0_;
    private int dEPRECATEDAdapterBehaviorMemoizedSerializedSize;
    private tt error_;
    private boolean isPublisherCreated_;
    private long latencyMs_;
    private vt sdkVersion_;
    private String adapterClassName_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private String buyerGeneratedRequestData_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private yh1.c dEPRECATEDAdapterBehavior_ = vz0.i();

    static {
        wt wtVar = new wt();
        DEFAULT_INSTANCE = wtVar;
        vz0.a((Class<wt>) wt.class, wtVar);
    }

    public static mk v() {
        return (mk) DEFAULT_INSTANCE.h();
    }

    @Override // ads_mobile_sdk.vz0
    public final Object a(vz0.d dVar, Object obj, Object obj2) {
        int i2 = w5.a[dVar.ordinal()];
        if (i2 == 1) {
            return new wt();
        }
        if (i2 == 2) {
            return new mk();
        }
        if (i2 == 3) {
            return vz0.a(DEFAULT_INSTANCE, "\u0001\t\u0000\u0001\u0002\n\t\u0000\u0001\u0000\u0002\u1009\u0002\u0003\u1009\u0003\u0004\u1008\u0001\u0005\u1008\u0000\u0006\u1007\u0004\u0007\u1009\u0005\b\u1002\u0006\t\u082c\n\u100b\u0007", new Object[]{"bitField0_", "sdkVersion_", "adapterVersion_", "buyerGeneratedRequestData_", "adapterClassName_", "isPublisherCreated_", "error_", "latencyMs_", "dEPRECATEDAdapterBehavior_", pt.a, "adapterBehaviorBitmap_"});
        }
        if (i2 == 4) {
            return DEFAULT_INSTANCE;
        }
        if (i2 != 5) {
            return null;
        }
        return vz0.b(wt.class);
    }

    public final void b(String str) {
        Objects.requireNonNull(str);
        this.bitField0_ |= 1;
        this.adapterClassName_ = str;
    }

    public final void c(String str) {
        Objects.requireNonNull(str);
        this.bitField0_ |= 2;
        this.buyerGeneratedRequestData_ = str;
    }

    public final void b(vt vtVar) {
        Objects.requireNonNull(vtVar);
        this.sdkVersion_ = vtVar;
        this.bitField0_ |= 4;
    }

    public final void a(tt ttVar) {
        Objects.requireNonNull(ttVar);
        this.error_ = ttVar;
        this.bitField0_ |= 32;
    }

    public final void a(vt vtVar) {
        Objects.requireNonNull(vtVar);
        this.adapterVersion_ = vtVar;
        this.bitField0_ |= 8;
    }
}
