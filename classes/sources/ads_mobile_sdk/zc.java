package ads_mobile_sdk;

import defpackage.ce4;
import java.util.LinkedHashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zc {
    public static final ce4 b;
    public static final LinkedHashMap c;
    public static final zc d;
    public static final zc e;
    public static final zc f;
    public static final zc g;
    public static final /* synthetic */ zc[] h;
    public final int a;

    static {
        zc zcVar = new zc("UNKNOWN", 0, 0);
        d = zcVar;
        zc zcVar2 = new zc("CPM", 1, 1);
        e = zcVar2;
        zc zcVar3 = new zc("CPC", 2, 2);
        f = zcVar3;
        zc zcVar4 = new zc("ONE_PIXEL", 3, 3);
        g = zcVar4;
        zc[] zcVarArr = {zcVar, zcVar2, zcVar3, zcVar4};
        h = zcVarArr;
        jc0.a(zcVarArr);
        b = new ce4();
        zc[] zcVarArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(h02.c(cc1.e(zcVarArrValues.length), 16));
        for (zc zcVar5 : zcVarArrValues) {
            linkedHashMap.put(Integer.valueOf(zcVar5.a), zcVar5);
        }
        c = linkedHashMap;
    }

    public zc(String str, int i, int i2) {
        this.a = i2;
    }

    public static zc[] values() {
        return (zc[]) h.clone();
    }
}
