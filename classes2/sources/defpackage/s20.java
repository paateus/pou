package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class s20 {
    public static final s20 a = new s20("DEFAULT", 0);
    public static final s20 b = new s20("LAZY", 1);
    public static final s20 c = new s20("ATOMIC", 2);
    public static final s20 d = new s20("UNDISPATCHED", 3);
    public static final /* synthetic */ s20[] e;
    public static final /* synthetic */ ic0 f;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[s20.values().length];
            try {
                iArr[s20.a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[s20.c.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[s20.d.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[s20.b.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    static {
        s20[] s20VarArrD = d();
        e = s20VarArrD;
        f = jc0.a(s20VarArrD);
    }

    public s20(String str, int i) {
    }

    public static final /* synthetic */ s20[] d() {
        return new s20[]{a, b, c, d};
    }

    public static s20 valueOf(String str) {
        return (s20) Enum.valueOf(s20.class, str);
    }

    public static s20[] values() {
        return (s20[]) e.clone();
    }

    public final void e(bn0 bn0Var, Object obj, r10 r10Var) {
        int i = a.a[ordinal()];
        if (i == 1) {
            cq.c(bn0Var, obj, r10Var);
            return;
        }
        if (i == 2) {
            u10.a(bn0Var, obj, r10Var);
        } else if (i == 3) {
            g03.c(bn0Var, obj, r10Var);
        } else {
            if (i == 4) {
                return;
            }
            iq3.a();
        }
    }

    public final boolean f() {
        return this == b;
    }
}
