package com.vungle.ads.internal.model;

import defpackage.cc1;
import defpackage.h02;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public enum o2 {
    /* JADX INFO: Fake field, exist only in values array */
    ALLOW_ID(0),
    /* JADX INFO: Fake field, exist only in values array */
    DISABLE_ID(1),
    /* JADX INFO: Fake field, exist only in values array */
    LEGACY(2);

    public static final LinkedHashMap b;
    public final int a;

    static {
        o2[] o2VarArrValues = values();
        LinkedHashMap linkedHashMap = new LinkedHashMap(h02.c(cc1.e(o2VarArrValues.length), 16));
        for (o2 o2Var : o2VarArrValues) {
            linkedHashMap.put(Integer.valueOf(o2Var.a), o2Var);
        }
        b = linkedHashMap;
    }

    o2(int i) {
        this.a = i;
    }
}
