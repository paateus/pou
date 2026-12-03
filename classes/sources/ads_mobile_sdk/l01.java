package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.MediationAdError;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class l01 extends i01 {
    public final MediationAdError c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l01(MediationAdError mediationAdError) {
        super(kk1.g, 0);
        mediationAdError.getClass();
        this.c = mediationAdError;
    }

    public final MediationAdError c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l01) && vz0.a(this.c, ((l01) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return "InternalMediationAdError(mediationAdError=" + this.c + ")";
    }
}
