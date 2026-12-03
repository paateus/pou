package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class kk2 {
    public static final kk2 a = new kk2("START", 0);
    public static final kk2 b = new kk2("STOP", 1);
    public static final kk2 c = new kk2("STOP_AND_RESET_REPLAY_CACHE", 2);
    public static final /* synthetic */ kk2[] d;
    public static final /* synthetic */ ic0 e;

    static {
        kk2[] kk2VarArrD = d();
        d = kk2VarArrD;
        e = jc0.a(kk2VarArrD);
    }

    public kk2(String str, int i) {
    }

    public static final /* synthetic */ kk2[] d() {
        return new kk2[]{a, b, c};
    }

    public static kk2 valueOf(String str) {
        return (kk2) Enum.valueOf(kk2.class, str);
    }

    public static kk2[] values() {
        return (kk2[]) d.clone();
    }
}
