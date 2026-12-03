package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class up0 {
    public final String a;
    public final long b;
    public final String c;
    public final int d;

    public up0(String str, long j, String str2, int i) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = j;
        this.c = str2;
        this.d = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof up0)) {
            return false;
        }
        up0 up0Var = (up0) obj;
        return vz0.a(this.a, up0Var.a) && this.b == up0Var.b && vz0.a(this.c, up0Var.c) && this.d == up0Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + defpackage.r14.a(this.c, (Long.hashCode(this.b) + (this.a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "EnvironmentData(packageName=" + this.a + ", versionCode=" + this.b + ", deviceModel=" + this.c + ", apiVersion=" + this.d + ")";
    }
}
