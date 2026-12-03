package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class q20 {
    public static final q20 a = new q20("COROUTINE_SUSPENDED", 0);
    public static final q20 b = new q20("UNDECIDED", 1);
    public static final q20 c = new q20("RESUMED", 2);
    public static final /* synthetic */ q20[] d;
    public static final /* synthetic */ ic0 e;

    static {
        q20[] q20VarArrD = d();
        d = q20VarArrD;
        e = jc0.a(q20VarArrD);
    }

    public q20(String str, int i) {
    }

    public static final /* synthetic */ q20[] d() {
        return new q20[]{a, b, c};
    }

    public static q20 valueOf(String str) {
        return (q20) Enum.valueOf(q20.class, str);
    }

    public static q20[] values() {
        return (q20[]) d.clone();
    }
}
