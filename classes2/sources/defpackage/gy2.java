package defpackage;

import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class gy2 implements z61 {
    public static final a e = new a(null);
    public final m61 a;
    public final List b;
    public final z61 c;
    public final int d;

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

    public gy2(m61 m61Var, List list, z61 z61Var, int i) {
        m61Var.getClass();
        list.getClass();
        this.a = m61Var;
        this.b = list;
        this.c = z61Var;
        this.d = i;
    }

    public static CharSequence f(gy2 gy2Var, a71 a71Var) {
        a71Var.getClass();
        return gy2Var.g(a71Var);
    }

    @Override // defpackage.z61
    public boolean b() {
        return (this.d & 1) != 0;
    }

    @Override // defpackage.z61
    public List d() {
        return this.b;
    }

    @Override // defpackage.z61
    public m61 e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof gy2)) {
            return false;
        }
        gy2 gy2Var = (gy2) obj;
        return vz0.a(e(), gy2Var.e()) && vz0.a(d(), gy2Var.d()) && vz0.a(this.c, gy2Var.c) && this.d == gy2Var.d;
    }

    public final String g(a71 a71Var) {
        String strValueOf;
        if (a71Var.b() == null) {
            return "*";
        }
        z61 z61VarA = a71Var.a();
        gy2 gy2Var = z61VarA instanceof gy2 ? (gy2) z61VarA : null;
        if (gy2Var == null || (strValueOf = gy2Var.h(true)) == null) {
            strValueOf = String.valueOf(a71Var.a());
        }
        b71 b71VarB = a71Var.b();
        int i = b71VarB == null ? -1 : b.a[b71VarB.ordinal()];
        if (i == 1) {
            return strValueOf;
        }
        if (i == 2) {
            return "in ".concat(strValueOf);
        }
        if (i == 3) {
            return "out ".concat(strValueOf);
        }
        iq3.a();
        return null;
    }

    public final String h(boolean z) {
        String name;
        m61 m61VarE = e();
        l61 l61Var = m61VarE instanceof l61 ? (l61) m61VarE : null;
        Class clsA = l61Var != null ? w41.a(l61Var) : null;
        if (clsA == null) {
            name = e().toString();
        } else if ((this.d & 4) != 0) {
            name = "kotlin.Nothing";
        } else if (clsA.isArray()) {
            name = i(clsA);
        } else if (z && clsA.isPrimitive()) {
            m61 m61VarE2 = e();
            m61VarE2.getClass();
            name = w41.b((l61) m61VarE2).getName();
        } else {
            name = clsA.getName();
        }
        String str = name + (d().isEmpty() ? "" : bw.c0(d(), ", ", "<", ">", 0, null, new nm0() { // from class: fy2
            @Override // defpackage.nm0
            public final Object invoke(Object obj) {
                return gy2.f(this.a, (a71) obj);
            }
        }, 24, null)) + (b() ? "?" : "");
        z61 z61Var = this.c;
        if (z61Var instanceof gy2) {
            String strH = ((gy2) z61Var).h(true);
            if (!vz0.a(strH, str)) {
                if (vz0.a(strH, str.concat("?"))) {
                    return str.concat("!");
                }
                return "(" + str + ".." + strH + ')';
            }
        }
        return str;
    }

    public int hashCode() {
        return (((e().hashCode() * 31) + d().hashCode()) * 31) + Integer.hashCode(this.d);
    }

    public final String i(Class cls) {
        return vz0.a(cls, boolean[].class) ? "kotlin.BooleanArray" : vz0.a(cls, char[].class) ? "kotlin.CharArray" : vz0.a(cls, byte[].class) ? "kotlin.ByteArray" : vz0.a(cls, short[].class) ? "kotlin.ShortArray" : vz0.a(cls, int[].class) ? "kotlin.IntArray" : vz0.a(cls, float[].class) ? "kotlin.FloatArray" : vz0.a(cls, long[].class) ? "kotlin.LongArray" : vz0.a(cls, double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
    }

    public final int j() {
        return this.d;
    }

    public final z61 k() {
        return this.c;
    }

    public String toString() {
        return h(false) + " (Kotlin reflection is not available)";
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public a() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public gy2(m61 m61Var, List list, boolean z) {
        this(m61Var, list, null, z ? 1 : 0);
        m61Var.getClass();
        list.getClass();
    }
}
