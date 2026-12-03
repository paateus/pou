package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class c71 {
    public static final c71 a = new c71("PUBLIC", 0);
    public static final c71 b = new c71("PROTECTED", 1);
    public static final c71 c = new c71("INTERNAL", 2);
    public static final c71 d = new c71("PRIVATE", 3);
    public static final /* synthetic */ c71[] e;
    public static final /* synthetic */ ic0 f;

    static {
        c71[] c71VarArrD = d();
        e = c71VarArrD;
        f = jc0.a(c71VarArrD);
    }

    public c71(String str, int i) {
    }

    public static final /* synthetic */ c71[] d() {
        return new c71[]{a, b, c, d};
    }

    public static c71 valueOf(String str) {
        return (c71) Enum.valueOf(c71.class, str);
    }

    public static c71[] values() {
        return (c71[]) e.clone();
    }
}
