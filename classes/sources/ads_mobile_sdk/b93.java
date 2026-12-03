package ads_mobile_sdk;

import android.content.Context;
import android.os.Bundle;
import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import defpackage.d94;
import defpackage.l64;
import defpackage.la4;
import defpackage.ng1;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b93 {
    public final Context a;
    public final d94 b;
    public final pn c;
    public final f0 d;
    public final l64 e;
    public final o20 f;
    public final g83 g;
    public final hf h;
    public final BaseRequest i;
    public final m13 j;
    public final long k;
    public final long l;
    public final ng1 m;
    public final ArrayList n;

    public b93(ex0 ex0Var, Context context, d94 d94Var, pn pnVar, f0 f0Var, l64 l64Var, o20 o20Var, g83 g83Var, hf hfVar, BaseRequest baseRequest, m13 m13Var) {
        ex0Var.getClass();
        context.getClass();
        d94Var.getClass();
        pnVar.getClass();
        f0Var.getClass();
        l64Var.getClass();
        o20Var.getClass();
        g83Var.getClass();
        hfVar.getClass();
        baseRequest.getClass();
        m13Var.getClass();
        this.a = context;
        this.b = d94Var;
        this.c = pnVar;
        this.d = f0Var;
        this.e = l64Var;
        this.f = o20Var;
        this.g = g83Var;
        this.h = hfVar;
        this.i = baseRequest;
        this.j = m13Var;
        this.k = ex0Var.B0();
        this.l = s80.P(kj3.e.d(), ex0Var.C0());
        this.m = tg1.b(false, 1, (Object) null);
        this.n = new ArrayList();
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0247 A[Catch: all -> 0x02ef, TRY_LEAVE, TryCatch #9 {all -> 0x02ef, blocks: (B:101:0x023f, B:103:0x0247, B:106:0x026a, B:108:0x027c, B:109:0x0281, B:111:0x028e, B:113:0x0294, B:114:0x029c, B:116:0x02a2, B:117:0x02b8, B:118:0x02ba), top: B:171:0x023f }] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x026a A[Catch: all -> 0x02ef, TRY_ENTER, TryCatch #9 {all -> 0x02ef, blocks: (B:101:0x023f, B:103:0x0247, B:106:0x026a, B:108:0x027c, B:109:0x0281, B:111:0x028e, B:113:0x0294, B:114:0x029c, B:116:0x02a2, B:117:0x02b8, B:118:0x02ba), top: B:171:0x023f }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02fa A[Catch: all -> 0x0306, TryCatch #3 {all -> 0x0306, blocks: (B:130:0x02f3, B:132:0x02fa, B:134:0x02fe, B:136:0x0302, B:139:0x0309, B:141:0x030d, B:143:0x0311, B:145:0x0315, B:146:0x0316, B:147:0x031b, B:148:0x031c, B:149:0x0323, B:150:0x0324, B:151:0x032b, B:152:0x032c), top: B:163:0x02f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x032c A[Catch: all -> 0x0306, TRY_LEAVE, TryCatch #3 {all -> 0x0306, blocks: (B:130:0x02f3, B:132:0x02fa, B:134:0x02fe, B:136:0x0302, B:139:0x0309, B:141:0x030d, B:143:0x0311, B:145:0x0315, B:146:0x0316, B:147:0x031b, B:148:0x031c, B:149:0x0323, B:150:0x0324, B:151:0x032b, B:152:0x032c), top: B:163:0x02f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x010e A[Catch: all -> 0x01b7, TRY_LEAVE, TryCatch #4 {all -> 0x01b7, blocks: (B:40:0x0106, B:42:0x010e, B:45:0x0131, B:47:0x0143, B:48:0x0148, B:50:0x0155, B:52:0x015b, B:53:0x0163, B:55:0x0169, B:56:0x017f, B:57:0x0181), top: B:164:0x0106 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0131 A[Catch: all -> 0x01b7, TRY_ENTER, TryCatch #4 {all -> 0x01b7, blocks: (B:40:0x0106, B:42:0x010e, B:45:0x0131, B:47:0x0143, B:48:0x0148, B:50:0x0155, B:52:0x015b, B:53:0x0163, B:55:0x0169, B:56:0x017f, B:57:0x0181), top: B:164:0x0106 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01c2 A[Catch: all -> 0x01ce, TryCatch #7 {all -> 0x01ce, blocks: (B:69:0x01bb, B:71:0x01c2, B:73:0x01c6, B:75:0x01ca, B:78:0x01d1, B:80:0x01d5, B:82:0x01d9, B:84:0x01dd, B:85:0x01de, B:86:0x01e3, B:87:0x01e4, B:88:0x01eb, B:89:0x01ec, B:90:0x01f3, B:91:0x01f4), top: B:168:0x01bb }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01f4 A[Catch: all -> 0x01ce, TRY_LEAVE, TryCatch #7 {all -> 0x01ce, blocks: (B:69:0x01bb, B:71:0x01c2, B:73:0x01c6, B:75:0x01ca, B:78:0x01d1, B:80:0x01d5, B:82:0x01d9, B:84:0x01dd, B:85:0x01de, B:86:0x01e3, B:87:0x01e4, B:88:0x01eb, B:89:0x01ec, B:90:0x01f3, B:91:0x01f4), top: B:168:0x01bb }] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.Map$Entry] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.io.Closeable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.io.Closeable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v46, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r2v50, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r6v5, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r6v8, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r6v9, types: [ads_mobile_sdk.rr3, ads_mobile_sdk.tu2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Map.Entry entry, BaseRequest baseRequest, Map map, j53 j53Var, AdSize adSize, r10 r10Var) {
        a93 a93Var;
        ?? A;
        ?? A2;
        b93 b93Var;
        AdSize adSize2;
        Object obj;
        Map.Entry entry2;
        b93 b93Var2;
        AdSize adSize3;
        Object obj2;
        Map.Entry entry3;
        BaseRequest baseRequest2;
        Map mapW;
        BaseRequest baseRequest3;
        Map mapW2;
        ?? r1 = entry;
        BaseRequest baseRequest4 = baseRequest;
        Map map2 = map;
        j53 j53Var2 = j53Var;
        if (r10Var instanceof a93) {
            a93Var = (a93) r10Var;
            int i = a93Var.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                a93Var.k = i - Integer.MIN_VALUE;
            } else {
                a93Var = new a93(this, r10Var);
            }
        }
        Object obj3 = a93Var.i;
        Object objF = xz0.f();
        int i2 = a93Var.k;
        try {
            try {
                if (i2 == 0) {
                    n32.b(obj3);
                    g83 g83Var = this.g;
                    s11 s11Var = s11.CUI_NAME_RTB_ADAPTER_SIGNALS;
                    List listL = tv.l();
                    ks3 ks3VarA = defpackage.qu3.a();
                    if (hs3.c() == null) {
                        A = g83.a(g83Var, s11Var, listL, ks3VarA);
                        try {
                            hs3.a().g().c.d = (String) r1.getKey();
                            hf hfVar = this.h;
                            BaseRequest baseRequest5 = this.i;
                            String str = (String) r1.getKey();
                            a93Var.a = this;
                            a93Var.b = r1;
                            a93Var.c = baseRequest4;
                            a93Var.d = map2;
                            a93Var.e = j53Var2;
                            a93Var.f = adSize;
                            a93Var.g = A;
                            a93Var.h = A;
                            a93Var.k = 1;
                            Object objA = hfVar.a(baseRequest5, str, a93Var);
                            if (objA != objF) {
                                b93Var2 = this;
                                adSize3 = adSize;
                                obj2 = objA;
                                entry3 = r1;
                                r1 = A;
                                baseRequest2 = baseRequest4;
                                if (((Boolean) obj2).booleanValue()) {
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            r1 = A;
                            A.b(th);
                            if (!(th instanceof la4)) {
                            }
                        }
                    } else {
                        A2 = hs3.a(s11Var, tv.l(), true);
                        try {
                            hs3.a().g().c.d = (String) r1.getKey();
                            hf hfVar2 = this.h;
                            BaseRequest baseRequest6 = this.i;
                            String str2 = (String) r1.getKey();
                            a93Var.a = this;
                            a93Var.b = r1;
                            a93Var.c = baseRequest4;
                            a93Var.d = map2;
                            a93Var.e = j53Var2;
                            a93Var.f = adSize;
                            a93Var.g = A2;
                            a93Var.h = A2;
                            a93Var.k = 3;
                            Object objA2 = hfVar2.a(baseRequest6, str2, a93Var);
                            if (objA2 != objF) {
                                b93Var = this;
                                adSize2 = adSize;
                                obj = objA2;
                                entry2 = r1;
                                r1 = A2;
                                baseRequest3 = baseRequest4;
                                if (((Boolean) obj).booleanValue()) {
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            r1 = A2;
                            A2.b(th);
                            if (!(th instanceof la4)) {
                                throw th;
                            }
                            if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                A2.a(th);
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
                    }
                    return objF;
                }
                if (i2 == 1) {
                    rr3 rr3Var = a93Var.h;
                    rr3 rr3Var2 = a93Var.g;
                    adSize3 = a93Var.f;
                    j53 j53Var3 = a93Var.e;
                    Map map3 = a93Var.d;
                    BaseRequest baseRequest7 = a93Var.c;
                    entry3 = (Map.Entry) a93Var.b;
                    b93Var2 = (b93) a93Var.a;
                    n32.b(obj3);
                    A = rr3Var2;
                    baseRequest2 = baseRequest7;
                    obj2 = obj3;
                    j53Var2 = j53Var3;
                    map2 = map3;
                    r1 = rr3Var;
                    try {
                        if (((Boolean) obj2).booleanValue()) {
                            xs3.a(new m01("The adapter requested for collecting bidding signals (" + entry3.getKey() + ") is not eligible because it was excluded by AdRequest.skipUninitializedAdapters and has not yet successfully initialized.", kk1.b), false);
                            j03 j03Var = j03.a;
                            fu.a((Closeable) r1, (Throwable) null);
                            return j03Var;
                        }
                        String str3 = (String) entry3.getKey();
                        Bundle bundle = (Bundle) baseRequest2.r().get(str3);
                        if (bundle == null) {
                            bundle = new Bundle();
                        }
                        ts tsVar = (ts) map2.get(str3);
                        Bundle bundle2 = new Bundle();
                        if (tsVar != null && (mapW = tsVar.w()) != null) {
                            for (Map.Entry entry4 : mapW.entrySet()) {
                                bundle2.putString((String) entry4.getKey(), (String) entry4.getValue());
                            }
                            j03 j03Var2 = j03.a;
                        }
                        String strD = j53Var2.d();
                        a93Var.a = A;
                        a93Var.b = r1;
                        a93Var.c = null;
                        a93Var.d = null;
                        a93Var.e = null;
                        a93Var.f = null;
                        a93Var.g = null;
                        a93Var.h = null;
                        a93Var.k = 2;
                        if (b93Var2.a(bundle2, bundle, adSize3, str3, strD, (r10) a93Var) != objF) {
                            baseRequest4 = A;
                            r1 = r1;
                            j03 j03Var3 = j03.a;
                            fu.a((Closeable) r1, (Throwable) null);
                            return j03Var3;
                        }
                        return objF;
                    } catch (Throwable th3) {
                        th = th3;
                        try {
                            A.b(th);
                            if (!(th instanceof la4)) {
                                throw th;
                            }
                            if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                A.a(th);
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
                        } catch (Throwable th4) {
                            try {
                                throw th4;
                            } finally {
                            }
                        }
                    }
                }
                if (i2 == 2) {
                    Closeable closeable = (Closeable) a93Var.b;
                    ?? r2 = (rr3) a93Var.a;
                    n32.b(obj3);
                    r1 = closeable;
                    baseRequest4 = r2;
                    j03 j03Var32 = j03.a;
                    fu.a((Closeable) r1, (Throwable) null);
                    return j03Var32;
                }
                if (i2 != 3) {
                    if (i2 != 4) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Closeable closeable2 = (Closeable) a93Var.b;
                    ?? r22 = (rr3) a93Var.a;
                    n32.b(obj3);
                    r1 = closeable2;
                    baseRequest4 = r22;
                    j03 j03Var4 = j03.a;
                    fu.a((Closeable) r1, (Throwable) null);
                    return j03Var4;
                }
                rr3 rr3Var3 = a93Var.h;
                rr3 rr3Var4 = a93Var.g;
                adSize2 = a93Var.f;
                j53 j53Var4 = a93Var.e;
                Map map4 = a93Var.d;
                BaseRequest baseRequest8 = a93Var.c;
                entry2 = (Map.Entry) a93Var.b;
                b93Var = (b93) a93Var.a;
                n32.b(obj3);
                A2 = rr3Var4;
                baseRequest3 = baseRequest8;
                obj = obj3;
                j53Var2 = j53Var4;
                map2 = map4;
                r1 = rr3Var3;
                try {
                    if (((Boolean) obj).booleanValue()) {
                        xs3.a(new m01("The adapter requested for collecting bidding signals (" + entry2.getKey() + ") is not eligible because it was excluded by AdRequest.skipUninitializedAdapters and has not yet successfully initialized.", kk1.b), false);
                        j03 j03Var5 = j03.a;
                        fu.a((Closeable) r1, (Throwable) null);
                        return j03Var5;
                    }
                    String str4 = (String) entry2.getKey();
                    Bundle bundle3 = (Bundle) baseRequest3.r().get(str4);
                    if (bundle3 == null) {
                        bundle3 = new Bundle();
                    }
                    ts tsVar2 = (ts) map2.get(str4);
                    Bundle bundle4 = new Bundle();
                    if (tsVar2 != null && (mapW2 = tsVar2.w()) != null) {
                        for (Map.Entry entry5 : mapW2.entrySet()) {
                            bundle4.putString((String) entry5.getKey(), (String) entry5.getValue());
                        }
                        j03 j03Var6 = j03.a;
                    }
                    String strD2 = j53Var2.d();
                    a93Var.a = A2;
                    a93Var.b = r1;
                    a93Var.c = null;
                    a93Var.d = null;
                    a93Var.e = null;
                    a93Var.f = null;
                    a93Var.g = null;
                    a93Var.h = null;
                    a93Var.k = 4;
                    if (b93Var.a(bundle4, bundle3, adSize2, str4, strD2, (r10) a93Var) != objF) {
                        baseRequest4 = A2;
                        r1 = r1;
                        j03 j03Var42 = j03.a;
                        fu.a((Closeable) r1, (Throwable) null);
                        return j03Var42;
                    }
                    return objF;
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        A2.b(th);
                        if (!(th instanceof la4)) {
                        }
                    } catch (Throwable th6) {
                        try {
                            throw th6;
                        } finally {
                        }
                    }
                }
            } catch (Throwable th7) {
                th = th7;
                A2 = baseRequest4;
            }
        } catch (Throwable th8) {
            th = th8;
            A = baseRequest4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f6, code lost:
    
        if (r1.c(null, r8) != r9) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Bundle bundle, Bundle bundle2, AdSize adSize, String str, String str2, r10 r10Var) {
        y83 y83Var;
        String str3;
        long j;
        b93 b93Var;
        String str4;
        m83 m83Var;
        m83 m83Var2;
        b93 b93Var2;
        ng1 ng1Var;
        b93 b93Var3 = this;
        if (r10Var instanceof y83) {
            y83Var = (y83) r10Var;
            int i = y83Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                y83Var.f = i - Integer.MIN_VALUE;
            } else {
                y83Var = new y83(b93Var3, r10Var);
            }
        }
        y83 y83Var2 = y83Var;
        Object objD = y83Var2.d;
        Object objF = xz0.f();
        int i2 = y83Var2.f;
        if (i2 == 0) {
            n32.b(objD);
            try {
                j = b93Var3.k;
                str3 = str;
            } catch (dw2 e) {
                e = e;
                str3 = str;
            } catch (Exception e2) {
                e = e2;
                str3 = str;
            }
            try {
                z83 z83Var = new z83(bundle2, bundle, adSize, b93Var3, str3, str2, null);
                y83Var2.a = b93Var3;
                str3 = str;
                y83Var2.b = str3;
                y83Var2.f = 1;
                objD = fw2.d(j, z83Var, y83Var2);
                if (objD != objF) {
                    b93Var = b93Var3;
                    str4 = str3;
                }
            } catch (dw2 e3) {
                e = e3;
                rr3 rr3VarA = hs3.a();
                rr3VarA.e().m = false;
                rr3VarA.a((Throwable) e);
                m83Var = new m83(str3, null, null, "Adapter timed out.", fn.c(3), 78);
                m83Var2 = m83Var;
                b93Var2 = b93Var3;
                ng1Var = b93Var2.m;
                y83Var2.a = b93Var2;
                y83Var2.b = m83Var2;
                y83Var2.c = ng1Var;
                y83Var2.f = 2;
            } catch (Exception e4) {
                e = e4;
                rr3 rr3VarA2 = hs3.a();
                rr3VarA2.e().m = false;
                rr3VarA2.a(e);
                m83Var = new m83(str3, null, null, "Adapter internal error.", fn.c(2), 78);
                m83Var2 = m83Var;
                b93Var2 = b93Var3;
                ng1Var = b93Var2.m;
                y83Var2.a = b93Var2;
                y83Var2.b = m83Var2;
                y83Var2.c = ng1Var;
                y83Var2.f = 2;
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1Var = y83Var2.c;
            m83Var2 = (m83) y83Var2.b;
            b93Var2 = y83Var2.a;
            n32.b(objD);
            try {
                b93Var2.n.add(m83Var2);
                ng1Var.b(null);
                return j03.a;
            } catch (Throwable th) {
                ng1Var.b(null);
                throw th;
            }
        }
        str4 = (String) y83Var2.b;
        b93Var = y83Var2.a;
        try {
            n32.b(objD);
        } catch (Exception e5) {
            e = e5;
            str3 = str4;
            b93Var3 = b93Var;
            rr3 rr3VarA22 = hs3.a();
            rr3VarA22.e().m = false;
            rr3VarA22.a(e);
            m83Var = new m83(str3, null, null, "Adapter internal error.", fn.c(2), 78);
            m83Var2 = m83Var;
            b93Var2 = b93Var3;
            ng1Var = b93Var2.m;
            y83Var2.a = b93Var2;
            y83Var2.b = m83Var2;
            y83Var2.c = ng1Var;
            y83Var2.f = 2;
        } catch (dw2 e6) {
            e = e6;
            str3 = str4;
            b93Var3 = b93Var;
            rr3 rr3VarA3 = hs3.a();
            rr3VarA3.e().m = false;
            rr3VarA3.a((Throwable) e);
            m83Var = new m83(str3, null, null, "Adapter timed out.", fn.c(3), 78);
            m83Var2 = m83Var;
            b93Var2 = b93Var3;
            ng1Var = b93Var2.m;
            y83Var2.a = b93Var2;
            y83Var2.b = m83Var2;
            y83Var2.c = ng1Var;
            y83Var2.f = 2;
        }
        b93Var2 = b93Var;
        m83Var2 = (m83) objD;
        ng1Var = b93Var2.m;
        y83Var2.a = b93Var2;
        y83Var2.b = m83Var2;
        y83Var2.c = ng1Var;
        y83Var2.f = 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(AdSize adSize, j53 j53Var, BaseRequest baseRequest, r10 r10Var) {
        v83 v83Var;
        b93 b93Var;
        b93 b93Var2;
        ng1 ng1Var;
        if (r10Var instanceof v83) {
            v83Var = (v83) r10Var;
            int i = v83Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                v83Var.e = i - Integer.MIN_VALUE;
            } else {
                v83Var = new v83(this, r10Var);
            }
        }
        v83 v83Var2 = v83Var;
        Object obj = v83Var2.c;
        Object objF = xz0.f();
        int i2 = v83Var2.e;
        if (i2 == 0) {
            n32.b(obj);
            defpackage.wx3 wx3Var = o21.f;
            long j = this.l;
            x83 x83Var = new x83(this, baseRequest, j53Var, adSize, null);
            v83Var2.a = this;
            v83Var2.e = 1;
            if (wx3Var.c(j, x83Var, v83Var2) != objF) {
                b93Var = this;
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1Var = v83Var2.b;
            b93Var2 = v83Var2.a;
            n32.b(obj);
            try {
                return b93Var2.n;
            } finally {
                ng1Var.b(null);
            }
        }
        b93Var = v83Var2.a;
        n32.b(obj);
        ng1 ng1Var2 = b93Var.m;
        v83Var2.a = b93Var;
        v83Var2.b = ng1Var2;
        v83Var2.e = 2;
        if (ng1Var2.c(null, v83Var2) != objF) {
            b93Var2 = b93Var;
            ng1Var = ng1Var2;
            return b93Var2.n;
        }
        return objF;
    }
}
