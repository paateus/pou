package ads_mobile_sdk;

import defpackage.d94;
import defpackage.hc4;
import defpackage.in3;
import defpackage.la4;
import defpackage.ng1;
import defpackage.x84;
import defpackage.z94;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class pt2 extends nc1 implements x84, defpackage.u24, defpackage.d04 {
    public final LinkedHashMap A;
    public final LinkedHashMap B;
    public final LinkedHashMap C;
    public final LinkedHashMap D;
    public final LinkedHashMap E;
    public boolean F;
    public final LinkedHashMap G;
    public boolean H;
    public final o20 c;
    public final z94 d;
    public final g83 e;
    public final d94 f;
    public final ex0 g;
    public final in3 h;
    public final defpackage.kj3 i;
    public final defpackage.kj3 j;
    public final defpackage.kj3 k;
    public final defpackage.kj3 l;
    public final defpackage.kj3 m;
    public final defpackage.kj3 n;
    public final zd3 o;
    public final k6 p;
    public final ng1 q;
    public b21 r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public long w;
    public boolean x;
    public long y;
    public final LinkedHashMap z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pt2(o20 o20Var, z94 z94Var, g83 g83Var, d94 d94Var, ex0 ex0Var, in3 in3Var, defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2, defpackage.vl3 vl3Var3, defpackage.vl3 vl3Var4, defpackage.vl3 vl3Var5, defpackage.vl3 vl3Var6, zd3 zd3Var, k6 k6Var) {
        super((s11) null, 3);
        o20Var.getClass();
        z94Var.getClass();
        g83Var.getClass();
        d94Var.getClass();
        ex0Var.getClass();
        in3Var.getClass();
        vl3Var.getClass();
        vl3Var2.getClass();
        vl3Var3.getClass();
        vl3Var4.getClass();
        vl3Var5.getClass();
        vl3Var6.getClass();
        zd3Var.getClass();
        k6Var.getClass();
        this.c = o20Var;
        this.d = z94Var;
        this.e = g83Var;
        this.f = d94Var;
        this.g = ex0Var;
        this.h = in3Var;
        this.i = vl3Var;
        this.j = vl3Var2;
        this.k = vl3Var3;
        this.l = vl3Var4;
        this.m = vl3Var5;
        this.n = vl3Var6;
        this.o = zd3Var;
        this.p = k6Var;
        this.q = tg1.b(false, 1, (Object) null);
        defpackage.dx dxVarB = j21.b((b21) null, 1, (Object) null);
        dxVarB.a();
        this.r = dxVarB;
        this.s = true;
        this.t = true;
        this.u = true;
        this.v = true;
        a aVar = s80.b;
        this.w = aVar.c();
        this.x = true;
        this.y = aVar.c();
        this.z = new LinkedHashMap();
        this.A = new LinkedHashMap();
        this.B = new LinkedHashMap();
        this.C = new LinkedHashMap();
        this.D = new LinkedHashMap();
        this.E = new LinkedHashMap();
        this.G = new LinkedHashMap();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:34:0x00da, B:69:0x017e], limit reached: 169 */
    /* JADX WARN: Path cross not found for [B:69:0x017e, B:34:0x00da], limit reached: 169 */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0279 A[Catch: all -> 0x0253, TRY_LEAVE, TryCatch #2 {all -> 0x0253, blocks: (B:93:0x0240, B:95:0x0247, B:97:0x024b, B:99:0x024f, B:102:0x0256, B:104:0x025a, B:106:0x025e, B:108:0x0262, B:109:0x0263, B:110:0x0268, B:111:0x0269, B:112:0x0270, B:113:0x0271, B:114:0x0278, B:115:0x0279), top: B:168:0x0240 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02be A[Catch: all -> 0x02ca, TryCatch #5 {all -> 0x02ca, blocks: (B:129:0x02b7, B:131:0x02be, B:133:0x02c2, B:135:0x02c6, B:138:0x02cd, B:140:0x02d1, B:142:0x02d5, B:144:0x02d9, B:145:0x02da, B:146:0x02df, B:147:0x02e0, B:148:0x02e7, B:149:0x02e8, B:150:0x02ef, B:151:0x02f0), top: B:173:0x02b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02f0 A[Catch: all -> 0x02ca, TRY_LEAVE, TryCatch #5 {all -> 0x02ca, blocks: (B:129:0x02b7, B:131:0x02be, B:133:0x02c2, B:135:0x02c6, B:138:0x02cd, B:140:0x02d1, B:142:0x02d5, B:144:0x02d9, B:145:0x02da, B:146:0x02df, B:147:0x02e0, B:148:0x02e7, B:149:0x02e8, B:150:0x02ef, B:151:0x02f0), top: B:173:0x02b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0048 A[PHI: r0 r2 r14 r15
      0x0048: PHI (r0v21 ads_mobile_sdk.cs2) = (r0v2 ads_mobile_sdk.cs2), (r0v27 ads_mobile_sdk.cs2) binds: [B:14:0x003d, B:58:0x0157] A[DONT_GENERATE, DONT_INLINE]
      0x0048: PHI (r2v29 ads_mobile_sdk.pt2) = (r2v17 ads_mobile_sdk.pt2), (r2v31 ads_mobile_sdk.pt2) binds: [B:14:0x003d, B:58:0x0157] A[DONT_GENERATE, DONT_INLINE]
      0x0048: PHI (r14v46 java.util.List) = (r14v18 java.util.List), (r14v48 java.util.List) binds: [B:14:0x003d, B:58:0x0157] A[DONT_GENERATE, DONT_INLINE]
      0x0048: PHI (r15v45 java.lang.Object) = (r15v1 java.lang.Object), (r15v50 java.lang.Object) binds: [B:14:0x003d, B:58:0x0157] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0110 A[EXC_TOP_SPLITTER, PHI: r0 r5 r14 r15
      0x0110: PHI (r0v29 ads_mobile_sdk.cs2) = (r0v2 ads_mobile_sdk.cs2), (r0v31 ads_mobile_sdk.cs2) binds: [B:31:0x00b9, B:42:0x010c] A[DONT_GENERATE, DONT_INLINE]
      0x0110: PHI (r5v12 ads_mobile_sdk.pt2) = (r5v2 ads_mobile_sdk.pt2), (r5v13 ads_mobile_sdk.pt2) binds: [B:31:0x00b9, B:42:0x010c] A[DONT_GENERATE, DONT_INLINE]
      0x0110: PHI (r14v50 ng1) = (r14v5 ng1), (r14v55 ng1) binds: [B:31:0x00b9, B:42:0x010c] A[DONT_GENERATE, DONT_INLINE]
      0x0110: PHI (r15v57 java.util.List) = (r15v2 java.util.List), (r15v61 java.util.List) binds: [B:31:0x00b9, B:42:0x010c] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01ab A[PHI: r0 r5 r15
      0x01ab: PHI (r0v20 ads_mobile_sdk.cs2) = (r0v28 ads_mobile_sdk.cs2), (r0v29 ads_mobile_sdk.cs2) binds: [B:53:0x0134, B:46:0x0115] A[DONT_GENERATE, DONT_INLINE]
      0x01ab: PHI (r5v9 ads_mobile_sdk.pt2) = (r5v11 ads_mobile_sdk.pt2), (r5v12 ads_mobile_sdk.pt2) binds: [B:53:0x0134, B:46:0x0115] A[DONT_GENERATE, DONT_INLINE]
      0x01ab: PHI (r15v43 java.util.List) = (r15v56 java.util.List), (r15v57 java.util.List) binds: [B:53:0x0134, B:46:0x0115] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0247 A[Catch: all -> 0x0253, TryCatch #2 {all -> 0x0253, blocks: (B:93:0x0240, B:95:0x0247, B:97:0x024b, B:99:0x024f, B:102:0x0256, B:104:0x025a, B:106:0x025e, B:108:0x0262, B:109:0x0263, B:110:0x0268, B:111:0x0269, B:112:0x0270, B:113:0x0271, B:114:0x0278, B:115:0x0279), top: B:168:0x0240 }] */
    /* JADX WARN: Type inference failed for: r2v18, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r2v21, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x017c -> B:34:0x00da). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x01a7 -> B:34:0x00da). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(pt2 pt2Var, r10 r10Var) {
        cs2 cs2Var;
        ng1 ng1Var;
        pt2 pt2Var2;
        ng1 ng1Var2;
        List listG;
        List list;
        pt2 pt2Var3;
        List list2;
        pt2 pt2Var4;
        int iIntValue;
        int i;
        uj2 uj2Var;
        Closeable closeable;
        Closeable closeable2;
        uj2 uj2Var2;
        Closeable closeable3;
        Closeable closeable4;
        CancellationException cancellationException;
        ?? r2;
        CancellationException cancellationException2;
        ?? r22;
        Object objA;
        Object obj;
        pt2Var.getClass();
        if (r10Var instanceof cs2) {
            cs2Var = (cs2) r10Var;
            int i2 = cs2Var.h;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cs2Var.h = i2 - Integer.MIN_VALUE;
            } else {
                cs2Var = new cs2(pt2Var, r10Var);
            }
        }
        Object objV = cs2Var.f;
        Object objF = xz0.f();
        switch (cs2Var.h) {
            case 0:
                n32.b(objV);
                if (j21.k(cs2Var.getContext())) {
                    ng1 ng1Var3 = pt2Var.q;
                    cs2Var.a = pt2Var;
                    cs2Var.b = ng1Var3;
                    cs2Var.h = 1;
                    if (ng1Var3.c(null, cs2Var) != objF) {
                        pt2Var2 = pt2Var;
                        ng1Var = ng1Var3;
                        try {
                            listG = pt2Var2.g();
                            ng1Var.b(null);
                            ng1Var2 = pt2Var2.q;
                            cs2Var.a = pt2Var2;
                            cs2Var.b = listG;
                            cs2Var.c = ng1Var2;
                            cs2Var.h = 2;
                            if (ng1Var2.c(null, cs2Var) != objF) {
                                try {
                                    if (pt2Var2.F) {
                                        cs2Var.a = pt2Var2;
                                        cs2Var.b = listG;
                                        cs2Var.c = null;
                                        cs2Var.h = 3;
                                        Object objB = pt2Var2.b(listG, (h6) null, (r10) cs2Var);
                                        if (objB != objF) {
                                            List list3 = listG;
                                            objV = objB;
                                            list = list3;
                                            pt2Var3 = pt2Var2;
                                            if (((Boolean) objV).booleanValue()) {
                                                listG = list;
                                                pt2Var2 = pt2Var3;
                                                cs2Var.a = pt2Var2;
                                                cs2Var.b = listG;
                                                cs2Var.c = null;
                                                cs2Var.h = 4;
                                                objA = pt2Var2.a(listG, (r10) cs2Var);
                                                if (objA != objF) {
                                                    pt2Var4 = pt2Var2;
                                                    list2 = listG;
                                                    objV = objA;
                                                    iIntValue = ((Number) objV).intValue();
                                                    cs2Var.a = pt2Var4;
                                                    cs2Var.b = list2;
                                                    cs2Var.d = iIntValue;
                                                    cs2Var.e = iIntValue;
                                                    cs2Var.h = 5;
                                                    objV = pt2Var4.v(cs2Var);
                                                    if (objV != objF) {
                                                        i = iIntValue;
                                                        cs2 cs2Var2 = cs2Var;
                                                        List list4 = list2;
                                                        pt2 pt2Var5 = pt2Var4;
                                                        if (iIntValue >= ((Number) objV).intValue()) {
                                                            g83 g83Var = pt2Var5.e;
                                                            s11 s11Var = s11.CUI_NAME_CENTRALIZED_MANAGER_LIMIT_REACHED;
                                                            List listL = tv.l();
                                                            ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
                                                            if (hs3.b().a == null) {
                                                                tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                                                                try {
                                                                    uj2 uj2VarE = hs3.a().e();
                                                                    cs2Var2.a = tu2VarA;
                                                                    cs2Var2.b = tu2VarA;
                                                                    cs2Var2.c = uj2VarE;
                                                                    cs2Var2.h = 6;
                                                                    Object objA2 = pt2Var5.a(null, list4, i, null, null, cs2Var2);
                                                                    if (objA2 != objF) {
                                                                        closeable = tu2VarA;
                                                                        closeable2 = closeable;
                                                                        uj2Var = uj2VarE;
                                                                        objV = objA2;
                                                                        uj2Var.L = (hv) objV;
                                                                        j03 j03Var = j03.a;
                                                                        fu.a(closeable, (Throwable) null);
                                                                    }
                                                                } catch (Throwable th) {
                                                                    closeable = tu2VarA;
                                                                    r22 = closeable;
                                                                    cancellationException2 = th;
                                                                    try {
                                                                        r22.b(cancellationException2);
                                                                        if (!(cancellationException2 instanceof la4)) {
                                                                        }
                                                                    } finally {
                                                                    }
                                                                }
                                                            } else {
                                                                rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
                                                                try {
                                                                    uj2 uj2VarE2 = hs3.a().e();
                                                                    cs2Var2.a = rr3VarA;
                                                                    cs2Var2.b = rr3VarA;
                                                                    cs2Var2.c = uj2VarE2;
                                                                    cs2Var2.h = 7;
                                                                    Object objA3 = pt2Var5.a(null, list4, i, null, null, cs2Var2);
                                                                    if (objA3 != objF) {
                                                                        closeable3 = rr3VarA;
                                                                        closeable4 = closeable3;
                                                                        uj2Var2 = uj2VarE2;
                                                                        objV = objA3;
                                                                        uj2Var2.L = (hv) objV;
                                                                        j03 j03Var2 = j03.a;
                                                                        fu.a(closeable3, (Throwable) null);
                                                                    }
                                                                } catch (Throwable th2) {
                                                                    closeable3 = rr3VarA;
                                                                    r2 = closeable3;
                                                                    cancellationException = th2;
                                                                    try {
                                                                        r2.b(cancellationException);
                                                                        if (!(cancellationException instanceof la4)) {
                                                                            throw cancellationException;
                                                                        }
                                                                        if (!(cancellationException instanceof dw2) && !(cancellationException instanceof CancellationException)) {
                                                                            r2.a(cancellationException);
                                                                        }
                                                                        if (cancellationException instanceof dw2) {
                                                                            throw new i21((dw2) cancellationException);
                                                                        }
                                                                        if (cancellationException instanceof CancellationException) {
                                                                            throw new wz0(cancellationException);
                                                                        }
                                                                        if (cancellationException instanceof w01) {
                                                                            throw cancellationException;
                                                                        }
                                                                        throw new b01(cancellationException);
                                                                    } finally {
                                                                        try {
                                                                            throw th;
                                                                        } finally {
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                cs2Var.a = pt2Var3;
                                                cs2Var.b = list;
                                                cs2Var.h = 8;
                                                objV = pt2Var3.b(list, (r10) cs2Var);
                                                if (objV != objF) {
                                                    defpackage.ae3.a(objV);
                                                    cs2Var.a = pt2Var3;
                                                    cs2Var.b = list;
                                                    cs2Var.h = 9;
                                                    objV = pt2Var3.b(list, (h6) null, (r10) cs2Var);
                                                    if (objV != objF) {
                                                        obj = objV;
                                                        List list5 = list;
                                                        pt2Var = pt2Var3;
                                                        cs2 cs2Var3 = cs2Var;
                                                        if (((Boolean) obj).booleanValue()) {
                                                            cs2Var3.a = pt2Var;
                                                            cs2Var3.b = null;
                                                            cs2Var3.h = 10;
                                                            objV = pt2Var.c(list5, (h6) null, (r10) cs2Var3);
                                                            if (objV != objF) {
                                                                cs2Var = cs2Var3;
                                                                if (!((Boolean) objV).booleanValue()) {
                                                                    ex0 ex0Var = pt2Var.g;
                                                                    ex0Var.getClass();
                                                                    a aVar = s80.b;
                                                                    long jW = ((s80) ex0Var.a("gads:centralized_preload_manager:next_ad_delay", hc4.a(5000, defpackage.w80.d, "gads:centralized_preload_manager:next_ad_delay", "key"), yr.j)).W();
                                                                    cs2Var.a = pt2Var;
                                                                    cs2Var.h = 11;
                                                                    if (t50.b(jW, cs2Var) != objF) {
                                                                    }
                                                                }
                                                                if (j21.k(cs2Var.getContext())) {
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        cs2Var.a = pt2Var2;
                                        cs2Var.b = listG;
                                        cs2Var.c = null;
                                        cs2Var.h = 4;
                                        objA = pt2Var2.a(listG, (r10) cs2Var);
                                        if (objA != objF) {
                                        }
                                    }
                                } finally {
                                }
                            }
                        } finally {
                        }
                    }
                    return objF;
                }
                return j03.a;
            case 1:
                ng1Var = (ng1) cs2Var.b;
                pt2 pt2Var6 = (pt2) cs2Var.a;
                n32.b(objV);
                pt2Var2 = pt2Var6;
                listG = pt2Var2.g();
                ng1Var.b(null);
                ng1Var2 = pt2Var2.q;
                cs2Var.a = pt2Var2;
                cs2Var.b = listG;
                cs2Var.c = ng1Var2;
                cs2Var.h = 2;
                if (ng1Var2.c(null, cs2Var) != objF) {
                }
                return objF;
            case 2:
                ng1Var2 = (ng1) cs2Var.c;
                List list6 = (List) cs2Var.b;
                pt2Var2 = (pt2) cs2Var.a;
                n32.b(objV);
                listG = list6;
                if (pt2Var2.F) {
                }
                return objF;
            case 3:
                list = (List) cs2Var.b;
                pt2Var3 = (pt2) cs2Var.a;
                n32.b(objV);
                if (((Boolean) objV).booleanValue()) {
                }
                break;
            case 4:
                List list7 = (List) cs2Var.b;
                pt2 pt2Var7 = (pt2) cs2Var.a;
                n32.b(objV);
                list2 = list7;
                pt2Var4 = pt2Var7;
                iIntValue = ((Number) objV).intValue();
                cs2Var.a = pt2Var4;
                cs2Var.b = list2;
                cs2Var.d = iIntValue;
                cs2Var.e = iIntValue;
                cs2Var.h = 5;
                objV = pt2Var4.v(cs2Var);
                if (objV != objF) {
                }
                return objF;
            case 5:
                iIntValue = cs2Var.e;
                int i3 = cs2Var.d;
                list2 = (List) cs2Var.b;
                pt2Var4 = (pt2) cs2Var.a;
                n32.b(objV);
                i = i3;
                cs2 cs2Var22 = cs2Var;
                List list42 = list2;
                pt2 pt2Var52 = pt2Var4;
                if (iIntValue >= ((Number) objV).intValue()) {
                }
                return j03.a;
            case 6:
                uj2Var = (uj2) cs2Var.c;
                closeable = (Closeable) cs2Var.b;
                closeable2 = (rr3) cs2Var.a;
                try {
                    n32.b(objV);
                    closeable2 = closeable2;
                    uj2Var.L = (hv) objV;
                    j03 j03Var3 = j03.a;
                    fu.a(closeable, (Throwable) null);
                    return j03.a;
                } catch (Throwable th3) {
                    cancellationException2 = th3;
                    r22 = closeable2;
                    r22.b(cancellationException2);
                    if (!(cancellationException2 instanceof la4)) {
                        throw cancellationException2;
                    }
                    if (!(cancellationException2 instanceof dw2) && !(cancellationException2 instanceof CancellationException)) {
                        r22.a(cancellationException2);
                    }
                    if (cancellationException2 instanceof dw2) {
                        throw new i21((dw2) cancellationException2);
                    }
                    if (cancellationException2 instanceof CancellationException) {
                        throw new wz0(cancellationException2);
                    }
                    if (cancellationException2 instanceof w01) {
                        throw cancellationException2;
                    }
                    throw new b01(cancellationException2);
                }
            case 7:
                uj2Var2 = (uj2) cs2Var.c;
                closeable3 = (Closeable) cs2Var.b;
                closeable4 = (rr3) cs2Var.a;
                try {
                    n32.b(objV);
                    closeable4 = closeable4;
                    uj2Var2.L = (hv) objV;
                    j03 j03Var22 = j03.a;
                    fu.a(closeable3, (Throwable) null);
                    return j03.a;
                } catch (Throwable th4) {
                    cancellationException = th4;
                    r2 = closeable4;
                    r2.b(cancellationException);
                    if (!(cancellationException instanceof la4)) {
                    }
                }
                break;
            case 8:
                list = (List) cs2Var.b;
                pt2Var3 = (pt2) cs2Var.a;
                n32.b(objV);
                defpackage.ae3.a(objV);
                cs2Var.a = pt2Var3;
                cs2Var.b = list;
                cs2Var.h = 9;
                objV = pt2Var3.b(list, (h6) null, (r10) cs2Var);
                if (objV != objF) {
                }
                return objF;
            case 9:
                list = (List) cs2Var.b;
                pt2Var3 = (pt2) cs2Var.a;
                n32.b(objV);
                obj = objV;
                List list52 = list;
                pt2Var = pt2Var3;
                cs2 cs2Var32 = cs2Var;
                if (((Boolean) obj).booleanValue()) {
                }
                return j03.a;
            case 10:
                pt2Var = (pt2) cs2Var.a;
                n32.b(objV);
                if (!((Boolean) objV).booleanValue()) {
                }
                if (j21.k(cs2Var.getContext())) {
                }
                return j03.a;
            case 11:
                pt2Var = (pt2) cs2Var.a;
                n32.b(objV);
                if (j21.k(cs2Var.getContext())) {
                }
                return j03.a;
            default:
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0072, code lost:
    
        if (r12.c(null, r0) == r1) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00af, code lost:
    
        if (r2.x(r0) == r1) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b1, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object c(pt2 pt2Var, long j, r10 r10Var) {
        qr2 qr2Var;
        List arrayList;
        ng1 ng1Var;
        pt2 pt2Var2;
        long j2;
        Iterator it;
        if (r10Var instanceof qr2) {
            qr2Var = (qr2) r10Var;
            int i = qr2Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                qr2Var.g = i - Integer.MIN_VALUE;
            } else {
                qr2Var = new qr2(pt2Var, r10Var);
            }
        }
        Object obj = qr2Var.e;
        Object objF = xz0.f();
        int i2 = qr2Var.g;
        try {
            if (i2 == 0) {
                n32.b(obj);
                if (!pt2Var.s) {
                    return j03.a;
                }
                arrayList = new ArrayList();
                ng1Var = pt2Var.q;
                qr2Var.a = pt2Var;
                qr2Var.b = arrayList;
                qr2Var.c = ng1Var;
                qr2Var.d = j;
                qr2Var.g = 1;
            } else if (i2 == 1) {
                j = qr2Var.d;
                ng1 ng1Var2 = qr2Var.c;
                arrayList = (List) qr2Var.b;
                pt2 pt2Var3 = qr2Var.a;
                n32.b(obj);
                ng1Var = ng1Var2;
                pt2Var = pt2Var3;
            } else {
                if (i2 != 2) {
                    if (i2 == 3) {
                        n32.b(obj);
                        return j03.a;
                    }
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j2 = qr2Var.d;
                it = (Iterator) qr2Var.b;
                pt2Var2 = qr2Var.a;
                n32.b(obj);
                if (!it.hasNext()) {
                    defpackage.ae3.a(it.next());
                    qr2Var.a = pt2Var2;
                    qr2Var.b = it;
                    qr2Var.c = null;
                    qr2Var.d = j2;
                    qr2Var.g = 2;
                    throw null;
                }
                qr2Var.a = null;
                qr2Var.b = null;
                qr2Var.c = null;
                qr2Var.g = 3;
            }
            if (s80.o(j, pt2Var.y) > 0 && !pt2Var.x) {
                pt2Var.x = true;
                pt2Var.y = j;
                arrayList.addAll(pt2Var.a((nm0) null));
                ng1Var.b(null);
                if (arrayList.isEmpty()) {
                    return j03.a;
                }
                Iterator it2 = arrayList.iterator();
                pt2Var2 = pt2Var;
                j2 = j;
                it = it2;
                if (!it.hasNext()) {
                }
            }
            return j03.a;
        } finally {
            ng1Var.b(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object d(pt2 pt2Var, long j, r10 r10Var) {
        rr2 rr2Var;
        ng1 ng1Var;
        ArrayList arrayList;
        Iterator it;
        long j2;
        if (r10Var instanceof rr2) {
            rr2Var = (rr2) r10Var;
            int i = rr2Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                rr2Var.g = i - Integer.MIN_VALUE;
            } else {
                rr2Var = new rr2(pt2Var, r10Var);
            }
        }
        Object obj = rr2Var.e;
        Object objF = xz0.f();
        int i2 = rr2Var.g;
        try {
            if (i2 == 0) {
                n32.b(obj);
                if (!pt2Var.s) {
                    return j03.a;
                }
                ArrayList arrayList2 = new ArrayList();
                ng1Var = pt2Var.q;
                rr2Var.a = pt2Var;
                rr2Var.b = arrayList2;
                rr2Var.c = ng1Var;
                rr2Var.d = j;
                rr2Var.g = 1;
                if (ng1Var.c(null, rr2Var) == objF) {
                    return objF;
                }
                arrayList = arrayList2;
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j2 = rr2Var.d;
                    it = (Iterator) rr2Var.a;
                    n32.b(obj);
                    if (it.hasNext()) {
                        defpackage.ae3.a(it.next());
                        rr2Var.a = it;
                        rr2Var.b = null;
                        rr2Var.c = null;
                        rr2Var.d = j2;
                        rr2Var.g = 2;
                        throw null;
                    }
                    return j03.a;
                }
                j = rr2Var.d;
                ng1 ng1Var2 = rr2Var.c;
                arrayList = rr2Var.b;
                pt2 pt2Var2 = (pt2) rr2Var.a;
                n32.b(obj);
                ng1Var = ng1Var2;
                pt2Var = pt2Var2;
            }
            if (s80.o(j, pt2Var.y) > 0 && pt2Var.x) {
                pt2Var.x = false;
                pt2Var.y = j;
                arrayList.addAll(pt2Var.a((nm0) null));
                ng1Var.b(null);
                if (!arrayList.isEmpty()) {
                    it = arrayList.iterator();
                    j2 = j;
                    if (it.hasNext()) {
                    }
                }
                return j03.a;
            }
            return j03.a;
        } finally {
            ng1Var.b(null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:123:0x01cc, code lost:
    
        if (r12 == r0) goto L124;
     */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01aa A[Catch: all -> 0x0184, TRY_LEAVE, TryCatch #5 {all -> 0x0184, blocks: (B:94:0x0171, B:96:0x0178, B:98:0x017c, B:100:0x0180, B:103:0x0187, B:105:0x018b, B:107:0x018f, B:109:0x0193, B:110:0x0194, B:111:0x0199, B:112:0x019a, B:113:0x01a1, B:114:0x01a2, B:115:0x01a9, B:116:0x01aa), top: B:136:0x0171 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b5 A[Catch: all -> 0x00c1, TryCatch #2 {all -> 0x00c1, blocks: (B:40:0x00ae, B:42:0x00b5, B:44:0x00b9, B:46:0x00bd, B:49:0x00c4, B:51:0x00c8, B:53:0x00cc, B:55:0x00d0, B:56:0x00d1, B:57:0x00d6, B:58:0x00d7, B:59:0x00de, B:60:0x00df, B:61:0x00e6, B:62:0x00e7), top: B:131:0x00ae }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00e7 A[Catch: all -> 0x00c1, TRY_LEAVE, TryCatch #2 {all -> 0x00c1, blocks: (B:40:0x00ae, B:42:0x00b5, B:44:0x00b9, B:46:0x00bd, B:49:0x00c4, B:51:0x00c8, B:53:0x00cc, B:55:0x00d0, B:56:0x00d1, B:57:0x00d6, B:58:0x00d7, B:59:0x00de, B:60:0x00df, B:61:0x00e6, B:62:0x00e7), top: B:131:0x00ae }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0178 A[Catch: all -> 0x0184, TryCatch #5 {all -> 0x0184, blocks: (B:94:0x0171, B:96:0x0178, B:98:0x017c, B:100:0x0180, B:103:0x0187, B:105:0x018b, B:107:0x018f, B:109:0x0193, B:110:0x0194, B:111:0x0199, B:112:0x019a, B:113:0x01a1, B:114:0x01a2, B:115:0x01a9, B:116:0x01aa), top: B:136:0x0171 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(List list, r10 r10Var) {
        ds2 ds2Var;
        uj2 uj2Var;
        Closeable closeable;
        CancellationException cancellationException;
        Closeable closeable2;
        rr3 rr3Var;
        rr3 rr3Var2;
        uj2 uj2Var2;
        Closeable closeable3;
        CancellationException cancellationException2;
        Closeable closeable4;
        rr3 rr3Var3;
        rr3 rr3Var4;
        if (r10Var instanceof ds2) {
            ds2Var = (ds2) r10Var;
            int i = ds2Var.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                ds2Var.j = i - Integer.MIN_VALUE;
            } else {
                ds2Var = new ds2(this, r10Var);
            }
        }
        ds2 ds2Var2 = ds2Var;
        Object objC = ds2Var2.h;
        Object objF = xz0.f();
        switch (ds2Var2.j) {
            case 0:
                n32.b(objC);
                ds2Var2.a = this;
                ds2Var2.b = list;
                ds2Var2.j = 1;
                objC = c(list, (r10) ds2Var2);
                break;
            case 1:
                n32.b(objC);
                defpackage.ae3.a(objC);
                return null;
            case 2:
                pt2 pt2Var = ds2Var2.g;
                List list2 = ds2Var2.e;
                uj2Var = ds2Var2.d;
                closeable = ds2Var2.c;
                rr3 rr3Var5 = (rr3) ds2Var2.b;
                defpackage.ae3.a(ds2Var2.a);
                try {
                    n32.b(objC);
                    try {
                        int iIntValue = ((Number) objC).intValue();
                        ds2Var2.a = null;
                        ds2Var2.b = rr3Var5;
                        ds2Var2.c = closeable;
                        ds2Var2.d = uj2Var;
                        ds2Var2.e = null;
                        ds2Var2.g = null;
                        ds2Var2.j = 3;
                        objC = pt2Var.a(null, list2, iIntValue, null, null, ds2Var2);
                        if (objC != objF) {
                            rr3Var2 = rr3Var5;
                            try {
                                uj2Var.L = (hv) objC;
                                ds2Var2.a = null;
                                ds2Var2.b = rr3Var2;
                                ds2Var2.c = closeable;
                                ds2Var2.d = null;
                                ds2Var2.j = 4;
                                throw null;
                            } catch (Throwable th) {
                                cancellationException = th;
                                closeable2 = closeable;
                                rr3Var = rr3Var2;
                                try {
                                    rr3Var.b(cancellationException);
                                    if (!(cancellationException instanceof la4)) {
                                    }
                                } finally {
                                    try {
                                        throw th;
                                    } finally {
                                    }
                                }
                            }
                        }
                        return objF;
                    } catch (Throwable th2) {
                        cancellationException = th2;
                        closeable2 = closeable;
                        rr3Var = rr3Var5;
                        rr3Var.b(cancellationException);
                        if (!(cancellationException instanceof la4)) {
                        }
                    }
                } catch (Throwable th3) {
                    cancellationException = th3;
                }
                break;
            case 3:
                uj2Var = ds2Var2.d;
                closeable = ds2Var2.c;
                rr3Var2 = (rr3) ds2Var2.b;
                defpackage.ae3.a(ds2Var2.a);
                try {
                    n32.b(objC);
                    uj2Var.L = (hv) objC;
                    ds2Var2.a = null;
                    ds2Var2.b = rr3Var2;
                    ds2Var2.c = closeable;
                    ds2Var2.d = null;
                    ds2Var2.j = 4;
                    throw null;
                } catch (Throwable th4) {
                    cancellationException = th4;
                    closeable2 = closeable;
                    rr3Var = rr3Var2;
                    rr3Var.b(cancellationException);
                    if (!(cancellationException instanceof la4)) {
                    }
                }
                break;
            case 4:
                closeable2 = ds2Var2.c;
                rr3Var = (rr3) ds2Var2.b;
                defpackage.ae3.a(ds2Var2.a);
                try {
                    n32.b(objC);
                    j03 j03Var = j03.a;
                    fu.a(closeable2, (Throwable) null);
                    return null;
                } catch (Throwable th5) {
                    cancellationException = th5;
                    rr3Var.b(cancellationException);
                    if (!(cancellationException instanceof la4)) {
                        throw cancellationException;
                    }
                    if (!(cancellationException instanceof dw2) && !(cancellationException instanceof CancellationException)) {
                        rr3Var.a(cancellationException);
                    }
                    if (cancellationException instanceof dw2) {
                        throw new i21((dw2) cancellationException);
                    }
                    if (cancellationException instanceof CancellationException) {
                        throw new wz0(cancellationException);
                    }
                    if (cancellationException instanceof w01) {
                        throw cancellationException;
                    }
                    throw new b01(cancellationException);
                }
            case 5:
                pt2 pt2Var2 = ds2Var2.g;
                List list3 = ds2Var2.e;
                uj2Var2 = ds2Var2.d;
                closeable3 = ds2Var2.c;
                rr3 rr3Var6 = (rr3) ds2Var2.b;
                defpackage.ae3.a(ds2Var2.a);
                try {
                    n32.b(objC);
                    try {
                        int iIntValue2 = ((Number) objC).intValue();
                        ds2Var2.a = null;
                        ds2Var2.b = rr3Var6;
                        ds2Var2.c = closeable3;
                        ds2Var2.d = uj2Var2;
                        ds2Var2.e = null;
                        ds2Var2.g = null;
                        ds2Var2.j = 6;
                        objC = pt2Var2.a(null, list3, iIntValue2, null, null, ds2Var2);
                        if (objC != objF) {
                            rr3Var4 = rr3Var6;
                            try {
                                uj2Var2.L = (hv) objC;
                                ds2Var2.a = null;
                                ds2Var2.b = rr3Var4;
                                ds2Var2.c = closeable3;
                                ds2Var2.d = null;
                                ds2Var2.j = 7;
                                throw null;
                            } catch (Throwable th6) {
                                cancellationException2 = th6;
                                closeable4 = closeable3;
                                rr3Var3 = rr3Var4;
                                try {
                                    rr3Var3.b(cancellationException2);
                                    if (!(cancellationException2 instanceof la4)) {
                                    }
                                } finally {
                                }
                            }
                        }
                        return objF;
                    } catch (Throwable th7) {
                        cancellationException2 = th7;
                        closeable4 = closeable3;
                        rr3Var3 = rr3Var6;
                        rr3Var3.b(cancellationException2);
                        if (!(cancellationException2 instanceof la4)) {
                        }
                    }
                } catch (Throwable th8) {
                    cancellationException2 = th8;
                }
                break;
            case 6:
                uj2Var2 = ds2Var2.d;
                closeable3 = ds2Var2.c;
                rr3Var4 = (rr3) ds2Var2.b;
                defpackage.ae3.a(ds2Var2.a);
                try {
                    n32.b(objC);
                    uj2Var2.L = (hv) objC;
                    ds2Var2.a = null;
                    ds2Var2.b = rr3Var4;
                    ds2Var2.c = closeable3;
                    ds2Var2.d = null;
                    ds2Var2.j = 7;
                    throw null;
                } catch (Throwable th9) {
                    cancellationException2 = th9;
                    closeable4 = closeable3;
                    rr3Var3 = rr3Var4;
                    rr3Var3.b(cancellationException2);
                    if (!(cancellationException2 instanceof la4)) {
                    }
                }
                break;
            case 7:
                closeable4 = ds2Var2.c;
                rr3Var3 = (rr3) ds2Var2.b;
                defpackage.ae3.a(ds2Var2.a);
                try {
                    n32.b(objC);
                    j03 j03Var2 = j03.a;
                    fu.a(closeable4, (Throwable) null);
                    return null;
                } catch (Throwable th10) {
                    cancellationException2 = th10;
                    rr3Var3.b(cancellationException2);
                    if (!(cancellationException2 instanceof la4)) {
                        throw cancellationException2;
                    }
                    if (!(cancellationException2 instanceof dw2) && !(cancellationException2 instanceof CancellationException)) {
                        rr3Var3.a(cancellationException2);
                    }
                    if (cancellationException2 instanceof dw2) {
                        throw new i21((dw2) cancellationException2);
                    }
                    if (cancellationException2 instanceof CancellationException) {
                        throw new wz0(cancellationException2);
                    }
                    if (cancellationException2 instanceof w01) {
                        throw cancellationException2;
                    }
                    throw new b01(cancellationException2);
                }
            default:
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    public final List g() {
        ic0 ic0Var = j53.n;
        ArrayList arrayList = new ArrayList();
        Iterator it = ic0Var.iterator();
        while (it.hasNext()) {
            LinkedHashMap linkedHashMapA = a((j53) it.next());
            Collection collectionValues = linkedHashMapA != null ? linkedHashMapA.values() : null;
            if (collectionValues != null) {
                arrayList.add(collectionValues);
            }
        }
        return uv.y(arrayList);
    }

    @Override // ads_mobile_sdk.nc1
    public final Object u(r10 r10Var) {
        return b(this, r10Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v(r10 r10Var) {
        gr2 gr2Var;
        if (r10Var instanceof gr2) {
            gr2Var = (gr2) r10Var;
            int i = gr2Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                gr2Var.d = i - Integer.MIN_VALUE;
            } else {
                gr2Var = new gr2(this, r10Var);
            }
        }
        Object objD = gr2Var.b;
        Object objF = xz0.f();
        int i2 = gr2Var.d;
        if (i2 == 0) {
            n32.b(objD);
            zd3 zd3Var = this.o;
            gr2Var.a = this;
            gr2Var.d = 1;
            zd3Var.getClass();
            objD = zd3.d(zd3Var, gr2Var);
            if (objD == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = gr2Var.a;
            n32.b(objD);
        }
        int iIntValue = ((Number) objD).intValue();
        ex0 ex0Var = this.g;
        ex0Var.getClass();
        if (!((Boolean) ex0Var.a("gads:use_server_provided_total_ad_limit:enabled", Boolean.TRUE, yr.b)).booleanValue() || iIntValue <= 0) {
            ex0 ex0Var2 = this.g;
            iIntValue = ((Number) ex0Var2.a("gads:preloaded_ads:upper_bound", defpackage.hh3.a(ex0Var2, "gads:preloaded_ads:upper_bound", "key", 15), yr.f)).intValue();
        }
        return fn.c(iIntValue);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0221 A[Catch: all -> 0x022d, TryCatch #7 {all -> 0x022d, blocks: (B:117:0x021a, B:119:0x0221, B:121:0x0225, B:123:0x0229, B:126:0x0230, B:128:0x0234, B:130:0x0238, B:132:0x023c, B:133:0x023d, B:134:0x0242, B:135:0x0243, B:136:0x024a, B:137:0x024b, B:138:0x0252, B:139:0x0253), top: B:160:0x021a, outer: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0253 A[Catch: all -> 0x022d, TRY_LEAVE, TryCatch #7 {all -> 0x022d, blocks: (B:117:0x021a, B:119:0x0221, B:121:0x0225, B:123:0x0229, B:126:0x0230, B:128:0x0234, B:130:0x0238, B:132:0x023c, B:133:0x023d, B:134:0x0242, B:135:0x0243, B:136:0x024a, B:137:0x024b, B:138:0x0252, B:139:0x0253), top: B:160:0x021a, outer: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0172 A[Catch: all -> 0x017e, TryCatch #13 {all -> 0x017e, blocks: (B:69:0x016b, B:71:0x0172, B:73:0x0176, B:75:0x017a, B:78:0x0181, B:80:0x0185, B:82:0x0189, B:84:0x018d, B:85:0x018e, B:86:0x0193, B:87:0x0194, B:88:0x019b, B:89:0x019c, B:90:0x01a3, B:91:0x01a4), top: B:170:0x016b, outer: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01a4 A[Catch: all -> 0x017e, TRY_LEAVE, TryCatch #13 {all -> 0x017e, blocks: (B:69:0x016b, B:71:0x0172, B:73:0x0176, B:75:0x017a, B:78:0x0181, B:80:0x0185, B:82:0x0189, B:84:0x018d, B:85:0x018e, B:86:0x0193, B:87:0x0194, B:88:0x019b, B:89:0x019c, B:90:0x01a3, B:91:0x01a4), top: B:170:0x016b, outer: #6 }] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v26, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v29, types: [ng1] */
    /* JADX WARN: Type inference failed for: r4v3, types: [ng1] */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v32, types: [ng1] */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.io.Closeable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object w(r10 r10Var) {
        tr2 tr2Var;
        ng1 ng1Var;
        ?? r2;
        rr3 rr3Var;
        pt2 pt2Var;
        uj2 uj2Var;
        List list;
        ng1 ng1Var2;
        rr3 rr3Var2;
        rr3 rr3Var3;
        Closeable closeable;
        ?? r3;
        pt2 pt2Var2;
        uj2 uj2Var2;
        List list2;
        ng1 ng1Var3;
        Closeable closeable2;
        Closeable closeable3;
        pt2 pt2Var3 = this;
        if (r10Var instanceof tr2) {
            tr2Var = (tr2) r10Var;
            int i = tr2Var.i;
            if ((i & Integer.MIN_VALUE) != 0) {
                tr2Var.i = i - Integer.MIN_VALUE;
            } else {
                tr2Var = new tr2(pt2Var3, r10Var);
            }
        }
        tr2 tr2Var2 = tr2Var;
        Object objA = tr2Var2.g;
        Object objF = xz0.f();
        int i2 = tr2Var2.i;
        ?? r4 = 5;
        ?? r42 = 5;
        try {
            try {
            } catch (Throwable th) {
                th = th;
                ng1Var = r4;
                r42 = ng1Var;
                r42.b(null);
                throw th;
            }
            try {
                if (i2 == 0) {
                    n32.b(objA);
                    ng1Var = pt2Var3.q;
                    tr2Var2.a = pt2Var3;
                    tr2Var2.b = ng1Var;
                    tr2Var2.i = 1;
                    if (ng1Var.c(null, tr2Var2) != objF) {
                    }
                    return objF;
                }
                if (i2 == 1) {
                    ng1 ng1Var4 = (ng1) tr2Var2.b;
                    pt2 pt2Var4 = (pt2) tr2Var2.a;
                    n32.b(objA);
                    ng1Var = ng1Var4;
                    pt2Var3 = pt2Var4;
                } else if (i2 == 2) {
                    pt2 pt2Var5 = tr2Var2.f;
                    List list3 = tr2Var2.e;
                    uj2 uj2Var3 = tr2Var2.d;
                    Closeable closeable4 = tr2Var2.c;
                    Closeable closeable5 = (rr3) tr2Var2.b;
                    ng1 ng1Var5 = (ng1) tr2Var2.a;
                    try {
                        n32.b(objA);
                        closeable2 = closeable4;
                        closeable3 = closeable5;
                        ng1Var3 = ng1Var5;
                        list2 = list3;
                        pt2Var2 = pt2Var5;
                        uj2Var2 = uj2Var3;
                        try {
                            int iIntValue = ((Number) objA).intValue();
                            tr2Var2.a = ng1Var3;
                            tr2Var2.b = closeable3;
                            tr2Var2.c = closeable2;
                            tr2Var2.d = uj2Var2;
                            tr2Var2.e = null;
                            tr2Var2.f = null;
                            tr2Var2.i = 3;
                            objA = pt2Var2.a(null, list2, iIntValue, null, null, tr2Var2);
                            if (objA != objF) {
                                closeable = closeable2;
                                r3 = closeable3;
                                r4 = ng1Var3;
                                uj2Var2.L = (hv) objA;
                                j03 j03Var = j03.a;
                                fu.a(closeable, (Throwable) null);
                                r42 = r4;
                                ng1 ng1Var6 = r42;
                                j03 j03Var2 = j03.a;
                                ng1Var6.b(null);
                                return j03Var2;
                            }
                            return objF;
                        } catch (Throwable th2) {
                            th = th2;
                            closeable = closeable2;
                            r3 = closeable3;
                            r4 = ng1Var3;
                            r3.b(th);
                            if (!(th instanceof la4)) {
                                throw th;
                            }
                            if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                r3.a(th);
                            }
                            if (th instanceof dw2) {
                                throw new i21((dw2) th);
                            }
                            if (th instanceof CancellationException) {
                                throw new wz0(th);
                            }
                            if (th instanceof w01) {
                                throw th;
                            }
                            throw new b01(th);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        closeable = closeable4;
                        r3 = closeable5;
                        r4 = ng1Var5;
                        r3.b(th);
                        if (!(th instanceof la4)) {
                        }
                    }
                } else if (i2 == 3) {
                    uj2Var2 = tr2Var2.d;
                    closeable = tr2Var2.c;
                    r3 = (rr3) tr2Var2.b;
                    r4 = (ng1) tr2Var2.a;
                    try {
                        n32.b(objA);
                        r3 = r3;
                        r4 = r4;
                        uj2Var2.L = (hv) objA;
                        j03 j03Var3 = j03.a;
                        fu.a(closeable, (Throwable) null);
                        r42 = r4;
                        ng1 ng1Var62 = r42;
                        j03 j03Var22 = j03.a;
                        ng1Var62.b(null);
                        return j03Var22;
                    } catch (Throwable th4) {
                        th = th4;
                        try {
                            r3.b(th);
                            if (!(th instanceof la4)) {
                            }
                        } catch (Throwable th5) {
                        }
                    }
                } else {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            t72.a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        uj2Var = tr2Var2.d;
                        r2 = tr2Var2.c;
                        rr3Var = (rr3) tr2Var2.b;
                        r4 = (ng1) tr2Var2.a;
                        try {
                            n32.b(objA);
                            r2 = r2;
                            r4 = r4;
                            uj2Var.L = (hv) objA;
                            j03 j03Var4 = j03.a;
                            fu.a((Closeable) r2, (Throwable) null);
                            r42 = r4;
                            ng1 ng1Var622 = r42;
                            j03 j03Var222 = j03.a;
                            ng1Var622.b(null);
                            return j03Var222;
                        } catch (Throwable th6) {
                            th = th6;
                            try {
                                rr3Var.b(th);
                                if (!(th instanceof la4)) {
                                    throw th;
                                }
                                if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                    rr3Var.a(th);
                                }
                                if (th instanceof dw2) {
                                    throw new i21((dw2) th);
                                }
                                if (th instanceof CancellationException) {
                                    throw new wz0(th);
                                }
                                if (th instanceof w01) {
                                    throw th;
                                }
                                throw new b01(th);
                            } finally {
                                try {
                                    throw th;
                                } finally {
                                    fu.a((Closeable) r2, th);
                                }
                            }
                        }
                    }
                    pt2 pt2Var6 = tr2Var2.f;
                    List list4 = tr2Var2.e;
                    uj2 uj2Var4 = tr2Var2.d;
                    ?? r6 = tr2Var2.c;
                    rr3 rr3Var4 = (rr3) tr2Var2.b;
                    ng1 ng1Var7 = (ng1) tr2Var2.a;
                    try {
                        n32.b(objA);
                        pt2Var = pt2Var6;
                        uj2Var = uj2Var4;
                        list = list4;
                        rr3Var2 = r6;
                        rr3Var3 = rr3Var4;
                        ng1Var2 = ng1Var7;
                    } catch (Throwable th7) {
                        th = th7;
                        r2 = r6;
                        rr3Var = rr3Var4;
                        r4 = ng1Var7;
                        rr3Var.b(th);
                        if (!(th instanceof la4)) {
                        }
                    }
                    try {
                        int iIntValue2 = ((Number) objA).intValue();
                        tr2Var2.a = ng1Var2;
                        tr2Var2.b = rr3Var3;
                        tr2Var2.c = rr3Var2;
                        tr2Var2.d = uj2Var;
                        tr2Var2.e = null;
                        tr2Var2.f = null;
                        tr2Var2.i = 5;
                        objA = pt2Var.a(null, list, iIntValue2, null, null, tr2Var2);
                        if (objA != objF) {
                            r2 = rr3Var2;
                            rr3Var = rr3Var3;
                            r4 = ng1Var2;
                            uj2Var.L = (hv) objA;
                            j03 j03Var42 = j03.a;
                            fu.a((Closeable) r2, (Throwable) null);
                            r42 = r4;
                            ng1 ng1Var6222 = r42;
                            j03 j03Var2222 = j03.a;
                            ng1Var6222.b(null);
                            return j03Var2222;
                        }
                        return objF;
                    } catch (Throwable th8) {
                        th = th8;
                        r2 = rr3Var2;
                        rr3Var = rr3Var3;
                        r4 = ng1Var2;
                        rr3Var.b(th);
                        if (!(th instanceof la4)) {
                        }
                    }
                }
                if (pt2Var3.F) {
                    j03 j03Var5 = j03.a;
                    ng1Var.b(null);
                    return j03Var5;
                }
                pt2Var3.F = true;
                List listG = pt2Var3.g();
                g83 g83Var = pt2Var3.e;
                s11 s11Var = s11.CUI_NAME_CENTRALIZED_MANAGER_PAUSE_FOR_AD_SHOW;
                List listL = tv.l();
                ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
                if (hs3.b().a == null) {
                    Closeable closeableA = g83.a(g83Var, s11Var, listL, ks3Var);
                    try {
                        uj2 uj2VarE = hs3.a().e();
                        tr2Var2.a = ng1Var;
                        tr2Var2.b = closeableA;
                        tr2Var2.c = closeableA;
                        tr2Var2.d = uj2VarE;
                        tr2Var2.e = listG;
                        tr2Var2.f = pt2Var3;
                        tr2Var2.i = 2;
                        Object objA2 = pt2Var3.a(listG, (r10) tr2Var2);
                        if (objA2 != objF) {
                            pt2Var2 = pt2Var3;
                            uj2Var2 = uj2VarE;
                            list2 = listG;
                            ng1Var3 = ng1Var;
                            closeable2 = closeableA;
                            closeable3 = closeable2;
                            objA = objA2;
                            int iIntValue3 = ((Number) objA).intValue();
                            tr2Var2.a = ng1Var3;
                            tr2Var2.b = closeable3;
                            tr2Var2.c = closeable2;
                            tr2Var2.d = uj2Var2;
                            tr2Var2.e = null;
                            tr2Var2.f = null;
                            tr2Var2.i = 3;
                            objA = pt2Var2.a(null, list2, iIntValue3, null, null, tr2Var2);
                            if (objA != objF) {
                            }
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        closeable = closeableA;
                        r3 = closeable;
                        r4 = ng1Var;
                        r3.b(th);
                        if (!(th instanceof la4)) {
                        }
                    }
                } else {
                    rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
                    try {
                        uj2 uj2VarE2 = hs3.a().e();
                        tr2Var2.a = ng1Var;
                        tr2Var2.b = rr3VarA;
                        tr2Var2.c = rr3VarA;
                        tr2Var2.d = uj2VarE2;
                        tr2Var2.e = listG;
                        tr2Var2.f = pt2Var3;
                        tr2Var2.i = 4;
                        Object objA3 = pt2Var3.a(listG, (r10) tr2Var2);
                        if (objA3 != objF) {
                            pt2Var = pt2Var3;
                            uj2Var = uj2VarE2;
                            list = listG;
                            ng1Var2 = ng1Var;
                            rr3Var2 = rr3VarA;
                            rr3Var3 = rr3Var2;
                            objA = objA3;
                            int iIntValue22 = ((Number) objA).intValue();
                            tr2Var2.a = ng1Var2;
                            tr2Var2.b = rr3Var3;
                            tr2Var2.c = rr3Var2;
                            tr2Var2.d = uj2Var;
                            tr2Var2.e = null;
                            tr2Var2.f = null;
                            tr2Var2.i = 5;
                            objA = pt2Var.a(null, list, iIntValue22, null, null, tr2Var2);
                            if (objA != objF) {
                            }
                        }
                    } catch (Throwable th10) {
                        th = th10;
                        r2 = rr3VarA;
                        rr3Var = r2;
                        r4 = ng1Var;
                        rr3Var.b(th);
                        if (!(th instanceof la4)) {
                        }
                    }
                }
                return objF;
            } catch (Throwable th11) {
                th = th11;
                r42 = ng1Var;
                r42.b(null);
                throw th;
            }
        } catch (Throwable th12) {
            th = th12;
            r42.b(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object x(r10 r10Var) {
        nt2 nt2Var;
        ng1 ng1Var;
        if (r10Var instanceof nt2) {
            nt2Var = (nt2) r10Var;
            int i = nt2Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                nt2Var.e = i - Integer.MIN_VALUE;
            } else {
                nt2Var = new nt2(this, r10Var);
            }
        }
        Object obj = nt2Var.c;
        Object objF = xz0.f();
        int i2 = nt2Var.e;
        if (i2 == 0) {
            n32.b(obj);
            if (!this.H) {
                return j03.a;
            }
            ng1Var = this.q;
            nt2Var.a = this;
            nt2Var.b = ng1Var;
            nt2Var.e = 1;
            if (ng1Var.c(null, nt2Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = nt2Var.b;
            pt2 pt2Var = nt2Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = pt2Var;
        }
        try {
            if (!this.r.isActive()) {
                o20 o20Var = this.c;
                ot2 ot2Var = new ot2(this, null);
                sb0 sb0Var = sb0.a;
                o20Var.getClass();
                sb0Var.getClass();
                this.r = zn.d(o20Var, sb0Var, (s20) null, new ws3(ot2Var, null), 2, (Object) null);
            }
            j03 j03Var = j03.a;
            ng1Var.b(null);
            return j03Var;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    @Override // defpackage.u24
    public final Object d(long j, r10 r10Var) {
        return a(this, j, r10Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0084 A[PHI: r6
      0x0084: PHI (r6v4 java.util.Iterator) = (r6v3 java.util.Iterator), (r6v8 java.util.Iterator) binds: [B:35:0x0080, B:22:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(List list, h6 h6Var, r10 r10Var) {
        ir2 ir2Var;
        Iterator it;
        boolean z;
        if (r10Var instanceof ir2) {
            ir2Var = (ir2) r10Var;
            int i = ir2Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ir2Var.e = i - Integer.MIN_VALUE;
            } else {
                ir2Var = new ir2(this, r10Var);
            }
        }
        Object obj = ir2Var.c;
        xz0.f();
        int i2 = ir2Var.e;
        boolean z2 = false;
        if (i2 != 0) {
            if (i2 == 1) {
                Iterator it2 = ir2Var.a;
                n32.b(obj);
                if (((Number) obj).intValue() == 0) {
                    ir2Var.a = it2;
                    ir2Var.e = 2;
                    throw null;
                }
                it = it2;
            } else if (i2 == 2) {
                it = ir2Var.a;
                n32.b(obj);
                z = ((Boolean) obj).booleanValue();
                if (!z) {
                    z2 = true;
                } else if (it.hasNext()) {
                    defpackage.ae3.a(it.next());
                    ir2Var.a = it;
                    ir2Var.e = 1;
                    throw null;
                }
            } else {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            if (!z) {
            }
        } else {
            n32.b(obj);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                defpackage.ae3.a(obj2);
                if (!vz0.a((Object) null, h6Var)) {
                    arrayList.add(obj2);
                }
            }
            if (!arrayList.isEmpty()) {
                it = arrayList.iterator();
                if (it.hasNext()) {
                }
            }
        }
        return fn.a(z2);
    }

    @Override // defpackage.d04
    public final Object c(long j, r10 r10Var) {
        return d(this, j, r10Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(List list, r10 r10Var) {
        gs2 gs2Var;
        Collection arrayList;
        Iterator it;
        Iterator it2;
        if (r10Var instanceof gs2) {
            gs2Var = (gs2) r10Var;
            int i = gs2Var.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                gs2Var.h = i - Integer.MIN_VALUE;
            } else {
                gs2Var = new gs2(this, r10Var);
            }
        }
        Object obj = gs2Var.f;
        xz0.f();
        int i2 = gs2Var.h;
        if (i2 == 0) {
            n32.b(obj);
            arrayList = new ArrayList();
            it = list.iterator();
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    int i3 = gs2Var.e;
                    it2 = (Iterator) gs2Var.a;
                    n32.b(obj);
                    fn.b(((Number) obj).intValue() / i3);
                } else if (i2 == 3) {
                    int i4 = gs2Var.e;
                    Object obj2 = gs2Var.d;
                    Comparable comparable = (Comparable) gs2Var.c;
                    Object obj3 = gs2Var.b;
                    it2 = (Iterator) gs2Var.a;
                    n32.b(obj);
                    if (comparable.compareTo(fn.b(((Number) obj).intValue() / i4)) <= 0) {
                        obj2 = obj3;
                    }
                    if (!it2.hasNext()) {
                        return obj2;
                    }
                } else {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                defpackage.ae3.a(it2.next());
                throw null;
            }
            Object obj4 = gs2Var.c;
            it = (Iterator) gs2Var.b;
            arrayList = (Collection) gs2Var.a;
            n32.b(obj);
            if (((Boolean) obj).booleanValue()) {
                arrayList.add(obj4);
            }
        }
        if (!it.hasNext()) {
            Iterator it3 = ((List) arrayList).iterator();
            if (!it3.hasNext()) {
                return null;
            }
            Object next = it3.next();
            if (!it3.hasNext()) {
                return next;
            }
            defpackage.ae3.a(next);
            throw null;
        }
        Object next2 = it.next();
        defpackage.ae3.a(next2);
        gs2Var.a = arrayList;
        gs2Var.b = it;
        gs2Var.c = next2;
        gs2Var.h = 1;
        throw null;
    }

    @Override // defpackage.u24
    public final Object b(long j, r10 r10Var) {
        return b(this, j, r10Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0072, code lost:
    
        if (r12.c(null, r0) == r1) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b4, code lost:
    
        if (r2.x(r0) == r1) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b6, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object b(pt2 pt2Var, long j, r10 r10Var) {
        or2 or2Var;
        List arrayList;
        ng1 ng1Var;
        pt2 pt2Var2;
        long j2;
        Iterator it;
        if (r10Var instanceof or2) {
            or2Var = (or2) r10Var;
            int i = or2Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                or2Var.g = i - Integer.MIN_VALUE;
            } else {
                or2Var = new or2(pt2Var, r10Var);
            }
        }
        Object obj = or2Var.e;
        Object objF = xz0.f();
        int i2 = or2Var.g;
        try {
            if (i2 == 0) {
                n32.b(obj);
                if (!pt2Var.t) {
                    return j03.a;
                }
                arrayList = new ArrayList();
                ng1Var = pt2Var.q;
                or2Var.a = pt2Var;
                or2Var.b = arrayList;
                or2Var.c = ng1Var;
                or2Var.d = j;
                or2Var.g = 1;
            } else if (i2 == 1) {
                j = or2Var.d;
                ng1 ng1Var2 = or2Var.c;
                arrayList = (List) or2Var.b;
                pt2 pt2Var3 = or2Var.a;
                n32.b(obj);
                ng1Var = ng1Var2;
                pt2Var = pt2Var3;
            } else {
                if (i2 != 2) {
                    if (i2 == 3) {
                        n32.b(obj);
                        return j03.a;
                    }
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j2 = or2Var.d;
                it = (Iterator) or2Var.b;
                pt2Var2 = or2Var.a;
                n32.b(obj);
                if (it.hasNext()) {
                    or2Var.a = null;
                    or2Var.b = null;
                    or2Var.c = null;
                    or2Var.g = 3;
                } else {
                    defpackage.ae3.a(it.next());
                    or2Var.a = pt2Var2;
                    or2Var.b = it;
                    or2Var.c = null;
                    or2Var.d = j2;
                    or2Var.g = 2;
                    throw null;
                }
            }
            if (s80.o(j, pt2Var.w) > 0 && !pt2Var.v) {
                pt2Var.v = true;
                pt2Var.w = j;
                arrayList.addAll(pt2Var.a(new pr2(pt2Var)));
                ng1Var.b(null);
                if (!arrayList.isEmpty()) {
                    Iterator it2 = arrayList.iterator();
                    pt2Var2 = pt2Var;
                    j2 = j;
                    it = it2;
                    if (it.hasNext()) {
                    }
                } else {
                    return j03.a;
                }
            }
            return j03.a;
        } finally {
            ng1Var.b(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(List list, h6 h6Var, r10 r10Var) {
        cr2 cr2Var;
        List list2;
        Iterator it;
        h6 h6Var2;
        int i;
        pt2 pt2Var;
        int i2;
        h6 h6Var3;
        List list3;
        if (r10Var instanceof cr2) {
            cr2Var = (cr2) r10Var;
            int i3 = cr2Var.h;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                cr2Var.h = i3 - Integer.MIN_VALUE;
            } else {
                cr2Var = new cr2(this, r10Var);
            }
        }
        Object objV = cr2Var.f;
        Object objF = xz0.f();
        int i4 = cr2Var.h;
        boolean z = false;
        if (i4 == 0) {
            n32.b(objV);
            list2 = list;
            it = list.iterator();
            h6Var2 = h6Var;
            i = 0;
        } else {
            if (i4 != 1) {
                if (i4 == 2) {
                    i2 = cr2Var.e;
                    list3 = cr2Var.b;
                    pt2Var = cr2Var.a;
                    n32.b(objV);
                    h6Var3 = null;
                    if (((Boolean) objV).booleanValue()) {
                        cr2Var.a = pt2Var;
                        cr2Var.b = list3;
                        cr2Var.e = i2;
                        cr2Var.h = 3;
                        objV = pt2Var.v(cr2Var);
                        if (objV != objF) {
                            if (i2 < ((Number) objV).intValue()) {
                            }
                            return fn.a(z);
                        }
                    }
                    z = true;
                    return fn.a(z);
                }
                if (i4 != 3) {
                    if (i4 == 4) {
                        n32.b(objV);
                        return objV;
                    }
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i2 = cr2Var.e;
                list3 = cr2Var.b;
                pt2Var = cr2Var.a;
                n32.b(objV);
                h6Var3 = null;
                if (i2 < ((Number) objV).intValue()) {
                    cr2Var.a = null;
                    cr2Var.b = null;
                    cr2Var.h = 4;
                    Object objA = pt2Var.a(list3, h6Var3, (r10) cr2Var);
                    return objA == objF ? objF : objA;
                }
                return fn.a(z);
            }
            int i5 = cr2Var.e;
            it = cr2Var.d;
            list2 = cr2Var.b;
            pt2 pt2Var2 = cr2Var.a;
            n32.b(objV);
            int iIntValue = ((Number) objV).intValue() + i5;
            this = pt2Var2;
            i = iIntValue;
            h6Var2 = null;
        }
        if (!it.hasNext()) {
            cr2Var.a = this;
            cr2Var.b = list2;
            cr2Var.d = null;
            cr2Var.e = i;
            cr2Var.h = 2;
            Object objC = this.c(list2, h6Var2, (r10) cr2Var);
            if (objC != objF) {
                List list4 = list2;
                pt2Var = this;
                i2 = i;
                h6Var3 = h6Var2;
                objV = objC;
                list3 = list4;
                if (((Boolean) objV).booleanValue()) {
                }
            }
        }
        defpackage.ae3.a(it.next());
        cr2Var.a = this;
        cr2Var.b = list2;
        cr2Var.d = it;
        cr2Var.e = i;
        cr2Var.h = 1;
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object b(pt2 pt2Var, r10 r10Var) {
        fs2 fs2Var;
        ng1 ng1Var;
        if (r10Var instanceof fs2) {
            fs2Var = (fs2) r10Var;
            int i = fs2Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                fs2Var.e = i - Integer.MIN_VALUE;
            } else {
                fs2Var = new fs2(pt2Var, r10Var);
            }
        }
        Object obj = fs2Var.c;
        Object objF = xz0.f();
        int i2 = fs2Var.e;
        if (i2 == 0) {
            n32.b(obj);
            ex0 ex0Var = pt2Var.g;
            ex0Var.getClass();
            Boolean bool = Boolean.FALSE;
            ir irVar = yr.b;
            pt2Var.s = ((Boolean) ex0Var.a("gads:preload:bind_to_online:enabled", bool, irVar)).booleanValue();
            ex0 ex0Var2 = pt2Var.g;
            ex0Var2.getClass();
            pt2Var.t = ((Boolean) ex0Var2.a("gads:preload:bind_on_foreground", bool, irVar)).booleanValue();
            ex0 ex0Var3 = pt2Var.g;
            ex0Var3.getClass();
            pt2Var.u = ((Boolean) ex0Var3.a("gads:preload_app_open_in_background", bool, irVar)).booleanValue();
            ex0 ex0Var4 = pt2Var.g;
            ex0Var4.getClass();
            pt2Var.H = ((Boolean) ex0Var4.a("gads:centralized_preload_manager:enabled", bool, irVar)).booleanValue();
            ng1Var = pt2Var.q;
            fs2Var.a = pt2Var;
            fs2Var.b = ng1Var;
            fs2Var.e = 1;
            if (ng1Var.c(null, fs2Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = fs2Var.b;
            pt2 pt2Var2 = fs2Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            pt2Var = pt2Var2;
        }
        try {
            if (!pt2Var.s) {
                pt2Var.x = true;
            }
            if (!pt2Var.t) {
                pt2Var.v = true;
            }
            j03 j03Var = j03.a;
            ng1Var.b(null);
            return new q01(j03Var);
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
    
        if (((java.lang.Boolean) r4).booleanValue() != false) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(List list, h6 h6Var, r10 r10Var) {
        br2 br2Var;
        Iterator it;
        if (r10Var instanceof br2) {
            br2Var = (br2) r10Var;
            int i = br2Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                br2Var.d = i - Integer.MIN_VALUE;
            } else {
                br2Var = new br2(this, r10Var);
            }
        }
        Object obj = br2Var.b;
        xz0.f();
        int i2 = br2Var.d;
        boolean z = true;
        if (i2 == 0) {
            n32.b(obj);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                defpackage.ae3.a(obj2);
                if (!vz0.a((Object) null, h6Var)) {
                    arrayList.add(obj2);
                }
            }
            if (!arrayList.isEmpty()) {
                it = arrayList.iterator();
            }
            z = false;
            return fn.a(z);
        }
        if (i2 != 1) {
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        it = br2Var.a;
        n32.b(obj);
        if (it.hasNext()) {
            defpackage.ae3.a(it.next());
            br2Var.a = it;
            br2Var.d = 1;
            throw null;
        }
        z = false;
        return fn.a(z);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(h6 h6Var, List list, int i, Integer num, Boolean bool, r10 r10Var) {
        dr2 dr2Var;
        List list2;
        iv ivVar;
        iv ivVar2;
        iv ivVar3;
        iv ivVar4;
        boolean zBooleanValue;
        iv ivVar5;
        if (r10Var instanceof dr2) {
            dr2Var = (dr2) r10Var;
            int i2 = dr2Var.k;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dr2Var.k = i2 - Integer.MIN_VALUE;
            } else {
                dr2Var = new dr2(this, r10Var);
            }
        }
        Object objV = dr2Var.i;
        Object objF = xz0.f();
        int i3 = dr2Var.k;
        if (i3 == 0) {
            n32.b(objV);
            x6 x6VarV = hv.v();
            x6VarV.getClass();
            x6VarV.getClass();
            iv ivVar6 = new iv(x6VarV);
            dr2Var.a = h6Var;
            dr2Var.b = list;
            dr2Var.c = num;
            dr2Var.d = bool;
            dr2Var.e = ivVar6;
            dr2Var.f = ivVar6;
            dr2Var.g = ivVar6;
            dr2Var.h = i;
            dr2Var.k = 1;
            objV = v(dr2Var);
            if (objV == objF) {
                return objF;
            }
            list2 = list;
            ivVar = ivVar6;
            ivVar2 = ivVar;
            ivVar3 = ivVar2;
        } else {
            if (i3 != 1) {
                if (i3 == 2) {
                    iv ivVar7 = dr2Var.e;
                    defpackage.ae3.a(dr2Var.d);
                    iv ivVar8 = (iv) dr2Var.c;
                    iv ivVar9 = (iv) dr2Var.b;
                    Boolean bool2 = (Boolean) dr2Var.a;
                    n32.b(objV);
                    ivVar7.a.l(((Number) objV).intValue());
                    if (bool2 != null) {
                        zBooleanValue = bool2.booleanValue();
                        ivVar5 = ivVar8;
                        ivVar4 = ivVar9;
                    } else {
                        dr2Var.a = ivVar9;
                        dr2Var.b = ivVar8;
                        dr2Var.c = null;
                        dr2Var.d = null;
                        dr2Var.e = null;
                        dr2Var.f = null;
                        dr2Var.g = null;
                        dr2Var.k = 3;
                        throw null;
                    }
                } else if (i3 == 3) {
                    ivVar5 = (iv) dr2Var.b;
                    ivVar4 = (iv) dr2Var.a;
                    n32.b(objV);
                    zBooleanValue = ((Boolean) objV).booleanValue();
                } else {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ivVar5.a.i(zBooleanValue);
                vz0 vz0VarB = ivVar4.a.b();
                vz0VarB.getClass();
                return (hv) vz0VarB;
            }
            i = dr2Var.h;
            ivVar = dr2Var.g;
            ivVar2 = dr2Var.f;
            ivVar3 = dr2Var.e;
            list2 = (List) dr2Var.b;
            defpackage.ae3.a(dr2Var.a);
            n32.b(objV);
        }
        ivVar.a.m(((Number) objV).intValue());
        ivVar2.a.h(i);
        ivVar2.a.j(list2.size());
        ivVar4 = ivVar3;
        vz0 vz0VarB2 = ivVar4.a.b();
        vz0VarB2.getClass();
        return (hv) vz0VarB2;
    }

    public final LinkedHashMap a(j53 j53Var) {
        switch (j53Var.ordinal()) {
            case 1:
                return this.z;
            case 2:
                return this.A;
            case 3:
            default:
                return null;
            case 4:
                return this.B;
            case 5:
                return this.C;
            case 6:
                return this.D;
            case 7:
                return this.E;
            case 8:
                return this.G;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(List list, r10 r10Var) {
        hr2 hr2Var;
        Iterator it;
        int iIntValue;
        if (r10Var instanceof hr2) {
            hr2Var = (hr2) r10Var;
            int i = hr2Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                hr2Var.e = i - Integer.MIN_VALUE;
            } else {
                hr2Var = new hr2(this, r10Var);
            }
        }
        Object obj = hr2Var.c;
        xz0.f();
        int i2 = hr2Var.e;
        if (i2 == 0) {
            n32.b(obj);
            it = list.iterator();
            iIntValue = 0;
        } else if (i2 == 1) {
            int i3 = hr2Var.b;
            it = hr2Var.a;
            n32.b(obj);
            iIntValue = ((Number) obj).intValue() + i3;
        } else {
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        if (!it.hasNext()) {
            return fn.c(iIntValue);
        }
        defpackage.ae3.a(it.next());
        hr2Var.a = it;
        hr2Var.b = iIntValue;
        hr2Var.e = 1;
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0072, code lost:
    
        if (r12.c(null, r0) == r1) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b5, code lost:
    
        if (r2.x(r0) == r1) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b7, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(pt2 pt2Var, long j, r10 r10Var) {
        mr2 mr2Var;
        List arrayList;
        ng1 ng1Var;
        pt2 pt2Var2;
        long j2;
        Iterator it;
        if (r10Var instanceof mr2) {
            mr2Var = (mr2) r10Var;
            int i = mr2Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                mr2Var.g = i - Integer.MIN_VALUE;
            } else {
                mr2Var = new mr2(pt2Var, r10Var);
            }
        }
        Object obj = mr2Var.e;
        Object objF = xz0.f();
        int i2 = mr2Var.g;
        try {
            if (i2 == 0) {
                n32.b(obj);
                if (!pt2Var.t) {
                    return j03.a;
                }
                arrayList = new ArrayList();
                ng1Var = pt2Var.q;
                mr2Var.a = pt2Var;
                mr2Var.b = arrayList;
                mr2Var.c = ng1Var;
                mr2Var.d = j;
                mr2Var.g = 1;
            } else if (i2 == 1) {
                j = mr2Var.d;
                ng1 ng1Var2 = mr2Var.c;
                arrayList = (List) mr2Var.b;
                pt2 pt2Var3 = mr2Var.a;
                n32.b(obj);
                ng1Var = ng1Var2;
                pt2Var = pt2Var3;
            } else {
                if (i2 != 2) {
                    if (i2 == 3) {
                        n32.b(obj);
                        return j03.a;
                    }
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j2 = mr2Var.d;
                it = (Iterator) mr2Var.b;
                pt2Var2 = mr2Var.a;
                n32.b(obj);
                if (it.hasNext()) {
                    mr2Var.a = null;
                    mr2Var.b = null;
                    mr2Var.c = null;
                    mr2Var.g = 3;
                } else {
                    defpackage.ae3.a(it.next());
                    mr2Var.a = pt2Var2;
                    mr2Var.b = it;
                    mr2Var.c = null;
                    mr2Var.d = j2;
                    mr2Var.g = 2;
                    throw null;
                }
            }
            if (s80.o(j, pt2Var.w) > 0 && pt2Var.v) {
                pt2Var.v = false;
                pt2Var.w = j;
                arrayList.addAll(pt2Var.a(new nr2(pt2Var)));
                ng1Var.b(null);
                if (!arrayList.isEmpty()) {
                    Iterator it2 = arrayList.iterator();
                    pt2Var2 = pt2Var;
                    j2 = j;
                    it = it2;
                    if (it.hasNext()) {
                    }
                } else {
                    return j03.a;
                }
            }
            return j03.a;
        } finally {
            ng1Var.b(null);
        }
    }

    @Override // defpackage.d04
    public final Object a(long j, r10 r10Var) {
        return c(this, j, r10Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:107:0x022c, code lost:
    
        if (r3.x(r7) != r0) goto L109;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0242 A[Catch: all -> 0x024e, TryCatch #7 {all -> 0x024e, blocks: (B:115:0x023b, B:117:0x0242, B:119:0x0246, B:121:0x024a, B:124:0x0251, B:126:0x0255, B:128:0x0259, B:130:0x025d, B:131:0x025e, B:132:0x0263, B:133:0x0264, B:134:0x026b, B:135:0x026c, B:136:0x0273, B:137:0x0274), top: B:159:0x023b, outer: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0274 A[Catch: all -> 0x024e, TRY_LEAVE, TryCatch #7 {all -> 0x024e, blocks: (B:115:0x023b, B:117:0x0242, B:119:0x0246, B:121:0x024a, B:124:0x0251, B:126:0x0255, B:128:0x0259, B:130:0x025d, B:131:0x025e, B:132:0x0263, B:133:0x0264, B:134:0x026b, B:135:0x026c, B:136:0x0273, B:137:0x0274), top: B:159:0x023b, outer: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d6 A[Catch: all -> 0x00dc, TRY_LEAVE, TryCatch #14 {all -> 0x00dc, blocks: (B:38:0x00d2, B:40:0x00d6, B:45:0x00e0, B:47:0x010d, B:95:0x01bc), top: B:170:0x00d2 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e0 A[Catch: all -> 0x00dc, TRY_ENTER, TryCatch #14 {all -> 0x00dc, blocks: (B:38:0x00d2, B:40:0x00d6, B:45:0x00e0, B:47:0x010d, B:95:0x01bc), top: B:170:0x00d2 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x017d A[Catch: all -> 0x0189, TryCatch #3 {all -> 0x0189, blocks: (B:65:0x0176, B:67:0x017d, B:69:0x0181, B:71:0x0185, B:74:0x018c, B:76:0x0190, B:78:0x0194, B:80:0x0198, B:81:0x0199, B:82:0x019e, B:83:0x019f, B:84:0x01a6, B:85:0x01a7, B:86:0x01ae, B:87:0x01af), top: B:152:0x0176, outer: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01af A[Catch: all -> 0x0189, TRY_LEAVE, TryCatch #3 {all -> 0x0189, blocks: (B:65:0x0176, B:67:0x017d, B:69:0x0181, B:71:0x0185, B:74:0x018c, B:76:0x0190, B:78:0x0194, B:80:0x0198, B:81:0x0199, B:82:0x019e, B:83:0x019f, B:84:0x01a6, B:85:0x01a7, B:86:0x01ae, B:87:0x01af), top: B:152:0x0176, outer: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r13v13, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r13v19 */
    /* JADX WARN: Type inference failed for: r13v20, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r13v21, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r13v22 */
    /* JADX WARN: Type inference failed for: r13v23 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v24, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v28, types: [ng1] */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r3v12, types: [ads_mobile_sdk.rr3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(s11 s11Var, r10 r10Var) {
        es2 es2Var;
        Throwable th;
        ng1 ng1Var;
        ng1 ng1Var2;
        CancellationException cancellationException;
        rr3 rr3Var;
        pt2 pt2Var;
        rr3 rr3Var2;
        ng1 ng1Var3;
        List list;
        uj2 uj2Var;
        pt2 pt2Var2;
        CancellationException cancellationException2;
        rr3 rr3Var3;
        pt2 pt2Var3;
        tu2 tu2Var;
        ng1 ng1Var4;
        List list2;
        uj2 uj2Var2;
        pt2 pt2Var4;
        tu2 tu2Var2;
        ng1 ng1Var5;
        pt2 pt2Var5;
        tu2 tu2Var3;
        ?? r13;
        rr3 rr3Var4;
        ng1 ng1Var6;
        rr3 rr3Var5;
        ?? r132;
        if (r10Var instanceof es2) {
            es2Var = (es2) r10Var;
            int i = es2Var.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                es2Var.j = i - Integer.MIN_VALUE;
            } else {
                es2Var = new es2(this, r10Var);
            }
        }
        es2 es2Var2 = es2Var;
        Object objA = es2Var2.h;
        Object objF = xz0.f();
        ?? r2 = 1;
        ?? r22 = 1;
        try {
            try {
                switch (es2Var2.j) {
                    case 0:
                        n32.b(objA);
                        ng1Var = this.q;
                        es2Var2.a = this;
                        es2Var2.b = s11Var;
                        es2Var2.c = ng1Var;
                        es2Var2.j = 1;
                        if (ng1Var.c(null, es2Var2) != objF) {
                            try {
                                if (this.F) {
                                    j03 j03Var = j03.a;
                                    ng1Var.b(null);
                                    return j03Var;
                                }
                                this.F = false;
                                List listG = this.g();
                                g83 g83Var = this.e;
                                List listL = tv.l();
                                ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
                                if (hs3.b().a == null) {
                                    tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                                    try {
                                        uj2 uj2VarE = hs3.a().e();
                                        es2Var2.a = this;
                                        es2Var2.b = ng1Var;
                                        es2Var2.c = tu2VarA;
                                        es2Var2.d = tu2VarA;
                                        es2Var2.e = uj2VarE;
                                        es2Var2.f = listG;
                                        es2Var2.g = this;
                                        es2Var2.j = 2;
                                        Object objA2 = this.a(listG, (r10) es2Var2);
                                        if (objA2 != objF) {
                                            pt2Var3 = this;
                                            tu2Var = tu2VarA;
                                            ng1Var4 = ng1Var;
                                            objA = objA2;
                                            list2 = listG;
                                            uj2Var2 = uj2VarE;
                                            pt2Var4 = pt2Var3;
                                            tu2Var2 = tu2VarA;
                                            try {
                                                int iIntValue = ((Number) objA).intValue();
                                                es2Var2.a = pt2Var3;
                                                es2Var2.b = ng1Var4;
                                                es2Var2.c = tu2Var;
                                                es2Var2.d = tu2Var2;
                                                es2Var2.e = uj2Var2;
                                                es2Var2.f = null;
                                                es2Var2.g = null;
                                                es2Var2.j = 3;
                                                objA = pt2Var4.a(null, list2, iIntValue, null, null, es2Var2);
                                                if (objA != objF) {
                                                    rr3Var3 = tu2Var;
                                                    ng1Var5 = ng1Var4;
                                                    pt2Var5 = pt2Var3;
                                                    r13 = tu2Var2;
                                                    uj2Var2.L = (hv) objA;
                                                    j03 j03Var2 = j03.a;
                                                    fu.a((Closeable) r13, (Throwable) null);
                                                    r2 = ng1Var5;
                                                    r2.b(null);
                                                    es2Var2.a = null;
                                                    es2Var2.b = null;
                                                    es2Var2.c = null;
                                                    es2Var2.d = null;
                                                    es2Var2.e = null;
                                                    es2Var2.j = 6;
                                                    break;
                                                }
                                            } catch (Throwable th2) {
                                                cancellationException2 = th2;
                                                rr3Var3 = tu2Var;
                                                r22 = ng1Var4;
                                                tu2Var3 = tu2Var2;
                                                try {
                                                    rr3Var3.b(cancellationException2);
                                                    if (cancellationException2 instanceof la4) {
                                                    }
                                                } catch (Throwable th3) {
                                                }
                                            }
                                        }
                                    } catch (Throwable th4) {
                                        cancellationException2 = th4;
                                        rr3Var3 = tu2VarA;
                                        r22 = ng1Var;
                                        tu2Var3 = tu2VarA;
                                        rr3Var3.b(cancellationException2);
                                        if (cancellationException2 instanceof la4) {
                                        }
                                    }
                                } else {
                                    rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
                                    try {
                                        uj2 uj2VarE2 = hs3.a().e();
                                        es2Var2.a = this;
                                        es2Var2.b = ng1Var;
                                        es2Var2.c = rr3VarA;
                                        es2Var2.d = rr3VarA;
                                        es2Var2.e = uj2VarE2;
                                        es2Var2.f = listG;
                                        es2Var2.g = this;
                                        es2Var2.j = 4;
                                        Object objA3 = this.a(listG, (r10) es2Var2);
                                        if (objA3 != objF) {
                                            pt2Var = this;
                                            rr3Var2 = rr3VarA;
                                            ng1Var3 = ng1Var;
                                            objA = objA3;
                                            list = listG;
                                            uj2Var = uj2VarE2;
                                            pt2Var2 = pt2Var;
                                            rr3Var4 = rr3VarA;
                                            try {
                                                int iIntValue2 = ((Number) objA).intValue();
                                                es2Var2.a = pt2Var;
                                                es2Var2.b = ng1Var3;
                                                es2Var2.c = rr3Var2;
                                                es2Var2.d = rr3Var4;
                                                es2Var2.e = uj2Var;
                                                es2Var2.f = null;
                                                es2Var2.g = null;
                                                es2Var2.j = 5;
                                                objA = pt2Var2.a(null, list, iIntValue2, null, null, es2Var2);
                                                if (objA != objF) {
                                                    rr3Var = rr3Var2;
                                                    ng1Var6 = ng1Var3;
                                                    pt2Var5 = pt2Var;
                                                    r132 = rr3Var4;
                                                    uj2Var.L = (hv) objA;
                                                    j03 j03Var3 = j03.a;
                                                    fu.a((Closeable) r132, (Throwable) null);
                                                    r2 = ng1Var6;
                                                    r2.b(null);
                                                    es2Var2.a = null;
                                                    es2Var2.b = null;
                                                    es2Var2.c = null;
                                                    es2Var2.d = null;
                                                    es2Var2.e = null;
                                                    es2Var2.j = 6;
                                                }
                                            } catch (Throwable th5) {
                                                cancellationException = th5;
                                                rr3Var = rr3Var2;
                                                r22 = ng1Var3;
                                                rr3Var5 = rr3Var4;
                                                try {
                                                    rr3Var.b(cancellationException);
                                                    if (cancellationException instanceof la4) {
                                                    }
                                                } finally {
                                                    try {
                                                        throw th;
                                                    } finally {
                                                        fu.a(rr3Var5, th);
                                                    }
                                                }
                                            }
                                        }
                                    } catch (Throwable th6) {
                                        cancellationException = th6;
                                        rr3Var = rr3VarA;
                                        r22 = ng1Var;
                                        rr3Var5 = rr3VarA;
                                        rr3Var.b(cancellationException);
                                        if (cancellationException instanceof la4) {
                                        }
                                    }
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                ng1Var2 = ng1Var;
                                ng1Var2.b(null);
                                throw th;
                            }
                        }
                        return objF;
                    case 1:
                        ng1 ng1Var7 = (ng1) es2Var2.c;
                        s11Var = (s11) es2Var2.b;
                        pt2 pt2Var6 = es2Var2.a;
                        n32.b(objA);
                        ng1Var = ng1Var7;
                        this = pt2Var6;
                        if (this.F) {
                        }
                        break;
                    case 2:
                        pt2 pt2Var7 = es2Var2.g;
                        List list3 = es2Var2.f;
                        uj2 uj2Var3 = es2Var2.e;
                        ?? r23 = es2Var2.d;
                        ?? r3 = (rr3) es2Var2.c;
                        ng1 ng1Var8 = (ng1) es2Var2.b;
                        pt2 pt2Var8 = es2Var2.a;
                        try {
                            n32.b(objA);
                            pt2Var4 = pt2Var7;
                            uj2Var2 = uj2Var3;
                            tu2Var = r3;
                            ng1Var4 = ng1Var8;
                            pt2Var3 = pt2Var8;
                            list2 = list3;
                            tu2Var2 = r23;
                            int iIntValue3 = ((Number) objA).intValue();
                            es2Var2.a = pt2Var3;
                            es2Var2.b = ng1Var4;
                            es2Var2.c = tu2Var;
                            es2Var2.d = tu2Var2;
                            es2Var2.e = uj2Var2;
                            es2Var2.f = null;
                            es2Var2.g = null;
                            es2Var2.j = 3;
                            objA = pt2Var4.a(null, list2, iIntValue3, null, null, es2Var2);
                            if (objA != objF) {
                            }
                            return objF;
                        } catch (Throwable th8) {
                            cancellationException2 = th8;
                            tu2Var3 = r23;
                            rr3Var3 = r3;
                            r22 = ng1Var8;
                            rr3Var3.b(cancellationException2);
                            if (cancellationException2 instanceof la4) {
                            }
                        }
                        break;
                    case 3:
                        uj2Var2 = es2Var2.e;
                        r13 = es2Var2.d;
                        rr3Var3 = (rr3) es2Var2.c;
                        ng1Var5 = (ng1) es2Var2.b;
                        pt2Var5 = es2Var2.a;
                        try {
                            n32.b(objA);
                            ng1Var5 = ng1Var5;
                            r13 = r13;
                            uj2Var2.L = (hv) objA;
                            j03 j03Var22 = j03.a;
                            fu.a((Closeable) r13, (Throwable) null);
                            r2 = ng1Var5;
                            r2.b(null);
                            es2Var2.a = null;
                            es2Var2.b = null;
                            es2Var2.c = null;
                            es2Var2.d = null;
                            es2Var2.e = null;
                            es2Var2.j = 6;
                            break;
                        } catch (Throwable th9) {
                            cancellationException2 = th9;
                            r22 = ng1Var5;
                            tu2Var3 = r13;
                            rr3Var3.b(cancellationException2);
                            if (cancellationException2 instanceof la4) {
                                if (!(cancellationException2 instanceof dw2) && !(cancellationException2 instanceof CancellationException)) {
                                    rr3Var3.a(cancellationException2);
                                }
                                if (!(cancellationException2 instanceof dw2)) {
                                    if (!(cancellationException2 instanceof CancellationException)) {
                                        if (cancellationException2 instanceof w01) {
                                            throw cancellationException2;
                                        }
                                        throw new b01(cancellationException2);
                                    }
                                    throw new wz0(cancellationException2);
                                }
                                throw new i21((dw2) cancellationException2);
                            }
                            throw cancellationException2;
                        }
                        break;
                    case 4:
                        pt2 pt2Var9 = es2Var2.g;
                        List list4 = es2Var2.f;
                        uj2 uj2Var4 = es2Var2.e;
                        ?? r24 = es2Var2.d;
                        rr3 rr3Var6 = (rr3) es2Var2.c;
                        ng1 ng1Var9 = (ng1) es2Var2.b;
                        pt2 pt2Var10 = es2Var2.a;
                        try {
                            n32.b(objA);
                            pt2Var2 = pt2Var9;
                            uj2Var = uj2Var4;
                            rr3Var2 = rr3Var6;
                            ng1Var3 = ng1Var9;
                            pt2Var = pt2Var10;
                            list = list4;
                            rr3Var4 = r24;
                            int iIntValue22 = ((Number) objA).intValue();
                            es2Var2.a = pt2Var;
                            es2Var2.b = ng1Var3;
                            es2Var2.c = rr3Var2;
                            es2Var2.d = rr3Var4;
                            es2Var2.e = uj2Var;
                            es2Var2.f = null;
                            es2Var2.g = null;
                            es2Var2.j = 5;
                            objA = pt2Var2.a(null, list, iIntValue22, null, null, es2Var2);
                            if (objA != objF) {
                            }
                            return objF;
                        } catch (Throwable th10) {
                            cancellationException = th10;
                            rr3Var5 = r24;
                            rr3Var = rr3Var6;
                            r22 = ng1Var9;
                            rr3Var.b(cancellationException);
                            if (cancellationException instanceof la4) {
                            }
                        }
                        break;
                    case 5:
                        uj2Var = es2Var2.e;
                        r132 = es2Var2.d;
                        rr3Var = (rr3) es2Var2.c;
                        ng1Var6 = (ng1) es2Var2.b;
                        pt2Var5 = es2Var2.a;
                        try {
                            n32.b(objA);
                            ng1Var6 = ng1Var6;
                            r132 = r132;
                            uj2Var.L = (hv) objA;
                            j03 j03Var32 = j03.a;
                            fu.a((Closeable) r132, (Throwable) null);
                            r2 = ng1Var6;
                            r2.b(null);
                            es2Var2.a = null;
                            es2Var2.b = null;
                            es2Var2.c = null;
                            es2Var2.d = null;
                            es2Var2.e = null;
                            es2Var2.j = 6;
                            break;
                        } catch (Throwable th11) {
                            cancellationException = th11;
                            r22 = ng1Var6;
                            rr3Var5 = r132;
                            rr3Var.b(cancellationException);
                            if (cancellationException instanceof la4) {
                                if (!(cancellationException instanceof dw2) && !(cancellationException instanceof CancellationException)) {
                                    rr3Var.a(cancellationException);
                                }
                                if (!(cancellationException instanceof dw2)) {
                                    if (!(cancellationException instanceof CancellationException)) {
                                        if (cancellationException instanceof w01) {
                                            throw cancellationException;
                                        }
                                        throw new b01(cancellationException);
                                    }
                                    throw new wz0(cancellationException);
                                }
                                throw new i21((dw2) cancellationException);
                            }
                            throw cancellationException;
                        }
                    case 6:
                        n32.b(objA);
                        return j03.a;
                    default:
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            } catch (Throwable th12) {
                th = th12;
                ng1Var2 = r2;
                ng1Var2.b(null);
                throw th;
            }
        } catch (Throwable th13) {
            th = th13;
            ng1Var = r22;
            ng1Var2 = ng1Var;
            ng1Var2.b(null);
            throw th;
        }
    }

    public final ArrayList a(nm0 nm0Var) {
        Collection collectionValues;
        ArrayList arrayList = new ArrayList();
        for (j53 j53Var : j53.n) {
            if (nm0Var == null || !((Boolean) nm0Var.invoke(j53Var)).booleanValue()) {
                LinkedHashMap linkedHashMapA = a(j53Var);
                if (linkedHashMapA != null && (collectionValues = linkedHashMapA.values()) != null) {
                    arrayList.addAll(collectionValues);
                }
            }
        }
        return arrayList;
    }
}
