package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class b71 {
    public static final b71 a = new b71("INVARIANT", 0);
    public static final b71 b = new b71("IN", 1);
    public static final b71 c = new b71("OUT", 2);
    public static final /* synthetic */ b71[] d;
    public static final /* synthetic */ ic0 e;

    static {
        b71[] b71VarArrD = d();
        d = b71VarArrD;
        e = jc0.a(b71VarArrD);
    }

    public b71(String str, int i) {
    }

    public static final /* synthetic */ b71[] d() {
        return new b71[]{a, b, c};
    }

    public static b71 valueOf(String str) {
        return (b71) Enum.valueOf(b71.class, str);
    }

    public static b71[] values() {
        return (b71[]) d.clone();
    }
}
