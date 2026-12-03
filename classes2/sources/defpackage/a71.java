package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class a71 {
    public static final a c = new a(null);
    public static final a71 d = new a71(null, null);
    public final b71 a;
    public final z61 b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b71.values().length];
            try {
                iArr[b71.a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b71.b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b71.c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public a71(b71 b71Var, z61 z61Var) {
        String str;
        this.a = b71Var;
        this.b = z61Var;
        if ((b71Var == null) == (z61Var == null)) {
            return;
        }
        if (b71Var == null) {
            str = "Star projection must have no type specified.";
        } else {
            str = "The projection variance " + b71Var + " requires type to be specified.";
        }
        i23.a(str);
        throw null;
    }

    public final z61 a() {
        return this.b;
    }

    public final b71 b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a71)) {
            return false;
        }
        a71 a71Var = (a71) obj;
        return this.a == a71Var.a && vz0.a(this.b, a71Var.b);
    }

    public int hashCode() {
        b71 b71Var = this.a;
        int iHashCode = (b71Var == null ? 0 : b71Var.hashCode()) * 31;
        z61 z61Var = this.b;
        return iHashCode + (z61Var != null ? z61Var.hashCode() : 0);
    }

    public String toString() {
        b71 b71Var = this.a;
        int i = b71Var == null ? -1 : b.a[b71Var.ordinal()];
        if (i == -1) {
            return "*";
        }
        if (i == 1) {
            return String.valueOf(this.b);
        }
        if (i == 2) {
            return "in " + this.b;
        }
        if (i != 3) {
            iq3.a();
            return null;
        }
        return "out " + this.b;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public final a71 a(z61 z61Var) {
            z61Var.getClass();
            return new a71(b71.a, z61Var);
        }

        public a() {
        }
    }
}
