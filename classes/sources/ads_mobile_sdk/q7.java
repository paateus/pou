package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import defpackage.bd4;
import defpackage.fa4;
import defpackage.ng1;
import defpackage.p54;
import defpackage.ta4;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class q7 implements p54 {
    public final ta4 a;
    public final fa4 b;
    public final defpackage.kk3 c;
    public final o20 d;
    public final f40 e;
    public final ng1 f;
    public final ng1 g;
    public final ng1 h;
    public boolean i;
    public vf j;
    public boolean k;
    public final defpackage.n40 l;
    public final ng1 m;
    public b21 n;

    public q7(defpackage.n40 n40Var, defpackage.dk3 dk3Var, ta4 ta4Var, fa4 fa4Var, defpackage.kk3 kk3Var) {
        n40Var.getClass();
        dk3Var.getClass();
        ta4Var.getClass();
        fa4Var.getClass();
        kk3Var.getClass();
        this.a = ta4Var;
        this.b = fa4Var;
        this.c = kk3Var;
        this.d = dk3Var.get();
        this.e = new f40();
        this.f = tg1.b(false, 1, (Object) null);
        this.g = tg1.b(false, 1, (Object) null);
        this.h = tg1.b(false, 1, (Object) null);
        this.l = n40Var;
        this.m = tg1.b(false, 1, (Object) null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00f5, code lost:
    
        if (r12.d(r0) != r1) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ad A[Catch: all -> 0x00b3, TRY_LEAVE, TryCatch #0 {all -> 0x00b3, blocks: (B:30:0x00a9, B:32:0x00ad, B:37:0x00b5, B:39:0x00c8, B:40:0x00ce), top: B:54:0x00a9 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b5 A[Catch: all -> 0x00b3, TRY_ENTER, TryCatch #0 {all -> 0x00b3, blocks: (B:30:0x00a9, B:32:0x00ad, B:37:0x00b5, B:39:0x00c8, B:40:0x00ce), top: B:54:0x00a9 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(q7 q7Var, String str, List list, r10 r10Var) {
        d7 d7Var;
        long jCurrentTimeMillis;
        List list2;
        ng1 ng1Var;
        ng1 ng1Var2;
        String str2;
        q7Var.getClass();
        if (r10Var instanceof d7) {
            d7Var = (d7) r10Var;
            int i = d7Var.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                d7Var.h = i - Integer.MIN_VALUE;
            } else {
                d7Var = new d7(q7Var, r10Var);
            }
        }
        Object obj = d7Var.f;
        Object objF = xz0.f();
        int i2 = d7Var.h;
        try {
            if (i2 == 0) {
                n32.b(obj);
                q7Var.b.getClass();
                jCurrentTimeMillis = System.currentTimeMillis();
                ng1 ng1Var3 = q7Var.g;
                d7Var.a = q7Var;
                d7Var.b = str;
                d7Var.c = list;
                d7Var.d = ng1Var3;
                d7Var.e = jCurrentTimeMillis;
                d7Var.h = 1;
                if (ng1Var3.c(null, d7Var) != objF) {
                    list2 = list;
                    ng1Var = ng1Var3;
                }
                return objF;
            }
            if (i2 == 1) {
                long j = d7Var.e;
                ng1Var = d7Var.d;
                list2 = d7Var.c;
                String str3 = d7Var.b;
                q7 q7Var2 = d7Var.a;
                n32.b(obj);
                str = str3;
                q7Var = q7Var2;
                jCurrentTimeMillis = j;
            } else {
                if (i2 == 2) {
                    long j2 = d7Var.e;
                    ng1Var2 = d7Var.d;
                    list2 = d7Var.c;
                    str2 = d7Var.b;
                    q7 q7Var3 = d7Var.a;
                    n32.b(obj);
                    q7Var = q7Var3;
                    jCurrentTimeMillis = j2;
                    try {
                        if (!q7Var.i) {
                            return j03.a;
                        }
                        q7Var.i = true;
                        vz0.a aVarU = o6.A().u();
                        aVarU.getClass();
                        vf vfVar = (vf) aVarU;
                        q7Var.j = vfVar;
                        if (vfVar == null) {
                            vz0.l("adQualityDataBuilder");
                            vfVar = null;
                        }
                        vfVar.h(str2).r(jCurrentTimeMillis).l(list2);
                        ng1Var2.b(null);
                        d7Var.a = q7Var;
                        d7Var.b = null;
                        d7Var.c = null;
                        d7Var.d = null;
                        d7Var.h = 3;
                        if (q7Var.c(d7Var) != objF) {
                            d7Var.a = null;
                            d7Var.h = 4;
                        }
                        return objF;
                    } finally {
                    }
                }
                if (i2 != 3) {
                    if (i2 == 4) {
                        n32.b(obj);
                        return j03.a;
                    }
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                q7Var = d7Var.a;
                n32.b(obj);
                d7Var.a = null;
                d7Var.h = 4;
            }
            q7Var.k = false;
            j03 j03Var = j03.a;
            ng1Var2.b(null);
            ng1Var2 = q7Var.f;
            d7Var.a = q7Var;
            d7Var.b = str;
            d7Var.c = list2;
            d7Var.d = ng1Var2;
            d7Var.e = jCurrentTimeMillis;
            d7Var.h = 2;
            if (ng1Var2.c(null, d7Var) != objF) {
                str2 = str;
                if (!q7Var.i) {
                }
            }
            return objF;
        } finally {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x0131, code lost:
    
        if (r4.a(r0, (r10) r2) == r3) goto L67;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0093 A[Catch: all -> 0x0099, TRY_LEAVE, TryCatch #0 {all -> 0x0099, blocks: (B:29:0x008f, B:31:0x0093, B:37:0x009d), top: B:74:0x008f }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c5 A[Catch: all -> 0x00ca, TRY_ENTER, TryCatch #1 {all -> 0x00ca, blocks: (B:41:0x00bf, B:44:0x00c5, B:47:0x00cc, B:49:0x00d0, B:50:0x00d4, B:52:0x00de, B:53:0x00e2, B:55:0x00ee, B:56:0x00f2, B:58:0x00f9, B:59:0x00fd), top: B:75:0x00bf }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d0 A[Catch: all -> 0x00ca, TryCatch #1 {all -> 0x00ca, blocks: (B:41:0x00bf, B:44:0x00c5, B:47:0x00cc, B:49:0x00d0, B:50:0x00d4, B:52:0x00de, B:53:0x00e2, B:55:0x00ee, B:56:0x00f2, B:58:0x00f9, B:59:0x00fd), top: B:75:0x00bf }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00de A[Catch: all -> 0x00ca, TryCatch #1 {all -> 0x00ca, blocks: (B:41:0x00bf, B:44:0x00c5, B:47:0x00cc, B:49:0x00d0, B:50:0x00d4, B:52:0x00de, B:53:0x00e2, B:55:0x00ee, B:56:0x00f2, B:58:0x00f9, B:59:0x00fd), top: B:75:0x00bf }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ee A[Catch: all -> 0x00ca, TryCatch #1 {all -> 0x00ca, blocks: (B:41:0x00bf, B:44:0x00c5, B:47:0x00cc, B:49:0x00d0, B:50:0x00d4, B:52:0x00de, B:53:0x00e2, B:55:0x00ee, B:56:0x00f2, B:58:0x00f9, B:59:0x00fd), top: B:75:0x00bf }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f9 A[Catch: all -> 0x00ca, TryCatch #1 {all -> 0x00ca, blocks: (B:41:0x00bf, B:44:0x00c5, B:47:0x00cc, B:49:0x00d0, B:50:0x00d4, B:52:0x00de, B:53:0x00e2, B:55:0x00ee, B:56:0x00f2, B:58:0x00f9, B:59:0x00fd), top: B:75:0x00bf }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0113 A[PHI: r0 r4
      0x0113: PHI (r0v16 ads_mobile_sdk.o6) = (r0v14 ads_mobile_sdk.o6), (r0v27 ads_mobile_sdk.o6) binds: [B:61:0x0110, B:18:0x0044] A[DONT_GENERATE, DONT_INLINE]
      0x0113: PHI (r4v5 ads_mobile_sdk.q7) = (r4v4 ads_mobile_sdk.q7), (r4v8 ads_mobile_sdk.q7) binds: [B:61:0x0110, B:18:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(q7 q7Var, r10 r10Var) {
        h7 h7Var;
        ng1 ng1Var;
        q7 q7Var2;
        long jCurrentTimeMillis;
        ng1 ng1Var2;
        vf vfVar;
        vf vfVar2;
        vf vfVar3;
        vf vfVar4;
        vf vfVar5;
        o6 o6Var;
        ta4 ta4Var;
        q7 q7Var3 = q7Var;
        q7Var3.getClass();
        if (r10Var instanceof h7) {
            h7Var = (h7) r10Var;
            int i = h7Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                h7Var.f = i - Integer.MIN_VALUE;
            } else {
                h7Var = new h7(q7Var3, r10Var);
            }
        }
        Object obj = h7Var.d;
        Object objF = xz0.f();
        int i2 = h7Var.f;
        if (i2 == 0) {
            n32.b(obj);
            h7Var.a = q7Var3;
            h7Var.f = 1;
            if (q7Var3.a(h7Var) != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ng1 ng1Var3 = (ng1) h7Var.b;
                q7Var2 = h7Var.a;
                n32.b(obj);
                ng1Var = ng1Var3;
                try {
                    if (q7Var2.i) {
                        return j03.a;
                    }
                    q7Var2.i = false;
                    j03 j03Var = j03.a;
                    ng1Var.b(null);
                    q7Var2.b.getClass();
                    jCurrentTimeMillis = System.currentTimeMillis();
                    ng1Var2 = q7Var2.f;
                    h7Var.a = q7Var2;
                    h7Var.b = ng1Var2;
                    h7Var.c = jCurrentTimeMillis;
                    h7Var.f = 3;
                    if (ng1Var2.c(null, h7Var) != objF) {
                        vfVar = q7Var2.j;
                        if (vfVar == null) {
                        }
                        vfVar2 = q7Var2.j;
                        if (vfVar2 == null) {
                        }
                        long jZ = jCurrentTimeMillis - vfVar2.z();
                        vfVar3 = q7Var2.j;
                        if (vfVar3 == null) {
                        }
                        vfVar.q(jZ - vfVar3.C());
                        vfVar4 = q7Var2.j;
                        if (vfVar4 == null) {
                        }
                        vfVar4.p(jCurrentTimeMillis);
                        vfVar5 = q7Var2.j;
                        if (vfVar5 == null) {
                        }
                        o6Var = (o6) vfVar5.b();
                        ng1Var.b(null);
                        h7Var.a = q7Var2;
                        h7Var.b = o6Var;
                        h7Var.f = 4;
                        if (q7Var2.c(h7Var) != objF) {
                        }
                    }
                    return objF;
                } finally {
                    ng1Var.b(null);
                }
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        n32.b(obj);
                        return j03.a;
                    }
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                o6Var = (o6) h7Var.b;
                q7Var2 = h7Var.a;
                n32.b(obj);
                ta4Var = q7Var2.a;
                o6Var.getClass();
                if (((w7) ta4Var).a(o6Var)) {
                    String strB = o6Var.B();
                    strB.getClass();
                    h7Var.a = null;
                    h7Var.b = null;
                    h7Var.f = 5;
                }
                return j03.a;
            }
            long j = h7Var.c;
            ng1 ng1Var4 = (ng1) h7Var.b;
            q7Var2 = h7Var.a;
            n32.b(obj);
            ng1Var2 = ng1Var4;
            jCurrentTimeMillis = j;
            try {
                vfVar = q7Var2.j;
                if (vfVar == null) {
                    vz0.l("adQualityDataBuilder");
                    vfVar = null;
                }
                vfVar2 = q7Var2.j;
                if (vfVar2 == null) {
                    vz0.l("adQualityDataBuilder");
                    vfVar2 = null;
                }
                long jZ2 = jCurrentTimeMillis - vfVar2.z();
                vfVar3 = q7Var2.j;
                if (vfVar3 == null) {
                    vz0.l("adQualityDataBuilder");
                    vfVar3 = null;
                }
                vfVar.q(jZ2 - vfVar3.C());
                vfVar4 = q7Var2.j;
                if (vfVar4 == null) {
                    vz0.l("adQualityDataBuilder");
                    vfVar4 = null;
                }
                vfVar4.p(jCurrentTimeMillis);
                vfVar5 = q7Var2.j;
                if (vfVar5 == null) {
                    vz0.l("adQualityDataBuilder");
                    vfVar5 = null;
                }
                o6Var = (o6) vfVar5.b();
                ng1Var.b(null);
                h7Var.a = q7Var2;
                h7Var.b = o6Var;
                h7Var.f = 4;
                if (q7Var2.c(h7Var) != objF) {
                    ta4Var = q7Var2.a;
                    o6Var.getClass();
                    if (((w7) ta4Var).a(o6Var)) {
                    }
                    return j03.a;
                }
                return objF;
            } catch (Throwable th) {
                throw th;
            }
        }
        q7Var3 = h7Var.a;
        n32.b(obj);
        ng1Var = q7Var3.f;
        h7Var.a = q7Var3;
        h7Var.b = ng1Var;
        h7Var.f = 2;
        if (ng1Var.c(null, h7Var) != objF) {
            q7Var2 = q7Var3;
            if (q7Var2.i) {
            }
        }
        return objF;
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x0113, code lost:
    
        if (r0.b(r2) == r3) goto L58;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v5, types: [ng1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object d(q7 q7Var, r10 r10Var) {
        j7 j7Var;
        ng1 ng1Var;
        u7 u7Var;
        q7 q7Var2 = q7Var;
        q7Var2.getClass();
        if (r10Var instanceof j7) {
            j7Var = (j7) r10Var;
            int i = j7Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                j7Var.e = i - Integer.MIN_VALUE;
            } else {
                j7Var = new j7(q7Var2, r10Var);
            }
        }
        Object objT = j7Var.c;
        Object objF = xz0.f();
        ng1 ng1Var2 = j7Var.e;
        try {
            if (ng1Var2 == 0) {
                n32.b(objT);
                ng1 ng1Var3 = q7Var2.h;
                j7Var.a = q7Var2;
                j7Var.b = ng1Var3;
                j7Var.e = 1;
                if (ng1Var3.c(null, j7Var) != objF) {
                    ng1Var = ng1Var3;
                }
                return objF;
            }
            if (ng1Var2 == 1) {
                ng1 ng1Var4 = j7Var.b;
                q7 q7Var3 = j7Var.a;
                n32.b(objT);
                ng1Var = ng1Var4;
                q7Var2 = q7Var3;
            } else {
                if (ng1Var2 != 2) {
                    if (ng1Var2 == 3) {
                        n32.b(objT);
                        return j03.a;
                    }
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1 ng1Var5 = j7Var.b;
                q7Var2 = j7Var.a;
                n32.b(objT);
                ng1Var2 = ng1Var5;
                u7Var = (u7) objT;
                if (u7Var != null || u7Var.w() == 0) {
                    return j03.a;
                }
                for (Map.Entry entry : u7Var.x().entrySet()) {
                    vf vfVar = (vf) ((o6) entry.getValue()).u();
                    Object value = entry.getValue();
                    value.getClass();
                    o6 o6Var = (o6) value;
                    q7Var2.getClass();
                    List listX = o6Var.x();
                    Long l = listX != null ? (Long) bw.f0(listX) : null;
                    boolean z = false;
                    boolean z2 = o6Var.w() > o6Var.y() && !o6Var.C();
                    if (l != null) {
                        if (o6Var.z() - l.longValue() > 5000) {
                            z = true;
                        }
                    }
                    if (z2 || z) {
                        vfVar.E();
                    }
                    ta4 ta4Var = q7Var2.a;
                    vz0 vz0VarB = vfVar.b();
                    vz0VarB.getClass();
                    ((w7) ta4Var).a((o6) vz0VarB);
                }
                j7Var.a = null;
                j7Var.b = null;
                j7Var.e = 3;
            }
            mh0 data = q7Var2.l.getData();
            j7Var.a = q7Var2;
            j7Var.b = ng1Var;
            j7Var.e = 2;
            objT = rh0.t(data, j7Var);
            ng1Var2 = ng1Var;
            if (objT != objF) {
                u7Var = (u7) objT;
                if (u7Var != null) {
                }
                return j03.a;
            }
            return objF;
        } finally {
            ng1Var2.b(null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x013d, code lost:
    
        if (r4.a(r0, (r10) r2) == r3) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0093 A[Catch: all -> 0x0099, TRY_LEAVE, TryCatch #0 {all -> 0x0099, blocks: (B:29:0x008f, B:31:0x0093, B:37:0x009d), top: B:77:0x008f }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c5 A[Catch: all -> 0x00ca, TRY_ENTER, TryCatch #1 {all -> 0x00ca, blocks: (B:41:0x00bf, B:44:0x00c5, B:47:0x00cd, B:49:0x00d1, B:50:0x00d5, B:52:0x00df, B:53:0x00e3, B:55:0x00ef, B:56:0x00f3, B:58:0x00fa, B:59:0x00fe, B:61:0x0105, B:62:0x0109), top: B:78:0x00bf }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d1 A[Catch: all -> 0x00ca, TryCatch #1 {all -> 0x00ca, blocks: (B:41:0x00bf, B:44:0x00c5, B:47:0x00cd, B:49:0x00d1, B:50:0x00d5, B:52:0x00df, B:53:0x00e3, B:55:0x00ef, B:56:0x00f3, B:58:0x00fa, B:59:0x00fe, B:61:0x0105, B:62:0x0109), top: B:78:0x00bf }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00df A[Catch: all -> 0x00ca, TryCatch #1 {all -> 0x00ca, blocks: (B:41:0x00bf, B:44:0x00c5, B:47:0x00cd, B:49:0x00d1, B:50:0x00d5, B:52:0x00df, B:53:0x00e3, B:55:0x00ef, B:56:0x00f3, B:58:0x00fa, B:59:0x00fe, B:61:0x0105, B:62:0x0109), top: B:78:0x00bf }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ef A[Catch: all -> 0x00ca, TryCatch #1 {all -> 0x00ca, blocks: (B:41:0x00bf, B:44:0x00c5, B:47:0x00cd, B:49:0x00d1, B:50:0x00d5, B:52:0x00df, B:53:0x00e3, B:55:0x00ef, B:56:0x00f3, B:58:0x00fa, B:59:0x00fe, B:61:0x0105, B:62:0x0109), top: B:78:0x00bf }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fa A[Catch: all -> 0x00ca, TryCatch #1 {all -> 0x00ca, blocks: (B:41:0x00bf, B:44:0x00c5, B:47:0x00cd, B:49:0x00d1, B:50:0x00d5, B:52:0x00df, B:53:0x00e3, B:55:0x00ef, B:56:0x00f3, B:58:0x00fa, B:59:0x00fe, B:61:0x0105, B:62:0x0109), top: B:78:0x00bf }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0105 A[Catch: all -> 0x00ca, TryCatch #1 {all -> 0x00ca, blocks: (B:41:0x00bf, B:44:0x00c5, B:47:0x00cd, B:49:0x00d1, B:50:0x00d5, B:52:0x00df, B:53:0x00e3, B:55:0x00ef, B:56:0x00f3, B:58:0x00fa, B:59:0x00fe, B:61:0x0105, B:62:0x0109), top: B:78:0x00bf }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x011f A[PHI: r0 r4
      0x011f: PHI (r0v19 ads_mobile_sdk.o6) = (r0v16 ads_mobile_sdk.o6), (r0v30 ads_mobile_sdk.o6) binds: [B:64:0x011c, B:18:0x0044] A[DONT_GENERATE, DONT_INLINE]
      0x011f: PHI (r4v5 ads_mobile_sdk.q7) = (r4v4 ads_mobile_sdk.q7), (r4v8 ads_mobile_sdk.q7) binds: [B:64:0x011c, B:18:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object e(q7 q7Var, r10 r10Var) {
        l7 l7Var;
        ng1 ng1Var;
        q7 q7Var2;
        long jCurrentTimeMillis;
        ng1 ng1Var2;
        vf vfVar;
        vf vfVar2;
        vf vfVar3;
        vf vfVar4;
        vf vfVar5;
        vf vfVar6;
        o6 o6Var;
        ta4 ta4Var;
        q7 q7Var3 = q7Var;
        q7Var3.getClass();
        if (r10Var instanceof l7) {
            l7Var = (l7) r10Var;
            int i = l7Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                l7Var.f = i - Integer.MIN_VALUE;
            } else {
                l7Var = new l7(q7Var3, r10Var);
            }
        }
        Object obj = l7Var.d;
        Object objF = xz0.f();
        int i2 = l7Var.f;
        if (i2 == 0) {
            n32.b(obj);
            l7Var.a = q7Var3;
            l7Var.f = 1;
            if (q7Var3.a(l7Var) != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ng1 ng1Var3 = (ng1) l7Var.b;
                q7Var2 = l7Var.a;
                n32.b(obj);
                ng1Var = ng1Var3;
                try {
                    if (q7Var2.i) {
                        return j03.a;
                    }
                    q7Var2.i = false;
                    j03 j03Var = j03.a;
                    ng1Var.b(null);
                    q7Var2.b.getClass();
                    jCurrentTimeMillis = System.currentTimeMillis();
                    ng1Var2 = q7Var2.f;
                    l7Var.a = q7Var2;
                    l7Var.b = ng1Var2;
                    l7Var.c = jCurrentTimeMillis;
                    l7Var.f = 3;
                    if (ng1Var2.c(null, l7Var) != objF) {
                        vfVar = q7Var2.j;
                        if (vfVar == null) {
                        }
                        vfVar2 = q7Var2.j;
                        if (vfVar2 == null) {
                        }
                        long jZ = jCurrentTimeMillis - vfVar2.z();
                        vfVar3 = q7Var2.j;
                        if (vfVar3 == null) {
                        }
                        vfVar.q(jZ - vfVar3.C());
                        vfVar4 = q7Var2.j;
                        if (vfVar4 == null) {
                        }
                        vfVar4.s(jCurrentTimeMillis);
                        vfVar5 = q7Var2.j;
                        if (vfVar5 == null) {
                        }
                        vfVar5.D();
                        vfVar6 = q7Var2.j;
                        if (vfVar6 == null) {
                        }
                        o6Var = (o6) vfVar6.b();
                        ng1Var.b(null);
                        l7Var.a = q7Var2;
                        l7Var.b = o6Var;
                        l7Var.f = 4;
                        if (q7Var2.c(l7Var) != objF) {
                        }
                    }
                    return objF;
                } finally {
                    ng1Var.b(null);
                }
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        n32.b(obj);
                        return j03.a;
                    }
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                o6Var = (o6) l7Var.b;
                q7Var2 = l7Var.a;
                n32.b(obj);
                ta4Var = q7Var2.a;
                o6Var.getClass();
                if (((w7) ta4Var).a(o6Var)) {
                    String strB = o6Var.B();
                    strB.getClass();
                    l7Var.a = null;
                    l7Var.b = null;
                    l7Var.f = 5;
                }
                return j03.a;
            }
            long j = l7Var.c;
            ng1 ng1Var4 = (ng1) l7Var.b;
            q7Var2 = l7Var.a;
            n32.b(obj);
            ng1Var2 = ng1Var4;
            jCurrentTimeMillis = j;
            try {
                vfVar = q7Var2.j;
                if (vfVar == null) {
                    vz0.l("adQualityDataBuilder");
                    vfVar = null;
                }
                vfVar2 = q7Var2.j;
                if (vfVar2 == null) {
                    vz0.l("adQualityDataBuilder");
                    vfVar2 = null;
                }
                long jZ2 = jCurrentTimeMillis - vfVar2.z();
                vfVar3 = q7Var2.j;
                if (vfVar3 == null) {
                    vz0.l("adQualityDataBuilder");
                    vfVar3 = null;
                }
                vfVar.q(jZ2 - vfVar3.C());
                vfVar4 = q7Var2.j;
                if (vfVar4 == null) {
                    vz0.l("adQualityDataBuilder");
                    vfVar4 = null;
                }
                vfVar4.s(jCurrentTimeMillis);
                vfVar5 = q7Var2.j;
                if (vfVar5 == null) {
                    vz0.l("adQualityDataBuilder");
                    vfVar5 = null;
                }
                vfVar5.D();
                vfVar6 = q7Var2.j;
                if (vfVar6 == null) {
                    vz0.l("adQualityDataBuilder");
                    vfVar6 = null;
                }
                o6Var = (o6) vfVar6.b();
                ng1Var.b(null);
                l7Var.a = q7Var2;
                l7Var.b = o6Var;
                l7Var.f = 4;
                if (q7Var2.c(l7Var) != objF) {
                    ta4Var = q7Var2.a;
                    o6Var.getClass();
                    if (((w7) ta4Var).a(o6Var)) {
                    }
                    return j03.a;
                }
                return objF;
            } catch (Throwable th) {
                throw th;
            }
        }
        q7Var3 = l7Var.a;
        n32.b(obj);
        ng1Var = q7Var3.f;
        l7Var.a = q7Var3;
        l7Var.b = ng1Var;
        l7Var.f = 2;
        if (ng1Var.c(null, l7Var) != objF) {
            q7Var2 = q7Var3;
            if (q7Var2.i) {
            }
        }
        return objF;
    }

    /* JADX WARN: Code restructure failed: missing block: B:71:0x0155, code lost:
    
        if (r2.d(r0) != r1) goto L73;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0099 A[Catch: all -> 0x009e, TRY_ENTER, TryCatch #1 {all -> 0x009e, blocks: (B:34:0x0093, B:37:0x0099, B:40:0x00a1, B:42:0x00a7, B:44:0x00ab, B:45:0x00af, B:47:0x00c9, B:48:0x00cd, B:50:0x00f1, B:52:0x00f5, B:53:0x00f9, B:54:0x0101, B:56:0x0105, B:57:0x0109, B:59:0x010f, B:61:0x0113, B:62:0x0117, B:64:0x0131, B:65:0x0135, B:66:0x013d, B:68:0x0141, B:69:0x0145), top: B:80:0x0093 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a7 A[Catch: all -> 0x009e, TryCatch #1 {all -> 0x009e, blocks: (B:34:0x0093, B:37:0x0099, B:40:0x00a1, B:42:0x00a7, B:44:0x00ab, B:45:0x00af, B:47:0x00c9, B:48:0x00cd, B:50:0x00f1, B:52:0x00f5, B:53:0x00f9, B:54:0x0101, B:56:0x0105, B:57:0x0109, B:59:0x010f, B:61:0x0113, B:62:0x0117, B:64:0x0131, B:65:0x0135, B:66:0x013d, B:68:0x0141, B:69:0x0145), top: B:80:0x0093 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0105 A[Catch: all -> 0x009e, TryCatch #1 {all -> 0x009e, blocks: (B:34:0x0093, B:37:0x0099, B:40:0x00a1, B:42:0x00a7, B:44:0x00ab, B:45:0x00af, B:47:0x00c9, B:48:0x00cd, B:50:0x00f1, B:52:0x00f5, B:53:0x00f9, B:54:0x0101, B:56:0x0105, B:57:0x0109, B:59:0x010f, B:61:0x0113, B:62:0x0117, B:64:0x0131, B:65:0x0135, B:66:0x013d, B:68:0x0141, B:69:0x0145), top: B:80:0x0093 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x010f A[Catch: all -> 0x009e, TryCatch #1 {all -> 0x009e, blocks: (B:34:0x0093, B:37:0x0099, B:40:0x00a1, B:42:0x00a7, B:44:0x00ab, B:45:0x00af, B:47:0x00c9, B:48:0x00cd, B:50:0x00f1, B:52:0x00f5, B:53:0x00f9, B:54:0x0101, B:56:0x0105, B:57:0x0109, B:59:0x010f, B:61:0x0113, B:62:0x0117, B:64:0x0131, B:65:0x0135, B:66:0x013d, B:68:0x0141, B:69:0x0145), top: B:80:0x0093 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0141 A[Catch: all -> 0x009e, TryCatch #1 {all -> 0x009e, blocks: (B:34:0x0093, B:37:0x0099, B:40:0x00a1, B:42:0x00a7, B:44:0x00ab, B:45:0x00af, B:47:0x00c9, B:48:0x00cd, B:50:0x00f1, B:52:0x00f5, B:53:0x00f9, B:54:0x0101, B:56:0x0105, B:57:0x0109, B:59:0x010f, B:61:0x0113, B:62:0x0117, B:64:0x0131, B:65:0x0135, B:66:0x013d, B:68:0x0141, B:69:0x0145), top: B:80:0x0093 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object f(q7 q7Var, r10 r10Var) {
        n7 n7Var;
        ng1 ng1Var;
        long jCurrentTimeMillis;
        q7 q7Var2;
        ng1 ng1Var2;
        vf vfVar;
        vf vfVar2;
        vf vfVar3;
        q7Var.getClass();
        if (r10Var instanceof n7) {
            n7Var = (n7) r10Var;
            int i = n7Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                n7Var.f = i - Integer.MIN_VALUE;
            } else {
                n7Var = new n7(q7Var, r10Var);
            }
        }
        Object obj = n7Var.d;
        Object objF = xz0.f();
        int i2 = n7Var.f;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = q7Var.g;
                n7Var.a = q7Var;
                n7Var.b = ng1Var;
                n7Var.f = 1;
                if (ng1Var.c(null, n7Var) != objF) {
                }
                return objF;
            }
            if (i2 == 1) {
                ng1 ng1Var3 = n7Var.b;
                q7 q7Var3 = n7Var.a;
                n32.b(obj);
                ng1Var = ng1Var3;
                q7Var = q7Var3;
            } else {
                if (i2 != 2) {
                    if (i2 == 3) {
                        n32.b(obj);
                        return j03.a;
                    }
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                jCurrentTimeMillis = n7Var.c;
                ng1Var2 = n7Var.b;
                q7Var2 = n7Var.a;
                n32.b(obj);
                try {
                    vfVar = q7Var2.j;
                    if (vfVar == null) {
                        vz0.l("adQualityDataBuilder");
                        vfVar = null;
                    }
                    if (vfVar.x() > 0) {
                        vf vfVar4 = q7Var2.j;
                        if (vfVar4 == null) {
                            vz0.l("adQualityDataBuilder");
                            vfVar4 = null;
                        }
                        List listY = vfVar4.y();
                        listY.getClass();
                        Object objE0 = bw.e0(listY);
                        objE0.getClass();
                        long jLongValue = jCurrentTimeMillis - ((Number) objE0).longValue();
                        vf vfVar5 = q7Var2.j;
                        if (vfVar5 == null) {
                            vz0.l("adQualityDataBuilder");
                            vfVar5 = null;
                        }
                        vfVar5.t();
                        ex0 ex0Var = ((e8) q7Var2.c).a;
                        ex0Var.getClass();
                        if (jLongValue < ((Number) ex0Var.a("gads:ad_quality_metrics:bounce_time_threshold_ms", 5000L, yr.d)).longValue()) {
                            vf vfVar6 = q7Var2.j;
                            if (vfVar6 == null) {
                                vz0.l("adQualityDataBuilder");
                                vfVar6 = null;
                            }
                            vfVar6.i(vfVar6.w() + 1);
                        }
                    }
                    vfVar2 = q7Var2.j;
                    if (vfVar2 == null) {
                        vz0.l("adQualityDataBuilder");
                        vfVar2 = null;
                    }
                    if (vfVar2.A() > 0) {
                        vf vfVar7 = q7Var2.j;
                        if (vfVar7 == null) {
                            vz0.l("adQualityDataBuilder");
                            vfVar7 = null;
                        }
                        List listB = vfVar7.B();
                        listB.getClass();
                        Object objE02 = bw.e0(listB);
                        objE02.getClass();
                        long jLongValue2 = jCurrentTimeMillis - ((Number) objE02).longValue();
                        vf vfVar8 = q7Var2.j;
                        if (vfVar8 == null) {
                            vz0.l("adQualityDataBuilder");
                            vfVar8 = null;
                        }
                        vfVar8.u(vfVar8.C() + jLongValue2);
                    }
                    vfVar3 = q7Var2.j;
                    if (vfVar3 == null) {
                        vz0.l("adQualityDataBuilder");
                        vfVar3 = null;
                    }
                    vfVar3.n(jCurrentTimeMillis);
                    ng1Var.b(null);
                    n7Var.a = null;
                    n7Var.b = null;
                    n7Var.f = 3;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!q7Var.k) {
                return j03.a;
            }
            q7Var.k = false;
            j03 j03Var = j03.a;
            ng1Var.b(null);
            q7Var.b.getClass();
            jCurrentTimeMillis = System.currentTimeMillis();
            ng1 ng1Var4 = q7Var.f;
            n7Var.a = q7Var;
            n7Var.b = ng1Var4;
            n7Var.c = jCurrentTimeMillis;
            n7Var.f = 2;
            if (ng1Var4.c(null, n7Var) != objF) {
                q7Var2 = q7Var;
                ng1Var2 = ng1Var4;
                vfVar = q7Var2.j;
                if (vfVar == null) {
                }
                if (vfVar.x() > 0) {
                }
                vfVar2 = q7Var2.j;
                if (vfVar2 == null) {
                }
                if (vfVar2.A() > 0) {
                }
                vfVar3 = q7Var2.j;
                if (vfVar3 == null) {
                }
                vfVar3.n(jCurrentTimeMillis);
                ng1Var.b(null);
                n7Var.a = null;
                n7Var.b = null;
                n7Var.f = 3;
            }
            return objF;
        } finally {
            ng1Var.b(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(r10 r10Var) throws Throwable {
        w6 w6Var;
        ng1 ng1Var;
        Throwable th;
        ng1 ng1Var2;
        if (r10Var instanceof w6) {
            w6Var = (w6) r10Var;
            int i = w6Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                w6Var.e = i - Integer.MIN_VALUE;
            } else {
                w6Var = new w6(this, r10Var);
            }
        }
        Object obj = w6Var.c;
        Object objF = xz0.f();
        int i2 = w6Var.e;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = this.h;
                w6Var.a = this;
                w6Var.b = ng1Var;
                w6Var.e = 1;
                if (ng1Var.c(null, w6Var) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1Var2 = (ng1) w6Var.a;
                try {
                    n32.b(obj);
                    ng1Var2.b(null);
                    return j03.a;
                } catch (Throwable th2) {
                    th = th2;
                    ng1Var2.b(null);
                    throw th;
                }
            }
            ng1 ng1Var3 = w6Var.b;
            q7 q7Var = (q7) w6Var.a;
            n32.b(obj);
            ng1Var = ng1Var3;
            this = q7Var;
            defpackage.n40 n40Var = this.l;
            bd4 bd4Var = new bd4(null);
            w6Var.a = ng1Var;
            w6Var.b = null;
            w6Var.e = 2;
            Object objA = n40Var.a(bd4Var, w6Var);
            if (objA != objF) {
                ng1 ng1Var4 = ng1Var;
                obj = objA;
                ng1Var2 = ng1Var4;
                ng1Var2.b(null);
                return j03.a;
            }
            return objF;
        } catch (Throwable th3) {
            ng1 ng1Var5 = ng1Var;
            th = th3;
            ng1Var2 = ng1Var5;
            ng1Var2.b(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(q7 q7Var, r10 r10Var) {
        f7 f7Var;
        ng1 ng1Var;
        long j;
        q7Var.getClass();
        if (r10Var instanceof f7) {
            f7Var = (f7) r10Var;
            int i = f7Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                f7Var.f = i - Integer.MIN_VALUE;
            } else {
                f7Var = new f7(q7Var, r10Var);
            }
        }
        Object obj = f7Var.d;
        Object objF = xz0.f();
        int i2 = f7Var.f;
        if (i2 == 0) {
            n32.b(obj);
            q7Var.b.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            ng1Var = q7Var.f;
            f7Var.a = q7Var;
            f7Var.b = ng1Var;
            f7Var.c = jCurrentTimeMillis;
            f7Var.f = 1;
            if (ng1Var.c(null, f7Var) == objF) {
                return objF;
            }
            j = jCurrentTimeMillis;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = f7Var.c;
            ng1 ng1Var2 = f7Var.b;
            q7 q7Var2 = f7Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            q7Var = q7Var2;
        }
        try {
            vf vfVar = q7Var.j;
            if (vfVar == null) {
                vz0.l("adQualityDataBuilder");
                vfVar = null;
            }
            vfVar.j(j);
            ng1Var.b(null);
            return j03.a;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00d9, code lost:
    
        if (r11.c(r0) != r1) goto L54;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0086 A[Catch: all -> 0x008c, TRY_LEAVE, TryCatch #0 {all -> 0x008c, blocks: (B:30:0x0082, B:32:0x0086, B:37:0x008e), top: B:60:0x0082 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008e A[Catch: all -> 0x008c, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x008c, blocks: (B:30:0x0082, B:32:0x0086, B:37:0x008e), top: B:60:0x0082 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b5 A[Catch: all -> 0x00bc, TryCatch #1 {all -> 0x00bc, blocks: (B:42:0x00b1, B:44:0x00b5, B:47:0x00be), top: B:61:0x00b1 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d1 A[PHI: r11
      0x00d1: PHI (r11v8 ads_mobile_sdk.q7) = (r11v6 ads_mobile_sdk.q7), (r11v14 ads_mobile_sdk.q7) binds: [B:49:0x00ce, B:18:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(q7 q7Var, r10 r10Var) {
        z6 z6Var;
        q7 q7Var2;
        ng1 ng1Var;
        ng1 ng1Var2;
        long j;
        q7 q7Var3;
        vf vfVar;
        q7Var.getClass();
        if (r10Var instanceof z6) {
            z6Var = (z6) r10Var;
            int i = z6Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                z6Var.f = i - Integer.MIN_VALUE;
            } else {
                z6Var = new z6(q7Var, r10Var);
            }
        }
        Object obj = z6Var.d;
        Object objF = xz0.f();
        int i2 = z6Var.f;
        if (i2 == 0) {
            n32.b(obj);
            z6Var.a = q7Var;
            z6Var.f = 1;
            if (q7Var.a(z6Var) != objF) {
            }
            return objF;
        }
        if (i2 == 1) {
            q7Var = z6Var.a;
            n32.b(obj);
        } else {
            if (i2 == 2) {
                ng1Var = z6Var.b;
                q7Var2 = z6Var.a;
                n32.b(obj);
                try {
                    if (!q7Var2.k) {
                        return j03.a;
                    }
                    q7Var2.k = true;
                    j03 j03Var = j03.a;
                    ng1Var.b(null);
                    q7Var2.b.getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    ng1Var2 = q7Var2.f;
                    z6Var.a = q7Var2;
                    z6Var.b = ng1Var2;
                    z6Var.c = jCurrentTimeMillis;
                    z6Var.f = 3;
                    if (ng1Var2.c(null, z6Var) != objF) {
                        j = jCurrentTimeMillis;
                        q7Var3 = q7Var2;
                        vfVar = q7Var3.j;
                        if (vfVar == null) {
                        }
                        vfVar.m(j);
                        ng1Var.b(null);
                        z6Var.a = q7Var3;
                        z6Var.b = null;
                        z6Var.f = 4;
                        if (q7Var3.a(j, (r10) z6Var) != objF) {
                        }
                    }
                    return objF;
                } finally {
                    ng1Var.b(null);
                }
            }
            if (i2 == 3) {
                long j2 = z6Var.c;
                ng1 ng1Var3 = z6Var.b;
                q7Var2 = z6Var.a;
                n32.b(obj);
                j = j2;
                ng1Var2 = ng1Var3;
                q7Var3 = q7Var2;
                try {
                    vfVar = q7Var3.j;
                    if (vfVar == null) {
                        vz0.l("adQualityDataBuilder");
                        vfVar = null;
                    }
                    vfVar.m(j);
                    ng1Var.b(null);
                    z6Var.a = q7Var3;
                    z6Var.b = null;
                    z6Var.f = 4;
                    if (q7Var3.a(j, (r10) z6Var) != objF) {
                        z6Var.a = null;
                        z6Var.f = 5;
                    }
                    return objF;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (i2 != 4) {
                if (i2 == 5) {
                    n32.b(obj);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            q7Var3 = z6Var.a;
            n32.b(obj);
            z6Var.a = null;
            z6Var.f = 5;
        }
        ng1 ng1Var4 = q7Var.g;
        z6Var.a = q7Var;
        z6Var.b = ng1Var4;
        z6Var.f = 2;
        if (ng1Var4.c(null, z6Var) != objF) {
            q7Var2 = q7Var;
            ng1Var = ng1Var4;
            if (!q7Var2.k) {
            }
        }
        return objF;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, r10 r10Var) throws Throwable {
        s6 s6Var;
        ng1 ng1Var;
        Throwable th;
        ng1 ng1Var2;
        if (r10Var instanceof s6) {
            s6Var = (s6) r10Var;
            int i = s6Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                s6Var.f = i - Integer.MIN_VALUE;
            } else {
                s6Var = new s6(this, r10Var);
            }
        }
        Object obj = s6Var.d;
        Object objF = xz0.f();
        int i2 = s6Var.f;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = this.h;
                s6Var.a = this;
                s6Var.b = str;
                s6Var.c = ng1Var;
                s6Var.f = 1;
                if (ng1Var.c(null, s6Var) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1Var2 = (ng1) s6Var.a;
                try {
                    n32.b(obj);
                    ng1Var2.b(null);
                    return j03.a;
                } catch (Throwable th2) {
                    th = th2;
                    ng1Var = ng1Var2;
                    ng1Var.b(null);
                    throw th;
                }
            }
            ng1 ng1Var3 = s6Var.c;
            str = s6Var.b;
            q7 q7Var = (q7) s6Var.a;
            n32.b(obj);
            ng1Var = ng1Var3;
            this = q7Var;
            defpackage.n40 n40Var = this.l;
            t6 t6Var = new t6(str, null);
            s6Var.a = ng1Var;
            s6Var.b = null;
            s6Var.c = null;
            s6Var.f = 2;
            Object objA = n40Var.a(t6Var, s6Var);
            if (objA != objF) {
                ng1 ng1Var4 = ng1Var;
                obj = objA;
                ng1Var2 = ng1Var4;
                ng1Var2.b(null);
                return j03.a;
            }
            return objF;
        } catch (Throwable th3) {
            th = th3;
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(r10 r10Var) {
        o7 o7Var;
        ng1 ng1Var;
        long j;
        if (r10Var instanceof o7) {
            o7Var = (o7) r10Var;
            int i = o7Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                o7Var.f = i - Integer.MIN_VALUE;
            } else {
                o7Var = new o7(this, r10Var);
            }
        }
        Object obj = o7Var.d;
        Object objF = xz0.f();
        int i2 = o7Var.f;
        if (i2 == 0) {
            n32.b(obj);
            ex0 ex0Var = ((e8) this.c).a;
            ex0Var.getClass();
            if (!((Boolean) ex0Var.a("gads:ad_quality_metrics:heartbeat_enabled", Boolean.FALSE, yr.b)).booleanValue()) {
                return j03.a;
            }
            ex0 ex0Var2 = ((e8) this.c).a;
            ex0Var2.getClass();
            long jLongValue = ((Number) ex0Var2.a("gads:ad_quality_metrics:heartbeat_interval_ms", 10000L, yr.d)).longValue();
            if (jLongValue <= 0) {
                return j03.a;
            }
            ng1Var = this.m;
            o7Var.a = this;
            o7Var.b = ng1Var;
            o7Var.c = jLongValue;
            o7Var.f = 1;
            if (ng1Var.c(null, o7Var) == objF) {
                return objF;
            }
            j = jLongValue;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = o7Var.c;
            ng1 ng1Var2 = o7Var.b;
            q7 q7Var = o7Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = q7Var;
        }
        try {
            b21 b21Var = this.n;
            if (b21Var != null) {
                a.a(b21Var, (CancellationException) null, 1, (Object) null);
            }
            this.n = zn.d(this.d, (a20) null, (s20) null, new p7(j, this, null), 3, (Object) null);
            j03 j03Var = j03.a;
            ng1Var.b(null);
            return j03Var;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(long j, r10 r10Var) {
        u6 u6Var;
        ng1 ng1Var;
        if (r10Var instanceof u6) {
            u6Var = (u6) r10Var;
            int i = u6Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                u6Var.f = i - Integer.MIN_VALUE;
            } else {
                u6Var = new u6(this, r10Var);
            }
        }
        Object obj = u6Var.d;
        Object objF = xz0.f();
        int i2 = u6Var.f;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = this.f;
            u6Var.a = this;
            u6Var.b = ng1Var;
            u6Var.c = j;
            u6Var.f = 1;
            if (ng1Var.c(null, u6Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = u6Var.c;
            ng1 ng1Var2 = u6Var.b;
            q7 q7Var = u6Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = q7Var;
        }
        try {
            vf vfVar = this.j;
            if (vfVar == null) {
                vz0.l("adQualityDataBuilder");
                vfVar = null;
            }
            vf vfVar2 = this.j;
            if (vfVar2 == null) {
                vz0.l("adQualityDataBuilder");
                vfVar2 = null;
            }
            long jZ = j - vfVar2.z();
            vf vfVar3 = this.j;
            if (vfVar3 == null) {
                vz0.l("adQualityDataBuilder");
                vfVar3 = null;
            }
            vfVar.q(jZ - vfVar3.C());
            ng1Var.b(null);
            return j03.a;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r10 r10Var) {
        v6 v6Var;
        ng1 ng1Var;
        if (r10Var instanceof v6) {
            v6Var = (v6) r10Var;
            int i = v6Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                v6Var.e = i - Integer.MIN_VALUE;
            } else {
                v6Var = new v6(this, r10Var);
            }
        }
        Object obj = v6Var.c;
        Object objF = xz0.f();
        int i2 = v6Var.e;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = this.m;
            v6Var.a = this;
            v6Var.b = ng1Var;
            v6Var.e = 1;
            if (ng1Var.c(null, v6Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = v6Var.b;
            q7 q7Var = v6Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = q7Var;
        }
        try {
            b21 b21Var = this.n;
            if (b21Var != null) {
                a.a(b21Var, (CancellationException) null, 1, (Object) null);
            }
            this.n = null;
            j03 j03Var = j03.a;
            ng1Var.b(null);
            return j03Var;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a8, code lost:
    
        if (r8 != r1) goto L38;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v6, types: [ng1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(r10 r10Var) {
        a7 a7Var;
        ng1 ng1Var;
        ?? r7;
        o6 o6Var;
        q7 q7Var;
        ng1 ng1Var2;
        if (r10Var instanceof a7) {
            a7Var = (a7) r10Var;
            int i = a7Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                a7Var.f = i - Integer.MIN_VALUE;
            } else {
                a7Var = new a7(this, r10Var);
            }
        }
        Object objA = a7Var.d;
        Object objF = xz0.f();
        int i2 = a7Var.f;
        try {
            try {
                if (i2 == 0) {
                    n32.b(objA);
                    ng1Var = this.f;
                    a7Var.a = this;
                    a7Var.b = ng1Var;
                    a7Var.f = 1;
                    this = this;
                    if (ng1Var.c(null, a7Var) != objF) {
                    }
                    return objF;
                }
                if (i2 == 1) {
                    ng1 ng1Var3 = (ng1) a7Var.b;
                    q7 q7Var2 = (q7) a7Var.a;
                    n32.b(objA);
                    ng1Var = ng1Var3;
                    r7 = q7Var2;
                } else {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            t72.a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ng1 ng1Var4 = (ng1) a7Var.a;
                        n32.b(objA);
                        this = ng1Var4;
                        this.b(null);
                        return j03.a;
                    }
                    ng1 ng1Var5 = a7Var.c;
                    o6Var = (o6) a7Var.b;
                    q7Var = (q7) a7Var.a;
                    n32.b(objA);
                    ng1Var2 = ng1Var5;
                    defpackage.n40 n40Var = q7Var.l;
                    b7 b7Var = new b7(o6Var, null);
                    a7Var.a = ng1Var2;
                    a7Var.b = null;
                    a7Var.c = null;
                    a7Var.f = 3;
                    objA = n40Var.a(b7Var, a7Var);
                    this = ng1Var2;
                }
                vf vfVar = r7.j;
                if (vfVar == null) {
                    vz0.l("adQualityDataBuilder");
                    vfVar = null;
                }
                o6Var = (o6) vfVar.b();
                ng1Var.b(null);
                ng1 ng1Var6 = r7.h;
                a7Var.a = r7;
                a7Var.b = o6Var;
                a7Var.c = ng1Var6;
                a7Var.f = 2;
                if (ng1Var6.c(null, a7Var) != objF) {
                    q7Var = r7;
                    ng1Var2 = ng1Var6;
                    defpackage.n40 n40Var2 = q7Var.l;
                    b7 b7Var2 = new b7(o6Var, null);
                    a7Var.a = ng1Var2;
                    a7Var.b = null;
                    a7Var.c = null;
                    a7Var.f = 3;
                    objA = n40Var2.a(b7Var2, a7Var);
                    this = ng1Var2;
                }
                return objF;
            } catch (Throwable th) {
                throw th;
            }
        } finally {
            this.b(null);
        }
    }
}
