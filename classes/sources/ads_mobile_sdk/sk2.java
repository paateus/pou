package ads_mobile_sdk;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class sk2 {
    public static final sk2 a;
    public static final sk2 b;
    public static final sk2 c;
    public static final sk2 d;
    public static final /* synthetic */ sk2[] e;

    static {
        sk2 sk2Var = new sk2("SUCCESS", 0);
        a = sk2Var;
        sk2 sk2Var2 = new sk2("FAILURE", 1);
        b = sk2Var2;
        sk2 sk2Var3 = new sk2("RETRY", 2);
        c = sk2Var3;
        sk2 sk2Var4 = new sk2("CACHE_DISABLED", 3);
        d = sk2Var4;
        sk2[] sk2VarArr = {sk2Var, sk2Var2, sk2Var3, sk2Var4};
        e = sk2VarArr;
        jc0.a(sk2VarArr);
    }

    public sk2(String str, int i) {
    }

    public static sk2[] values() {
        return (sk2[]) e.clone();
    }
}
