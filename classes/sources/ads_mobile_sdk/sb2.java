package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class sb2 {
    public final long a;
    public final String b;
    public final String c;

    public sb2(long j, String str, String str2) {
        rb2 rb2Var = rb2.a;
        str.getClass();
        str2.getClass();
        rb2Var.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sb2)) {
            return false;
        }
        sb2 sb2Var = (sb2) obj;
        if (this.a != sb2Var.a || !vz0.a(this.b, sb2Var.b) || !vz0.a(this.c, sb2Var.c)) {
            return false;
        }
        rb2 rb2Var = rb2.a;
        return true;
    }

    public final int hashCode() {
        return rb2.a.hashCode() + defpackage.r14.a(this.c, defpackage.r14.a(this.b, Long.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return "OfflineBufferedPingRecord(timestamp=" + this.a + ", gwsQueryId=" + this.b + ", url=" + this.c + ", eventState=" + rb2.a + ")";
    }
}
