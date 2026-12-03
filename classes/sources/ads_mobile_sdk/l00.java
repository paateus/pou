package ads_mobile_sdk;

import defpackage.la4;
import java.io.Closeable;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class l00 extends lt2 implements bn0 {
    public Object a;
    public Closeable b;
    public Closeable c;
    public int d;
    public final /* synthetic */ o00 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l00(o00 o00Var, r10 r10Var) {
        super(2, r10Var);
        this.e = o00Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new l00(this.e, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new l00(this.e, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0200 A[Catch: all -> 0x0031, TryCatch #1 {all -> 0x0031, blocks: (B:12:0x002c, B:98:0x01f1, B:100:0x0200, B:101:0x0235, B:17:0x003f, B:95:0x01dc), top: B:143:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0235 A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #1 {all -> 0x0031, blocks: (B:12:0x002c, B:98:0x01f1, B:100:0x0200, B:101:0x0235, B:17:0x003f, B:95:0x01dc), top: B:143:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x026a A[Catch: all -> 0x001e, TryCatch #8 {all -> 0x001e, blocks: (B:7:0x0019, B:105:0x0262, B:107:0x026a, B:108:0x026d), top: B:153:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0282 A[Catch: all -> 0x028e, TryCatch #7 {all -> 0x028e, blocks: (B:115:0x027b, B:117:0x0282, B:119:0x0286, B:121:0x028a, B:124:0x0291, B:126:0x0295, B:128:0x0299, B:130:0x029d, B:131:0x029e, B:132:0x02a3, B:133:0x02a4, B:134:0x02ab, B:135:0x02ac, B:136:0x02b3, B:137:0x02b4), top: B:152:0x027b }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02b4 A[Catch: all -> 0x028e, TRY_LEAVE, TryCatch #7 {all -> 0x028e, blocks: (B:115:0x027b, B:117:0x0282, B:119:0x0286, B:121:0x028a, B:124:0x0291, B:126:0x0295, B:128:0x0299, B:130:0x029d, B:131:0x029e, B:132:0x02a3, B:133:0x02a4, B:134:0x02ab, B:135:0x02ac, B:136:0x02b3, B:137:0x02b4), top: B:152:0x027b }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e3 A[Catch: all -> 0x0062, PHI: r1 r5 r6 r15
      0x00e3: PHI (r1v8 ads_mobile_sdk.tu2) = (r1v42 ads_mobile_sdk.tu2), (r1v43 ads_mobile_sdk.tu2) binds: [B:43:0x00df, B:25:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x00e3: PHI (r5v15 ads_mobile_sdk.rr3) = (r5v12 ads_mobile_sdk.rr3), (r5v17 ads_mobile_sdk.rr3) binds: [B:43:0x00df, B:25:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x00e3: PHI (r6v8 ads_mobile_sdk.o00) = (r6v5 ads_mobile_sdk.o00), (r6v12 ads_mobile_sdk.o00) binds: [B:43:0x00df, B:25:0x005d] A[DONT_GENERATE, DONT_INLINE]
      0x00e3: PHI (r15v34 java.lang.Object) = (r15v33 java.lang.Object), (r15v0 java.lang.Object) binds: [B:43:0x00df, B:25:0x005d] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {all -> 0x0062, blocks: (B:25:0x005d, B:45:0x00e3, B:47:0x00f2, B:48:0x0127, B:30:0x0070, B:42:0x00cd), top: B:143:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f2 A[Catch: all -> 0x0062, TryCatch #2 {all -> 0x0062, blocks: (B:25:0x005d, B:45:0x00e3, B:47:0x00f2, B:48:0x0127, B:30:0x0070, B:42:0x00cd), top: B:143:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0127 A[Catch: all -> 0x0062, TRY_LEAVE, TryCatch #2 {all -> 0x0062, blocks: (B:25:0x005d, B:45:0x00e3, B:47:0x00f2, B:48:0x0127, B:30:0x0070, B:42:0x00cd), top: B:143:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x015e A[Catch: all -> 0x004f, TryCatch #9 {all -> 0x004f, blocks: (B:20:0x004a, B:52:0x0156, B:54:0x015e, B:55:0x0161), top: B:155:0x004a }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0175 A[Catch: all -> 0x0181, TryCatch #0 {all -> 0x0181, blocks: (B:60:0x016e, B:62:0x0175, B:64:0x0179, B:66:0x017d, B:69:0x0184, B:71:0x0188, B:73:0x018c, B:75:0x0190, B:76:0x0191, B:77:0x0196, B:78:0x0197, B:79:0x019e, B:80:0x019f, B:81:0x01a6, B:82:0x01a7), top: B:142:0x016e }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a7 A[Catch: all -> 0x0181, TRY_LEAVE, TryCatch #0 {all -> 0x0181, blocks: (B:60:0x016e, B:62:0x0175, B:64:0x0179, B:66:0x017d, B:69:0x0184, B:71:0x0188, B:73:0x018c, B:75:0x0190, B:76:0x0191, B:77:0x0196, B:78:0x0197, B:79:0x019e, B:80:0x019f, B:81:0x01a6, B:82:0x01a7), top: B:142:0x016e }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01f1 A[Catch: all -> 0x0031, PHI: r1 r5 r6 r15
      0x01f1: PHI (r1v16 ads_mobile_sdk.rr3) = (r1v30 ads_mobile_sdk.rr3), (r1v31 ads_mobile_sdk.rr3) binds: [B:96:0x01ee, B:12:0x002c] A[DONT_GENERATE, DONT_INLINE]
      0x01f1: PHI (r5v22 ads_mobile_sdk.rr3) = (r5v19 ads_mobile_sdk.rr3), (r5v24 ads_mobile_sdk.rr3) binds: [B:96:0x01ee, B:12:0x002c] A[DONT_GENERATE, DONT_INLINE]
      0x01f1: PHI (r6v16 ads_mobile_sdk.o00) = (r6v13 ads_mobile_sdk.o00), (r6v19 ads_mobile_sdk.o00) binds: [B:96:0x01ee, B:12:0x002c] A[DONT_GENERATE, DONT_INLINE]
      0x01f1: PHI (r15v48 java.lang.Object) = (r15v47 java.lang.Object), (r15v0 java.lang.Object) binds: [B:96:0x01ee, B:12:0x002c] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0031, blocks: (B:12:0x002c, B:98:0x01f1, B:100:0x0200, B:101:0x0235, B:17:0x003f, B:95:0x01dc), top: B:143:0x000a }] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v21, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v40 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.io.Closeable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CancellationException cancellationException;
        CancellationException cancellationException2;
        rr3 rr3Var;
        ?? r1;
        rr3 rr3Var2;
        ?? r12;
        rr3 rr3Var3;
        o00 o00Var;
        rr3 rr3Var4;
        o00 o00Var2;
        tu2 tu2Var;
        tu2 tu2Var2;
        String strB;
        ?? r13;
        tu2 tu2Var3;
        rr3 rr3Var5;
        rr3 rr3Var6;
        String strB2;
        ?? r14;
        rr3 rr3Var7;
        Object objF = xz0.f();
        int i = this.d;
        try {
            try {
                switch (i) {
                    case 0:
                        n32.b(obj);
                        g83 g83Var = this.e.n;
                        s11 s11Var = s11.CUI_NAME_SDKINIT_INITIAL_CLD;
                        List listL = tv.l();
                        ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
                        o00 o00Var3 = this.e;
                        if (hs3.b().a == null) {
                            tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                            try {
                                pn pnVar = o00Var3.i;
                                this.a = o00Var3;
                                this.b = tu2VarA;
                                this.c = tu2VarA;
                                this.d = 1;
                                Object objG = zn.g(pnVar.a, new hn(pnVar, null), this);
                                if (objG != xz0.f()) {
                                    objG = j03.a;
                                }
                                if (objG != objF) {
                                    rr3Var4 = tu2VarA;
                                    o00Var2 = o00Var3;
                                    tu2Var = tu2VarA;
                                    pn pnVar2 = o00Var2.i;
                                    this.a = o00Var2;
                                    this.b = rr3Var4;
                                    this.c = tu2Var;
                                    this.d = 2;
                                    pnVar2.getClass();
                                    obj = pn.a(pnVar2, (r10) this);
                                    tu2Var2 = tu2Var;
                                    if (obj == objF) {
                                        strB = ((jm) obj).B();
                                        strB.getClass();
                                        if (strB.length() <= 0) {
                                            o20 o20Var = o00Var2.d;
                                            i00 i00Var = new i00(o00Var2, null);
                                            sb0 sb0Var = sb0.a;
                                            o20Var.getClass();
                                            sb0Var.getClass();
                                            zn.d(o20Var, sb0Var, (s20) null, new ws3(i00Var, null), 2, (Object) null);
                                            o20 o20Var2 = o00Var2.d;
                                            j00 j00Var = new j00(o00Var2, null);
                                            o20Var2.getClass();
                                            sb0Var.getClass();
                                            zn.d(o20Var2, sb0Var, (s20) null, new ws3(j00Var, null), 2, (Object) null);
                                            r13 = tu2Var2;
                                            j03 j03Var = j03.a;
                                            fu.a((Closeable) r13, (Throwable) null);
                                            return j03.a;
                                        }
                                        o00 o00Var4 = o00Var2;
                                        o20 o20Var3 = o00Var4.d;
                                        k00 k00Var = new k00(o00Var4, null);
                                        sb0 sb0Var2 = sb0.a;
                                        o20Var3.getClass();
                                        sb0Var2.getClass();
                                        o50 o50VarB = zn.b(o20Var3, sb0Var2, (s20) null, new vs3(k00Var, null), 2, (Object) null);
                                        this.a = rr3Var4;
                                        this.b = tu2Var2;
                                        this.c = null;
                                        this.d = 3;
                                        obj = o50VarB.G(this);
                                        if (obj != objF) {
                                            tu2Var3 = tu2Var2;
                                            r13 = tu2Var3;
                                            if (!((Boolean) obj).booleanValue()) {
                                                xs3.a("Failed to fetch CLD during initialization.", null, 6);
                                                r13 = tu2Var3;
                                            }
                                            j03 j03Var2 = j03.a;
                                            fu.a((Closeable) r13, (Throwable) null);
                                            return j03.a;
                                        }
                                    }
                                }
                            } catch (Throwable th) {
                                cancellationException = th;
                                rr3Var = tu2VarA;
                                r1 = tu2VarA;
                                try {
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
                                } finally {
                                }
                            }
                        } else {
                            rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
                            try {
                                pn pnVar3 = o00Var3.i;
                                this.a = o00Var3;
                                this.b = rr3VarA;
                                this.c = rr3VarA;
                                this.d = 4;
                                Object objG2 = zn.g(pnVar3.a, new hn(pnVar3, null), this);
                                if (objG2 != xz0.f()) {
                                    objG2 = j03.a;
                                }
                                if (objG2 != objF) {
                                    rr3Var3 = rr3VarA;
                                    o00Var = o00Var3;
                                    rr3Var5 = rr3VarA;
                                    pn pnVar4 = o00Var.i;
                                    this.a = o00Var;
                                    this.b = rr3Var3;
                                    this.c = rr3Var5;
                                    this.d = 5;
                                    pnVar4.getClass();
                                    obj = pn.a(pnVar4, (r10) this);
                                    rr3Var6 = rr3Var5;
                                    if (obj == objF) {
                                        strB2 = ((jm) obj).B();
                                        strB2.getClass();
                                        if (strB2.length() <= 0) {
                                            o20 o20Var4 = o00Var.d;
                                            i00 i00Var2 = new i00(o00Var, null);
                                            sb0 sb0Var3 = sb0.a;
                                            o20Var4.getClass();
                                            sb0Var3.getClass();
                                            zn.d(o20Var4, sb0Var3, (s20) null, new ws3(i00Var2, null), 2, (Object) null);
                                            o20 o20Var5 = o00Var.d;
                                            j00 j00Var2 = new j00(o00Var, null);
                                            o20Var5.getClass();
                                            sb0Var3.getClass();
                                            zn.d(o20Var5, sb0Var3, (s20) null, new ws3(j00Var2, null), 2, (Object) null);
                                            r14 = rr3Var6;
                                            j03 j03Var3 = j03.a;
                                            fu.a((Closeable) r14, (Throwable) null);
                                            return j03.a;
                                        }
                                        o00 o00Var5 = o00Var;
                                        o20 o20Var6 = o00Var5.d;
                                        k00 k00Var2 = new k00(o00Var5, null);
                                        sb0 sb0Var4 = sb0.a;
                                        o20Var6.getClass();
                                        sb0Var4.getClass();
                                        o50 o50VarB2 = zn.b(o20Var6, sb0Var4, (s20) null, new vs3(k00Var2, null), 2, (Object) null);
                                        this.a = rr3Var3;
                                        this.b = rr3Var6;
                                        this.c = null;
                                        this.d = 6;
                                        obj = o50VarB2.G(this);
                                        if (obj != objF) {
                                            rr3Var7 = rr3Var6;
                                            r14 = rr3Var7;
                                            if (!((Boolean) obj).booleanValue()) {
                                                xs3.a("Failed to fetch CLD during initialization.", null, 6);
                                                r14 = rr3Var7;
                                            }
                                            j03 j03Var32 = j03.a;
                                            fu.a((Closeable) r14, (Throwable) null);
                                            return j03.a;
                                        }
                                    }
                                }
                            } catch (Throwable th2) {
                                cancellationException2 = th2;
                                rr3Var2 = rr3VarA;
                                r12 = rr3VarA;
                                try {
                                    rr3Var2.b(cancellationException2);
                                    if (!(cancellationException2 instanceof la4)) {
                                        throw cancellationException2;
                                    }
                                    if (!(cancellationException2 instanceof dw2) && !(cancellationException2 instanceof CancellationException)) {
                                        rr3Var2.a(cancellationException2);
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
                                } finally {
                                    try {
                                        throw th;
                                    } finally {
                                    }
                                }
                            }
                        }
                        return objF;
                    case 1:
                        ?? r15 = this.c;
                        rr3Var4 = (rr3) this.b;
                        o00Var2 = (o00) this.a;
                        n32.b(obj);
                        tu2Var = r15;
                        pn pnVar22 = o00Var2.i;
                        this.a = o00Var2;
                        this.b = rr3Var4;
                        this.c = tu2Var;
                        this.d = 2;
                        pnVar22.getClass();
                        obj = pn.a(pnVar22, (r10) this);
                        tu2Var2 = tu2Var;
                        if (obj == objF) {
                        }
                        return objF;
                    case 2:
                        ?? r16 = this.c;
                        rr3Var4 = (rr3) this.b;
                        o00Var2 = (o00) this.a;
                        n32.b(obj);
                        tu2Var2 = r16;
                        strB = ((jm) obj).B();
                        strB.getClass();
                        if (strB.length() <= 0) {
                        }
                        break;
                    case 3:
                        r13 = this.b;
                        rr3 rr3Var8 = (rr3) this.a;
                        try {
                            n32.b(obj);
                            tu2Var3 = r13;
                            r13 = tu2Var3;
                            if (!((Boolean) obj).booleanValue()) {
                            }
                            j03 j03Var22 = j03.a;
                            fu.a((Closeable) r13, (Throwable) null);
                            return j03.a;
                        } catch (Throwable th3) {
                            rr3Var = rr3Var8;
                            cancellationException = th3;
                            r1 = r13;
                            rr3Var.b(cancellationException);
                            if (!(cancellationException instanceof la4)) {
                            }
                        }
                        break;
                    case 4:
                        ?? r17 = this.c;
                        rr3Var3 = (rr3) this.b;
                        o00Var = (o00) this.a;
                        n32.b(obj);
                        rr3Var5 = r17;
                        pn pnVar42 = o00Var.i;
                        this.a = o00Var;
                        this.b = rr3Var3;
                        this.c = rr3Var5;
                        this.d = 5;
                        pnVar42.getClass();
                        obj = pn.a(pnVar42, (r10) this);
                        rr3Var6 = rr3Var5;
                        if (obj == objF) {
                        }
                        return objF;
                    case 5:
                        ?? r18 = this.c;
                        rr3Var3 = (rr3) this.b;
                        o00Var = (o00) this.a;
                        n32.b(obj);
                        rr3Var6 = r18;
                        strB2 = ((jm) obj).B();
                        strB2.getClass();
                        if (strB2.length() <= 0) {
                        }
                        break;
                    case 6:
                        r14 = this.b;
                        rr3 rr3Var9 = (rr3) this.a;
                        try {
                            n32.b(obj);
                            rr3Var7 = r14;
                            r14 = rr3Var7;
                            if (!((Boolean) obj).booleanValue()) {
                            }
                            j03 j03Var322 = j03.a;
                            fu.a((Closeable) r14, (Throwable) null);
                            return j03.a;
                        } catch (Throwable th4) {
                            rr3Var2 = rr3Var9;
                            cancellationException2 = th4;
                            r12 = r14;
                            rr3Var2.b(cancellationException2);
                            if (!(cancellationException2 instanceof la4)) {
                            }
                        }
                        break;
                    default:
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            } catch (Throwable th5) {
                cancellationException2 = th5;
                r12 = i;
            }
        } catch (Throwable th6) {
            cancellationException = th6;
            r1 = i;
        }
    }
}
