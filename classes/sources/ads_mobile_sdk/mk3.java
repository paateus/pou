package ads_mobile_sdk;

import defpackage.ja4;
import defpackage.la4;
import defpackage.pa4;
import defpackage.u04;
import java.io.Closeable;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class mk3 extends rp0 implements defpackage.g44 {
    public final o20 d;
    public final o20 e;
    public final ex0 f;
    public final iz3 g;
    public final pa4 h;
    public final defpackage.n04 i;
    public final g83 j;

    public mk3(o20 o20Var, o20 o20Var2, ex0 ex0Var, iz3 iz3Var, pa4 pa4Var, defpackage.n04 n04Var, g83 g83Var) {
        o20Var.getClass();
        o20Var2.getClass();
        ex0Var.getClass();
        iz3Var.getClass();
        pa4Var.getClass();
        n04Var.getClass();
        g83Var.getClass();
        this.d = o20Var;
        this.e = o20Var2;
        this.f = ex0Var;
        this.g = iz3Var;
        this.h = pa4Var;
        this.i = n04Var;
        this.j = g83Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01ec A[Catch: all -> 0x0062, TRY_LEAVE, TryCatch #2 {all -> 0x0062, blocks: (B:23:0x005d, B:103:0x01e6, B:105:0x01ec, B:108:0x01f8), top: B:155:0x005d }] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01f8 A[Catch: all -> 0x0062, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0062, blocks: (B:23:0x005d, B:103:0x01e6, B:105:0x01ec, B:108:0x01f8), top: B:155:0x005d }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0247 A[Catch: all -> 0x0042, TryCatch #4 {all -> 0x0042, blocks: (B:13:0x003c, B:116:0x0241, B:118:0x0247, B:119:0x0261), top: B:158:0x003c }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0261 A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #4 {all -> 0x0042, blocks: (B:13:0x003c, B:116:0x0241, B:118:0x0247, B:119:0x0261), top: B:158:0x003c }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0287 A[Catch: all -> 0x0293, TryCatch #7 {all -> 0x0293, blocks: (B:125:0x0280, B:127:0x0287, B:129:0x028b, B:131:0x028f, B:134:0x0296, B:136:0x029a, B:138:0x029e, B:140:0x02a2, B:141:0x02a3, B:142:0x02a8, B:143:0x02a9, B:144:0x02b0, B:145:0x02b1, B:146:0x02b8, B:147:0x02b9), top: B:162:0x0280 }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02b9 A[Catch: all -> 0x0293, TRY_LEAVE, TryCatch #7 {all -> 0x0293, blocks: (B:125:0x0280, B:127:0x0287, B:129:0x028b, B:131:0x028f, B:134:0x0296, B:136:0x029a, B:138:0x029e, B:140:0x02a2, B:141:0x02a3, B:142:0x02a8, B:143:0x02a9, B:144:0x02b0, B:145:0x02b1, B:146:0x02b8, B:147:0x02b9), top: B:162:0x0280 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ed A[Catch: all -> 0x0092, TRY_LEAVE, TryCatch #1 {all -> 0x0092, blocks: (B:38:0x008e, B:49:0x00e7, B:51:0x00ed, B:54:0x00f9), top: B:154:0x008e }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f9 A[Catch: all -> 0x0092, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0092, blocks: (B:38:0x008e, B:49:0x00e7, B:51:0x00ed, B:54:0x00f9), top: B:154:0x008e }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x014a A[Catch: all -> 0x0073, TryCatch #6 {all -> 0x0073, blocks: (B:28:0x006d, B:62:0x0144, B:64:0x014a, B:65:0x0164), top: B:161:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0164 A[Catch: all -> 0x0073, TRY_LEAVE, TryCatch #6 {all -> 0x0073, blocks: (B:28:0x006d, B:62:0x0144, B:64:0x014a, B:65:0x0164), top: B:161:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0189 A[Catch: all -> 0x0195, TryCatch #8 {all -> 0x0195, blocks: (B:71:0x0182, B:73:0x0189, B:75:0x018d, B:77:0x0191, B:80:0x0198, B:82:0x019c, B:84:0x01a0, B:86:0x01a4, B:87:0x01a5, B:88:0x01aa, B:89:0x01ab, B:90:0x01b2, B:91:0x01b3, B:92:0x01ba, B:93:0x01bb), top: B:163:0x0182 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01bb A[Catch: all -> 0x0195, TRY_LEAVE, TryCatch #8 {all -> 0x0195, blocks: (B:71:0x0182, B:73:0x0189, B:75:0x018d, B:77:0x0191, B:80:0x0198, B:82:0x019c, B:84:0x01a0, B:86:0x01a4, B:87:0x01a5, B:88:0x01aa, B:89:0x01ab, B:90:0x01b2, B:91:0x01b3, B:92:0x01ba, B:93:0x01bb), top: B:163:0x0182 }] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r4v17, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v2, types: [ads_mobile_sdk.rr3, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v23, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(mk3 mk3Var, r10 r10Var) {
        kk3 kk3Var;
        ?? A;
        rr3 rr3Var;
        tu2 tu2VarA;
        Closeable closeable;
        rr3 rr3Var2;
        Closeable closeable2;
        ja4 ja4Var;
        rr3 rr3Var3;
        mk3 mk3Var2;
        r31 r31Var;
        ?? r4;
        mk3 mk3Var3;
        Object q01Var;
        Closeable closeable3;
        ja4 ja4Var2;
        rr3 rr3Var4;
        mk3 mk3Var4;
        r31 r31Var2;
        Closeable closeable4;
        Closeable closeable5;
        rr3 rr3Var5;
        mk3 mk3Var5;
        Object q01Var2;
        mk3 mk3Var6 = mk3Var;
        if (r10Var instanceof kk3) {
            kk3Var = (kk3) r10Var;
            int i = kk3Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                kk3Var.g = i - Integer.MIN_VALUE;
            } else {
                kk3Var = new kk3(mk3Var6, r10Var);
            }
        }
        Object objA = kk3Var.e;
        Object objF = xz0.f();
        switch (kk3Var.g) {
            case 0:
                n32.b(objA);
                g83 g83Var = mk3Var6.j;
                s11 s11Var = s11.CUI_NAME_LOAD_NATIVE_JS_ENGINE;
                List listL = tv.l();
                ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
                if (hs3.b().a == null) {
                    tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                    try {
                        iz3 iz3Var = mk3Var6.g;
                        v14 v14Var = new v14(u14.a, 0, 0, 14);
                        pa4 pa4Var = mk3Var6.h;
                        kk3Var.a = mk3Var6;
                        kk3Var.b = tu2VarA;
                        kk3Var.c = tu2VarA;
                        kk3Var.g = 1;
                        Object objA2 = iz3Var.a(v14Var, pa4Var, false, kk3Var);
                        if (objA2 != objF) {
                            rr3Var2 = tu2VarA;
                            objA = objA2;
                            closeable2 = rr3Var2;
                            ja4Var = (ja4) objA;
                            if (!(ja4Var instanceof i01)) {
                                i01 i01Var = (i01) ja4Var;
                                xs3.a(i01Var, false);
                                xs3.a(i01Var, false);
                                fu.a(closeable2, (Throwable) null);
                                return i01Var;
                            }
                            ja4Var.getClass();
                            r31 r31Var3 = (r31) ((q01) ja4Var).b;
                            r31Var3.setWillNotDraw(true);
                            defpackage.n04 n04Var = mk3Var6.i;
                            pa4 pa4Var2 = mk3Var6.h;
                            kk3Var.a = mk3Var6;
                            kk3Var.b = rr3Var2;
                            kk3Var.c = closeable2;
                            kk3Var.d = r31Var3;
                            kk3Var.g = 2;
                            if (n04Var.a(pa4Var2, kk3Var) != objF) {
                                rr3Var3 = rr3Var2;
                                mk3Var2 = mk3Var6;
                                r31Var = r31Var3;
                                ex0 ex0Var = mk3Var2.f;
                                ex0Var.getClass();
                                String str = (String) ex0Var.a("gads:native:engine_url_with_protocol", "https://googleads.g.doubleclick.net/mads/static/mad/sdk/native/native_ads.html", yr.o);
                                kk3Var.a = mk3Var2;
                                kk3Var.b = rr3Var3;
                                kk3Var.c = closeable2;
                                kk3Var.d = r31Var;
                                kk3Var.g = 3;
                                objA = r31Var.c(str, kk3Var);
                                if (objA != objF) {
                                    closeable = closeable2;
                                    mk3Var3 = mk3Var2;
                                    r31 r31Var4 = r31Var;
                                    q01Var = (ja4) objA;
                                    if (q01Var instanceof i01) {
                                        q01Var = new q01(new fl1(r31Var4, mk3Var3.d, mk3Var3.e, mk3Var3.j, mk3Var3.f, false));
                                    } else {
                                        zn.d(mk3Var3.d, rk1.b, (s20) null, new lk3(r31Var4, null), 2, (Object) null);
                                        xs3.a((i01) q01Var, false);
                                    }
                                    fu.a(closeable, (Throwable) null);
                                    return q01Var;
                                }
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        closeable = tu2VarA;
                        try {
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
                        } finally {
                        }
                    }
                } else {
                    A = hs3.a(s11Var, tv.l(), true);
                    try {
                        iz3 iz3Var2 = mk3Var6.g;
                        v14 v14Var2 = new v14(u14.a, 0, 0, 14);
                        pa4 pa4Var3 = mk3Var6.h;
                        kk3Var.a = mk3Var6;
                        kk3Var.b = A;
                        kk3Var.c = A;
                        kk3Var.g = 4;
                        objA = iz3Var2.a(v14Var2, pa4Var3, false, kk3Var);
                        if (objA != objF) {
                            rr3Var = A;
                            closeable3 = A;
                            ja4Var2 = (ja4) objA;
                            if (!(ja4Var2 instanceof i01)) {
                                i01 i01Var2 = (i01) ja4Var2;
                                xs3.a(i01Var2, false);
                                xs3.a(i01Var2, false);
                                fu.a(closeable3, (Throwable) null);
                                return i01Var2;
                            }
                            ja4Var2.getClass();
                            r31 r31Var5 = (r31) ((q01) ja4Var2).b;
                            r31Var5.setWillNotDraw(true);
                            defpackage.n04 n04Var2 = mk3Var6.i;
                            pa4 pa4Var4 = mk3Var6.h;
                            kk3Var.a = mk3Var6;
                            kk3Var.b = rr3Var;
                            kk3Var.c = closeable3;
                            kk3Var.d = r31Var5;
                            kk3Var.g = 5;
                            if (n04Var2.a(pa4Var4, kk3Var) != objF) {
                                rr3Var4 = rr3Var;
                                mk3Var4 = mk3Var6;
                                r31Var2 = r31Var5;
                                closeable4 = closeable3;
                                ex0 ex0Var2 = mk3Var4.f;
                                ex0Var2.getClass();
                                String str2 = (String) ex0Var2.a("gads:native:engine_url_with_protocol", "https://googleads.g.doubleclick.net/mads/static/mad/sdk/native/native_ads.html", yr.o);
                                kk3Var.a = mk3Var4;
                                kk3Var.b = rr3Var4;
                                kk3Var.c = closeable4;
                                kk3Var.d = r31Var2;
                                kk3Var.g = 6;
                                objA = r31Var2.c(str2, kk3Var);
                                if (objA != objF) {
                                    closeable5 = closeable4;
                                    mk3Var5 = mk3Var4;
                                    r31 r31Var6 = r31Var2;
                                    q01Var2 = (ja4) objA;
                                    if (q01Var2 instanceof i01) {
                                        q01Var2 = new q01(new fl1(r31Var6, mk3Var5.d, mk3Var5.e, mk3Var5.j, mk3Var5.f, false));
                                    } else {
                                        zn.d(mk3Var5.d, rk1.b, (s20) null, new lk3(r31Var6, null), 2, (Object) null);
                                        xs3.a((i01) q01Var2, false);
                                    }
                                    fu.a(closeable5, (Throwable) null);
                                    return q01Var2;
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        rr3Var = A;
                        try {
                            rr3Var.b(th);
                            if (!(th instanceof la4)) {
                            }
                        } finally {
                        }
                    }
                }
                return objF;
            case 1:
                closeable2 = kk3Var.c;
                rr3Var2 = kk3Var.b;
                mk3Var6 = kk3Var.a;
                try {
                    n32.b(objA);
                    ja4Var = (ja4) objA;
                    if (!(ja4Var instanceof i01)) {
                    }
                } catch (Throwable th3) {
                    th = th3;
                    closeable = closeable2;
                    r4 = rr3Var2;
                    tu2VarA = r4;
                    tu2VarA.b(th);
                    if (!(th instanceof la4)) {
                    }
                }
                break;
            case 2:
                r31Var = kk3Var.d;
                closeable2 = kk3Var.c;
                rr3Var3 = kk3Var.b;
                mk3Var2 = kk3Var.a;
                try {
                    n32.b(objA);
                    ex0 ex0Var3 = mk3Var2.f;
                    ex0Var3.getClass();
                    String str3 = (String) ex0Var3.a("gads:native:engine_url_with_protocol", "https://googleads.g.doubleclick.net/mads/static/mad/sdk/native/native_ads.html", yr.o);
                    kk3Var.a = mk3Var2;
                    kk3Var.b = rr3Var3;
                    kk3Var.c = closeable2;
                    kk3Var.d = r31Var;
                    kk3Var.g = 3;
                    objA = r31Var.c(str3, kk3Var);
                    if (objA != objF) {
                    }
                    return objF;
                } catch (Throwable th4) {
                    th = th4;
                    closeable = closeable2;
                    r4 = rr3Var3;
                    tu2VarA = r4;
                    tu2VarA.b(th);
                    if (!(th instanceof la4)) {
                    }
                }
                break;
            case 3:
                r31Var = kk3Var.d;
                closeable = kk3Var.c;
                r4 = kk3Var.b;
                mk3Var3 = kk3Var.a;
                try {
                    n32.b(objA);
                    r31 r31Var42 = r31Var;
                    q01Var = (ja4) objA;
                    if (q01Var instanceof i01) {
                    }
                    fu.a(closeable, (Throwable) null);
                    return q01Var;
                } catch (Throwable th5) {
                    th = th5;
                    tu2VarA = r4;
                    tu2VarA.b(th);
                    if (!(th instanceof la4)) {
                    }
                }
                break;
            case 4:
                A = kk3Var.c;
                rr3Var = kk3Var.b;
                mk3Var6 = kk3Var.a;
                try {
                    n32.b(objA);
                    closeable3 = A;
                    ja4Var2 = (ja4) objA;
                    if (!(ja4Var2 instanceof i01)) {
                    }
                } catch (Throwable th6) {
                    th = th6;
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
                }
                break;
            case 5:
                r31Var2 = kk3Var.d;
                closeable4 = kk3Var.c;
                rr3Var4 = kk3Var.b;
                mk3Var4 = kk3Var.a;
                try {
                    n32.b(objA);
                    closeable4 = closeable4;
                    ex0 ex0Var22 = mk3Var4.f;
                    ex0Var22.getClass();
                    String str22 = (String) ex0Var22.a("gads:native:engine_url_with_protocol", "https://googleads.g.doubleclick.net/mads/static/mad/sdk/native/native_ads.html", yr.o);
                    kk3Var.a = mk3Var4;
                    kk3Var.b = rr3Var4;
                    kk3Var.c = closeable4;
                    kk3Var.d = r31Var2;
                    kk3Var.g = 6;
                    objA = r31Var2.c(str22, kk3Var);
                    if (objA != objF) {
                    }
                    return objF;
                } catch (Throwable th7) {
                    th = th7;
                    closeable5 = closeable4;
                    rr3Var5 = rr3Var4;
                    rr3Var = rr3Var5;
                    A = closeable5;
                    rr3Var.b(th);
                    if (!(th instanceof la4)) {
                    }
                }
                break;
            case 6:
                r31Var2 = kk3Var.d;
                closeable5 = kk3Var.c;
                rr3Var5 = kk3Var.b;
                mk3Var5 = kk3Var.a;
                try {
                    n32.b(objA);
                    r31 r31Var62 = r31Var2;
                    q01Var2 = (ja4) objA;
                    if (q01Var2 instanceof i01) {
                    }
                    fu.a(closeable5, (Throwable) null);
                    return q01Var2;
                } catch (Throwable th8) {
                    th = th8;
                    rr3Var = rr3Var5;
                    A = closeable5;
                    rr3Var.b(th);
                    if (!(th instanceof la4)) {
                    }
                }
                break;
            default:
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    @Override // ads_mobile_sdk.rp0
    public final Object a(String str, r10 r10Var) {
        return a(this, r10Var);
    }

    @Override // defpackage.g44
    public final u04 a() {
        return this.h;
    }
}
