package ads_mobile_sdk;

import android.os.SystemClock;
import defpackage.d94;
import defpackage.ja4;
import defpackage.la4;
import defpackage.ng1;
import java.io.Closeable;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ju extends lt2 implements nm0 {
    public ou a;
    public rr3 b;
    public Closeable c;
    public Object d;
    public ng1 e;
    public int f;
    public final /* synthetic */ ou g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ju(ou ouVar, r10 r10Var) {
        super(1, r10Var);
        this.g = ouVar;
    }

    public final r10 create(r10 r10Var) {
        return new ju(this.g, r10Var);
    }

    public final Object invoke(Object obj) {
        return new ju(this.g, (r10) obj).invokeSuspend(j03.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x007c: MOVE (r6 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]) (LINE:125), block:B:32:0x007c */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x014d: MOVE (r6 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]) (LINE:334), block:B:66:0x014d */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x007d: MOVE (r7 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]) (LINE:126), block:B:32:0x007c */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x014e: MOVE (r7 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]) (LINE:335), block:B:66:0x014d */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x024b A[Catch: all -> 0x0273, TryCatch #7 {all -> 0x0273, blocks: (B:134:0x0246, B:136:0x024b, B:140:0x0276), top: B:211:0x0246, outer: #26 }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02c7 A[Catch: all -> 0x0025, TryCatch #3 {all -> 0x0025, blocks: (B:7:0x001f, B:157:0x02b4, B:159:0x02c7, B:160:0x02ca, B:171:0x02e9, B:172:0x02ec, B:152:0x0298, B:19:0x0046, B:130:0x022a, B:156:0x02b0), top: B:205:0x000a, inners: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02d8 A[Catch: all -> 0x02e0, TRY_LEAVE, TryCatch #0 {all -> 0x02e0, blocks: (B:162:0x02d3, B:164:0x02d8), top: B:201:0x02d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02f5 A[Catch: all -> 0x0301, TryCatch #17 {all -> 0x0301, blocks: (B:174:0x02ee, B:176:0x02f5, B:178:0x02f9, B:180:0x02fd, B:183:0x0304, B:185:0x0308, B:187:0x030c, B:189:0x0310, B:190:0x0311, B:191:0x0316, B:192:0x0317, B:193:0x031e, B:194:0x031f, B:195:0x0326, B:196:0x0327), top: B:227:0x02ee }] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0327 A[Catch: all -> 0x0301, TRY_LEAVE, TryCatch #17 {all -> 0x0301, blocks: (B:174:0x02ee, B:176:0x02f5, B:178:0x02f9, B:180:0x02fd, B:183:0x0304, B:185:0x0308, B:187:0x030c, B:189:0x0310, B:190:0x0311, B:191:0x0316, B:192:0x0317, B:193:0x031e, B:194:0x031f, B:195:0x0326, B:196:0x0327), top: B:227:0x02ee }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0113 A[Catch: all -> 0x013b, TryCatch #13 {all -> 0x013b, blocks: (B:57:0x010e, B:59:0x0113, B:63:0x013e), top: B:221:0x010e }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0198 A[Catch: all -> 0x0064, TryCatch #2 {all -> 0x0064, blocks: (B:24:0x005e, B:85:0x0185, B:87:0x0198, B:88:0x019b, B:95:0x01b6, B:96:0x01b9, B:36:0x0089, B:48:0x00f1, B:49:0x00f3, B:50:0x00fb, B:51:0x00fd, B:53:0x0100, B:84:0x0181), top: B:205:0x000a, inners: #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01a9 A[Catch: all -> 0x014c, TRY_LEAVE, TryCatch #20 {all -> 0x014c, blocks: (B:90:0x01a4, B:92:0x01a9, B:64:0x0147, B:69:0x0155, B:70:0x0158), top: B:205:0x000a }] */
    /* JADX WARN: Type inference failed for: r7v16, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r7v26, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [ads_mobile_sdk.rr3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Closeable closeable;
        Closeable closeable2;
        tu2 tu2Var;
        tu2 tu2VarA;
        Closeable closeable3;
        tu2 tu2Var2;
        Closeable closeable4;
        rr3 rr3VarA;
        rr3 rr3Var;
        ou ouVar;
        ou ouVar2;
        Object objS;
        ?? r8;
        Object objS2;
        ou ouVar3;
        Closeable closeable5;
        tu2 tu2Var3;
        Closeable closeable6;
        ja4 ja4Var;
        ng1 ng1Var;
        ou ouVar4;
        tu2 tu2Var4;
        ja4 j01Var;
        Closeable closeable7;
        ng1 ng1Var2;
        Exception exc;
        ou ouVar5;
        hu huVar;
        Closeable closeable8;
        ja4 ja4Var2;
        ng1 ng1Var3;
        rr3 rr3Var2;
        Closeable closeable9;
        ng1 ng1Var4;
        Exception exc2;
        ou ouVar6;
        hu huVar2;
        Object objF = xz0.f();
        try {
            try {
                try {
                    try {
                        switch (this.f) {
                            case 0:
                                n32.b(obj);
                                ouVar = this.g;
                                g83 g83Var = ouVar.e;
                                s11 s11Var = s11.CUI_NAME_SIGNAL_CACHE_REFRESH;
                                List listL = tv.l();
                                ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
                                if (hs3.b().a == null) {
                                    tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                                    try {
                                        hs3.a().e().t = new gh3(ouVar.f(), (q11) null, 6);
                                        try {
                                            this.a = ouVar;
                                            this.b = tu2VarA;
                                            this.c = tu2VarA;
                                            this.f = 1;
                                            objS2 = ouVar.s(this);
                                        } catch (Exception e) {
                                            e = e;
                                            r8 = tu2VarA;
                                            closeable7 = tu2VarA;
                                            ng1Var2 = ouVar.h;
                                            this.a = ouVar;
                                            this.b = r8;
                                            this.c = closeable7;
                                            this.d = e;
                                            this.e = ng1Var2;
                                            this.f = 3;
                                            if (ng1Var2.c(null, this) != objF) {
                                                exc = e;
                                                ouVar5 = ouVar;
                                                closeable2 = closeable7;
                                                tu2VarA = r8;
                                                try {
                                                    ouVar5.j = null;
                                                    j03 j03Var = j03.a;
                                                    ng1Var2.b(null);
                                                    exc.getClass();
                                                    rr3 rr3VarA2 = hs3.a();
                                                    rr3VarA2.e().m = false;
                                                    if (exc != null) {
                                                    }
                                                    closeable8 = closeable2;
                                                    j01Var = new j01(exc, null, null, 6);
                                                    if (j01Var instanceof i01) {
                                                    }
                                                    fu.a(closeable8, (Throwable) null);
                                                    return j01Var;
                                                } finally {
                                                }
                                            }
                                            return objF;
                                        }
                                        if (objS2 != objF) {
                                            ouVar3 = ouVar;
                                            closeable5 = tu2VarA;
                                            tu2Var3 = tu2VarA;
                                            try {
                                                ja4Var = (ja4) objS2;
                                                try {
                                                    ng1Var = ouVar3.h;
                                                    this.a = ouVar3;
                                                    this.b = tu2Var3;
                                                    this.c = closeable5;
                                                    this.d = ja4Var;
                                                    this.e = ng1Var;
                                                    this.f = 2;
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    r8 = tu2Var3;
                                                    closeable6 = closeable5;
                                                    ouVar = ouVar3;
                                                    closeable7 = closeable6;
                                                    ng1Var2 = ouVar.h;
                                                    this.a = ouVar;
                                                    this.b = r8;
                                                    this.c = closeable7;
                                                    this.d = e;
                                                    this.e = ng1Var2;
                                                    this.f = 3;
                                                    if (ng1Var2.c(null, this) != objF) {
                                                    }
                                                    return objF;
                                                }
                                            } catch (Exception e3) {
                                                e = e3;
                                            }
                                            if (ng1Var.c(null, this) != objF) {
                                                ouVar4 = ouVar3;
                                                tu2Var4 = tu2Var3;
                                                closeable6 = closeable5;
                                                j01Var = ja4Var;
                                                try {
                                                    try {
                                                        if (j01Var instanceof q01) {
                                                            huVar = null;
                                                        } else {
                                                            defpackage.v14 v14Var = (defpackage.v14) ((q01) j01Var).b;
                                                            d94 d94Var = ouVar4.c;
                                                            a aVar = s80.b;
                                                            d94Var.getClass();
                                                            huVar = new hu(v14Var, d94Var, s80.O(u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d), ouVar4.i().a));
                                                        }
                                                        ouVar4.i = huVar;
                                                        ouVar4.j = null;
                                                        ouVar4.l();
                                                        j03 j03Var2 = j03.a;
                                                        ng1Var.b(null);
                                                        closeable8 = closeable6;
                                                    } finally {
                                                    }
                                                } catch (Exception e4) {
                                                    e = e4;
                                                    r8 = tu2Var4;
                                                    ouVar3 = ouVar4;
                                                    ouVar = ouVar3;
                                                    closeable7 = closeable6;
                                                    ng1Var2 = ouVar.h;
                                                    this.a = ouVar;
                                                    this.b = r8;
                                                    this.c = closeable7;
                                                    this.d = e;
                                                    this.e = ng1Var2;
                                                    this.f = 3;
                                                    if (ng1Var2.c(null, this) != objF) {
                                                    }
                                                    return objF;
                                                }
                                                if (j01Var instanceof i01) {
                                                    xs3.a((i01) j01Var, false);
                                                }
                                                fu.a(closeable8, (Throwable) null);
                                                return j01Var;
                                            }
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        closeable2 = tu2VarA;
                                        try {
                                            tu2VarA.b(th);
                                            if (th instanceof la4) {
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
                                        } finally {
                                        }
                                    }
                                } else {
                                    rr3VarA = hs3.a(s11Var, tv.l(), true);
                                    try {
                                        hs3.a().e().t = new gh3(ouVar.f(), (q11) null, 6);
                                        try {
                                            this.a = ouVar;
                                            this.b = rr3VarA;
                                            this.c = rr3VarA;
                                            this.f = 4;
                                            objS = ouVar.s(this);
                                        } catch (Exception e5) {
                                            e = e5;
                                            rr3Var = rr3VarA;
                                            ouVar2 = ouVar;
                                            closeable4 = rr3Var;
                                            ng1Var4 = ouVar2.h;
                                            this.a = ouVar2;
                                            this.b = rr3Var;
                                            this.c = closeable4;
                                            this.d = e;
                                            this.e = ng1Var4;
                                            this.f = 6;
                                            if (ng1Var4.c(null, this) != objF) {
                                                exc2 = e;
                                                ouVar6 = ouVar2;
                                                try {
                                                    ouVar6.j = null;
                                                    j03 j03Var3 = j03.a;
                                                    ng1Var4.b(null);
                                                    exc2.getClass();
                                                    rr3 rr3VarA3 = hs3.a();
                                                    rr3VarA3.e().m = false;
                                                    if (exc2 != null) {
                                                    }
                                                    rr3Var2 = rr3Var;
                                                    closeable9 = closeable4;
                                                    j01Var = new j01(exc2, null, null, 6);
                                                    try {
                                                        if (j01Var instanceof i01) {
                                                        }
                                                        fu.a(closeable9, (Throwable) null);
                                                        return j01Var;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        closeable4 = closeable9;
                                                        rr3Var = rr3Var2;
                                                        rr3VarA = rr3Var;
                                                        try {
                                                            rr3VarA.b(th);
                                                            if (th instanceof la4) {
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
                                                        }
                                                    }
                                                } finally {
                                                }
                                            }
                                            return objF;
                                        }
                                        if (objS != objF) {
                                            rr3Var = rr3VarA;
                                            ouVar2 = ouVar;
                                            closeable4 = rr3Var;
                                            try {
                                                ja4Var2 = (ja4) objS;
                                                ng1Var3 = ouVar2.h;
                                                this.a = ouVar2;
                                                this.b = rr3Var;
                                                this.c = closeable4;
                                                this.d = ja4Var2;
                                                this.e = ng1Var3;
                                                this.f = 5;
                                            } catch (Exception e6) {
                                                e = e6;
                                                ng1Var4 = ouVar2.h;
                                                this.a = ouVar2;
                                                this.b = rr3Var;
                                                this.c = closeable4;
                                                this.d = e;
                                                this.e = ng1Var4;
                                                this.f = 6;
                                                if (ng1Var4.c(null, this) != objF) {
                                                }
                                                return objF;
                                            }
                                            if (ng1Var3.c(null, this) != objF) {
                                                rr3Var2 = rr3Var;
                                                closeable9 = closeable4;
                                                j01Var = ja4Var2;
                                                try {
                                                    if (j01Var instanceof q01) {
                                                        huVar2 = null;
                                                    } else {
                                                        defpackage.v14 v14Var2 = (defpackage.v14) ((q01) j01Var).b;
                                                        d94 d94Var2 = ouVar2.c;
                                                        a aVar2 = s80.b;
                                                        d94Var2.getClass();
                                                        huVar2 = new hu(v14Var2, d94Var2, s80.O(u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d), ouVar2.i().a));
                                                    }
                                                    ouVar2.i = huVar2;
                                                    ouVar2.j = null;
                                                    ouVar2.l();
                                                    j03 j03Var4 = j03.a;
                                                    ng1Var3.b(null);
                                                    if (j01Var instanceof i01) {
                                                        xs3.a((i01) j01Var, false);
                                                    }
                                                    fu.a(closeable9, (Throwable) null);
                                                    return j01Var;
                                                } finally {
                                                }
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        closeable4 = rr3VarA;
                                        rr3VarA.b(th);
                                        if (th instanceof la4) {
                                        }
                                    }
                                }
                                return objF;
                            case 1:
                                closeable5 = this.c;
                                ?? r7 = this.b;
                                ou ouVar7 = this.a;
                                try {
                                    n32.b(obj);
                                    objS2 = obj;
                                    ouVar3 = ouVar7;
                                    tu2Var3 = r7;
                                    ja4Var = (ja4) objS2;
                                    ng1Var = ouVar3.h;
                                    this.a = ouVar3;
                                    this.b = tu2Var3;
                                    this.c = closeable5;
                                    this.d = ja4Var;
                                    this.e = ng1Var;
                                    this.f = 2;
                                    if (ng1Var.c(null, this) != objF) {
                                    }
                                } catch (Exception e7) {
                                    e = e7;
                                    closeable7 = closeable5;
                                    ouVar = ouVar7;
                                    r8 = r7;
                                    ng1Var2 = ouVar.h;
                                    this.a = ouVar;
                                    this.b = r8;
                                    this.c = closeable7;
                                    this.d = e;
                                    this.e = ng1Var2;
                                    this.f = 3;
                                    if (ng1Var2.c(null, this) != objF) {
                                    }
                                    return objF;
                                }
                                return objF;
                            case 2:
                                ng1 ng1Var5 = this.e;
                                j01Var = (ja4) this.d;
                                closeable6 = this.c;
                                r8 = this.b;
                                ouVar3 = this.a;
                                try {
                                    n32.b(obj);
                                    ouVar4 = ouVar3;
                                    tu2Var4 = r8;
                                    ng1Var = ng1Var5;
                                    closeable6 = closeable6;
                                    if (j01Var instanceof q01) {
                                    }
                                    ouVar4.i = huVar;
                                    ouVar4.j = null;
                                    ouVar4.l();
                                    j03 j03Var22 = j03.a;
                                    ng1Var.b(null);
                                    closeable8 = closeable6;
                                } catch (Exception e8) {
                                    e = e8;
                                    ouVar = ouVar3;
                                    closeable7 = closeable6;
                                    ng1Var2 = ouVar.h;
                                    this.a = ouVar;
                                    this.b = r8;
                                    this.c = closeable7;
                                    this.d = e;
                                    this.e = ng1Var2;
                                    this.f = 3;
                                    if (ng1Var2.c(null, this) != objF) {
                                    }
                                    return objF;
                                }
                                if (j01Var instanceof i01) {
                                }
                                fu.a(closeable8, (Throwable) null);
                                return j01Var;
                            case 3:
                                ng1 ng1Var6 = this.e;
                                exc = (Exception) this.d;
                                closeable2 = this.c;
                                ?? r72 = this.b;
                                ouVar5 = this.a;
                                n32.b(obj);
                                ng1Var2 = ng1Var6;
                                tu2VarA = r72;
                                ouVar5.j = null;
                                j03 j03Var5 = j03.a;
                                ng1Var2.b(null);
                                exc.getClass();
                                rr3 rr3VarA22 = hs3.a();
                                rr3VarA22.e().m = false;
                                if (exc != null) {
                                    rr3VarA22.a(exc);
                                }
                                closeable8 = closeable2;
                                j01Var = new j01(exc, null, null, 6);
                                if (j01Var instanceof i01) {
                                }
                                fu.a(closeable8, (Throwable) null);
                                return j01Var;
                            case 4:
                                closeable4 = this.c;
                                rr3Var = this.b;
                                ou ouVar8 = this.a;
                                try {
                                    n32.b(obj);
                                    objS = obj;
                                    ouVar2 = ouVar8;
                                    ja4Var2 = (ja4) objS;
                                    ng1Var3 = ouVar2.h;
                                    this.a = ouVar2;
                                    this.b = rr3Var;
                                    this.c = closeable4;
                                    this.d = ja4Var2;
                                    this.e = ng1Var3;
                                    this.f = 5;
                                    if (ng1Var3.c(null, this) != objF) {
                                    }
                                } catch (Exception e9) {
                                    e = e9;
                                    ouVar2 = ouVar8;
                                    ng1Var4 = ouVar2.h;
                                    this.a = ouVar2;
                                    this.b = rr3Var;
                                    this.c = closeable4;
                                    this.d = e;
                                    this.e = ng1Var4;
                                    this.f = 6;
                                    if (ng1Var4.c(null, this) != objF) {
                                    }
                                    return objF;
                                }
                                return objF;
                            case 5:
                                ng1 ng1Var7 = this.e;
                                j01Var = (ja4) this.d;
                                closeable9 = this.c;
                                rr3Var2 = this.b;
                                ouVar2 = this.a;
                                try {
                                    n32.b(obj);
                                    ng1Var3 = ng1Var7;
                                    if (j01Var instanceof q01) {
                                    }
                                    ouVar2.i = huVar2;
                                    ouVar2.j = null;
                                    ouVar2.l();
                                    j03 j03Var42 = j03.a;
                                    ng1Var3.b(null);
                                } catch (Exception e10) {
                                    e = e10;
                                    closeable4 = closeable9;
                                    rr3Var = rr3Var2;
                                    ng1Var4 = ouVar2.h;
                                    this.a = ouVar2;
                                    this.b = rr3Var;
                                    this.c = closeable4;
                                    this.d = e;
                                    this.e = ng1Var4;
                                    this.f = 6;
                                    if (ng1Var4.c(null, this) != objF) {
                                    }
                                    return objF;
                                } catch (Throwable th4) {
                                    th = th4;
                                    closeable4 = closeable9;
                                    rr3VarA = rr3Var2;
                                    rr3VarA.b(th);
                                    if (th instanceof la4) {
                                    }
                                }
                                if (j01Var instanceof i01) {
                                }
                                fu.a(closeable9, (Throwable) null);
                                return j01Var;
                            case 6:
                                ng1 ng1Var8 = this.e;
                                exc2 = (Exception) this.d;
                                closeable4 = this.c;
                                rr3Var = this.b;
                                ouVar6 = this.a;
                                n32.b(obj);
                                ng1Var4 = ng1Var8;
                                ouVar6.j = null;
                                j03 j03Var32 = j03.a;
                                ng1Var4.b(null);
                                exc2.getClass();
                                rr3 rr3VarA32 = hs3.a();
                                rr3VarA32.e().m = false;
                                if (exc2 != null) {
                                    rr3VarA32.a(exc2);
                                }
                                rr3Var2 = rr3Var;
                                closeable9 = closeable4;
                                j01Var = new j01(exc2, null, null, 6);
                                if (j01Var instanceof i01) {
                                }
                                fu.a(closeable9, (Throwable) null);
                                return j01Var;
                            default:
                                t72.a("call to 'resume' before 'invoke' with coroutine");
                                return null;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (Throwable th7) {
                th = th7;
                closeable2 = closeable3;
                tu2VarA = tu2Var2;
            }
        } catch (Throwable th8) {
            th = th8;
            closeable2 = closeable;
            tu2VarA = tu2Var;
        }
    }
}
