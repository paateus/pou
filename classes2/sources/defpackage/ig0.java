package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ig0 {
    public static final ig0 a = new ig0("TOP_DOWN", 0);
    public static final ig0 b = new ig0("BOTTOM_UP", 1);
    public static final /* synthetic */ ig0[] c;
    public static final /* synthetic */ ic0 d;

    static {
        ig0[] ig0VarArrD = d();
        c = ig0VarArrD;
        d = jc0.a(ig0VarArrD);
    }

    public ig0(String str, int i) {
    }

    public static final /* synthetic */ ig0[] d() {
        return new ig0[]{a, b};
    }

    public static ig0 valueOf(String str) {
        return (ig0) Enum.valueOf(ig0.class, str);
    }

    public static ig0[] values() {
        return (ig0[]) c.clone();
    }
}
