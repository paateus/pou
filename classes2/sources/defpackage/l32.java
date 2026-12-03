package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class l32 implements Serializable {
    public static final a b = new a(null);
    public final Object a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b implements Serializable {
        public final Throwable a;

        public b(Throwable th) {
            th.getClass();
            this.a = th;
        }

        public boolean equals(Object obj) {
            return (obj instanceof b) && vz0.a(this.a, ((b) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return "Failure(" + this.a + ')';
        }
    }

    public /* synthetic */ l32(Object obj) {
        this.a = obj;
    }

    public static final /* synthetic */ l32 a(Object obj) {
        return new l32(obj);
    }

    public static boolean c(Object obj, Object obj2) {
        return (obj2 instanceof l32) && vz0.a(obj, ((l32) obj2).j());
    }

    public static final boolean d(Object obj, Object obj2) {
        return vz0.a(obj, obj2);
    }

    public static final Throwable e(Object obj) {
        if (obj instanceof b) {
            return ((b) obj).a;
        }
        return null;
    }

    public static int f(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public static final boolean g(Object obj) {
        return obj instanceof b;
    }

    public static final boolean h(Object obj) {
        return !(obj instanceof b);
    }

    public static String i(Object obj) {
        if (obj instanceof b) {
            return ((b) obj).toString();
        }
        return "Success(" + obj + ')';
    }

    public boolean equals(Object obj) {
        return c(this.a, obj);
    }

    public int hashCode() {
        return f(this.a);
    }

    public final /* synthetic */ Object j() {
        return this.a;
    }

    public String toString() {
        return i(this.a);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public a() {
        }
    }

    public static Object b(Object obj) {
        return obj;
    }
}
