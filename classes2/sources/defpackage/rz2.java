package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class rz2 implements Comparable {
    public static final a b = new a(null);
    public final short a;

    public /* synthetic */ rz2(short s) {
        this.a = s;
    }

    public static final /* synthetic */ rz2 a(short s) {
        return new rz2(s);
    }

    public static boolean d(short s, Object obj) {
        return (obj instanceof rz2) && s == ((rz2) obj).i();
    }

    public static int e(short s) {
        return Short.hashCode(s);
    }

    public static String f(short s) {
        return String.valueOf(s & 65535);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return vz0.b(i() & 65535, ((rz2) obj).i() & 65535);
    }

    public boolean equals(Object obj) {
        return d(this.a, obj);
    }

    public int hashCode() {
        return e(this.a);
    }

    public final /* synthetic */ short i() {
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

    public static short c(short s) {
        return s;
    }
}
