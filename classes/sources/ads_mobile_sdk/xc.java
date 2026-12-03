package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.PrecisionType;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class xc {
    public final zc a;
    public final long b;
    public final PrecisionType c;
    public final String d;

    public xc(zc zcVar, long j, PrecisionType precisionType, String str) {
        zcVar.getClass();
        precisionType.getClass();
        str.getClass();
        this.a = zcVar;
        this.b = j;
        this.c = precisionType;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xc)) {
            return false;
        }
        xc xcVar = (xc) obj;
        return this.a == xcVar.a && this.b == xcVar.b && this.c == xcVar.c && vz0.a(this.d, xcVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((Long.hashCode(this.b) + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "AdValueParcel(type=" + this.a + ", valueMicros=" + this.b + ", precisionType=" + this.c + ", currencyCode=" + this.d + ")";
    }
}
