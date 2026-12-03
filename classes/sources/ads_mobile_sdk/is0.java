package ads_mobile_sdk;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class is0 {
    public static final is0 b;
    public static final is0 c;
    public static final is0 d;
    public static final /* synthetic */ is0[] e;
    public final String a;

    static {
        is0 is0Var = new is0(0, "CLICK", "_ac");
        b = is0Var;
        is0 is0Var2 = new is0(1, "IMPRESSION", "_ai");
        c = is0Var2;
        is0 is0Var3 = new is0(2, "REWARD", "_ar");
        d = is0Var3;
        is0[] is0VarArr = {is0Var, is0Var2, is0Var3};
        e = is0VarArr;
        jc0.a(is0VarArr);
    }

    public is0(int i, String str, String str2) {
        this.a = str2;
    }

    public static is0[] values() {
        return (is0[]) e.clone();
    }

    public final String d() {
        return this.a;
    }
}
