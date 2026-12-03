package ads_mobile_sdk;

import com.google.common.base.Splitter;
import defpackage.b64;
import defpackage.d94;
import defpackage.hc4;
import defpackage.ja4;
import defpackage.la4;
import defpackage.ng1;
import defpackage.p44;
import java.io.Closeable;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class sj extends nc1 implements defpackage.u24 {
    public boolean A;
    public long B;
    public final o20 c;
    public final o20 d;
    public final ex0 e;
    public final d94 f;
    public final defpackage.dm3 g;
    public final ni h;
    public final vi i;
    public final g83 j;
    public long k;
    public long l;
    public long m;
    public final AtomicBoolean n;
    public final AtomicBoolean o;
    public boolean p;
    public b21 q;
    public b21 r;
    public aj s;
    public final g9 t;
    public e11 u;
    public String v;
    public final ng1 w;
    public long x;
    public final zr y;
    public final ng1 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sj(o20 o20Var, o20 o20Var2, ex0 ex0Var, d94 d94Var, defpackage.dm3 dm3Var, ni niVar, vi viVar, g83 g83Var) {
        super((s11) null, 1);
        o20Var.getClass();
        o20Var2.getClass();
        ex0Var.getClass();
        d94Var.getClass();
        dm3Var.getClass();
        niVar.getClass();
        viVar.getClass();
        g83Var.getClass();
        this.c = o20Var;
        this.d = o20Var2;
        this.e = ex0Var;
        this.f = d94Var;
        this.g = dm3Var;
        this.h = niVar;
        this.i = viVar;
        this.j = g83Var;
        a aVar = s80.b;
        this.k = aVar.c();
        this.l = aVar.c();
        this.m = aVar.c();
        this.n = new AtomicBoolean(false);
        this.o = new AtomicBoolean(false);
        this.s = aj.a;
        this.t = l11.v();
        this.w = tg1.b(false, 1, (Object) null);
        this.x = aVar.c();
        this.y = js.b(0, (qn) null, (nm0) null, 7, (Object) null);
        this.z = tg1.b(false, 1, (Object) null);
        this.A = true;
        this.B = aVar.c();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object b(sj sjVar, long j, r10 r10Var) throws Throwable {
        ej ejVar;
        ng1 ng1Var;
        Throwable th;
        ng1 ng1Var2;
        if (r10Var instanceof ej) {
            ejVar = (ej) r10Var;
            int i = ejVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                ejVar.f = i - Integer.MIN_VALUE;
            } else {
                ejVar = new ej(sjVar, r10Var);
            }
        }
        Object obj = ejVar.d;
        Object objF = xz0.f();
        int i2 = ejVar.f;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = sjVar.z;
                ejVar.a = sjVar;
                ejVar.b = ng1Var;
                ejVar.c = j;
                ejVar.f = 1;
                if (ng1Var.c(null, ejVar) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1Var2 = (ng1) ejVar.a;
                try {
                    n32.b(obj);
                    j03 j03Var = j03.a;
                    ng1Var2.b(null);
                    return j03Var;
                } catch (Throwable th2) {
                    th = th2;
                    ng1Var = ng1Var2;
                    ng1Var.b(null);
                    throw th;
                }
            }
            j = ejVar.c;
            ng1 ng1Var3 = ejVar.b;
            sj sjVar2 = (sj) ejVar.a;
            n32.b(obj);
            ng1Var = ng1Var3;
            sjVar = sjVar2;
            if (s80.o(j, sjVar.B) > 0 && !sjVar.A) {
                sjVar.A = true;
                sjVar.B = j;
                ejVar.a = ng1Var;
                ejVar.b = null;
                ejVar.f = 2;
                Object objD = d(sjVar, (r10) ejVar);
                if (objD != objF) {
                    ng1 ng1Var4 = ng1Var;
                    obj = objD;
                    ng1Var2 = ng1Var4;
                    j03 j03Var2 = j03.a;
                    ng1Var2.b(null);
                    return j03Var2;
                }
                return objF;
            }
            j03 j03Var3 = j03.a;
            ng1Var.b(null);
            return j03Var3;
        } catch (Throwable th3) {
            th = th3;
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0047 A[PHI: r9
      0x0047: PHI (r9v3 ads_mobile_sdk.sj) = (r9v1 ads_mobile_sdk.sj), (r9v5 ads_mobile_sdk.sj) binds: [B:14:0x0031, B:28:0x0092] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008a A[PHI: r9
      0x008a: PHI (r9v5 ads_mobile_sdk.sj) = (r9v2 ads_mobile_sdk.sj), (r9v7 ads_mobile_sdk.sj) binds: [B:25:0x0087, B:17:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0092 -> B:19:0x0047). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(sj sjVar, r10 r10Var) throws ok1 {
        pj pjVar;
        f82 f82Var;
        sjVar.getClass();
        if (r10Var instanceof pj) {
            pjVar = (pj) r10Var;
            int i = pjVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                pjVar.d = i - Integer.MIN_VALUE;
            } else {
                pjVar = new pj(sjVar, r10Var);
            }
        }
        Object objW = pjVar.b;
        Object objF = xz0.f();
        int i2 = pjVar.d;
        if (i2 != 0) {
            if (i2 == 1) {
                sjVar = pjVar.a;
                n32.b(objW);
                long jW = ((s80) objW).W();
                f82Var = new f82(pjVar.getContext());
                tm1.b(f82Var, jW, new p44(null));
                f82Var.e(sjVar.y.h(), new b64(null));
                pjVar.a = sjVar;
                pjVar.d = 2;
                if (f82Var.o(pjVar) != objF) {
                }
                return objF;
            }
            if (i2 == 2) {
                sjVar = pjVar.a;
                n32.b(objW);
                pjVar.a = sjVar;
                pjVar.d = 3;
                if (sjVar.x(pjVar) != objF) {
                    if (sjVar.n.get()) {
                        return j03.a;
                    }
                    pjVar.a = sjVar;
                    pjVar.d = 1;
                    objW = sjVar.w(pjVar);
                    if (objW != objF) {
                        long jW2 = ((s80) objW).W();
                        f82Var = new f82(pjVar.getContext());
                        tm1.b(f82Var, jW2, new p44(null));
                        f82Var.e(sjVar.y.h(), new b64(null));
                        pjVar.a = sjVar;
                        pjVar.d = 2;
                        if (f82Var.o(pjVar) != objF) {
                            pjVar.a = sjVar;
                            pjVar.d = 3;
                            if (sjVar.x(pjVar) != objF) {
                            }
                        }
                    }
                }
                return objF;
            }
            if (i2 != 3) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            sjVar = pjVar.a;
        }
        n32.b(objW);
        if (sjVar.n.get()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object d(sj sjVar, r10 r10Var) {
        jj jjVar;
        ng1 ng1Var;
        sj sjVar2 = sjVar;
        if (r10Var instanceof jj) {
            jjVar = (jj) r10Var;
            int i = jjVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                jjVar.e = i - Integer.MIN_VALUE;
            } else {
                jjVar = new jj(sjVar2, r10Var);
            }
        }
        Object obj = jjVar.c;
        Object objF = xz0.f();
        int i2 = jjVar.e;
        if (i2 == 0) {
            n32.b(obj);
            ex0 ex0Var = sjVar2.e;
            ex0Var.getClass();
            if (!((Boolean) ex0Var.a("gads:system_health:anr_watchdog:enabled", Boolean.FALSE, yr.b)).booleanValue()) {
                return new m01("ANR watchdog is disabled", kk1.a);
            }
            if (sjVar2.o.compareAndSet(false, true)) {
                double d = d02.a.d(1.0d);
                ex0 ex0Var2 = sjVar2.e;
                ex0Var2.getClass();
                sjVar2.p = d < ((Number) ex0Var2.a("gads:system_health:anr_watchdog:sample_rate", Double.valueOf(0.05d), yr.c)).doubleValue();
            }
            if (!sjVar2.p) {
                return new m01("ANR watchdog is disabled due to sampling", kk1.a);
            }
            ex0 ex0Var3 = sjVar2.e;
            ex0Var3.getClass();
            a aVar = s80.b;
            defpackage.w80 w80Var = defpackage.w80.d;
            s80 s80VarA = hc4.a(1000, w80Var, "gads:system_health:early_anr_threshold_millis", "key");
            sr srVar = yr.j;
            if (s80.o(((s80) ex0Var3.a("gads:system_health:early_anr_threshold_millis", s80VarA, srVar)).W(), aVar.c()) > 0) {
                ex0 ex0Var4 = sjVar2.e;
                ex0Var4.getClass();
                if (s80.o(((s80) ex0Var4.a("gads:system_health:full_anr_threshold_millis", s80.k(u80.s(4500, w80Var)), srVar)).W(), aVar.c()) > 0) {
                    ex0 ex0Var5 = sjVar2.e;
                    ex0Var5.getClass();
                    jj jjVar2 = jjVar;
                    if (s80.o(((s80) ex0Var5.a("gads:system_health:anr_polling_millis", s80.k(u80.s(500, w80Var)), srVar)).W(), aVar.c()) > 0) {
                        if (sjVar2.n.getAndSet(true)) {
                            f01.b("ANR watchdog is already running", null);
                            return new q01(j03.a);
                        }
                        ex0 ex0Var6 = sjVar2.e;
                        ex0Var6.getClass();
                        sjVar2.k = ((s80) ex0Var6.a("gads:system_health:early_anr_threshold_millis", s80.k(u80.s(1000, w80Var)), srVar)).W();
                        ex0 ex0Var7 = sjVar2.e;
                        ex0Var7.getClass();
                        sjVar2.l = ((s80) ex0Var7.a("gads:system_health:full_anr_threshold_millis", s80.k(u80.s(4500, w80Var)), srVar)).W();
                        ex0 ex0Var8 = sjVar2.e;
                        ex0Var8.getClass();
                        sjVar2.m = ((s80) ex0Var8.a("gads:system_health:anr_polling_millis", s80.k(u80.s(500, w80Var)), srVar)).W();
                        ng1Var = sjVar2.w;
                        jjVar2.a = sjVar2;
                        jjVar2.b = ng1Var;
                        jjVar2.e = 1;
                        if (ng1Var.c(null, jjVar2) == objF) {
                            return objF;
                        }
                    }
                }
            }
            return new m01("Invalid ANR watchdog flags", kk1.a);
        }
        if (i2 != 1) {
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ng1 ng1Var2 = jjVar.b;
        sj sjVar3 = jjVar.a;
        n32.b(obj);
        ng1Var = ng1Var2;
        sjVar2 = sjVar3;
        try {
            a aVar2 = s80.b;
            sjVar2.f.getClass();
            sjVar2.x = u80.t(System.currentTimeMillis(), defpackage.w80.d);
            j03 j03Var = j03.a;
            ng1Var.b(null);
            xs3.a(sjVar2.c, new kj(sjVar2, null));
            sjVar2.q = xs3.a(sjVar2.c, new lj(sjVar2, null));
            sjVar2.r = xs3.a(sjVar2.c, new mj(sjVar2, null));
            defpackage.bj3.a(4, "ANR watchdog started");
            return new q01(j03Var);
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a8, code lost:
    
        if (r7 == r1) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, e11 e11Var, r10 r10Var) {
        ij ijVar;
        if (r10Var instanceof ij) {
            ijVar = (ij) r10Var;
            int i = ijVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ijVar.e = i - Integer.MIN_VALUE;
            } else {
                ijVar = new ij(this, r10Var);
            }
        }
        Object objA = ijVar.c;
        Object objF = xz0.f();
        int i2 = ijVar.e;
        if (i2 == 0) {
            n32.b(objA);
            e11Var.getClass();
            g9 g9Var = this.t;
            sa saVarV = k11.v();
            saVarV.getClass();
            saVarV.getClass();
            e11Var.getClass();
            saVarV.h(e11Var);
            vz0 vz0VarB = saVarV.b();
            vz0VarB.getClass();
            g9Var.h((k11) vz0VarB);
            byte[] bArrC = ((l11) this.t.b()).c();
            bArrC.getClass();
            ijVar.a = this;
            ijVar.b = str;
            ijVar.e = 1;
            objA = a(bArrC, (r10) ijVar);
            if (objA != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = ijVar.a;
            n32.b(objA);
            this.t.j();
            return j03.a;
        }
        str = ijVar.b;
        this = ijVar.a;
        n32.b(objA);
        if (((Boolean) objA).booleanValue()) {
            vi viVar = this.i;
            ijVar.a = this;
            ijVar.b = null;
            ijVar.e = 2;
            Object objA2 = ((defpackage.n40) viVar.a.get()).a(new ti(str, null), ijVar);
            if (objA2 != xz0.f()) {
                objA2 = j03.a;
            }
        }
        this.t.j();
        return j03.a;
    }

    @Override // ads_mobile_sdk.nc1
    public final Object u(r10 r10Var) {
        return d(this, r10Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v(r10 r10Var) throws ok1, NoSuchAlgorithmException {
        bj bjVar;
        Object obj;
        sj sjVar;
        if (r10Var instanceof bj) {
            bjVar = (bj) r10Var;
            int i = bjVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                bjVar.e = i - Integer.MIN_VALUE;
            } else {
                bjVar = new bj(this, r10Var);
            }
        }
        Object obj2 = bjVar.c;
        Object objF = xz0.f();
        int i2 = bjVar.e;
        if (i2 == 0) {
            n32.b(obj2);
            ni niVar = this.h;
            bjVar.a = this;
            bjVar.b = this;
            bjVar.e = 1;
            Object objA = niVar.a(bjVar);
            if (objA == objF) {
                return objF;
            }
            obj = objA;
            sjVar = this;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            sj sjVar2 = bjVar.b;
            sj sjVar3 = bjVar.a;
            n32.b(obj2);
            sjVar = sjVar2;
            this = sjVar3;
            obj = obj2;
        }
        sjVar.u = (e11) obj;
        this.v = UUID.randomUUID().toString();
        return j03.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object w(r10 r10Var) throws ok1 {
        cj cjVar;
        ng1 ng1Var;
        long j;
        long jN;
        if (r10Var instanceof cj) {
            cjVar = (cj) r10Var;
            int i = cjVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                cjVar.f = i - Integer.MIN_VALUE;
            } else {
                cjVar = new cj(this, r10Var);
            }
        }
        Object obj = cjVar.d;
        Object objF = xz0.f();
        int i2 = cjVar.f;
        if (i2 == 0) {
            n32.b(obj);
            a aVar = s80.b;
            this.f.getClass();
            long jT = u80.t(System.currentTimeMillis(), defpackage.w80.d);
            ng1Var = this.w;
            cjVar.a = this;
            cjVar.b = ng1Var;
            cjVar.c = jT;
            cjVar.f = 1;
            if (ng1Var.c(null, cjVar) == objF) {
                return objF;
            }
            j = jT;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = cjVar.c;
            ng1 ng1Var2 = cjVar.b;
            sj sjVar = cjVar.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = sjVar;
        }
        try {
            long j2 = this.x;
            ng1Var.b(null);
            long jN2 = s80.N(j, j2);
            int iOrdinal = this.s.ordinal();
            if (iOrdinal == 0) {
                jN = s80.N(this.k, jN2);
            } else if (iOrdinal == 1) {
                jN = s80.N(this.l, jN2);
            } else {
                if (iOrdinal != 2) {
                    defpackage.iq3.a();
                    return null;
                }
                jN = this.m;
            }
            return defpackage.zw.c(s80.k(s80.b.c()), s80.k(jN));
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00dd, code lost:
    
        if (r0.v(r2) == r3) goto L103;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01f6 A[Catch: all -> 0x0202, TryCatch #0 {all -> 0x0202, blocks: (B:110:0x01ef, B:112:0x01f6, B:114:0x01fa, B:116:0x01fe, B:119:0x0205, B:121:0x0209, B:123:0x020d, B:125:0x0211, B:126:0x0212, B:127:0x0217, B:128:0x0218, B:129:0x021f, B:130:0x0220, B:131:0x0227, B:132:0x0228), top: B:147:0x01ef }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0228 A[Catch: all -> 0x0202, TRY_LEAVE, TryCatch #0 {all -> 0x0202, blocks: (B:110:0x01ef, B:112:0x01f6, B:114:0x01fa, B:116:0x01fe, B:119:0x0205, B:121:0x0209, B:123:0x020d, B:125:0x0211, B:126:0x0212, B:127:0x0217, B:128:0x0218, B:129:0x021f, B:130:0x0220, B:131:0x0227, B:132:0x0228), top: B:147:0x01ef }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0192 A[Catch: all -> 0x019e, TryCatch #8 {all -> 0x019e, blocks: (B:73:0x018b, B:75:0x0192, B:77:0x0196, B:79:0x019a, B:82:0x01a1, B:84:0x01a5, B:86:0x01a9, B:88:0x01ad, B:89:0x01ae, B:90:0x01b3, B:91:0x01b4, B:92:0x01bb, B:93:0x01bc, B:94:0x01c3, B:95:0x01c4), top: B:162:0x018b }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c4 A[Catch: all -> 0x019e, TRY_LEAVE, TryCatch #8 {all -> 0x019e, blocks: (B:73:0x018b, B:75:0x0192, B:77:0x0196, B:79:0x019a, B:82:0x01a1, B:84:0x01a5, B:86:0x01a9, B:88:0x01ad, B:89:0x01ae, B:90:0x01b3, B:91:0x01b4, B:92:0x01bb, B:93:0x01bc, B:94:0x01c3, B:95:0x01c4), top: B:162:0x018b }] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v21, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object x(r10 r10Var) {
        hj hjVar;
        aj ajVar;
        long jT;
        ng1 ng1Var;
        String str;
        sj sjVar;
        e11 e11Var;
        rr3 rr3VarA;
        Closeable closeable;
        rr3 rr3Var;
        tu2 tu2VarA;
        Closeable closeable2;
        ?? r2;
        sj sjVar2 = this;
        if (r10Var instanceof hj) {
            hjVar = (hj) r10Var;
            int i = hjVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                hjVar.g = i - Integer.MIN_VALUE;
            } else {
                hjVar = new hj(sjVar2, r10Var);
            }
        }
        Object obj = hjVar.e;
        Object objF = xz0.f();
        int i2 = hjVar.g;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ajVar = sjVar2.s;
                a aVar = s80.b;
                sjVar2.f.getClass();
                jT = u80.t(System.currentTimeMillis(), defpackage.w80.d);
                ng1Var = sjVar2.w;
                hjVar.a = sjVar2;
                hjVar.b = ajVar;
                hjVar.c = ng1Var;
                hjVar.d = jT;
                hjVar.g = 1;
                if (ng1Var.c(null, hjVar) != objF) {
                }
                return objF;
            }
            if (i2 == 1) {
                jT = hjVar.d;
                ng1 ng1Var2 = (ng1) hjVar.c;
                ajVar = (aj) hjVar.b;
                sj sjVar3 = (sj) hjVar.a;
                n32.b(obj);
                ng1Var = ng1Var2;
                sjVar2 = sjVar3;
            } else {
                if (i2 == 2) {
                    n32.b(obj);
                    return j03.a;
                }
                if (i2 == 3) {
                    e11Var = (e11) hjVar.c;
                    str = (String) hjVar.b;
                    sjVar = (sj) hjVar.a;
                    n32.b(obj);
                    g83 g83Var = sjVar.j;
                    s11 s11Var = s11.CUI_NAME_ANR_DETECTED;
                    List listL = tv.l();
                    ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
                    if (hs3.b().a != null) {
                        tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                        try {
                            hjVar.a = tu2VarA;
                            hjVar.b = tu2VarA;
                            hjVar.c = null;
                            hjVar.g = 4;
                            if (sjVar.a(str, e11Var, (r10) hjVar) != objF) {
                                tu2 tu2Var = tu2VarA;
                                closeable2 = tu2Var;
                                r2 = tu2Var;
                                j03 j03Var = j03.a;
                                fu.a(closeable2, (Throwable) null);
                                return j03.a;
                            }
                        } catch (Throwable th) {
                            th = th;
                            closeable2 = tu2VarA;
                            tu2VarA.b(th);
                            if (!(th instanceof la4)) {
                                throw th;
                            }
                            if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                tu2VarA.a(th);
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
                    } else {
                        rr3VarA = hs3.a(s11Var, tv.l(), true);
                        try {
                            hjVar.a = rr3VarA;
                            hjVar.b = rr3VarA;
                            hjVar.c = null;
                            hjVar.g = 5;
                            if (sjVar.a(str, e11Var, (r10) hjVar) != objF) {
                                rr3Var = rr3VarA;
                                closeable = rr3Var;
                                j03 j03Var2 = j03.a;
                                fu.a(closeable, (Throwable) null);
                                return j03.a;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            closeable = rr3VarA;
                            rr3VarA.b(th);
                            if (!(th instanceof la4)) {
                            }
                        }
                    }
                    return objF;
                }
                if (i2 != 4) {
                    if (i2 != 5) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    closeable = (Closeable) hjVar.b;
                    rr3Var = (rr3) hjVar.a;
                    try {
                        n32.b(obj);
                        j03 j03Var22 = j03.a;
                        fu.a(closeable, (Throwable) null);
                        return j03.a;
                    } catch (Throwable th3) {
                        th = th3;
                        rr3VarA = rr3Var;
                        try {
                            rr3VarA.b(th);
                            if (!(th instanceof la4)) {
                                throw th;
                            }
                            if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                rr3VarA.a(th);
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
                            }
                        }
                    }
                }
                closeable2 = (Closeable) hjVar.b;
                r2 = (rr3) hjVar.a;
                try {
                    n32.b(obj);
                    r2 = r2;
                    j03 j03Var3 = j03.a;
                    fu.a(closeable2, (Throwable) null);
                    return j03.a;
                } catch (Throwable th4) {
                    th = th4;
                    tu2VarA = r2;
                    try {
                        tu2VarA.b(th);
                        if (!(th instanceof la4)) {
                        }
                    } finally {
                    }
                }
            }
            long j = sjVar2.x;
            ng1Var.b(null);
            long jN = s80.N(jT, j);
            aj ajVar2 = aj.a;
            if (ajVar != ajVar2 || s80.o(jN, sjVar2.k) <= 0) {
                aj ajVar3 = aj.b;
                if (ajVar == ajVar3 && s80.o(jN, sjVar2.k) <= 0) {
                    defpackage.bj3.a(4, "Recover ANR");
                    sjVar2.s = ajVar2;
                    sjVar2.u = null;
                    sjVar2.v = null;
                } else if (ajVar == ajVar3 && s80.o(jN, sjVar2.l) > 0) {
                    defpackage.bj3.a(4, "Full ANR detected");
                    sjVar2.s = aj.c;
                    str = sjVar2.v;
                    e11 e11Var2 = sjVar2.u;
                    if (str != null && e11Var2 != null) {
                        vi viVar = sjVar2.i;
                        hjVar.a = sjVar2;
                        hjVar.b = str;
                        hjVar.c = e11Var2;
                        hjVar.g = 3;
                        Object objA = ((defpackage.n40) viVar.a.get()).a(new si(str, e11Var2, null), hjVar);
                        if (objA != xz0.f()) {
                            objA = j03.a;
                        }
                        if (objA != objF) {
                            sjVar = sjVar2;
                            e11Var = e11Var2;
                            g83 g83Var2 = sjVar.j;
                            s11 s11Var2 = s11.CUI_NAME_ANR_DETECTED;
                            List listL2 = tv.l();
                            ks3 ks3Var2 = new ks3(new n03(), new tn1(), new m33(), new zb());
                            if (hs3.b().a != null) {
                            }
                        }
                    }
                } else if (ajVar == aj.c && s80.o(jN, sjVar2.l) <= 0) {
                    defpackage.bj3.a(4, "Cooldown ANR");
                    sjVar2.s = ajVar2;
                    sjVar2.u = null;
                    sjVar2.v = null;
                }
                return j03.a;
            }
            defpackage.bj3.a(4, "Early ANR detected");
            sjVar2.s = aj.b;
            hjVar.a = null;
            hjVar.b = null;
            hjVar.c = null;
            hjVar.g = 2;
            return objF;
        } catch (Throwable th5) {
            ng1Var.b(null);
            throw th5;
        }
    }

    @Override // defpackage.u24
    public final Object b(long j, r10 r10Var) {
        return b(this, j, r10Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004f, code lost:
    
        if (r7 == r1) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(sj sjVar, r10 r10Var) {
        oj ojVar;
        Map map;
        sj sjVar2;
        Iterator it;
        sjVar.getClass();
        if (r10Var instanceof oj) {
            ojVar = (oj) r10Var;
            int i = ojVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                ojVar.f = i - Integer.MIN_VALUE;
            } else {
                ojVar = new oj(sjVar, r10Var);
            }
        }
        Object objA = ojVar.d;
        Object objF = xz0.f();
        int i2 = ojVar.f;
        if (i2 == 0) {
            n32.b(objA);
            vi viVar = sjVar.i;
            ojVar.a = sjVar;
            ojVar.f = 1;
            objA = viVar.a(ojVar);
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                it = ojVar.c;
                map = ojVar.b;
                sjVar2 = ojVar.a;
                n32.b(objA);
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    String str = (String) entry.getKey();
                    e11 e11Var = (e11) entry.getValue();
                    ojVar.a = sjVar2;
                    ojVar.b = map;
                    ojVar.c = it;
                    ojVar.f = 2;
                    if (sjVar2.a(str, e11Var, (r10) ojVar) == objF) {
                        return objF;
                    }
                }
                return j03.a;
            }
            sjVar = ojVar.a;
            n32.b(objA);
        }
        map = (Map) objA;
        if (map != null) {
            sjVar2 = sjVar;
            it = map.entrySet().iterator();
            while (it.hasNext()) {
            }
        }
        return j03.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(sj sjVar, long j, r10 r10Var) {
        dj djVar;
        ng1 ng1Var;
        if (r10Var instanceof dj) {
            djVar = (dj) r10Var;
            int i = djVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                djVar.f = i - Integer.MIN_VALUE;
            } else {
                djVar = new dj(sjVar, r10Var);
            }
        }
        Object obj = djVar.d;
        Object objF = xz0.f();
        int i2 = djVar.f;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = sjVar.z;
            djVar.a = sjVar;
            djVar.b = ng1Var;
            djVar.c = j;
            djVar.f = 1;
            if (ng1Var.c(null, djVar) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = djVar.c;
            ng1 ng1Var2 = djVar.b;
            sj sjVar2 = djVar.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            sjVar = sjVar2;
        }
        try {
            if (s80.o(j, sjVar.B) > 0 && sjVar.A) {
                sjVar.A = false;
                sjVar.B = j;
                sjVar.n.set(false);
                b21 b21Var = sjVar.q;
                if (b21Var != null) {
                    a.a(b21Var, (CancellationException) null, 1, (Object) null);
                }
                b21 b21Var2 = sjVar.r;
                if (b21Var2 != null) {
                    a.a(b21Var2, (CancellationException) null, 1, (Object) null);
                }
                f01.b("ANR watchdog stopped", null);
                j03 j03Var = j03.a;
                ng1Var.b(null);
                return j03Var;
            }
            j03 j03Var2 = j03.a;
            ng1Var.b(null);
            return j03Var2;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(sj sjVar, r10 r10Var) {
        fj fjVar;
        sjVar.getClass();
        if (r10Var instanceof fj) {
            fjVar = (fj) r10Var;
            int i = fjVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                fjVar.d = i - Integer.MIN_VALUE;
            } else {
                fjVar = new fj(sjVar, r10Var);
            }
        }
        Object obj = fjVar.b;
        Object objF = xz0.f();
        int i2 = fjVar.d;
        if (i2 != 0) {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            sjVar = fjVar.a;
        }
        n32.b(obj);
        while (sjVar.n.get()) {
            zn.d(sjVar.d, (a20) null, (s20) null, new gj(sjVar, null), 3, (Object) null);
            long j = sjVar.m;
            fjVar.a = sjVar;
            fjVar.d = 1;
            if (t50.b(j, fjVar) == objF) {
                return objF;
            }
        }
        return j03.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(byte[] bArr, r10 r10Var) {
        nj njVar;
        if (r10Var instanceof nj) {
            njVar = (nj) r10Var;
            int i = njVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                njVar.c = i - Integer.MIN_VALUE;
            } else {
                njVar = new nj(this, r10Var);
            }
        }
        nj njVar2 = njVar;
        Object objB = njVar2.a;
        Object objF = xz0.f();
        int i2 = njVar2.c;
        try {
            if (i2 == 0) {
                n32.b(objB);
                f81 f81VarA = new e81().b(this.e.w0()).b("application/x-protobuf", bArr).a();
                defpackage.dm3 dm3Var = this.g;
                njVar2.c = 1;
                objB = defpackage.dm3.b(dm3Var, f81VarA, null, false, njVar2, 30);
                if (objB == objF) {
                    return objF;
                }
            } else {
                if (i2 != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(objB);
            }
            return fn.a(((ja4) objB) instanceof q01);
        } catch (Exception e) {
            Splitter splitter = f01.a;
            f01.b("Failed to ping RCS payload: " + e, null);
            return fn.a(false);
        }
    }

    @Override // defpackage.u24
    public final Object d(long j, r10 r10Var) {
        return a(this, j, r10Var);
    }
}
