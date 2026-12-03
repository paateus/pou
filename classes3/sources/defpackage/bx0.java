package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class bx0 {
    public static final bx0 a = new bx0();

    public static final boolean b(String str) {
        str.getClass();
        return (vz0.a(str, "GET") || vz0.a(str, "HEAD")) ? false : true;
    }

    public static final boolean e(String str) {
        str.getClass();
        return vz0.a(str, "POST") || vz0.a(str, "PUT") || vz0.a(str, "PATCH") || vz0.a(str, "PROPPATCH") || vz0.a(str, "REPORT");
    }

    public final boolean a(String str) {
        str.getClass();
        return vz0.a(str, "POST") || vz0.a(str, "PATCH") || vz0.a(str, "PUT") || vz0.a(str, "DELETE") || vz0.a(str, "MOVE");
    }

    public final boolean c(String str) {
        str.getClass();
        return !vz0.a(str, "PROPFIND");
    }

    public final boolean d(String str) {
        str.getClass();
        return vz0.a(str, "PROPFIND");
    }
}
