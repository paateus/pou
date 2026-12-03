package ads_mobile_sdk;

import defpackage.ja4;
import defpackage.la4;
import defpackage.u04;
import java.io.Closeable;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class n72 {
    public final g83 a;
    public final iz3 b;
    public final defpackage.ik3 c;
    public r31 d;

    public n72(g83 g83Var, iz3 iz3Var, defpackage.ik3 ik3Var) {
        g83Var.getClass();
        iz3Var.getClass();
        ik3Var.getClass();
        this.a = g83Var;
        this.b = iz3Var;
        this.c = ik3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0184 A[Catch: all -> 0x0057, TryCatch #7 {all -> 0x0057, blocks: (B:119:0x01b8, B:121:0x01bc, B:22:0x0052, B:104:0x017e, B:106:0x0184, B:107:0x0187, B:109:0x018e, B:112:0x019f), top: B:174:0x0052 }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0187 A[Catch: all -> 0x0057, TRY_LEAVE, TryCatch #7 {all -> 0x0057, blocks: (B:119:0x01b8, B:121:0x01bc, B:22:0x0052, B:104:0x017e, B:106:0x0184, B:107:0x0187, B:109:0x018e, B:112:0x019f), top: B:174:0x0052 }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01bc A[Catch: all -> 0x0057, TRY_LEAVE, TryCatch #7 {all -> 0x0057, blocks: (B:119:0x01b8, B:121:0x01bc, B:22:0x0052, B:104:0x017e, B:106:0x0184, B:107:0x0187, B:109:0x018e, B:112:0x019f), top: B:174:0x0052 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01da A[Catch: all -> 0x01e6, TryCatch #5 {all -> 0x01e6, blocks: (B:134:0x01d3, B:136:0x01da, B:138:0x01de, B:140:0x01e2, B:143:0x01e9, B:145:0x01ed, B:147:0x01f1, B:149:0x01f5, B:150:0x01f6, B:151:0x01fb, B:152:0x01fc, B:153:0x0203, B:154:0x0204, B:155:0x020b, B:156:0x020c), top: B:171:0x01d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x020c A[Catch: all -> 0x01e6, TRY_LEAVE, TryCatch #5 {all -> 0x01e6, blocks: (B:134:0x01d3, B:136:0x01da, B:138:0x01de, B:140:0x01e2, B:143:0x01e9, B:145:0x01ed, B:147:0x01f1, B:149:0x01f5, B:150:0x01f6, B:151:0x01fb, B:152:0x01fc, B:153:0x0203, B:154:0x0204, B:155:0x020b, B:156:0x020c), top: B:171:0x01d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00cb A[Catch: all -> 0x0074, TryCatch #3 {all -> 0x0074, blocks: (B:57:0x00ff, B:59:0x0103, B:32:0x0070, B:43:0x00c5, B:45:0x00cb, B:46:0x00ce, B:48:0x00d5, B:50:0x00e5), top: B:167:0x0070 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ce A[Catch: all -> 0x0074, TRY_LEAVE, TryCatch #3 {all -> 0x0074, blocks: (B:57:0x00ff, B:59:0x0103, B:32:0x0070, B:43:0x00c5, B:45:0x00cb, B:46:0x00ce, B:48:0x00d5, B:50:0x00e5), top: B:167:0x0070 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0103 A[Catch: all -> 0x0074, TRY_LEAVE, TryCatch #3 {all -> 0x0074, blocks: (B:57:0x00ff, B:59:0x0103, B:32:0x0070, B:43:0x00c5, B:45:0x00cb, B:46:0x00ce, B:48:0x00d5, B:50:0x00e5), top: B:167:0x0070 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0121 A[Catch: all -> 0x012d, TryCatch #10 {all -> 0x012d, blocks: (B:72:0x011a, B:74:0x0121, B:76:0x0125, B:78:0x0129, B:81:0x0130, B:83:0x0134, B:85:0x0138, B:87:0x013c, B:88:0x013d, B:89:0x0142, B:90:0x0143, B:91:0x014a, B:92:0x014b, B:93:0x0152, B:94:0x0153), top: B:180:0x011a }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0153 A[Catch: all -> 0x012d, TRY_LEAVE, TryCatch #10 {all -> 0x012d, blocks: (B:72:0x011a, B:74:0x0121, B:76:0x0125, B:78:0x0129, B:81:0x0130, B:83:0x0134, B:85:0x0138, B:87:0x013c, B:88:0x013d, B:89:0x0142, B:90:0x0143, B:91:0x014a, B:92:0x014b, B:93:0x0152, B:94:0x0153), top: B:180:0x011a }] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v25, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v15, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v7, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(n72 n72Var, r10 r10Var) {
        l72 l72Var;
        rr3 rr3VarA;
        Closeable closeable;
        rr3 rr3Var;
        Closeable closeable2;
        tu2 tu2VarA;
        Closeable closeable3;
        Closeable closeable4;
        ?? r6;
        ja4 ja4Var;
        n72 n72Var2;
        r31 r31Var;
        ?? r4;
        Object q01Var;
        tu2 tu2Var;
        ja4 ja4Var2;
        n72 n72Var3;
        r31 r31Var2;
        rr3 rr3Var2;
        Object q01Var2;
        n72 n72Var4 = n72Var;
        if (r10Var instanceof l72) {
            l72Var = (l72) r10Var;
            int i = l72Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                l72Var.g = i - Integer.MIN_VALUE;
            } else {
                l72Var = new l72(n72Var4, r10Var);
            }
        }
        Object obj = l72Var.e;
        Object objF = xz0.f();
        int i2 = l72Var.g;
        if (i2 == 0) {
            n32.b(obj);
            g83 g83Var = n72Var4.a;
            s11 s11Var = s11.CUI_NAME_NATIVE_1_5_CLICK_WEBVIEW_CREATE;
            List listL = tv.l();
            ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
            if (hs3.b().a == null) {
                tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                try {
                    iz3 iz3Var = n72Var4.b;
                    v14 v14Var = new v14(u14.a, 0, 0, 14);
                    l72Var.a = n72Var4;
                    l72Var.b = tu2VarA;
                    l72Var.c = tu2VarA;
                    l72Var.g = 1;
                    Object objA = iz3Var.a(v14Var, null, true, l72Var);
                    if (objA != objF) {
                        tu2 tu2Var2 = tu2VarA;
                        obj = objA;
                        closeable4 = tu2Var2;
                        r6 = tu2Var2;
                        ja4Var = (ja4) obj;
                        if (!(ja4Var instanceof i01)) {
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    closeable3 = tu2VarA;
                    tu2VarA.b(th);
                    if (!(th instanceof la4)) {
                    }
                }
            } else {
                rr3VarA = hs3.a(s11Var, tv.l(), true);
                try {
                    iz3 iz3Var2 = n72Var4.b;
                    v14 v14Var2 = new v14(u14.a, 0, 0, 14);
                    l72Var.a = n72Var4;
                    l72Var.b = rr3VarA;
                    l72Var.c = rr3VarA;
                    l72Var.g = 3;
                    Object objA2 = iz3Var2.a(v14Var2, null, true, l72Var);
                    if (objA2 != objF) {
                        rr3Var = rr3VarA;
                        obj = objA2;
                        closeable2 = rr3Var;
                        ja4Var2 = (ja4) obj;
                        if (!(ja4Var2 instanceof i01)) {
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    closeable = rr3VarA;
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
                }
            }
            return objF;
        }
        if (i2 == 1) {
            closeable4 = l72Var.c;
            r6 = l72Var.b;
            n72Var4 = l72Var.a;
            try {
                n32.b(obj);
                r6 = r6;
                ja4Var = (ja4) obj;
                if (!(ja4Var instanceof i01)) {
                    q01Var = (i01) ja4Var;
                    r6 = r6;
                    if (q01Var instanceof i01) {
                    }
                    fu.a(closeable4, (Throwable) null);
                    return q01Var;
                }
                ja4Var.getClass();
                try {
                    r31 r31Var3 = (r31) ((q01) ja4Var).b;
                    defpackage.ik3 ik3Var = n72Var4.c;
                    u04 u04VarC = r31Var3.c();
                    l72Var.a = n72Var4;
                    l72Var.b = r6;
                    l72Var.c = closeable4;
                    l72Var.d = r31Var3;
                    l72Var.g = 2;
                    if (ik3Var.a(u04VarC, l72Var) != objF) {
                        n72Var2 = n72Var4;
                        r31Var = r31Var3;
                        closeable3 = closeable4;
                        r4 = r6;
                        r31Var.setVisibility(8);
                        n72Var2.d = r31Var;
                        q01Var = new q01(r31Var);
                        r6 = r4;
                        closeable4 = closeable3;
                        if (q01Var instanceof i01) {
                        }
                        fu.a(closeable4, (Throwable) null);
                        return q01Var;
                    }
                    return objF;
                } catch (Throwable th3) {
                    th = th3;
                    closeable3 = closeable4;
                    tu2Var = r6;
                    tu2VarA = tu2Var;
                    tu2VarA.b(th);
                    if (!(th instanceof la4)) {
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                closeable3 = closeable4;
                tu2Var = r6;
                tu2VarA = tu2Var;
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
        } else if (i2 == 2) {
            r31Var = l72Var.d;
            closeable3 = l72Var.c;
            r4 = l72Var.b;
            n72Var2 = l72Var.a;
            try {
                n32.b(obj);
                r4 = r4;
                r31Var.setVisibility(8);
                n72Var2.d = r31Var;
                q01Var = new q01(r31Var);
                r6 = r4;
                closeable4 = closeable3;
                if (q01Var instanceof i01) {
                    xs3.a((i01) q01Var, false);
                }
                fu.a(closeable4, (Throwable) null);
                return q01Var;
            } catch (Throwable th5) {
                th = th5;
                tu2VarA = r4;
                try {
                    tu2VarA.b(th);
                    if (!(th instanceof la4)) {
                    }
                } finally {
                }
            }
        } else if (i2 == 3) {
            closeable2 = l72Var.c;
            rr3Var = l72Var.b;
            n72Var4 = l72Var.a;
            try {
                n32.b(obj);
                ja4Var2 = (ja4) obj;
                if (!(ja4Var2 instanceof i01)) {
                    q01Var2 = (i01) ja4Var2;
                    if (q01Var2 instanceof i01) {
                    }
                    fu.a(closeable2, (Throwable) null);
                    return q01Var2;
                }
                ja4Var2.getClass();
                try {
                    r31 r31Var4 = (r31) ((q01) ja4Var2).b;
                    defpackage.ik3 ik3Var2 = n72Var4.c;
                    u04 u04VarC2 = r31Var4.c();
                    l72Var.a = n72Var4;
                    l72Var.b = rr3Var;
                    l72Var.c = closeable2;
                    l72Var.d = r31Var4;
                    l72Var.g = 4;
                    if (ik3Var2.a(u04VarC2, l72Var) != objF) {
                        n72Var3 = n72Var4;
                        r31Var2 = r31Var4;
                        closeable = closeable2;
                        rr3Var2 = rr3Var;
                        r31Var2.setVisibility(8);
                        n72Var3.d = r31Var2;
                        q01Var2 = new q01(r31Var2);
                        rr3Var = rr3Var2;
                        closeable2 = closeable;
                        if (q01Var2 instanceof i01) {
                        }
                        fu.a(closeable2, (Throwable) null);
                        return q01Var2;
                    }
                    return objF;
                } catch (Throwable th6) {
                    th = th6;
                    closeable = closeable2;
                    rr3VarA = rr3Var;
                    rr3VarA.b(th);
                    if (!(th instanceof la4)) {
                    }
                }
            } catch (Throwable th7) {
                th = th7;
                closeable = closeable2;
                rr3VarA = rr3Var;
                rr3VarA.b(th);
                if (!(th instanceof la4)) {
                }
            }
        } else {
            if (i2 != 4) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            r31Var2 = l72Var.d;
            closeable = l72Var.c;
            rr3Var2 = l72Var.b;
            n72Var3 = l72Var.a;
            try {
                n32.b(obj);
                r31Var2.setVisibility(8);
                n72Var3.d = r31Var2;
                q01Var2 = new q01(r31Var2);
                rr3Var = rr3Var2;
                closeable2 = closeable;
                if (q01Var2 instanceof i01) {
                    xs3.a((i01) q01Var2, false);
                }
                fu.a(closeable2, (Throwable) null);
                return q01Var2;
            } catch (Throwable th8) {
                th = th8;
                rr3VarA = rr3Var2;
                try {
                    rr3VarA.b(th);
                    if (!(th instanceof la4)) {
                    }
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object b(n72 n72Var, r10 r10Var) {
        m72 m72Var;
        if (r10Var instanceof m72) {
            m72Var = (m72) r10Var;
            int i = m72Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                m72Var.d = i - Integer.MIN_VALUE;
            } else {
                m72Var = new m72(n72Var, r10Var);
            }
        }
        Object obj = m72Var.b;
        Object objF = xz0.f();
        int i2 = m72Var.d;
        if (i2 == 0) {
            n32.b(obj);
            r31 r31Var = n72Var.d;
            if (r31Var != null) {
                m72Var.a = n72Var;
                m72Var.d = 1;
                if (r31Var.a((r10) m72Var) == objF) {
                    return objF;
                }
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n72Var = m72Var.a;
            n32.b(obj);
        }
        n72Var.d = null;
        return j03.a;
    }
}
