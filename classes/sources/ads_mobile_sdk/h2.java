package ads_mobile_sdk;

import java.util.LinkedHashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class h2 {
    public static final defpackage.wo3 b;
    public static final LinkedHashMap c;
    public static final h2 d;
    public static final h2 e;
    public static final h2 f;
    public static final h2 g;
    public static final /* synthetic */ h2[] h;
    public final int a;

    static {
        h2 h2Var = new h2("FORMAT_DEFAULT", 0, 0);
        d = h2Var;
        h2 h2Var2 = new h2("ON_AD_OPENED", 1, 1);
        e = h2Var2;
        h2 h2Var3 = new h2("ON_AD_SHOW", 2, 2);
        f = h2Var3;
        h2 h2Var4 = new h2("THIRD_PARTY_SDK_CALLBACK", 3, 3);
        g = h2Var4;
        h2[] h2VarArr = {h2Var, h2Var2, h2Var3, h2Var4};
        h = h2VarArr;
        jc0.a(h2VarArr);
        b = new defpackage.wo3();
        h2[] h2VarArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(h02.c(cc1.e(h2VarArrValues.length), 16));
        for (h2 h2Var5 : h2VarArrValues) {
            linkedHashMap.put(Integer.valueOf(h2Var5.a), h2Var5);
        }
        c = linkedHashMap;
    }

    public h2(String str, int i, int i2) {
        this.a = i2;
    }

    public static h2[] values() {
        return (h2[]) h.clone();
    }
}
