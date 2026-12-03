package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;
import defpackage.ud4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class m33 {
    public String a;
    public int b;
    public String c;
    public String d;
    public String e;
    public Boolean f;
    public boolean g;
    public boolean h;

    public m33(String str, int i, String str2, String str3, String str4, Boolean bool, boolean z, boolean z2) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        this.a = str;
        this.b = i;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = bool;
        this.g = z;
        this.h = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m33)) {
            return false;
        }
        m33 m33Var = (m33) obj;
        return vz0.a(this.a, m33Var.a) && this.b == m33Var.b && vz0.a(this.c, m33Var.c) && vz0.a(this.d, m33Var.d) && vz0.a(this.e, m33Var.e) && vz0.a(this.f, m33Var.f) && this.g == m33Var.g && this.h == m33Var.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iA = defpackage.r14.a(this.e, defpackage.r14.a(this.d, defpackage.r14.a(this.c, ud4.a(this.b, this.a.hashCode() * 31, 31), 31), 31), 31);
        Boolean bool = this.f;
        int iHashCode = (iA + (bool == null ? 0 : bool.hashCode())) * 31;
        boolean z = this.g;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode + i) * 31;
        boolean z2 = this.h;
        return i2 + (z2 ? 1 : z2 ? 1 : 0);
    }

    public final String toString() {
        return "RenderTraceMeta(renderId=" + this.a + ", adConfigIndex=" + this.b + ", renderer=" + this.c + ", adapterName=" + this.d + ", adapterVersion=" + this.e + ", winningAd=" + this.f + ", isOfflineAd=" + this.g + ", isAsyncAdResponse=" + this.h + ")";
    }

    public /* synthetic */ m33() {
        this(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, 0, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, null, false, false);
    }
}
