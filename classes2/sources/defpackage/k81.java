package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class k81 {
    public static final k81 a = new k81("SYNCHRONIZED", 0);
    public static final k81 b = new k81("PUBLICATION", 1);
    public static final k81 c = new k81("NONE", 2);
    public static final /* synthetic */ k81[] d;
    public static final /* synthetic */ ic0 e;

    static {
        k81[] k81VarArrD = d();
        d = k81VarArrD;
        e = jc0.a(k81VarArrD);
    }

    public k81(String str, int i) {
    }

    public static final /* synthetic */ k81[] d() {
        return new k81[]{a, b, c};
    }

    public static k81 valueOf(String str) {
        return (k81) Enum.valueOf(k81.class, str);
    }

    public static k81[] values() {
        return (k81[]) d.clone();
    }
}
