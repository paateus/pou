package ads_mobile_sdk;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class aj {
    public static final aj a;
    public static final aj b;
    public static final aj c;
    public static final /* synthetic */ aj[] d;

    static {
        aj ajVar = new aj("NO_ANR", 0);
        a = ajVar;
        aj ajVar2 = new aj("EARLY_ANR", 1);
        b = ajVar2;
        aj ajVar3 = new aj("FULL_ANR", 2);
        c = ajVar3;
        aj[] ajVarArr = {ajVar, ajVar2, ajVar3};
        d = ajVarArr;
        jc0.a(ajVarArr);
    }

    public aj(String str, int i) {
    }

    public static aj[] values() {
        return (aj[]) d.clone();
    }
}
