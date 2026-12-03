package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class om2 {
    public final String a;
    public final j53 b;
    public final String c;

    public om2(String str, j53 j53Var, String str2) {
        str.getClass();
        j53Var.getClass();
        str2.getClass();
        this.a = str;
        this.b = j53Var;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof om2)) {
            return false;
        }
        om2 om2Var = (om2) obj;
        return vz0.a(this.a, om2Var.a) && this.b == om2Var.b && vz0.a(this.c, om2Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PersistentCacheToken(filename=" + this.a + ", adFormat=" + this.b + ", adRequest=" + this.c + ")";
    }
}
