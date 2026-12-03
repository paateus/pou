package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class gz2 implements Comparable {
    public static final a b = new a(null);
    public final int a;

    public /* synthetic */ gz2(int i) {
        this.a = i;
    }

    public static final /* synthetic */ gz2 a(int i) {
        return new gz2(i);
    }

    public static boolean d(int i, Object obj) {
        return (obj instanceof gz2) && i == ((gz2) obj).i();
    }

    public static int e(int i) {
        return Integer.hashCode(i);
    }

    public static String f(int i) {
        return String.valueOf(i & 4294967295L);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return f13.a(i(), ((gz2) obj).i());
    }

    public boolean equals(Object obj) {
        return d(this.a, obj);
    }

    public int hashCode() {
        return e(this.a);
    }

    public final /* synthetic */ int i() {
        return this.a;
    }

    public String toString() {
        return f(this.a);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public a() {
        }
    }

    public static int c(int i) {
        return i;
    }
}
