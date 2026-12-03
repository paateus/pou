package ads_mobile_sdk;

import defpackage.ne4;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zt {
    public static final ne4 j = new ne4();
    public final List a;
    public final String b;
    public final String c;
    public final boolean d;
    public final String e;
    public String f;
    public final List g;
    public final boolean h;
    public final String i;

    public zt(List list, String str, String str2, boolean z, String str3, String str4, List list2, boolean z2, String str5) {
        str3.getClass();
        this.a = list;
        this.b = str;
        this.c = str2;
        this.d = z;
        this.e = str3;
        this.f = str4;
        this.g = list2;
        this.h = z2;
        this.i = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zt)) {
            return false;
        }
        zt ztVar = (zt) obj;
        return vz0.a(this.a, ztVar.a) && vz0.a(this.b, ztVar.b) && vz0.a(this.c, ztVar.c) && this.d == ztVar.d && vz0.a(this.e, ztVar.e) && vz0.a(this.f, ztVar.f) && vz0.a(this.g, ztVar.g) && this.h == ztVar.h && vz0.a(this.i, ztVar.i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        boolean z = this.d;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int iA = defpackage.r14.a(this.e, (iHashCode3 + i) * 31, 31);
        String str3 = this.f;
        int iHashCode4 = (iA + (str3 == null ? 0 : str3.hashCode())) * 31;
        List list2 = this.g;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        boolean z2 = this.h;
        int i2 = (iHashCode5 + (z2 ? 1 : z2 ? 1 : 0)) * 31;
        String str4 = this.i;
        return i2 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        return "BuildAdUrlResult(errors=" + this.a + ", baseUri=" + this.b + ", postParameters=" + this.c + ", includeCookies=" + this.d + ", url=" + this.e + ", queryWithFlattenedBlobParams=" + this.f + ", csrbErrors=" + this.g + ", useCompression=" + this.h + ", contentType=" + this.i + ")";
    }
}
