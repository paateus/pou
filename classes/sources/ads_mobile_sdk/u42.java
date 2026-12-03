package ads_mobile_sdk;

import defpackage.ja4;
import defpackage.la4;
import java.io.Closeable;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class u42 extends lt2 implements nm0 {
    public Object a;
    public Closeable b;
    public Object c;
    public int d;
    public final /* synthetic */ v42 e;
    public final /* synthetic */ String f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u42(v42 v42Var, String str, r10 r10Var) {
        super(1, r10Var);
        this.e = v42Var;
        this.f = str;
    }

    public final r10 create(r10 r10Var) {
        return new u42(this.e, this.f, r10Var);
    }

    public final Object invoke(Object obj) {
        return new u42(this.e, this.f, (r10) obj).invokeSuspend(j03.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0191 A[Catch: all -> 0x019a, TRY_LEAVE, TryCatch #8 {all -> 0x019a, blocks: (B:98:0x018b, B:100:0x0191, B:105:0x019c, B:107:0x01a0, B:126:0x01e1, B:127:0x01e6), top: B:169:0x018b }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x019c A[Catch: all -> 0x019a, TRY_ENTER, TryCatch #8 {all -> 0x019a, blocks: (B:98:0x018b, B:100:0x0191, B:105:0x019c, B:107:0x01a0, B:126:0x01e1, B:127:0x01e6), top: B:169:0x018b }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01c5 A[Catch: all -> 0x01d2, TRY_ENTER, TryCatch #1 {all -> 0x01d2, blocks: (B:111:0x01bb, B:115:0x01c5, B:117:0x01c9, B:122:0x01d5, B:123:0x01da), top: B:159:0x01bb }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01f1 A[Catch: all -> 0x01fd, TryCatch #12 {all -> 0x01fd, blocks: (B:130:0x01ea, B:132:0x01f1, B:134:0x01f5, B:136:0x01f9, B:139:0x0200, B:141:0x0204, B:143:0x0208, B:145:0x020c, B:146:0x020d, B:147:0x0212, B:148:0x0213, B:149:0x021a, B:150:0x021b, B:151:0x0222, B:152:0x0223), top: B:175:0x01ea }] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0223 A[Catch: all -> 0x01fd, TRY_LEAVE, TryCatch #12 {all -> 0x01fd, blocks: (B:130:0x01ea, B:132:0x01f1, B:134:0x01f5, B:136:0x01f9, B:139:0x0200, B:141:0x0204, B:143:0x0208, B:145:0x020c, B:146:0x020d, B:147:0x0212, B:148:0x0213, B:149:0x021a, B:150:0x021b, B:151:0x0222, B:152:0x0223), top: B:175:0x01ea }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d2 A[Catch: all -> 0x00db, TRY_LEAVE, TryCatch #10 {all -> 0x00db, blocks: (B:35:0x00cc, B:37:0x00d2, B:42:0x00dd, B:44:0x00e1, B:62:0x011f, B:63:0x0124), top: B:172:0x00cc }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00dd A[Catch: all -> 0x00db, TRY_ENTER, TryCatch #10 {all -> 0x00db, blocks: (B:35:0x00cc, B:37:0x00d2, B:42:0x00dd, B:44:0x00e1, B:62:0x011f, B:63:0x0124), top: B:172:0x00cc }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0106 A[Catch: all -> 0x0113, TRY_ENTER, TryCatch #2 {all -> 0x0113, blocks: (B:48:0x00fc, B:52:0x0106, B:54:0x010a, B:59:0x0116, B:60:0x011b), top: B:160:0x00fc }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x012e A[Catch: all -> 0x013a, TryCatch #7 {all -> 0x013a, blocks: (B:66:0x0127, B:68:0x012e, B:70:0x0132, B:72:0x0136, B:75:0x013d, B:77:0x0141, B:79:0x0145, B:81:0x0149, B:82:0x014a, B:83:0x014f, B:84:0x0150, B:85:0x0157, B:86:0x0158, B:87:0x015f, B:88:0x0160), top: B:168:0x0127 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0160 A[Catch: all -> 0x013a, TRY_LEAVE, TryCatch #7 {all -> 0x013a, blocks: (B:66:0x0127, B:68:0x012e, B:70:0x0132, B:72:0x0136, B:75:0x013d, B:77:0x0141, B:79:0x0145, B:81:0x0149, B:82:0x014a, B:83:0x014f, B:84:0x0150, B:85:0x0157, B:86:0x0158, B:87:0x015f, B:88:0x0160), top: B:168:0x0127 }] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v26, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v40, types: [ads_mobile_sdk.tu2, java.io.Closeable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v19, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v2, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r3v3, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Closeable closeable;
        Closeable closeable2;
        String str;
        Object objA;
        r31 r31Var;
        Object objA2;
        Closeable closeable3;
        ?? r3;
        String str2;
        Closeable closeable4;
        Closeable closeable5;
        Object objA3;
        r31 r31Var2;
        Closeable closeable6;
        Object objA4;
        ja4 ja4Var;
        ja4 ja4Var2;
        ja4 ja4Var3;
        ja4 ja4Var4;
        Object objF = xz0.f();
        int i = this.d;
        ?? A = 4;
        ?? r2 = 3;
        if (i == 0) {
            n32.b(obj);
            v42 v42Var = this.e;
            g83 g83Var = v42Var.g;
            s11 s11Var = s11.CUI_NAME_LOAD_OMID_NATIVE_WEBVIEW;
            String str3 = this.f;
            List listL = tv.l();
            ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
            if (hs3.b().a == null) {
                A = g83.a(g83Var, s11Var, listL, ks3Var);
                try {
                    iz3 iz3Var = v42Var.e;
                    v14 v14Var = new v14(u14.a, 0, 0, 14);
                    this.a = str3;
                    this.b = A;
                    this.c = A;
                    this.d = 1;
                    objA = iz3Var.a(v14Var, null, false, this);
                    if (objA != objF) {
                        closeable = A;
                        closeable2 = closeable;
                        str = str3;
                        ja4Var4 = (ja4) objA;
                        if (!(ja4Var4 instanceof i01)) {
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    r2 = A;
                    r2.b(th);
                    if (!(th instanceof la4)) {
                    }
                }
            } else {
                rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
                try {
                    iz3 iz3Var2 = v42Var.e;
                    v14 v14Var2 = new v14(u14.a, 0, 0, 14);
                    this.a = str3;
                    this.b = rr3VarA;
                    this.c = rr3VarA;
                    this.d = 3;
                    objA3 = iz3Var2.a(v14Var2, null, false, this);
                    if (objA3 != objF) {
                        closeable4 = rr3VarA;
                        closeable5 = closeable4;
                        str2 = str3;
                        ja4Var2 = (ja4) objA3;
                        if (!(ja4Var2 instanceof i01)) {
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    closeable3 = rr3VarA;
                    r3 = closeable3;
                }
            }
            return objF;
        }
        try {
            if (i == 1) {
                Closeable closeable7 = (Closeable) this.c;
                rr3 rr3Var = (rr3) this.b;
                String str4 = (String) this.a;
                n32.b(obj);
                closeable = closeable7;
                closeable2 = rr3Var;
                str = str4;
                objA = obj;
                try {
                    ja4Var4 = (ja4) objA;
                    if (!(ja4Var4 instanceof i01)) {
                        xs3.a((i01) ja4Var4, false);
                        fu.a(closeable, (Throwable) null);
                        return null;
                    }
                    if (!(ja4Var4 instanceof q01)) {
                        throw new ok1();
                    }
                    r31Var = (r31) ((q01) ja4Var4).b;
                    this.a = closeable2;
                    this.b = closeable;
                    this.c = r31Var;
                    this.d = 2;
                    objA2 = r31.a(r31Var, str, (String) null, false, (r10) this, 14);
                    if (objA2 != objF) {
                        r2 = closeable2;
                        ja4Var3 = (ja4) objA2;
                        if (!(ja4Var3 instanceof q01)) {
                        }
                    }
                    return objF;
                } catch (Throwable th3) {
                    th = th3;
                    A = closeable;
                    r2 = closeable2;
                    r2.b(th);
                    if (!(th instanceof la4)) {
                    }
                }
            } else if (i == 2) {
                r31Var = (r31) this.c;
                Closeable closeable8 = this.b;
                rr3 rr3Var2 = (rr3) this.a;
                n32.b(obj);
                closeable = closeable8;
                objA2 = obj;
                r2 = rr3Var2;
                try {
                    ja4Var3 = (ja4) objA2;
                    if (!(ja4Var3 instanceof q01)) {
                        fu.a(closeable, (Throwable) null);
                        return r31Var;
                    }
                    if (!(ja4Var3 instanceof i01)) {
                        throw new ok1();
                    }
                    xs3.a((i01) ja4Var3, false);
                    fu.a(closeable, (Throwable) null);
                    return null;
                } catch (Throwable th4) {
                    th = th4;
                    A = closeable;
                    try {
                        r2.b(th);
                        if (!(th instanceof la4)) {
                            throw th;
                        }
                        if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                            r2.a(th);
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
            } else if (i == 3) {
                closeable3 = (Closeable) this.c;
                r3 = (rr3) this.b;
                String str5 = (String) this.a;
                try {
                    n32.b(obj);
                    str2 = str5;
                    closeable4 = closeable3;
                    closeable5 = r3;
                    objA3 = obj;
                    try {
                        ja4Var2 = (ja4) objA3;
                        if (!(ja4Var2 instanceof i01)) {
                            xs3.a((i01) ja4Var2, false);
                            fu.a(closeable4, (Throwable) null);
                            return null;
                        }
                        if (!(ja4Var2 instanceof q01)) {
                            throw new ok1();
                        }
                        r31Var2 = (r31) ((q01) ja4Var2).b;
                        this.a = closeable5;
                        this.b = closeable4;
                        this.c = r31Var2;
                        this.d = 4;
                        objA4 = r31.a(r31Var2, str2, (String) null, false, (r10) this, 14);
                        if (objA4 != objF) {
                            closeable6 = closeable5;
                            ja4Var = (ja4) objA4;
                            if (!(ja4Var instanceof q01)) {
                            }
                        }
                        return objF;
                    } catch (Throwable th5) {
                        th = th5;
                        closeable3 = closeable4;
                        r3 = closeable5;
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
            } else {
                if (i != 4) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                r31Var2 = (r31) this.c;
                Closeable closeable9 = this.b;
                closeable6 = (rr3) this.a;
                try {
                    n32.b(obj);
                    closeable4 = closeable9;
                    objA4 = obj;
                    try {
                        ja4Var = (ja4) objA4;
                        if (!(ja4Var instanceof q01)) {
                            fu.a(closeable4, (Throwable) null);
                            return r31Var2;
                        }
                        if (!(ja4Var instanceof i01)) {
                            throw new ok1();
                        }
                        xs3.a((i01) ja4Var, false);
                        fu.a(closeable4, (Throwable) null);
                        return null;
                    } catch (Throwable th7) {
                        th = th7;
                        closeable9 = closeable4;
                        r3 = closeable6;
                        closeable3 = closeable9;
                        r3.b(th);
                        if (th instanceof la4) {
                        }
                    }
                } catch (Throwable th8) {
                    th = th8;
                    r3 = closeable6;
                    closeable3 = closeable9;
                    r3.b(th);
                    if (th instanceof la4) {
                    }
                }
            }
        } catch (Throwable th9) {
            th = th9;
            r2.b(th);
            if (!(th instanceof la4)) {
            }
        }
        try {
            r3.b(th);
            if (th instanceof la4) {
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
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }
}
