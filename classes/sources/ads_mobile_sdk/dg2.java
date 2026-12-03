package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class dg2 {
    public final cg2 a;
    public final xh2 b;
    public final boolean c;
    public final String d;
    public final String e;

    public dg2(cg2 cg2Var, xh2 xh2Var, boolean z, String str, String str2) {
        cg2Var.getClass();
        xh2Var.getClass();
        str.getClass();
        str2.getClass();
        this.a = cg2Var;
        this.b = xh2Var;
        this.c = z;
        this.d = str;
        this.e = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dg2)) {
            return false;
        }
        dg2 dg2Var = (dg2) obj;
        return this.a == dg2Var.a && this.b == dg2Var.b && this.c == dg2Var.c && vz0.a(this.d, dg2Var.d) && vz0.a(this.e, dg2Var.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        boolean z = this.c;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return this.e.hashCode() + defpackage.r14.a(this.d, (iHashCode + i) * 31, 31);
    }

    public final String toString() {
        return "OmidSettings(mediaType=" + this.a + ", videoEventsOwner=" + this.b + ", javascriptSessionServiceEnabled=" + this.c + ", omidPartnerName=" + this.d + ", omidHtml=" + this.e + ")";
    }
}
