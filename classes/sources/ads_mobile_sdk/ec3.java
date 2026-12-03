package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ec3 {
    public final wb3 a;
    public final ac3 b;
    public final boolean c;
    public final om2 d;

    public ec3(wb3 wb3Var, ac3 ac3Var, boolean z, om2 om2Var) {
        wb3Var.getClass();
        ac3Var.getClass();
        this.a = wb3Var;
        this.b = ac3Var;
        this.c = z;
        this.d = om2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ec3)) {
            return false;
        }
        ec3 ec3Var = (ec3) obj;
        return vz0.a(this.a, ec3Var.a) && vz0.a(this.b, ec3Var.b) && this.c == ec3Var.c && vz0.a(this.d, ec3Var.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.a.hashCode() * 31)) * 31;
        boolean z = this.c;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode + i) * 31;
        om2 om2Var = this.d;
        return i2 + (om2Var == null ? 0 : om2Var.hashCode());
    }

    public final String toString() {
        return "ServerTransaction(serverRequest=" + this.a + ", serverResponse=" + this.b + ", isFromPersistentCache=" + this.c + ", persistentCacheToken=" + this.d + ")";
    }

    public /* synthetic */ ec3(wb3 wb3Var, ac3 ac3Var) {
        this(wb3Var, ac3Var, false, null);
    }
}
