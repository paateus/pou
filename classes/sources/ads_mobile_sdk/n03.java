package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class n03 {
    public String a;
    public String b;
    public j53 c;
    public String d;
    public String e;
    public boolean f;
    public String g;

    public n03(String str, String str2, j53 j53Var, String str3, String str4, boolean z, String str5) {
        str.getClass();
        str2.getClass();
        j53Var.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.a = str;
        this.b = str2;
        this.c = j53Var;
        this.d = str3;
        this.e = str4;
        this.f = z;
        this.g = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n03)) {
            return false;
        }
        n03 n03Var = (n03) obj;
        return vz0.a(this.a, n03Var.a) && vz0.a(this.b, n03Var.b) && this.c == n03Var.c && vz0.a(this.d, n03Var.d) && vz0.a(this.e, n03Var.e) && this.f == n03Var.f && vz0.a(this.g, n03Var.g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iA = defpackage.r14.a(this.e, defpackage.r14.a(this.d, (this.c.hashCode() + defpackage.r14.a(this.b, this.a.hashCode() * 31, 31)) * 31, 31), 31);
        boolean z = this.f;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return this.g.hashCode() + ((iA + i) * 31);
    }

    public final String toString() {
        return "PublisherRequestTraceMeta(publisherRequestId=" + this.a + ", adUnitId=" + this.b + ", publisherRequestType=" + this.c + ", signalGenerationRequestId=" + this.d + ", preloadId=" + this.e + ", skipUninitializedAdapters=" + this.f + ", requestAgent=" + this.g + ")";
    }

    public /* synthetic */ n03() {
        this(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, j53.d, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, false, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
    }
}
