package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class qn {
    public static final qn a = new qn("SUSPEND", 0);
    public static final qn b = new qn("DROP_OLDEST", 1);
    public static final qn c = new qn("DROP_LATEST", 2);
    public static final /* synthetic */ qn[] d;
    public static final /* synthetic */ ic0 e;

    static {
        qn[] qnVarArrD = d();
        d = qnVarArrD;
        e = jc0.a(qnVarArrD);
    }

    public qn(String str, int i) {
    }

    public static final /* synthetic */ qn[] d() {
        return new qn[]{a, b, c};
    }

    public static qn valueOf(String str) {
        return (qn) Enum.valueOf(qn.class, str);
    }

    public static qn[] values() {
        return (qn[]) d.clone();
    }
}
