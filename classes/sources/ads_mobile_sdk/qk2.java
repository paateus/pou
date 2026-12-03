package ads_mobile_sdk;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class qk2 {
    public static final qk2 a;
    public static final qk2 b;
    public static final qk2 c;
    public static final /* synthetic */ qk2[] d;

    static {
        qk2 qk2Var = new qk2("SUCCESS", 0);
        a = qk2Var;
        qk2 qk2Var2 = new qk2("FAILED", 1);
        b = qk2Var2;
        qk2 qk2Var3 = new qk2("DISABLED", 2);
        c = qk2Var3;
        qk2[] qk2VarArr = {qk2Var, qk2Var2, qk2Var3};
        d = qk2VarArr;
        jc0.a(qk2VarArr);
    }

    public qk2(String str, int i) {
    }

    public static qk2[] values() {
        return (qk2[]) d.clone();
    }
}
