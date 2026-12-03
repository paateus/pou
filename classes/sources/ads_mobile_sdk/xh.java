package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.ea4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class xh extends vz0 implements ea4 {
    private static final xh DEFAULT_INSTANCE;
    public static final int c = 1;
    public static final int d = 3;
    public static final int e = 4;
    private int bitField0_;
    private long timestampMs_;
    private String keyIdentifier_ = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    private du encryptedAdAttestationStatemement_ = du.b;

    static {
        xh xhVar = new xh();
        DEFAULT_INSTANCE = xhVar;
        vz0.a((Class<xh>) xh.class, xhVar);
    }

    public final boolean A() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // ads_mobile_sdk.vz0
    public final Object a(vz0.d dVar, Object obj, Object obj2) {
        int i = iq.a[dVar.ordinal()];
        if (i == 1) {
            return new xh();
        }
        if (i == 2) {
            return new jq();
        }
        if (i == 3) {
            return vz0.a(DEFAULT_INSTANCE, "\u0001\u0003\u0000\u0001\u0001\u0004\u0003\u0000\u0000\u0000\u0001\u1002\u0000\u0003\u1008\u0001\u0004\u100a\u0002", new Object[]{"bitField0_", "timestampMs_", "keyIdentifier_", "encryptedAdAttestationStatemement_"});
        }
        if (i == 4) {
            return DEFAULT_INSTANCE;
        }
        if (i != 5) {
            return null;
        }
        return vz0.b(xh.class);
    }

    public final du v() {
        return this.encryptedAdAttestationStatemement_;
    }

    public final String w() {
        return this.keyIdentifier_;
    }

    public final long x() {
        return this.timestampMs_;
    }

    public final boolean y() {
        return (this.bitField0_ & 4) != 0;
    }

    public final boolean z() {
        return (this.bitField0_ & 2) != 0;
    }
}
