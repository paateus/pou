package com.vungle.ads.internal.model;

import defpackage.b41;
import defpackage.co;
import defpackage.i31;
import defpackage.jr2;
import defpackage.k31;
import defpackage.m41;
import defpackage.vz0;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class w extends m41 {
    public static final w a = new w();

    /* JADX WARN: Illegal instructions before constructor call */
    public w() {
        jr2 jr2Var = jr2.a;
        super(co.k(co.C(jr2Var), co.h(co.C(jr2Var))));
    }

    @Override // defpackage.m41
    public final i31 transformDeserialize(i31 i31Var) {
        i31Var.getClass();
        b41 b41VarK = k31.k(i31Var);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : b41VarK.entrySet()) {
            if (!vz0.a((String) entry.getKey(), "moat")) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return new b41(linkedHashMap);
    }
}
