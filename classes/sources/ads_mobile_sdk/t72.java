package ads_mobile_sdk;

import defpackage.ja4;
import defpackage.la4;
import defpackage.q54;
import defpackage.u04;
import java.io.Closeable;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class t72 {
    public final g83 a;
    public final iz3 b;
    public final q54 c;

    public t72(g83 g83Var, iz3 iz3Var, q54 q54Var) {
        g83Var.getClass();
        iz3Var.getClass();
        q54Var.getClass();
        this.a = g83Var;
        this.b = iz3Var;
        this.c = q54Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01d3 A[Catch: all -> 0x0045, TRY_LEAVE, TryCatch #5 {all -> 0x0045, blocks: (B:15:0x0040, B:100:0x01c4, B:101:0x01cf, B:103:0x01d3), top: B:147:0x0040 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01f0 A[Catch: all -> 0x01fc, TryCatch #11 {all -> 0x01fc, blocks: (B:111:0x01e9, B:113:0x01f0, B:115:0x01f4, B:117:0x01f8, B:120:0x01ff, B:122:0x0203, B:124:0x0207, B:126:0x020b, B:127:0x020c, B:128:0x0211, B:129:0x0212, B:130:0x0219, B:131:0x021a, B:132:0x0221, B:133:0x0222), top: B:157:0x01e9 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0222 A[Catch: all -> 0x01fc, TRY_LEAVE, TryCatch #11 {all -> 0x01fc, blocks: (B:111:0x01e9, B:113:0x01f0, B:115:0x01f4, B:117:0x01f8, B:120:0x01ff, B:122:0x0203, B:124:0x0207, B:126:0x020b, B:127:0x020c, B:128:0x0211, B:129:0x0212, B:130:0x0219, B:131:0x021a, B:132:0x0221, B:133:0x0222), top: B:157:0x01e9 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e8 A[Catch: all -> 0x012c, TryCatch #10 {all -> 0x012c, blocks: (B:43:0x00e2, B:45:0x00e8, B:46:0x00ed), top: B:156:0x00e2 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ed A[Catch: all -> 0x012c, TRY_LEAVE, TryCatch #10 {all -> 0x012c, blocks: (B:43:0x00e2, B:45:0x00e8, B:46:0x00ed), top: B:156:0x00e2 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x011f A[Catch: all -> 0x0079, TRY_LEAVE, TryCatch #9 {all -> 0x0079, blocks: (B:27:0x0073, B:50:0x0110, B:51:0x011b, B:53:0x011f), top: B:154:0x0073 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x013c A[Catch: all -> 0x0148, TryCatch #8 {all -> 0x0148, blocks: (B:61:0x0135, B:63:0x013c, B:65:0x0140, B:67:0x0144, B:70:0x014b, B:72:0x014f, B:74:0x0153, B:76:0x0157, B:77:0x0158, B:78:0x015d, B:79:0x015e, B:80:0x0165, B:81:0x0166, B:82:0x016d, B:83:0x016e), top: B:153:0x0135 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x016e A[Catch: all -> 0x0148, TRY_LEAVE, TryCatch #8 {all -> 0x0148, blocks: (B:61:0x0135, B:63:0x013c, B:65:0x0140, B:67:0x0144, B:70:0x014b, B:72:0x014f, B:74:0x0153, B:76:0x0157, B:77:0x0158, B:78:0x015d, B:79:0x015e, B:80:0x0165, B:81:0x0166, B:82:0x016d, B:83:0x016e), top: B:153:0x0135 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x019d A[Catch: all -> 0x01e0, TryCatch #1 {all -> 0x01e0, blocks: (B:93:0x0197, B:95:0x019d, B:96:0x01a2), top: B:140:0x0197 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01a2 A[Catch: all -> 0x01e0, TRY_LEAVE, TryCatch #1 {all -> 0x01e0, blocks: (B:93:0x0197, B:95:0x019d, B:96:0x01a2), top: B:140:0x0197 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(t72 t72Var, r10 r10Var) {
        s72 s72Var;
        Closeable closeableA;
        rr3 rr3Var;
        Closeable closeable;
        Closeable closeableA2;
        rr3 rr3Var2;
        Closeable closeable2;
        rr3 rr3Var3;
        ja4 ja4Var;
        r31 r31Var;
        rr3 rr3Var4;
        Closeable closeable3;
        int i;
        Object q01Var;
        rr3 rr3Var5;
        ja4 ja4Var2;
        r31 r31Var2;
        rr3 rr3Var6;
        Closeable closeable4;
        Object q01Var2;
        t72 t72Var2 = t72Var;
        if (r10Var instanceof s72) {
            s72Var = (s72) r10Var;
            int i2 = s72Var.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                s72Var.f = i2 - Integer.MIN_VALUE;
            } else {
                s72Var = new s72(t72Var2, r10Var);
            }
        }
        Object objA = s72Var.d;
        Object objF = xz0.f();
        int i3 = s72Var.f;
        int i4 = 4;
        if (i3 == 0) {
            n32.b(objA);
            g83 g83Var = t72Var2.a;
            s11 s11Var = s11.CUI_NAME_NATIVE_POLICY_VALIDATOR_WEBVIEW_CREATE;
            List listL = tv.l();
            ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
            if (hs3.b().a == null) {
                closeableA2 = g83.a(g83Var, s11Var, listL, ks3Var);
                try {
                    iz3 iz3Var = t72Var2.b;
                    v14 v14Var = new v14(u14.a, 0, 0, 14);
                    s72Var.a = t72Var2;
                    s72Var.b = closeableA2;
                    s72Var.c = closeableA2;
                    s72Var.f = 1;
                    objA = iz3Var.a(v14Var, null, true, s72Var);
                    if (objA != objF) {
                        closeable2 = closeableA2;
                        rr3Var3 = closeableA2;
                        ja4Var = (ja4) objA;
                        if (!(ja4Var instanceof i01)) {
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    rr3Var2 = closeableA2;
                    rr3Var2.b(th);
                    if (!(th instanceof la4)) {
                        throw th;
                    }
                    if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                        rr3Var2.a(th);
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
                closeableA = hs3.a(s11Var, tv.l(), true);
                try {
                    iz3 iz3Var2 = t72Var2.b;
                    v14 v14Var2 = new v14(u14.a, 0, 0, 14);
                    s72Var.a = t72Var2;
                    s72Var.b = closeableA;
                    s72Var.c = closeableA;
                    s72Var.f = 3;
                    objA = iz3Var2.a(v14Var2, null, true, s72Var);
                    if (objA != objF) {
                        closeable = closeableA;
                        rr3Var5 = closeableA;
                        ja4Var2 = (ja4) objA;
                        if (!(ja4Var2 instanceof i01)) {
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    rr3Var = closeableA;
                    rr3Var.b(th);
                    if (!(th instanceof la4)) {
                    }
                }
            }
            return objF;
        }
        if (i3 == 1) {
            closeableA2 = (Closeable) s72Var.c;
            rr3Var2 = (rr3) s72Var.b;
            t72Var2 = (t72) s72Var.a;
            try {
                n32.b(objA);
                closeable2 = closeableA2;
                rr3Var3 = rr3Var2;
            } catch (Throwable th3) {
                th = th3;
                rr3Var2.b(th);
                if (!(th instanceof la4)) {
                }
            }
            try {
                ja4Var = (ja4) objA;
                if (!(ja4Var instanceof i01)) {
                    q01Var = (i01) ja4Var;
                    rr3Var4 = rr3Var3;
                    closeable3 = closeable2;
                    if (q01Var instanceof i01) {
                    }
                    fu.a(closeable3, (Throwable) null);
                    return q01Var;
                }
                ja4Var.getClass();
                r31 r31Var3 = (r31) ((q01) ja4Var).b;
                q54 q54Var = t72Var2.c;
                u04 u04VarC = r31Var3.c();
                s72Var.a = rr3Var3;
                s72Var.b = closeable2;
                s72Var.c = r31Var3;
                s72Var.f = 2;
                if (q54Var.a(u04VarC, s72Var) != objF) {
                    r31Var = r31Var3;
                    rr3Var4 = rr3Var3;
                    closeable3 = closeable2;
                    i = 4;
                    r31Var.setVisibility(i);
                    r31Var.setContentDescription("policy_validator");
                    q01Var = new q01(r31Var);
                    if (q01Var instanceof i01) {
                    }
                    fu.a(closeable3, (Throwable) null);
                    return q01Var;
                }
                return objF;
            } catch (Throwable th4) {
                th = th4;
                Closeable closeable5 = closeable2;
                rr3Var2 = rr3Var3;
                closeableA2 = closeable5;
                rr3Var2.b(th);
                if (!(th instanceof la4)) {
                }
            }
        } else if (i3 == 2) {
            r31Var = (r31) s72Var.c;
            closeable3 = s72Var.b;
            rr3Var4 = (rr3) s72Var.a;
            try {
                n32.b(objA);
                i = 4;
                r31Var.setVisibility(i);
                r31Var.setContentDescription("policy_validator");
                q01Var = new q01(r31Var);
                if (q01Var instanceof i01) {
                    xs3.a((i01) q01Var, false);
                }
                fu.a(closeable3, (Throwable) null);
                return q01Var;
            } catch (Throwable th5) {
                th = th5;
                rr3Var2 = rr3Var4;
                closeableA2 = closeable3;
                try {
                    rr3Var2.b(th);
                    if (!(th instanceof la4)) {
                    }
                } finally {
                }
            }
        } else if (i3 == 3) {
            closeableA = (Closeable) s72Var.c;
            rr3Var = (rr3) s72Var.b;
            t72Var2 = (t72) s72Var.a;
            try {
                n32.b(objA);
                closeable = closeableA;
                rr3Var5 = rr3Var;
                try {
                    ja4Var2 = (ja4) objA;
                    if (!(ja4Var2 instanceof i01)) {
                        q01Var2 = (i01) ja4Var2;
                        rr3Var6 = rr3Var5;
                        closeable4 = closeable;
                        if (q01Var2 instanceof i01) {
                        }
                        fu.a(closeable4, (Throwable) null);
                        return q01Var2;
                    }
                    ja4Var2.getClass();
                    r31 r31Var4 = (r31) ((q01) ja4Var2).b;
                    q54 q54Var2 = t72Var2.c;
                    u04 u04VarC2 = r31Var4.c();
                    s72Var.a = rr3Var5;
                    s72Var.b = closeable;
                    s72Var.c = r31Var4;
                    i4 = 4;
                    s72Var.f = 4;
                    if (q54Var2.a(u04VarC2, s72Var) != objF) {
                        r31Var2 = r31Var4;
                        rr3Var6 = rr3Var5;
                        closeable4 = closeable;
                        r31Var2.setVisibility(i4);
                        r31Var2.setContentDescription("policy_validator");
                        q01Var2 = new q01(r31Var2);
                        if (q01Var2 instanceof i01) {
                        }
                        fu.a(closeable4, (Throwable) null);
                        return q01Var2;
                    }
                    return objF;
                } catch (Throwable th6) {
                    th = th6;
                    Closeable closeable6 = closeable;
                    rr3Var = rr3Var5;
                    closeableA = closeable6;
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
            } catch (Throwable th7) {
                th = th7;
                rr3Var.b(th);
                if (!(th instanceof la4)) {
                }
            }
        } else {
            if (i3 != 4) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            r31Var2 = (r31) s72Var.c;
            closeable4 = s72Var.b;
            rr3Var6 = (rr3) s72Var.a;
            try {
                n32.b(objA);
                r31Var2.setVisibility(i4);
                r31Var2.setContentDescription("policy_validator");
                q01Var2 = new q01(r31Var2);
                if (q01Var2 instanceof i01) {
                    xs3.a((i01) q01Var2, false);
                }
                fu.a(closeable4, (Throwable) null);
                return q01Var2;
            } catch (Throwable th8) {
                th = th8;
                rr3Var = rr3Var6;
                closeableA = closeable4;
                try {
                    rr3Var.b(th);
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
}
