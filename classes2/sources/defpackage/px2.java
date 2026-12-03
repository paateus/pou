package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class px2 {
    public static final px2 a = new px2("SUCCESSFUL", 0);
    public static final px2 b = new px2("REREGISTER", 1);
    public static final px2 c = new px2("CANCELLED", 2);
    public static final px2 d = new px2("ALREADY_SELECTED", 3);
    public static final /* synthetic */ px2[] e;
    public static final /* synthetic */ ic0 f;

    static {
        px2[] px2VarArrD = d();
        e = px2VarArrD;
        f = jc0.a(px2VarArrD);
    }

    public px2(String str, int i) {
    }

    public static final /* synthetic */ px2[] d() {
        return new px2[]{a, b, c, d};
    }

    public static px2 valueOf(String str) {
        return (px2) Enum.valueOf(px2.class, str);
    }

    public static px2[] values() {
        return (px2[]) e.clone();
    }
}
