package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class o93 {
    public final String a;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final List e;

    public o93(String str, String str2, boolean z, boolean z2, List list) {
        str.getClass();
        str2.getClass();
        list.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = z2;
        this.e = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o93)) {
            return false;
        }
        o93 o93Var = (o93) obj;
        return vz0.a(this.a, o93Var.a) && vz0.a(this.b, o93Var.b) && this.c == o93Var.c && this.d == o93Var.d && vz0.a(this.e, o93Var.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iA = defpackage.r14.a(this.b, this.a.hashCode() * 31, 31);
        boolean z = this.c;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iA + i) * 31;
        boolean z2 = this.d;
        return this.e.hashCode() + ((i2 + (z2 ? 1 : z2 ? 1 : 0)) * 31);
    }

    public final String toString() {
        return "SafeBrowsingConfig(clickString=" + this.a + ", reportUrl=" + this.b + ", nonMaliciousReportingEnabled=" + this.c + ", autoClickProtectionEnabled=" + this.d + ", allowedHeaders=" + this.e + ")";
    }

    public /* synthetic */ o93() {
        this(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, false, false, tv.l());
    }
}
