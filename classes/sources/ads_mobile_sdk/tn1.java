package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;
import defpackage.ud4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class tn1 {
    public String a;
    public String b;
    public int c;
    public x11 d;
    public int e;
    public nm2 f;
    public boolean g;

    public tn1(String str, String str2, int i, x11 x11Var, int i2, nm2 nm2Var, boolean z) {
        str.getClass();
        str2.getClass();
        x11Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = x11Var;
        this.e = i2;
        this.f = nm2Var;
        this.g = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tn1)) {
            return false;
        }
        tn1 tn1Var = (tn1) obj;
        return vz0.a(this.a, tn1Var.a) && vz0.a(this.b, tn1Var.b) && this.c == tn1Var.c && this.d == tn1Var.d && this.e == tn1Var.e && vz0.a(this.f, tn1Var.f) && this.g == tn1Var.g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iA = ud4.a(this.e, (this.d.hashCode() + ud4.a(this.c, defpackage.r14.a(this.b, this.a.hashCode() * 31, 31), 31)) * 31, 31);
        nm2 nm2Var = this.f;
        int iHashCode = (iA + (nm2Var == null ? 0 : nm2Var.hashCode())) * 31;
        boolean z = this.g;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return iHashCode + i;
    }

    public final String toString() {
        return "InternalRequestTraceMeta(internalRequestId=" + this.a + ", gwsQueryId=" + this.b + ", sequenceNumber=" + this.c + ", scarRequestType=" + this.d + ", mediationChainLength=" + this.e + ", persistentCacheRequestData=" + this.f + ", isHtmlAdResponse=" + this.g + ")";
    }

    public /* synthetic */ tn1() {
        this(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, 0, x11.SCAR_REQUEST_TYPE_UNSPECIFIED, 0, null, false);
    }
}
