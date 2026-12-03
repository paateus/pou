package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class xy2 implements Comparable {
    public static final a b = new a(null);
    public final byte a;

    public /* synthetic */ xy2(byte b2) {
        this.a = b2;
    }

    public static final /* synthetic */ xy2 a(byte b2) {
        return new xy2(b2);
    }

    public static boolean d(byte b2, Object obj) {
        return (obj instanceof xy2) && b2 == ((xy2) obj).i();
    }

    public static int e(byte b2) {
        return Byte.hashCode(b2);
    }

    public static String f(byte b2) {
        return String.valueOf(b2 & 255);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return vz0.b(i() & 255, ((xy2) obj).i() & 255);
    }

    public boolean equals(Object obj) {
        return d(this.a, obj);
    }

    public int hashCode() {
        return e(this.a);
    }

    public final /* synthetic */ byte i() {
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

    public static byte c(byte b2) {
        return b2;
    }
}
