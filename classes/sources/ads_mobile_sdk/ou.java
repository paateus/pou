package ads_mobile_sdk;

import android.os.SystemClock;
import com.google.gson.JsonObject;
import defpackage.d94;
import defpackage.hc4;
import defpackage.ja4;
import defpackage.la4;
import defpackage.ng1;
import defpackage.z54;
import java.io.Closeable;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class ou extends defpackage.go3 implements z54 {
    public final d94 c;
    public final o20 d;
    public final g83 e;
    public final ex0 f;
    public final f0 g;
    public final ng1 h;
    public hu i;
    public iu j;
    public b21 k;

    public ou(d94 d94Var, o20 o20Var, g83 g83Var, ex0 ex0Var, f0 f0Var) {
        d94Var.getClass();
        o20Var.getClass();
        g83Var.getClass();
        ex0Var.getClass();
        f0Var.getClass();
        this.c = d94Var;
        this.d = o20Var;
        this.e = g83Var;
        this.f = ex0Var;
        this.g = f0Var;
        this.h = tg1.b(false, 1, (Object) null);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01f5 A[Catch: all -> 0x01cf, TRY_LEAVE, TryCatch #7 {all -> 0x01cf, blocks: (B:93:0x01bc, B:95:0x01c3, B:97:0x01c7, B:99:0x01cb, B:102:0x01d2, B:104:0x01d6, B:106:0x01da, B:108:0x01de, B:109:0x01df, B:110:0x01e4, B:111:0x01e5, B:112:0x01ec, B:113:0x01ed, B:114:0x01f4, B:115:0x01f5), top: B:213:0x01bc }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0251 A[Catch: all -> 0x0249, TryCatch #4 {all -> 0x0249, blocks: (B:125:0x0229, B:127:0x023a, B:129:0x0240, B:134:0x024c, B:135:0x0251, B:137:0x0255, B:140:0x025c, B:141:0x0261), top: B:209:0x0229, outer: #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0261 A[Catch: all -> 0x0249, TRY_LEAVE, TryCatch #4 {all -> 0x0249, blocks: (B:125:0x0229, B:127:0x023a, B:129:0x0240, B:134:0x024c, B:135:0x0251, B:137:0x0255, B:140:0x025c, B:141:0x0261), top: B:209:0x0229, outer: #15 }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x028f A[Catch: all -> 0x0299, Exception -> 0x029b, TryCatch #10 {Exception -> 0x029b, blocks: (B:143:0x028b, B:145:0x028f, B:150:0x029d, B:152:0x02a1, B:163:0x02cc, B:164:0x02d1), top: B:217:0x028b }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x029d A[Catch: all -> 0x0299, Exception -> 0x029b, TryCatch #10 {Exception -> 0x029b, blocks: (B:143:0x028b, B:145:0x028f, B:150:0x029d, B:152:0x02a1, B:163:0x02cc, B:164:0x02d1), top: B:217:0x028b }] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02e8 A[Catch: all -> 0x02c4, TRY_LEAVE, TryCatch #2 {all -> 0x02c4, blocks: (B:15:0x003c, B:156:0x02bd, B:166:0x02e4, B:168:0x02e8, B:165:0x02d2), top: B:203:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0302 A[Catch: all -> 0x030e, TryCatch #6 {all -> 0x030e, blocks: (B:176:0x02fb, B:178:0x0302, B:180:0x0306, B:182:0x030a, B:185:0x0311, B:187:0x0315, B:189:0x0319, B:191:0x031d, B:192:0x031e, B:193:0x0323, B:194:0x0324, B:195:0x032b, B:196:0x032c, B:197:0x0333, B:198:0x0334), top: B:212:0x02fb }] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0334 A[Catch: all -> 0x030e, TRY_LEAVE, TryCatch #6 {all -> 0x030e, blocks: (B:176:0x02fb, B:178:0x0302, B:180:0x0306, B:182:0x030a, B:185:0x0311, B:187:0x0315, B:189:0x0319, B:191:0x031d, B:192:0x031e, B:193:0x0323, B:194:0x0324, B:195:0x032b, B:196:0x032c, B:197:0x0333, B:198:0x0334), top: B:212:0x02fb }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0111 A[Catch: all -> 0x0109, TryCatch #3 {all -> 0x0109, blocks: (B:43:0x00e9, B:45:0x00fa, B:47:0x0100, B:52:0x010c, B:53:0x0111, B:55:0x0115, B:58:0x011c, B:59:0x0121), top: B:208:0x00e9, outer: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0121 A[Catch: all -> 0x0109, TRY_LEAVE, TryCatch #3 {all -> 0x0109, blocks: (B:43:0x00e9, B:45:0x00fa, B:47:0x0100, B:52:0x010c, B:53:0x0111, B:55:0x0115, B:58:0x011c, B:59:0x0121), top: B:208:0x00e9, outer: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x014f A[Catch: all -> 0x0159, Exception -> 0x015b, TryCatch #9 {Exception -> 0x015b, blocks: (B:61:0x014b, B:63:0x014f, B:68:0x015d, B:70:0x0161, B:81:0x018c, B:82:0x0191), top: B:216:0x014b }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x015d A[Catch: all -> 0x0159, Exception -> 0x015b, TryCatch #9 {Exception -> 0x015b, blocks: (B:61:0x014b, B:63:0x014f, B:68:0x015d, B:70:0x0161, B:81:0x018c, B:82:0x0191), top: B:216:0x014b }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01a8 A[Catch: all -> 0x0184, TRY_LEAVE, TryCatch #0 {all -> 0x0184, blocks: (B:27:0x006e, B:74:0x017d, B:84:0x01a4, B:86:0x01a8, B:83:0x0192), top: B:203:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c3 A[Catch: all -> 0x01cf, TryCatch #7 {all -> 0x01cf, blocks: (B:93:0x01bc, B:95:0x01c3, B:97:0x01c7, B:99:0x01cb, B:102:0x01d2, B:104:0x01d6, B:106:0x01da, B:108:0x01de, B:109:0x01df, B:110:0x01e4, B:111:0x01e5, B:112:0x01ec, B:113:0x01ed, B:114:0x01f4, B:115:0x01f5), top: B:213:0x01bc }] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(ou ouVar, r10 r10Var) {
        r10 kuVar;
        r10 r10Var2;
        r10 r10VarA;
        r10 r10Var3;
        r10 r10VarA2;
        e12 e12Var;
        ng1 ng1Var;
        e12 e12Var2;
        r10 r10Var4;
        ng1 ng1Var2;
        e12 e12Var3;
        e12 e12Var4;
        r10 r10Var5;
        hu huVar;
        iu iuVar;
        gu guVar;
        r10 r10Var6;
        Object q01Var;
        hu huVar2;
        iu iuVar2;
        gu guVar2;
        r10 r10Var7;
        ou ouVar2 = ouVar;
        if (r10Var instanceof ku) {
            kuVar = (ku) r10Var;
            int i = kuVar.i;
            if ((i & Integer.MIN_VALUE) != 0) {
                kuVar.i = i - Integer.MIN_VALUE;
            } else {
                kuVar = new ku(ouVar2, r10Var);
            }
        }
        Object objG = kuVar.g;
        ?? F = xz0.f();
        int i2 = kuVar.i;
        try {
            try {
                if (i2 == 0) {
                    n32.b(objG);
                    g83 g83Var = ouVar2.e;
                    s11 s11Var = s11.CUI_NAME_SIGNAL;
                    List listL = tv.l();
                    ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
                    if (hs3.b().a == null) {
                        r10VarA2 = g83.a(g83Var, s11Var, listL, ks3Var);
                        try {
                            e12 e12Var5 = new e12();
                            e12 e12Var6 = new e12();
                            ng1Var2 = ouVar2.h;
                            kuVar.a = ouVar2;
                            kuVar.b = r10VarA2;
                            kuVar.c = r10VarA2;
                            kuVar.d = e12Var5;
                            kuVar.e = e12Var6;
                            kuVar.f = ng1Var2;
                            kuVar.i = 1;
                            if (ng1Var2.c(null, kuVar) != F) {
                                e12Var3 = e12Var5;
                                e12Var4 = e12Var6;
                                r10Var5 = r10VarA2;
                                ouVar2.l();
                                e12Var3.a = ouVar2.a(ouVar2.i, ouVar2.j);
                                huVar = ouVar2.i;
                                if (huVar != null) {
                                    iuVar = ouVar2.j;
                                    if (iuVar != null) {
                                        iu iuVarG = ouVar2.g();
                                        e12Var4.a = iuVarG;
                                        ouVar2.j = iuVarG;
                                        ng1Var2.b(null);
                                        hs3.a().e().t = new gh3(ouVar2.f(), (q11) e12Var3.a, ouVar2.k());
                                        guVar = (gu) e12Var4.a;
                                        if (guVar instanceof hu) {
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            r10Var3 = r10VarA2;
                            r10Var3.b(th);
                            if (th instanceof la4) {
                            }
                        }
                    } else {
                        r10VarA = hs3.a(s11Var, tv.l(), true);
                        try {
                            e12Var = new e12();
                            e12 e12Var7 = new e12();
                            ng1Var = ouVar2.h;
                            kuVar.a = ouVar2;
                            kuVar.b = r10VarA;
                            kuVar.c = r10VarA;
                            kuVar.d = e12Var;
                            kuVar.e = e12Var7;
                            kuVar.f = ng1Var;
                            kuVar.i = 3;
                            if (ng1Var.c(null, kuVar) != F) {
                                e12Var2 = e12Var7;
                                r10Var4 = r10VarA;
                                ouVar2.l();
                                e12Var.a = ouVar2.a(ouVar2.i, ouVar2.j);
                                huVar2 = ouVar2.i;
                                if (huVar2 != null) {
                                    iuVar2 = ouVar2.j;
                                    if (iuVar2 != null) {
                                        iu iuVarG2 = ouVar2.g();
                                        e12Var2.a = iuVarG2;
                                        ouVar2.j = iuVarG2;
                                        ng1Var.b(null);
                                        hs3.a().e().t = new gh3(ouVar2.f(), (q11) e12Var.a, ouVar2.k());
                                        guVar2 = (gu) e12Var2.a;
                                        if (guVar2 instanceof hu) {
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            r10Var2 = r10VarA;
                            r10Var2.b(th);
                            if (th instanceof la4) {
                            }
                        }
                    }
                    return F;
                }
                if (i2 == 1) {
                    ng1 ng1Var3 = kuVar.f;
                    e12 e12Var8 = kuVar.e;
                    e12 e12Var9 = kuVar.d;
                    r10VarA2 = kuVar.c;
                    r10Var3 = (rr3) kuVar.b;
                    ou ouVar3 = (ou) kuVar.a;
                    try {
                        n32.b(objG);
                        e12Var4 = e12Var8;
                        r10Var5 = r10VarA2;
                        r10VarA2 = r10Var3;
                        e12Var3 = e12Var9;
                        ng1Var2 = ng1Var3;
                        ouVar2 = ouVar3;
                    } catch (Throwable th3) {
                        th = th3;
                        try {
                            r10Var3.b(th);
                            if (th instanceof la4) {
                                throw th;
                            }
                            if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                r10Var3.a(th);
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
                    try {
                        try {
                            ouVar2.l();
                            e12Var3.a = ouVar2.a(ouVar2.i, ouVar2.j);
                            huVar = ouVar2.i;
                            if (huVar != null || (huVar.a() && !ouVar2.i().d)) {
                                iuVar = ouVar2.j;
                                if (iuVar != null || iuVar.a()) {
                                    iu iuVarG3 = ouVar2.g();
                                    e12Var4.a = iuVarG3;
                                    ouVar2.j = iuVarG3;
                                } else {
                                    e12Var4.a = iuVar;
                                    j03 j03Var = j03.a;
                                }
                            } else {
                                e12Var4.a = huVar;
                                j03 j03Var2 = j03.a;
                            }
                            ng1Var2.b(null);
                            hs3.a().e().t = new gh3(ouVar2.f(), (q11) e12Var3.a, ouVar2.k());
                            guVar = (gu) e12Var4.a;
                            try {
                            } catch (Exception e) {
                                e = e;
                                r10Var6 = r10Var5;
                                kuVar = r10VarA2;
                                rr3 rr3VarA = hs3.a();
                                rr3VarA.e().m = false;
                                rr3VarA.a(e);
                                q01Var = new j01(e, null, null, 6);
                                F = r10Var6;
                                if (q01Var instanceof i01) {
                                }
                                fu.a((Closeable) F, (Throwable) null);
                                return q01Var;
                            }
                            if (guVar instanceof hu) {
                                if (!(guVar instanceof iu)) {
                                    throw new ok1();
                                }
                                o50 o50Var = ((iu) guVar).c;
                                kuVar.a = r10VarA2;
                                kuVar.b = r10Var5;
                                kuVar.c = null;
                                kuVar.d = null;
                                kuVar.e = null;
                                kuVar.f = null;
                                kuVar.i = 2;
                                objG = o50Var.G(kuVar);
                                if (objG != F) {
                                    r10Var6 = r10Var5;
                                    kuVar = r10VarA2;
                                    q01Var = (ja4) objG;
                                    r10VarA2 = kuVar;
                                    r10Var5 = r10Var6;
                                    F = r10Var5;
                                    kuVar = r10VarA2;
                                    if (q01Var instanceof i01) {
                                    }
                                    fu.a((Closeable) F, (Throwable) null);
                                }
                                return F;
                            }
                            q01Var = new q01(((hu) guVar).c);
                            F = r10Var5;
                            kuVar = r10VarA2;
                            if (q01Var instanceof i01) {
                            }
                            fu.a((Closeable) F, (Throwable) null);
                        } catch (Throwable th4) {
                            ng1Var2.b(null);
                            throw th4;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        r10Var3 = r10VarA2;
                        r10VarA2 = r10Var5;
                        r10Var3.b(th);
                        if (th instanceof la4) {
                        }
                    }
                } else if (i2 == 2) {
                    r10Var6 = kuVar.b;
                    kuVar = (rr3) kuVar.a;
                    try {
                        n32.b(objG);
                        r10Var6 = r10Var6;
                        q01Var = (ja4) objG;
                        r10VarA2 = kuVar;
                        r10Var5 = r10Var6;
                        F = r10Var5;
                        kuVar = r10VarA2;
                    } catch (Exception e2) {
                        e = e2;
                        rr3 rr3VarA2 = hs3.a();
                        rr3VarA2.e().m = false;
                        rr3VarA2.a(e);
                        q01Var = new j01(e, null, null, 6);
                        F = r10Var6;
                        if (q01Var instanceof i01) {
                        }
                        fu.a((Closeable) F, (Throwable) null);
                        return q01Var;
                    }
                    if (q01Var instanceof i01) {
                        xs3.a((i01) q01Var, false);
                    }
                    fu.a((Closeable) F, (Throwable) null);
                } else if (i2 == 3) {
                    ng1 ng1Var4 = kuVar.f;
                    e12 e12Var10 = kuVar.e;
                    e12Var = kuVar.d;
                    r10VarA = kuVar.c;
                    r10Var2 = (rr3) kuVar.b;
                    ou ouVar4 = (ou) kuVar.a;
                    try {
                        n32.b(objG);
                        ng1Var = ng1Var4;
                        e12Var2 = e12Var10;
                        r10Var4 = r10VarA;
                        r10VarA = r10Var2;
                        ouVar2 = ouVar4;
                    } catch (Throwable th6) {
                        th = th6;
                        try {
                            r10Var2.b(th);
                            if (th instanceof la4) {
                                throw th;
                            }
                            if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                r10Var2.a(th);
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
                    try {
                        try {
                            ouVar2.l();
                            e12Var.a = ouVar2.a(ouVar2.i, ouVar2.j);
                            huVar2 = ouVar2.i;
                            if (huVar2 != null || (huVar2.a() && !ouVar2.i().d)) {
                                iuVar2 = ouVar2.j;
                                if (iuVar2 != null || iuVar2.a()) {
                                    iu iuVarG22 = ouVar2.g();
                                    e12Var2.a = iuVarG22;
                                    ouVar2.j = iuVarG22;
                                } else {
                                    e12Var2.a = iuVar2;
                                    j03 j03Var3 = j03.a;
                                }
                            } else {
                                e12Var2.a = huVar2;
                                j03 j03Var4 = j03.a;
                            }
                            ng1Var.b(null);
                            hs3.a().e().t = new gh3(ouVar2.f(), (q11) e12Var.a, ouVar2.k());
                            guVar2 = (gu) e12Var2.a;
                            try {
                            } catch (Exception e3) {
                                e = e3;
                                r10Var7 = r10Var4;
                                kuVar = r10VarA;
                                rr3 rr3VarA3 = hs3.a();
                                rr3VarA3.e().m = false;
                                rr3VarA3.a(e);
                                q01Var = new j01(e, null, null, 6);
                                F = r10Var7;
                                if (q01Var instanceof i01) {
                                }
                                fu.a((Closeable) F, (Throwable) null);
                                return q01Var;
                            }
                            if (guVar2 instanceof hu) {
                                if (!(guVar2 instanceof iu)) {
                                    throw new ok1();
                                }
                                o50 o50Var2 = ((iu) guVar2).c;
                                kuVar.a = r10VarA;
                                kuVar.b = r10Var4;
                                kuVar.c = null;
                                kuVar.d = null;
                                kuVar.e = null;
                                kuVar.f = null;
                                kuVar.i = 4;
                                objG = o50Var2.G(kuVar);
                                if (objG != F) {
                                    r10Var7 = r10Var4;
                                    kuVar = r10VarA;
                                    q01Var = (ja4) objG;
                                    r10VarA = kuVar;
                                    r10Var4 = r10Var7;
                                    F = r10Var4;
                                    kuVar = r10VarA;
                                    if (q01Var instanceof i01) {
                                    }
                                    fu.a((Closeable) F, (Throwable) null);
                                }
                                return F;
                            }
                            q01Var = new q01(((hu) guVar2).c);
                            F = r10Var4;
                            kuVar = r10VarA;
                            if (q01Var instanceof i01) {
                            }
                            fu.a((Closeable) F, (Throwable) null);
                        } catch (Throwable th7) {
                            ng1Var.b(null);
                            throw th7;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        r10Var2 = r10VarA;
                        r10VarA = r10Var4;
                        r10Var2.b(th);
                        if (th instanceof la4) {
                        }
                    }
                } else {
                    if (i2 != 4) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    r10Var7 = kuVar.b;
                    kuVar = (rr3) kuVar.a;
                    try {
                        n32.b(objG);
                        r10Var7 = r10Var7;
                        q01Var = (ja4) objG;
                        r10VarA = kuVar;
                        r10Var4 = r10Var7;
                        F = r10Var4;
                        kuVar = r10VarA;
                    } catch (Exception e4) {
                        e = e4;
                        rr3 rr3VarA32 = hs3.a();
                        rr3VarA32.e().m = false;
                        rr3VarA32.a(e);
                        q01Var = new j01(e, null, null, 6);
                        F = r10Var7;
                        if (q01Var instanceof i01) {
                        }
                        fu.a((Closeable) F, (Throwable) null);
                        return q01Var;
                    }
                    if (q01Var instanceof i01) {
                        xs3.a((i01) q01Var, false);
                    }
                    fu.a((Closeable) F, (Throwable) null);
                }
                return q01Var;
            } catch (Throwable th9) {
                th = th9;
                r10Var3 = kuVar;
                r10VarA2 = F;
            }
        } catch (Throwable th10) {
            th = th10;
            r10Var2 = kuVar;
            r10VarA = F;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object b(ou ouVar, r10 r10Var) {
        lu luVar;
        ng1 ng1Var;
        Object obj;
        if (r10Var instanceof lu) {
            luVar = (lu) r10Var;
            int i = luVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                luVar.e = i - Integer.MIN_VALUE;
            } else {
                luVar = new lu(ouVar, r10Var);
            }
        }
        Object obj2 = luVar.c;
        Object objF = xz0.f();
        int i2 = luVar.e;
        if (i2 == 0) {
            n32.b(obj2);
            ng1Var = ouVar.h;
            luVar.a = ouVar;
            luVar.b = ng1Var;
            luVar.e = 1;
            if (ng1Var.c(null, luVar) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = luVar.b;
            ou ouVar2 = luVar.a;
            n32.b(obj2);
            ng1Var = ng1Var2;
            ouVar = ouVar2;
        }
        try {
            ouVar.l();
            hu huVar = ouVar.i;
            if (huVar == null || (huVar.a() && !ouVar.i().d)) {
                iu iuVar = ouVar.j;
                if (iuVar == null || iuVar.a()) {
                    ouVar.j = ouVar.g();
                }
                ng1Var.b(null);
                return null;
            }
            g83 g83Var = ouVar.e;
            s11 s11Var = s11.CUI_NAME_SIGNAL;
            List listL = tv.l();
            ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
            if (hs3.b().a == null) {
                tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                try {
                    hs3.a().e().t = new gh3(ouVar.f(), huVar.a() ? q11.STALE : q11.CACHED, ouVar.k());
                    obj = huVar.c;
                    if (obj instanceof i01) {
                        xs3.a((i01) obj, false);
                    }
                    fu.a(tu2VarA, (Throwable) null);
                } catch (Throwable th) {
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
                rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
                try {
                    hs3.a().e().t = new gh3(ouVar.f(), huVar.a() ? q11.STALE : q11.CACHED, ouVar.k());
                    obj = huVar.c;
                    if (obj instanceof i01) {
                        xs3.a((i01) obj, false);
                    }
                    fu.a(rr3VarA, (Throwable) null);
                } catch (Throwable th2) {
                    try {
                        rr3VarA.b(th2);
                        if (th2 instanceof la4) {
                            throw th2;
                        }
                        if (!(th2 instanceof dw2) && !(th2 instanceof CancellationException)) {
                            rr3VarA.a(th2);
                        }
                        if (th2 instanceof dw2) {
                            throw new i21((dw2) th2);
                        }
                        if (th2 instanceof CancellationException) {
                            throw new wz0(th2);
                        }
                        if (th2 instanceof w01) {
                            throw th2;
                        }
                        throw new b01(th2);
                    } finally {
                    }
                }
            }
            ng1Var.b(null);
            return obj;
        } catch (Throwable th3) {
            ng1Var.b(null);
            throw th3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object c(ou ouVar, r10 r10Var) {
        nu nuVar;
        if (r10Var instanceof nu) {
            nuVar = (nu) r10Var;
            int i = nuVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                nuVar.c = i - Integer.MIN_VALUE;
            } else {
                nuVar = new nu(ouVar, r10Var);
            }
        }
        Object obj = nuVar.a;
        Object objF = xz0.f();
        int i2 = nuVar.c;
        if (i2 == 0) {
            n32.b(obj);
            if (ouVar.i().e) {
                nuVar.c = 1;
                if (ouVar.v(nuVar) == objF) {
                    return objF;
                }
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        return new q01(j03.a);
    }

    public final iu g() {
        o20 o20Var = this.d;
        ju juVar = new ju(this, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        return new iu(zn.b(o20Var, sb0Var, (s20) null, new vs3(juVar, null), 2, (Object) null), this.c, s80.b.a());
    }

    public final qu i() {
        ex0 ex0Var = this.f;
        y11 y11VarF = f();
        ex0Var.getClass();
        y11VarF.getClass();
        ex0Var.getClass();
        JsonObject jsonObject = ex0.H;
        jsonObject.getClass();
        pr prVar = yr.i;
        JsonObject jsonObject2 = (JsonObject) ex0Var.a("gads:caching_signal_source_ttls_ms", jsonObject, prVar);
        a aVar = s80.b;
        long jB = defpackage.xn3.b(jsonObject2, jsonObject, y11VarF, ((s80) ex0Var.a("gads:default_signal_ttl", hc4.a(30, defpackage.w80.e, "gads:default_signal_ttl", "key"), yr.j)).W());
        JsonObject jsonObject3 = ex0.E;
        jsonObject3.getClass();
        boolean zC = defpackage.xn3.c((JsonObject) ex0Var.a("gads:caching_signal_source_automatic_refreshes", jsonObject3, prVar), jsonObject3, y11VarF);
        JsonObject jsonObject4 = ex0.G;
        jsonObject4.getClass();
        long jB2 = defpackage.xn3.b((JsonObject) ex0Var.a("gads:caching_signal_source_refresh_buffers_ms", jsonObject4, prVar), jsonObject4, y11VarF, u80.s(0, defpackage.w80.d));
        JsonObject jsonObject5 = ex0.F;
        jsonObject5.getClass();
        boolean zC2 = defpackage.xn3.c((JsonObject) ex0Var.a("gads:caching_signal_source_stale_results_enabled", jsonObject5, prVar), jsonObject5, y11VarF);
        JsonObject jsonObject6 = ex0.I;
        jsonObject6.getClass();
        boolean zC3 = defpackage.xn3.c((JsonObject) ex0Var.a("gads:caching_signal_source_initialization_enabled", jsonObject6, prVar), jsonObject6, y11VarF);
        JsonObject jsonObject7 = ex0.J;
        jsonObject7.getClass();
        return new qu(jB, zC, jB2, zC2, zC3, defpackage.xn3.c((JsonObject) ex0Var.a("gads:caching_signal_source_background_refresh_enabled", jsonObject7, prVar), jsonObject7, y11VarF));
    }

    public final gf3 k() {
        r5 r5VarV = gf3.v();
        r5VarV.getClass();
        r5VarV.getClass();
        r5VarV.h(i().b);
        r5VarV.i(i().d);
        vz0 vz0VarB = r5VarV.b();
        vz0VarB.getClass();
        return (gf3) vz0VarB;
    }

    public final void l() {
        long jN;
        if ((!this.g.i() || i().f) && i().b && this.k == null) {
            hu huVar = this.i;
            if (huVar != null) {
                long j = huVar.b;
                a aVar = s80.b;
                this.c.getClass();
                jN = s80.N(j, u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d));
            } else {
                jN = i().a;
            }
            this.k = zn.d(this.d, (a20) null, (s20) null, new mu(s80.N(jN, i().c), this, null), 3, (Object) null);
        }
    }

    @Override // ads_mobile_sdk.nc1
    public Object u(r10 r10Var) {
        return c(this, r10Var);
    }

    public Object v(r10 r10Var) {
        return b(this, r10Var);
    }

    @Override // defpackage.z54
    public final Object b(r10 r10Var) {
        return a(this, r10Var);
    }

    public final q11 a(hu huVar, iu iuVar) {
        if (huVar != null && !huVar.a()) {
            return q11.CACHED;
        }
        if (huVar != null && huVar.a() && i().d) {
            return q11.STALE;
        }
        if (iuVar != null) {
            return q11.UPDATING;
        }
        return q11.EXPIRED;
    }
}
