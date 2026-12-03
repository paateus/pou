package ads_mobile_sdk;

import defpackage.rd4;
import java.util.LinkedHashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class yy {
    public static final rd4 b;
    public static final LinkedHashMap c;
    public static final yy d;
    public static final yy e;
    public static final /* synthetic */ yy[] f;
    public final String a;

    static {
        yy yyVar = new yy(0, "ON_CREATE", "create");
        d = yyVar;
        yy yyVar2 = new yy(1, "ON_VISIBLE", "visible");
        e = yyVar2;
        yy[] yyVarArr = {yyVar, yyVar2};
        f = yyVarArr;
        ic0 ic0VarA = jc0.a(yyVarArr);
        b = new rd4();
        LinkedHashMap linkedHashMap = new LinkedHashMap(h02.c(cc1.e(uv.w(ic0VarA, 10)), 16));
        for (Object obj : ic0VarA) {
            linkedHashMap.put(((yy) obj).a, obj);
        }
        c = linkedHashMap;
    }

    public yy(int i, String str, String str2) {
        this.a = str2;
    }

    public static yy[] values() {
        return (yy[]) f.clone();
    }
}
