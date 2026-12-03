package ads_mobile_sdk;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class dn2 {
    public static final dn2 b;
    public static final dn2 c;
    public static final dn2 d;
    public static final /* synthetic */ dn2[] e;
    public final int a;

    static {
        dn2 dn2Var = new dn2("UNKNOWN", 0, 0);
        b = dn2Var;
        dn2 dn2Var2 = new dn2("PORTRAIT", 1, 1);
        c = dn2Var2;
        dn2 dn2Var3 = new dn2("LANDSCAPE", 2, 2);
        d = dn2Var3;
        dn2[] dn2VarArr = {dn2Var, dn2Var2, dn2Var3};
        e = dn2VarArr;
        jc0.a(dn2VarArr);
    }

    public dn2(String str, int i, int i2) {
        this.a = i2;
    }

    public static dn2[] values() {
        return (dn2[]) e.clone();
    }
}
