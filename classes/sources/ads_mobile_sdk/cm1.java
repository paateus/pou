package ads_mobile_sdk;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import com.google.android.gms.ads.MediationUtils;
import com.google.android.libraries.ads.mobile.sdk.initialization.AdapterStatus;
import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig;
import com.google.android.libraries.ads.mobile.sdk.initialization.OnAdapterInitializationCompleteListener;
import com.google.common.base.Splitter;
import defpackage.aw3;
import defpackage.d94;
import defpackage.f54;
import defpackage.id4;
import defpackage.ja4;
import defpackage.la4;
import defpackage.ng1;
import defpackage.z94;
import java.io.Closeable;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class cm1 {
    public final defpackage.dx A;
    public final AtomicBoolean B;
    public long C;
    public final Context a;
    public final o20 b;
    public final a20 c;
    public final Set d;
    public final aw3 e;
    public final Set f;
    public final g83 g;
    public final sz h;
    public final hf i;
    public final z94 j;
    public final defpackage.dm3 k;
    public final ex0 l;
    public final d94 m;
    public final aw3 n;
    public final f0 o;
    public final l43 p;
    public final aw3 q;
    public final cb3 r;
    public final ja1 s;
    public final aw3 t;
    public final pn u;
    public final defpackage.kj3 v;
    public final aw3 w;
    public final ng1 x;
    public kl1 y;
    public final defpackage.dx z;

    public cm1(Context context, o20 o20Var, a20 a20Var, Set set, aw3 aw3Var, Set set2, g83 g83Var, sz szVar, hf hfVar, z94 z94Var, defpackage.dm3 dm3Var, ex0 ex0Var, d94 d94Var, aw3 aw3Var2, f0 f0Var, l43 l43Var, aw3 aw3Var3, cb3 cb3Var, ja1 ja1Var, aw3 aw3Var4, pn pnVar, defpackage.vl3 vl3Var, aw3 aw3Var5) {
        context.getClass();
        o20Var.getClass();
        a20Var.getClass();
        set.getClass();
        aw3Var.getClass();
        set2.getClass();
        g83Var.getClass();
        szVar.getClass();
        hfVar.getClass();
        z94Var.getClass();
        dm3Var.getClass();
        ex0Var.getClass();
        d94Var.getClass();
        aw3Var2.getClass();
        f0Var.getClass();
        l43Var.getClass();
        aw3Var3.getClass();
        cb3Var.getClass();
        ja1Var.getClass();
        aw3Var4.getClass();
        pnVar.getClass();
        vl3Var.getClass();
        aw3Var5.getClass();
        this.a = context;
        this.b = o20Var;
        this.c = a20Var;
        this.d = set;
        this.e = aw3Var;
        this.f = set2;
        this.g = g83Var;
        this.h = szVar;
        this.i = hfVar;
        this.j = z94Var;
        this.k = dm3Var;
        this.l = ex0Var;
        this.m = d94Var;
        this.n = aw3Var2;
        this.o = f0Var;
        this.p = l43Var;
        this.q = aw3Var3;
        this.r = cb3Var;
        this.s = ja1Var;
        this.t = aw3Var4;
        this.u = pnVar;
        this.v = vl3Var;
        this.w = aw3Var5;
        this.x = tg1.b(false, 1, (Object) null);
        this.y = kl1.a;
        this.z = j21.b((b21) null, 1, (Object) null);
        this.A = j21.b((b21) null, 1, (Object) null);
        this.B = new AtomicBoolean(false);
        this.C = s80.b.c();
    }

    /* JADX WARN: Code restructure failed: missing block: B:123:0x030d, code lost:
    
        if (r0.a(r8, (r10) r4) != r5) goto L125;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02df A[LOOP:0: B:119:0x02d9->B:121:0x02df, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x008e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0290  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r10 r10Var) {
        ol1 ol1Var;
        Iterator it;
        boolean z;
        cm1 cm1Var;
        List list;
        Bundle bundleD;
        Bundle bundleD2;
        Iterable iterable;
        Iterator it2;
        cm1 cm1Var2;
        boolean z2;
        Iterable iterable2;
        Iterator it3;
        cm1 cm1Var3 = this;
        if (r10Var instanceof ol1) {
            ol1Var = (ol1) r10Var;
            int i = ol1Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ol1Var.e = i - Integer.MIN_VALUE;
            } else {
                ol1Var = new ol1(cm1Var3, r10Var);
            }
        }
        Object objA = ol1Var.c;
        Object objF = xz0.f();
        switch (ol1Var.e) {
            case 0:
                n32.b(objA);
                it = ((Set) cm1Var3.e.get()).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        defpackage.ex3 ex3Var = (defpackage.ex3) it.next();
                        ol1Var.a = cm1Var3;
                        ol1Var.b = it;
                        ol1Var.e = 1;
                        if (ex3Var.a() == objF) {
                        }
                    } else if (cm1Var3.B.compareAndSet(false, true)) {
                        ol1Var.a = cm1Var3;
                        ol1Var.b = null;
                        ol1Var.e = 3;
                        if (cm1Var3.b(ol1Var) != objF) {
                        }
                    } else {
                        defpackage.dx dxVar = cm1Var3.A;
                        ol1Var.a = cm1Var3;
                        ol1Var.b = null;
                        ol1Var.e = 2;
                        if (dxVar.h0(ol1Var) != objF) {
                        }
                    }
                }
                return objF;
            case 1:
                Iterator it4 = (Iterator) ol1Var.b;
                cm1 cm1Var4 = ol1Var.a;
                n32.b(objA);
                it = it4;
                cm1Var3 = cm1Var4;
                while (true) {
                    if (!it.hasNext()) {
                    }
                }
                return objF;
            case 2:
            case 3:
                cm1Var3 = ol1Var.a;
                n32.b(objA);
                sz szVar = cm1Var3.h;
                ex0 ex0Var = cm1Var3.l;
                szVar.getClass();
                ex0Var.getClass();
                InitializationConfig initializationConfigA = szVar.a.a();
                int iIntValue = (initializationConfigA == null || (bundleD2 = initializationConfigA.d()) == null) ? 0 : bundleD2.getInt("background_worker_threads", 0);
                InitializationConfig initializationConfigA2 = szVar.a.a();
                int iIntValue2 = (initializationConfigA2 == null || (bundleD = initializationConfigA2.d()) == null) ? 0 : bundleD.getInt("loader_worker_threads", 0);
                ex0Var.getClass();
                Boolean bool = Boolean.TRUE;
                ir irVar = yr.b;
                z = false;
                if (!((Boolean) ex0Var.a("gad:enable_custom_thread_pool_configuration", bool, irVar)).booleanValue() || iIntValue <= 0) {
                    iIntValue = ((Number) ex0Var.a("gad:min_background_worker_threads", 10, yr.f)).intValue();
                }
                if (!((Boolean) ex0Var.a("gad:enable_custom_thread_pool_configuration", bool, irVar)).booleanValue() || iIntValue2 <= 0) {
                    iIntValue2 = ((Number) ex0Var.a("gad:min_loader_worker_threads", 5, yr.f)).intValue();
                }
                AbstractExecutorService abstractExecutorService = szVar.e.a;
                ThreadPoolExecutor threadPoolExecutor = abstractExecutorService instanceof ThreadPoolExecutor ? (ThreadPoolExecutor) abstractExecutorService : null;
                if (threadPoolExecutor != null) {
                    int iMax = Math.max(2, Math.min(iIntValue2, Runtime.getRuntime().availableProcessors()));
                    int i2 = sz.k;
                    f54.b(threadPoolExecutor, iMax, ex0Var);
                }
                AbstractExecutorService abstractExecutorService2 = szVar.b.a;
                ThreadPoolExecutor threadPoolExecutor2 = abstractExecutorService2 instanceof ThreadPoolExecutor ? (ThreadPoolExecutor) abstractExecutorService2 : null;
                if (threadPoolExecutor2 != null) {
                    int iMax2 = Math.max(2, Math.min(iIntValue, Runtime.getRuntime().availableProcessors()));
                    int i3 = sz.k;
                    f54.b(threadPoolExecutor2, iMax2, ex0Var);
                }
                AbstractExecutorService abstractExecutorService3 = szVar.g.a;
                ThreadPoolExecutor threadPoolExecutor3 = abstractExecutorService3 instanceof ThreadPoolExecutor ? (ThreadPoolExecutor) abstractExecutorService3 : null;
                if (threadPoolExecutor3 != null) {
                    nr nrVar = yr.f;
                    int iMax3 = Math.max(2, Math.min(((Number) ex0Var.a("gad:min_background_worker_threads", 10, nrVar)).intValue(), Runtime.getRuntime().availableProcessors()));
                    int i4 = sz.k;
                    f54.b(threadPoolExecutor3, iMax3, ex0Var);
                    szVar.g.b.b = Integer.valueOf(((Number) ex0Var.a("gads:webview_initialization_thread_priority_offset", 0, nrVar)).intValue());
                }
                Set set = cm1Var3.d;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : set) {
                    if (((oc1) obj).b) {
                        arrayList.add(obj);
                    } else {
                        arrayList2.add(obj);
                    }
                }
                defpackage.lo1 lo1Var = new defpackage.lo1(arrayList, arrayList2);
                List list2 = (List) lo1Var.a();
                List list3 = (List) lo1Var.b();
                ArrayList arrayList3 = new ArrayList(uv.w(list2, 10));
                Iterator it5 = list2.iterator();
                while (it5.hasNext()) {
                    arrayList3.add(zn.b(cm1Var3.b, (a20) null, (s20) null, new rl1((oc1) it5.next(), null), 3, (Object) null));
                }
                ArrayList arrayList4 = new ArrayList(uv.w(list3, 10));
                Iterator it6 = list3.iterator();
                while (it6.hasNext()) {
                    arrayList4.add(zn.b(cm1Var3.b, (a20) null, (s20) null, new ql1((oc1) it6.next(), null), 3, (Object) null));
                }
                ol1Var.a = cm1Var3;
                ol1Var.b = arrayList4;
                ol1Var.e = 4;
                objA = xj.a(arrayList3, ol1Var);
                if (objA != objF) {
                    cm1Var = cm1Var3;
                    list = arrayList4;
                    iterable = (Iterable) objA;
                    if ((iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                        it2 = iterable.iterator();
                        while (it2.hasNext()) {
                            if (((ja4) it2.next()) instanceof i01) {
                                cm1Var2 = cm1Var;
                                z2 = z;
                                for (defpackage.lp3 lp3Var : cm1Var2.f) {
                                    o20 o20Var = cm1Var2.b;
                                    pl1 pl1Var = new pl1(lp3Var, null);
                                    sb0 sb0Var = sb0.a;
                                    o20Var.getClass();
                                    sb0Var.getClass();
                                    zn.d(o20Var, sb0Var, (s20) null, new ws3(pl1Var, null), 2, (Object) null);
                                }
                                ol1Var.a = null;
                                ol1Var.b = null;
                                ol1Var.e = 6;
                                break;
                            }
                        }
                    }
                    ol1Var.a = cm1Var;
                    ol1Var.b = null;
                    ol1Var.e = 5;
                    objA = xj.a(list, ol1Var);
                    if (objA != objF) {
                        cm1Var2 = cm1Var;
                        iterable2 = (Iterable) objA;
                        if ((iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                            it3 = iterable2.iterator();
                            while (it3.hasNext()) {
                                if (((ja4) it3.next()) instanceof i01) {
                                    cm1Var = cm1Var2;
                                    cm1Var2 = cm1Var;
                                    z2 = z;
                                    while (r1.hasNext()) {
                                    }
                                    ol1Var.a = null;
                                    ol1Var.b = null;
                                    ol1Var.e = 6;
                                }
                            }
                        }
                        z2 = true;
                        while (r1.hasNext()) {
                        }
                        ol1Var.a = null;
                        ol1Var.b = null;
                        ol1Var.e = 6;
                    }
                }
                return objF;
            case 4:
                list = (List) ol1Var.b;
                cm1Var = ol1Var.a;
                n32.b(objA);
                z = false;
                iterable = (Iterable) objA;
                if (iterable instanceof Collection) {
                    break;
                }
                it2 = iterable.iterator();
                while (it2.hasNext()) {
                }
                ol1Var.a = cm1Var;
                ol1Var.b = null;
                ol1Var.e = 5;
                objA = xj.a(list, ol1Var);
                if (objA != objF) {
                }
                return objF;
            case 5:
                cm1Var2 = ol1Var.a;
                n32.b(objA);
                z = false;
                iterable2 = (Iterable) objA;
                if (iterable2 instanceof Collection) {
                    break;
                }
                it3 = iterable2.iterator();
                while (it3.hasNext()) {
                }
                z2 = true;
                while (r1.hasNext()) {
                }
                ol1Var.a = null;
                ol1Var.b = null;
                ol1Var.e = 6;
                break;
            case 6:
                n32.b(objA);
                return j03.a;
            default:
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e4, code lost:
    
        if (ads_mobile_sdk.pn.a(r0, false, (r10) r2) == r3) goto L77;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0181 A[Catch: all -> 0x018d, TryCatch #6 {all -> 0x018d, blocks: (B:99:0x017a, B:101:0x0181, B:103:0x0185, B:105:0x0189, B:108:0x0190, B:110:0x0194, B:112:0x0198, B:114:0x019c, B:115:0x019d, B:116:0x01a2, B:117:0x01a3, B:118:0x01aa, B:119:0x01ab, B:120:0x01b2, B:121:0x01b3), top: B:141:0x017a, outer: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01b3 A[Catch: all -> 0x018d, TRY_LEAVE, TryCatch #6 {all -> 0x018d, blocks: (B:99:0x017a, B:101:0x0181, B:103:0x0185, B:105:0x0189, B:108:0x0190, B:110:0x0194, B:112:0x0198, B:114:0x019c, B:115:0x019d, B:116:0x01a2, B:117:0x01a3, B:118:0x01aa, B:119:0x01ab, B:120:0x01b2, B:121:0x01b3), top: B:141:0x017a, outer: #13 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x00cb A[EXC_TOP_SPLITTER, PHI: r1 r4 r10
      0x00cb: PHI (r1v4 ads_mobile_sdk.cm1) = (r1v1 ads_mobile_sdk.cm1), (r1v27 ads_mobile_sdk.cm1) binds: [B:50:0x00c7, B:34:0x0074] A[DONT_GENERATE, DONT_INLINE]
      0x00cb: PHI (r4v4 ads_mobile_sdk.rr3) = (r4v3 ads_mobile_sdk.rr3), (r4v20 ads_mobile_sdk.rr3) binds: [B:50:0x00c7, B:34:0x0074] A[DONT_GENERATE, DONT_INLINE]
      0x00cb: PHI (r10v3 ads_mobile_sdk.rr3) = (r10v2 ads_mobile_sdk.rr3), (r10v6 ads_mobile_sdk.rr3) binds: [B:50:0x00c7, B:34:0x0074] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d3 A[Catch: all -> 0x00e7, TRY_LEAVE, TryCatch #3 {all -> 0x00e7, blocks: (B:52:0x00cb, B:54:0x00d3), top: B:135:0x00cb }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x014e A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #1 {all -> 0x0042, blocks: (B:16:0x003d, B:79:0x0148, B:81:0x014e), top: B:131:0x003d }] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v20, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v22, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v25, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v28, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v29, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v30, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.io.Closeable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(r10 r10Var) throws Throwable {
        sl1 sl1Var;
        rr3 rr3VarA;
        rr3 rr3Var;
        rr3 rr3Var2;
        cm1 cm1Var;
        rr3 rr3Var3;
        cm1 cm1Var2;
        rr3 rr3Var4;
        ?? r1;
        rr3 rr3Var5;
        defpackage.dm3 dm3Var;
        ?? r12;
        cm1 cm1Var3;
        ?? r13;
        ja4 ja4Var;
        cm1 cm1Var4 = this;
        if (r10Var instanceof sl1) {
            sl1Var = (sl1) r10Var;
            int i = sl1Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                sl1Var.f = i - Integer.MIN_VALUE;
            } else {
                sl1Var = new sl1(cm1Var4, r10Var);
            }
        }
        Object objT = sl1Var.d;
        Object objF = xz0.f();
        int i2 = sl1Var.f;
        if (i2 != 0) {
            if (i2 == 1) {
                ?? r14 = sl1Var.c;
                rr3 rr3Var6 = sl1Var.b;
                cm1 cm1Var5 = sl1Var.a;
                try {
                    n32.b(objT);
                    rr3VarA = r14;
                    cm1Var4 = cm1Var5;
                    rr3Var2 = rr3Var6;
                } catch (Throwable th) {
                    th = th;
                    rr3Var = rr3Var6;
                    rr3VarA = r14;
                    cm1Var4 = cm1Var5;
                }
                try {
                    sl1Var.a = cm1Var4;
                    sl1Var.b = rr3Var2;
                    sl1Var.c = rr3VarA;
                    try {
                        sl1Var.f = 2;
                        if (cm1Var4.c(sl1Var) != objF) {
                            if (cm1Var4.l.O()) {
                            }
                            cm1Var = cm1Var4;
                            r1 = rr3VarA;
                            rr3Var5 = rr3Var2;
                            o20 o20Var = cm1Var.b;
                            tl1 tl1Var = new tl1(cm1Var, null);
                            sb0 sb0Var = sb0.a;
                            o20Var.getClass();
                            sb0Var.getClass();
                            zn.d(o20Var, sb0Var, (s20) null, new ws3(tl1Var, null), 2, (Object) null);
                            MediationUtils mediationUtils = MediationUtils.INSTANCE;
                            ex0 ex0Var = cm1Var.l;
                            mediationUtils.getClass();
                            MediationUtils.a(ex0Var);
                            dm3Var = cm1Var.k;
                            sl1Var.a = cm1Var;
                            sl1Var.b = rr3Var5;
                            sl1Var.c = r1;
                            sl1Var.f = 4;
                            if (dm3Var.a(sl1Var) != objF) {
                            }
                        }
                        return objF;
                    } catch (Throwable th2) {
                        th = th2;
                        cm1Var2 = cm1Var4;
                        rr3Var4 = rr3VarA;
                        rr3Var = rr3Var2;
                        rr3VarA = rr3Var4;
                        cm1Var4 = cm1Var2;
                        rr3Var.b(th);
                        if (th instanceof la4) {
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    cm1Var = cm1Var4;
                    rr3Var3 = rr3VarA;
                    rr3Var = rr3Var2;
                    rr3VarA = rr3Var3;
                    cm1Var4 = cm1Var;
                    rr3Var.b(th);
                    if (th instanceof la4) {
                    }
                }
            } else if (i2 == 2) {
                ?? r15 = sl1Var.c;
                rr3 rr3Var7 = sl1Var.b;
                cm1 cm1Var6 = sl1Var.a;
                try {
                    n32.b(objT);
                    rr3Var2 = rr3Var7;
                    rr3VarA = r15;
                    cm1Var4 = cm1Var6;
                    try {
                        if (cm1Var4.l.O()) {
                            pn pnVar = cm1Var4.u;
                            sl1Var.a = cm1Var4;
                            sl1Var.b = rr3Var2;
                            sl1Var.c = rr3VarA;
                            sl1Var.f = 3;
                            pnVar.getClass();
                        }
                        cm1Var = cm1Var4;
                        r1 = rr3VarA;
                        rr3Var5 = rr3Var2;
                        o20 o20Var2 = cm1Var.b;
                        tl1 tl1Var2 = new tl1(cm1Var, null);
                        sb0 sb0Var2 = sb0.a;
                        o20Var2.getClass();
                        sb0Var2.getClass();
                        zn.d(o20Var2, sb0Var2, (s20) null, new ws3(tl1Var2, null), 2, (Object) null);
                        MediationUtils mediationUtils2 = MediationUtils.INSTANCE;
                        ex0 ex0Var2 = cm1Var.l;
                        mediationUtils2.getClass();
                        MediationUtils.a(ex0Var2);
                        dm3Var = cm1Var.k;
                        sl1Var.a = cm1Var;
                        sl1Var.b = rr3Var5;
                        sl1Var.c = r1;
                        sl1Var.f = 4;
                        if (dm3Var.a(sl1Var) != objF) {
                        }
                        return objF;
                    } catch (Throwable th4) {
                        th = th4;
                        rr3Var = rr3Var2;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    rr3Var = rr3Var7;
                    rr3VarA = r15;
                    cm1Var4 = cm1Var6;
                }
            } else if (i2 == 3) {
                r1 = sl1Var.c;
                rr3Var5 = sl1Var.b;
                cm1Var = sl1Var.a;
                try {
                    n32.b(objT);
                    r1 = r1;
                    try {
                        o20 o20Var22 = cm1Var.b;
                        tl1 tl1Var22 = new tl1(cm1Var, null);
                        sb0 sb0Var22 = sb0.a;
                        o20Var22.getClass();
                        sb0Var22.getClass();
                        zn.d(o20Var22, sb0Var22, (s20) null, new ws3(tl1Var22, null), 2, (Object) null);
                        MediationUtils mediationUtils22 = MediationUtils.INSTANCE;
                        ex0 ex0Var22 = cm1Var.l;
                        mediationUtils22.getClass();
                        MediationUtils.a(ex0Var22);
                        dm3Var = cm1Var.k;
                        sl1Var.a = cm1Var;
                        sl1Var.b = rr3Var5;
                        sl1Var.c = r1;
                        sl1Var.f = 4;
                        if (dm3Var.a(sl1Var) != objF) {
                            cm1Var2 = cm1Var;
                            r12 = r1;
                            ((as3) cm1Var2.j).a(cm1Var2.b);
                            sj sjVar = (sj) cm1Var2.w.get();
                            sl1Var.a = cm1Var2;
                            sl1Var.b = rr3Var5;
                            sl1Var.c = r12;
                            sl1Var.f = 5;
                            objT = sjVar.t(sl1Var);
                            if (objT != objF) {
                            }
                        }
                        return objF;
                    } catch (Throwable th6) {
                        th = th6;
                        rr3Var = rr3Var5;
                        cm1Var2 = cm1Var;
                        rr3Var4 = r1;
                        rr3VarA = rr3Var4;
                        cm1Var4 = cm1Var2;
                        rr3Var.b(th);
                        if (th instanceof la4) {
                        }
                    }
                } catch (Throwable th7) {
                    th = th7;
                    rr3Var = rr3Var5;
                    rr3Var3 = r1;
                    rr3VarA = rr3Var3;
                    cm1Var4 = cm1Var;
                    rr3Var.b(th);
                    if (th instanceof la4) {
                    }
                }
            } else if (i2 == 4) {
                r12 = sl1Var.c;
                rr3Var5 = sl1Var.b;
                cm1Var2 = sl1Var.a;
                try {
                    n32.b(objT);
                    r12 = r12;
                    try {
                        ((as3) cm1Var2.j).a(cm1Var2.b);
                        sj sjVar2 = (sj) cm1Var2.w.get();
                        sl1Var.a = cm1Var2;
                        sl1Var.b = rr3Var5;
                        sl1Var.c = r12;
                        sl1Var.f = 5;
                        objT = sjVar2.t(sl1Var);
                        if (objT != objF) {
                            rr3Var = rr3Var5;
                            cm1Var3 = cm1Var2;
                            r13 = r12;
                            ja4Var = (ja4) objT;
                            if (ja4Var instanceof i01) {
                            }
                            fu.a((Closeable) r13, (Throwable) null);
                            cm1Var3.A.a();
                            return j03.a;
                        }
                        return objF;
                    } catch (Throwable th8) {
                        th = th8;
                        rr3Var = rr3Var5;
                        cm1Var = cm1Var2;
                        rr3Var3 = r12;
                        rr3VarA = rr3Var3;
                        cm1Var4 = cm1Var;
                        rr3Var.b(th);
                        if (th instanceof la4) {
                        }
                    }
                } catch (Throwable th9) {
                    th = th9;
                    rr3Var = rr3Var5;
                    rr3Var4 = r12;
                    rr3VarA = rr3Var4;
                    cm1Var4 = cm1Var2;
                    rr3Var.b(th);
                    if (th instanceof la4) {
                    }
                }
            } else {
                if (i2 != 5) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                r13 = sl1Var.c;
                rr3Var = sl1Var.b;
                cm1Var3 = sl1Var.a;
                try {
                    n32.b(objT);
                    r13 = r13;
                    ja4Var = (ja4) objT;
                    if (ja4Var instanceof i01) {
                        xs3.a((i01) ja4Var, false);
                    }
                    try {
                        fu.a((Closeable) r13, (Throwable) null);
                        cm1Var3.A.a();
                        return j03.a;
                    } catch (Throwable th10) {
                        th = th10;
                        cm1Var4 = cm1Var3;
                        cm1Var4.A.a();
                        throw th;
                    }
                } catch (Throwable th11) {
                    th = th11;
                    rr3VarA = r13;
                    cm1Var4 = cm1Var3;
                }
            }
            try {
                rr3Var.b(th);
                if (th instanceof la4) {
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
            }
        } else {
            n32.b(objT);
            try {
                rr3VarA = hs3.a(s11.CUI_NAME_SDKINIT_LOAD_FLAGS, tv.l(), true);
                try {
                    ex0 ex0Var3 = cm1Var4.l;
                    a20 a20Var = cm1Var4.c;
                    o20 o20Var3 = cm1Var4.b;
                    sl1Var.a = cm1Var4;
                    sl1Var.b = rr3VarA;
                    sl1Var.c = rr3VarA;
                    sl1Var.f = 1;
                    ex0Var3.getClass();
                    if (ex0.a(ex0Var3, a20Var, o20Var3, sl1Var) != objF) {
                        rr3Var2 = rr3VarA;
                        sl1Var.a = cm1Var4;
                        sl1Var.b = rr3Var2;
                        sl1Var.c = rr3VarA;
                        sl1Var.f = 2;
                        if (cm1Var4.c(sl1Var) != objF) {
                        }
                    }
                    return objF;
                } catch (Throwable th12) {
                    th = th12;
                    rr3Var = rr3VarA;
                }
            } catch (Throwable th13) {
                th = th13;
                cm1Var4.A.a();
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0080, code lost:
    
        if (ads_mobile_sdk.pn.a(r6, false, (r10) r0) == r1) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(r10 r10Var) {
        zl1 zl1Var;
        if (r10Var instanceof zl1) {
            zl1Var = (zl1) r10Var;
            int i = zl1Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                zl1Var.d = i - Integer.MIN_VALUE;
            } else {
                zl1Var = new zl1(this, r10Var);
            }
        }
        Object objC = zl1Var.b;
        Object objF = xz0.f();
        int i2 = zl1Var.d;
        if (i2 == 0) {
            n32.b(objC);
            pn pnVar = this.u;
            zl1Var.a = this;
            zl1Var.d = 1;
            pnVar.getClass();
            objC = pn.c(pnVar, zl1Var);
            if (objC != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(objC);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        this = zl1Var.a;
        n32.b(objC);
        if (((Boolean) objC).booleanValue()) {
            ((mk3) this.v.get()).b = false;
            ((rp0) ((defpackage.au3) this.t.get())).b = false;
        }
        if (!this.l.O()) {
            return j03.a;
        }
        pn pnVar2 = this.u;
        zl1Var.a = null;
        zl1Var.d = 2;
        pnVar2.getClass();
    }

    /* JADX WARN: Code restructure failed: missing block: B:130:0x022e, code lost:
    
        if (r0.h0(r2) == r3) goto L131;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01e5 A[Catch: all -> 0x01f1, TryCatch #1 {all -> 0x01f1, blocks: (B:102:0x01de, B:104:0x01e5, B:106:0x01e9, B:108:0x01ed, B:111:0x01f4, B:113:0x01f8, B:115:0x01fc, B:117:0x0200, B:118:0x0201, B:119:0x0206, B:120:0x0207, B:121:0x020e, B:122:0x020f, B:123:0x0216, B:124:0x0217), top: B:138:0x01de }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0217 A[Catch: all -> 0x01f1, TRY_LEAVE, TryCatch #1 {all -> 0x01f1, blocks: (B:102:0x01de, B:104:0x01e5, B:106:0x01e9, B:108:0x01ed, B:111:0x01f4, B:113:0x01f8, B:115:0x01fc, B:117:0x0200, B:118:0x0201, B:119:0x0206, B:120:0x0207, B:121:0x020e, B:122:0x020f, B:123:0x0216, B:124:0x0217), top: B:138:0x01de }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x017e A[Catch: all -> 0x018a, TryCatch #7 {all -> 0x018a, blocks: (B:63:0x0177, B:65:0x017e, B:67:0x0182, B:69:0x0186, B:72:0x018d, B:74:0x0191, B:76:0x0195, B:78:0x0199, B:79:0x019a, B:80:0x019f, B:81:0x01a0, B:82:0x01a7, B:83:0x01a8, B:84:0x01af, B:85:0x01b0), top: B:149:0x0177 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b0 A[Catch: all -> 0x018a, TRY_LEAVE, TryCatch #7 {all -> 0x018a, blocks: (B:63:0x0177, B:65:0x017e, B:67:0x0182, B:69:0x0186, B:72:0x018d, B:74:0x0191, B:76:0x0195, B:78:0x0199, B:79:0x019a, B:80:0x019f, B:81:0x01a0, B:82:0x01a7, B:83:0x01a8, B:84:0x01af, B:85:0x01b0), top: B:149:0x0177 }] */
    /* JADX WARN: Type inference failed for: r2v16, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1, types: [ng1] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v4, types: [ng1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(OnAdapterInitializationCompleteListener onAdapterInitializationCompleteListener, r10 r10Var) {
        ml1 ml1Var;
        a12 a12Var;
        OnAdapterInitializationCompleteListener onAdapterInitializationCompleteListener2;
        ng1 ng1Var;
        OnAdapterInitializationCompleteListener onAdapterInitializationCompleteListener3;
        cm1 cm1Var;
        a12 a12Var2;
        rr3 rr3VarA;
        Closeable closeable;
        rr3 rr3Var;
        tu2 tu2VarA;
        Closeable closeable2;
        ng1 ng1Var2;
        ?? r2;
        cm1 cm1Var2 = this;
        if (r10Var instanceof ml1) {
            ml1Var = (ml1) r10Var;
            int i = ml1Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                ml1Var.g = i - Integer.MIN_VALUE;
            } else {
                ml1Var = new ml1(cm1Var2, r10Var);
            }
        }
        Object obj = ml1Var.e;
        Object objF = xz0.f();
        ?? r4 = ml1Var.g;
        try {
            if (r4 == 0) {
                n32.b(obj);
                a12Var = new a12();
                ng1 ng1Var3 = cm1Var2.x;
                ml1Var.a = cm1Var2;
                onAdapterInitializationCompleteListener2 = onAdapterInitializationCompleteListener;
                ml1Var.b = onAdapterInitializationCompleteListener2;
                ml1Var.c = a12Var;
                ml1Var.d = ng1Var3;
                ml1Var.g = 1;
                Object objC = ng1Var3.c(null, ml1Var);
                ng1Var = ng1Var3;
                if (objC != objF) {
                }
                return objF;
            }
            if (r4 == 1) {
                ng1 ng1Var4 = ml1Var.d;
                a12 a12Var3 = ml1Var.c;
                onAdapterInitializationCompleteListener2 = (OnAdapterInitializationCompleteListener) ml1Var.b;
                cm1 cm1Var3 = (cm1) ml1Var.a;
                n32.b(obj);
                a12Var = a12Var3;
                ng1Var = ng1Var4;
                cm1Var2 = cm1Var3;
            } else {
                if (r4 == 2) {
                    ng1 ng1Var5 = ml1Var.d;
                    a12Var2 = ml1Var.c;
                    onAdapterInitializationCompleteListener3 = (OnAdapterInitializationCompleteListener) ml1Var.b;
                    cm1Var = (cm1) ml1Var.a;
                    n32.b(obj);
                    ng1Var2 = ng1Var5;
                    a aVar = s80.b;
                    cm1Var.m.getClass();
                    cm1Var.C = u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d);
                    cm1Var.m.getClass();
                    id4.a = System.currentTimeMillis();
                    cm1Var.y = kl1.b;
                    a12Var = a12Var2;
                    cm1Var2 = cm1Var;
                    onAdapterInitializationCompleteListener2 = onAdapterInitializationCompleteListener3;
                    r4 = ng1Var2;
                    j03 j03Var = j03.a;
                    r4.b(null);
                    o20 o20Var = cm1Var2.b;
                    nl1 nl1Var = new nl1(cm1Var2, onAdapterInitializationCompleteListener2, null);
                    sb0 sb0Var = sb0.a;
                    o20Var.getClass();
                    sb0Var.getClass();
                    zn.d(o20Var, sb0Var, (s20) null, new ws3(nl1Var, null), 2, (Object) null);
                    if (a12Var.a) {
                        g83 g83Var = cm1Var2.g;
                        s11 s11Var = s11.CUI_NAME_SDKINIT;
                        List listL = tv.l();
                        ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
                        if (hs3.b().a == null) {
                            tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                            try {
                                ml1Var.a = tu2VarA;
                                ml1Var.b = tu2VarA;
                                ml1Var.c = null;
                                ml1Var.d = null;
                                ml1Var.g = 3;
                                if (cm1Var2.a((r10) ml1Var) != objF) {
                                    tu2 tu2Var = tu2VarA;
                                    closeable2 = tu2Var;
                                    r2 = tu2Var;
                                    j03 j03Var2 = j03.a;
                                    fu.a(closeable2, (Throwable) null);
                                    return j03.a;
                                }
                            } catch (Throwable th) {
                                th = th;
                                closeable2 = tu2VarA;
                                tu2VarA.b(th);
                                if (th instanceof la4) {
                                }
                            }
                        } else {
                            rr3VarA = hs3.a(s11Var, tv.l(), true);
                            try {
                                ml1Var.a = rr3VarA;
                                ml1Var.b = rr3VarA;
                                ml1Var.c = null;
                                ml1Var.d = null;
                                ml1Var.g = 4;
                                if (cm1Var2.a((r10) ml1Var) != objF) {
                                    rr3Var = rr3VarA;
                                    closeable = rr3Var;
                                    j03 j03Var3 = j03.a;
                                    fu.a(closeable, (Throwable) null);
                                    return j03.a;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                closeable = rr3VarA;
                                rr3VarA.b(th);
                                if (th instanceof la4) {
                                }
                            }
                        }
                    } else {
                        defpackage.dx dxVar = cm1Var2.z;
                        ml1Var.a = null;
                        ml1Var.b = null;
                        ml1Var.c = null;
                        ml1Var.d = null;
                        ml1Var.g = 5;
                    }
                    return objF;
                }
                if (r4 != 3) {
                    if (r4 != 4) {
                        if (r4 == 5) {
                            n32.b(obj);
                            return j03.a;
                        }
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    closeable = (Closeable) ml1Var.b;
                    rr3Var = (rr3) ml1Var.a;
                    try {
                        n32.b(obj);
                        j03 j03Var32 = j03.a;
                        fu.a(closeable, (Throwable) null);
                        return j03.a;
                    } catch (Throwable th3) {
                        th = th3;
                        rr3VarA = rr3Var;
                        try {
                            rr3VarA.b(th);
                            if (th instanceof la4) {
                                if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                    rr3VarA.a(th);
                                }
                                if (!(th instanceof dw2)) {
                                    if (!(th instanceof CancellationException)) {
                                        if (th instanceof w01) {
                                            throw th;
                                        }
                                        throw new b01(th);
                                    }
                                    throw new wz0(th);
                                }
                                throw new i21((dw2) th);
                            }
                            throw th;
                        } finally {
                            try {
                                throw th;
                            } finally {
                            }
                        }
                    }
                }
                closeable2 = (Closeable) ml1Var.b;
                r2 = (rr3) ml1Var.a;
                try {
                    n32.b(obj);
                    r2 = r2;
                    j03 j03Var22 = j03.a;
                    fu.a(closeable2, (Throwable) null);
                    return j03.a;
                } catch (Throwable th4) {
                    th = th4;
                    tu2VarA = r2;
                    try {
                        tu2VarA.b(th);
                        if (th instanceof la4) {
                            if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                tu2VarA.a(th);
                            }
                            if (!(th instanceof dw2)) {
                                if (!(th instanceof CancellationException)) {
                                    if (th instanceof w01) {
                                        throw th;
                                    }
                                    throw new b01(th);
                                }
                                throw new wz0(th);
                            }
                            throw new i21((dw2) th);
                        }
                        throw th;
                    } finally {
                    }
                }
            }
            kl1 kl1Var = cm1Var2.y;
            if (kl1Var != kl1.b && kl1Var != kl1.c) {
                a12Var.a = true;
                hf hfVar = cm1Var2.i;
                List list = hf.A;
                ke keVarB = defpackage.vw3.b(AdapterStatus.InitializationState.c, "The Google Mobile Ads SDK is still initializing.", 4);
                ml1Var.a = cm1Var2;
                ml1Var.b = onAdapterInitializationCompleteListener2;
                ml1Var.c = a12Var;
                ml1Var.d = ng1Var;
                ml1Var.g = 2;
                hfVar.getClass();
                if (hf.a(hfVar, keVarB, (r10) ml1Var) == objF) {
                    return objF;
                }
                onAdapterInitializationCompleteListener3 = onAdapterInitializationCompleteListener2;
                cm1Var = cm1Var2;
                a12Var2 = a12Var;
                ng1Var2 = ng1Var;
                a aVar2 = s80.b;
                cm1Var.m.getClass();
                cm1Var.C = u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d);
                cm1Var.m.getClass();
                id4.a = System.currentTimeMillis();
                cm1Var.y = kl1.b;
                a12Var = a12Var2;
                cm1Var2 = cm1Var;
                onAdapterInitializationCompleteListener2 = onAdapterInitializationCompleteListener3;
                r4 = ng1Var2;
                j03 j03Var4 = j03.a;
                r4.b(null);
                o20 o20Var2 = cm1Var2.b;
                nl1 nl1Var2 = new nl1(cm1Var2, onAdapterInitializationCompleteListener2, null);
                sb0 sb0Var2 = sb0.a;
                o20Var2.getClass();
                sb0Var2.getClass();
                zn.d(o20Var2, sb0Var2, (s20) null, new ws3(nl1Var2, null), 2, (Object) null);
                if (a12Var.a) {
                }
                return objF;
            }
            f01.c("MobileAds.initialize was called already, any different settings will be ignored.", null);
            r4 = ng1Var;
            j03 j03Var42 = j03.a;
            r4.b(null);
            o20 o20Var22 = cm1Var2.b;
            nl1 nl1Var22 = new nl1(cm1Var2, onAdapterInitializationCompleteListener2, null);
            sb0 sb0Var22 = sb0.a;
            o20Var22.getClass();
            sb0Var22.getClass();
            zn.d(o20Var22, sb0Var22, (s20) null, new ws3(nl1Var22, null), 2, (Object) null);
            if (a12Var.a) {
            }
            return objF;
        } catch (Throwable th5) {
            r4.b(null);
            throw th5;
        }
    }

    public final void a(boolean z) {
        if (this.B.compareAndSet(false, true)) {
            o20 o20Var = this.b;
            ll1 ll1Var = new ll1(this, z, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(ll1Var, null), 2, (Object) null);
        }
    }

    public final void a() throws NoSuchAlgorithmException {
        if (this.p.a().j(this.a)) {
            f01.a("This RequestConfiguration is configured as a test device.", null, null, 6);
            return;
        }
        Splitter splitter = f01.a;
        defpackage.wx3 wx3Var = o21.f;
        f01.a("Use RequestConfiguration.Builder().setTestDeviceIds(Arrays.asList(\"" + defpackage.wx3.d(this.a) + "\")) to get test ads on this device.", null, null, 6);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(boolean z, r10 r10Var) throws Throwable {
        vl1 vl1Var;
        ng1 ng1Var;
        Throwable th;
        ng1 ng1Var2;
        ke keVarA;
        cm1 cm1Var;
        if (r10Var instanceof vl1) {
            vl1Var = (vl1) r10Var;
            int i = vl1Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                vl1Var.f = i - Integer.MIN_VALUE;
            } else {
                vl1Var = new vl1(this, r10Var);
            }
        }
        Object obj = vl1Var.d;
        Object objF = xz0.f();
        int i2 = vl1Var.f;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = this.x;
                vl1Var.a = this;
                vl1Var.b = ng1Var;
                vl1Var.c = z;
                vl1Var.f = 1;
                if (ng1Var.c(null, vl1Var) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1Var2 = vl1Var.b;
                cm1Var = vl1Var.a;
                try {
                    n32.b(obj);
                    j03 j03Var = j03.a;
                    ng1Var2.b(null);
                    o20 o20Var = cm1Var.b;
                    wl1 wl1Var = new wl1(cm1Var, null);
                    sb0 sb0Var = sb0.a;
                    o20Var.getClass();
                    sb0Var.getClass();
                    zn.d(o20Var, sb0Var, (s20) null, new ws3(wl1Var, null), 2, (Object) null);
                    cm1Var.m.getClass();
                    id4.b = System.currentTimeMillis();
                    return j03Var;
                } catch (Throwable th2) {
                    th = th2;
                    ng1Var2.b(null);
                    throw th;
                }
            }
            z = vl1Var.c;
            ng1 ng1Var3 = vl1Var.b;
            cm1 cm1Var2 = vl1Var.a;
            n32.b(obj);
            ng1Var = ng1Var3;
            this = cm1Var2;
            this.y = kl1.c;
            a aVar = s80.b;
            this.m.getClass();
            long jN = s80.N(u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d), this.C);
            this.z.a();
            int iY = (int) s80.y(jN);
            hf hfVar = this.i;
            if (z) {
                List list = hf.A;
                keVarA = defpackage.vw3.a(AdapterStatus.InitializationState.d, "The Google Mobile Ads SDK has successfully initialized.", iY);
            } else {
                List list2 = hf.A;
                keVarA = defpackage.vw3.a(AdapterStatus.InitializationState.f, "The Google Mobile Ads SDK has failed to initialize. Ad loading may be impacted.", iY);
            }
            vl1Var.a = this;
            vl1Var.b = ng1Var;
            vl1Var.f = 2;
            hfVar.getClass();
            if (hf.a(hfVar, keVarA, (r10) vl1Var) != objF) {
                cm1Var = this;
                ng1Var2 = ng1Var;
                j03 j03Var2 = j03.a;
                ng1Var2.b(null);
                o20 o20Var2 = cm1Var.b;
                wl1 wl1Var2 = new wl1(cm1Var, null);
                sb0 sb0Var2 = sb0.a;
                o20Var2.getClass();
                sb0Var2.getClass();
                zn.d(o20Var2, sb0Var2, (s20) null, new ws3(wl1Var2, null), 2, (Object) null);
                cm1Var.m.getClass();
                id4.b = System.currentTimeMillis();
                return j03Var2;
            }
            return objF;
        } catch (Throwable th3) {
            th = th3;
            ng1Var2 = ng1Var;
            ng1Var2.b(null);
            throw th;
        }
    }

    public final void a(nm0 nm0Var) {
        nm0Var.getClass();
        o20 o20Var = this.b;
        am1 am1Var = new am1(this, nm0Var, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(am1Var, null), 2, (Object) null);
    }
}
