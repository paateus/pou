package ads_mobile_sdk;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ed1 {
    public static final ed1 a;
    public static final ed1 b;
    public static final ed1 c;
    public static final /* synthetic */ ed1[] d;

    static {
        ed1 ed1Var = new ed1("AD_REQUESTED", 0);
        a = ed1Var;
        ed1 ed1Var2 = new ed1("AD_LOADED", 1);
        b = ed1Var2;
        ed1 ed1Var3 = new ed1("AD_LOAD_FAILED", 2);
        c = ed1Var3;
        ed1[] ed1VarArr = {ed1Var, ed1Var2, ed1Var3};
        d = ed1VarArr;
        jc0.a(ed1VarArr);
    }

    public ed1(String str, int i) {
    }

    public static ed1[] values() {
        return (ed1[]) d.clone();
    }
}
