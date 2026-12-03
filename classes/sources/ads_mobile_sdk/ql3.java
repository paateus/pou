package ads_mobile_sdk;

import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ql3 implements defpackage.hp3 {
    public final pc a;
    public final String b;
    public final long c;

    public ql3(pc pcVar, vn vnVar, String str, long j) {
        pcVar.getClass();
        vnVar.getClass();
        str.getClass();
        this.a = pcVar;
        this.b = str;
        this.c = j;
    }

    @Override // defpackage.hp3
    public final Object c(r10 r10Var) {
        pc pcVar = this.a;
        String str = this.b;
        long j = this.c;
        pcVar.getClass();
        str.getClass();
        ConcurrentHashMap concurrentHashMap = pcVar.c;
        a aVar = s80.b;
        concurrentHashMap.put(str, s80.k(u80.t(j, defpackage.w80.d)));
        return j03.a;
    }
}
