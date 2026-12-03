package ads_mobile_sdk;

import android.content.Context;
import defpackage.ja4;
import defpackage.la4;
import defpackage.md4;
import java.io.Closeable;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class gl2 extends nc1 {
    public final r1 c;
    public final e9 d;
    public final Context e;
    public final defpackage.cj3 f;
    public im2 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gl2(r1 r1Var, e9 e9Var, Context context, md4 md4Var, defpackage.cj3 cj3Var) {
        super((s11) null, false);
        r1Var.getClass();
        e9Var.getClass();
        context.getClass();
        md4Var.getClass();
        cj3Var.getClass();
        this.c = r1Var;
        this.d = e9Var;
        this.e = context;
        this.f = cj3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(gl2 gl2Var, r10 r10Var) {
        el2 el2Var;
        LinkedHashSet linkedHashSet;
        Object objR;
        if (r10Var instanceof el2) {
            el2Var = (el2) r10Var;
            int i = el2Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                el2Var.e = i - Integer.MIN_VALUE;
            } else {
                el2Var = new el2(gl2Var, r10Var);
            }
        }
        Object obj = el2Var.c;
        Object objF = xz0.f();
        int i2 = el2Var.e;
        if (i2 == 0) {
            n32.b(obj);
            linkedHashSet = new LinkedHashSet();
            mh0 data = ((defpackage.n40) gl2Var.c.a.get()).getData();
            el2Var.a = gl2Var;
            el2Var.b = linkedHashSet;
            el2Var.e = 1;
            objR = rh0.r(data, el2Var);
            if (objR == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            LinkedHashSet linkedHashSet2 = el2Var.b;
            gl2 gl2Var2 = el2Var.a;
            n32.b(obj);
            linkedHashSet = linkedHashSet2;
            gl2Var = gl2Var2;
            objR = obj;
        }
        Iterator it = ((o1) objR).A().values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((rx0) it.next()).v().values().iterator();
            while (it2.hasNext()) {
                Iterator it3 = ((j9) it2.next()).y().iterator();
                while (it3.hasNext()) {
                    String strX = ((d9) it3.next()).x();
                    strX.getClass();
                    linkedHashSet.add(strX);
                }
            }
        }
        for (File file : gl2Var.d.a()) {
            String name = file.getName();
            name.getClass();
            if (as2.y(name, ".tmp", false, 2, (Object) null)) {
                file.delete();
            } else if (!linkedHashSet.contains(file.getName())) {
                file.delete();
            }
        }
        return new q01(j03.a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(4:(1:(1:(1:(10:13|157|14|94|(1:96)(1:97)|98|102|(3:104|105|106)|107|108)(2:20|21))(10:22|23|77|78|87|88|89|90|(8:93|94|(0)(0)|98|102|(0)|107|108)|92))(3:29|30|31))(2:32|(2:34|35)(4:141|36|(1:38)(1:39)|(5:46|155|47|(1:49)|58)(2:42|43)))|146|59|(5:61|102|(0)|107|108)(6:66|(3:68|(6:70|143|71|72|73|(8:76|77|78|87|88|89|90|(0)))(5:87|88|89|90|(0))|92)(0)|102|(0)|107|108)) */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00d5, code lost:
    
        if (ads_mobile_sdk.im2.b(r2, (r10) r0) == r1) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00fe, code lost:
    
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00ff, code lost:
    
        r10 = r12;
        r12 = r11;
        r11 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x012c, code lost:
    
        r0 = r12;
        r12 = r11;
        r11 = r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x016d A[Catch: all -> 0x00f9, TRY_LEAVE, TryCatch #12 {all -> 0x00f9, blocks: (B:102:0x0169, B:104:0x016d, B:87:0x0136, B:89:0x013c, B:59:0x00e4, B:61:0x00f0, B:66:0x0103, B:68:0x010b, B:70:0x010f, B:72:0x0115), top: B:146:0x00e4 }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0187 A[Catch: all -> 0x0193, TryCatch #6 {all -> 0x0193, blocks: (B:112:0x0180, B:114:0x0187, B:116:0x018b, B:118:0x018f, B:121:0x0195, B:123:0x0199, B:125:0x019d, B:127:0x01a1, B:128:0x01a2, B:129:0x01a7, B:130:0x01a8, B:131:0x01af, B:132:0x01b0, B:133:0x01b7, B:134:0x01b8), top: B:147:0x0180 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01b8 A[Catch: all -> 0x0193, TRY_LEAVE, TryCatch #6 {all -> 0x0193, blocks: (B:112:0x0180, B:114:0x0187, B:116:0x018b, B:118:0x018f, B:121:0x0195, B:123:0x0199, B:125:0x019d, B:127:0x01a1, B:128:0x01a2, B:129:0x01a7, B:130:0x01a8, B:131:0x01af, B:132:0x01b0, B:133:0x01b7, B:134:0x01b8), top: B:147:0x0180 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0136 A[Catch: all -> 0x00f9, Exception -> 0x00fe, PHI: r2 r11 r12
      0x0136: PHI (r2v24 ??) = (r2v37 ??), (r2v38 ??), (r2v39 ??) binds: [B:67:0x0109, B:69:0x010d, B:78:0x0124] A[DONT_GENERATE, DONT_INLINE]
      0x0136: PHI (r11v34 ads_mobile_sdk.gl2) = (r11v51 ads_mobile_sdk.gl2), (r11v52 ads_mobile_sdk.gl2), (r11v38 ads_mobile_sdk.gl2) binds: [B:67:0x0109, B:69:0x010d, B:78:0x0124] A[DONT_GENERATE, DONT_INLINE]
      0x0136: PHI (r12v41 ??) = (r12v37 ??), (r12v37 ??), (r12v45 ??) binds: [B:67:0x0109, B:69:0x010d, B:78:0x0124] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x00fe, blocks: (B:87:0x0136, B:89:0x013c, B:59:0x00e4, B:61:0x00f0, B:66:0x0103, B:68:0x010b, B:70:0x010f, B:72:0x0115), top: B:146:0x00e4 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0153 A[Catch: all -> 0x0038, Exception -> 0x003b, TRY_LEAVE, TryCatch #12 {Exception -> 0x003b, all -> 0x0038, blocks: (B:14:0x0033, B:94:0x014c, B:97:0x0153), top: B:157:0x0033 }] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r11v46, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v14, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r12v34, types: [ads_mobile_sdk.rr3, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r12v37, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r12v41, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r12v45 */
    /* JADX WARN: Type inference failed for: r12v48 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v53 */
    /* JADX WARN: Type inference failed for: r12v54 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v22, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object b(gl2 gl2Var, r10 r10Var) {
        fl2 fl2Var;
        ?? A;
        Exception e;
        rr3 rr3Var;
        CancellationException th;
        Closeable closeable;
        ?? r0;
        CancellationException th2;
        Object j01Var;
        rr3 rr3Var2;
        boolean z;
        gl2 gl2Var2;
        gl2 gl2Var3;
        gl2 gl2Var4;
        Object objA;
        Object q01Var;
        if (r10Var instanceof fl2) {
            fl2Var = (fl2) r10Var;
            int i = fl2Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                fl2Var.f = i - Integer.MIN_VALUE;
            } else {
                fl2Var = new fl2(gl2Var, r10Var);
            }
        }
        Object obj = fl2Var.d;
        Object objF = xz0.f();
        ?? r2 = fl2Var.f;
        try {
        } catch (Exception e2) {
            e = e2;
        } catch (Throwable th3) {
            th = th3;
            r0 = gl2Var;
            th2 = th;
            rr3Var2 = r2;
            A = rr3Var2;
            try {
                A.b(th2);
                if (!(th2 instanceof la4)) {
                }
            } finally {
            }
        }
        try {
            if (r2 == 0) {
                n32.b(obj);
                defpackage.cj3 cj3Var = gl2Var.f;
                cj3Var.getClass();
                if (!((Boolean) cj3Var.a("gads:pc:enabled", Boolean.TRUE, yr.b)).booleanValue()) {
                    return new q01(j03.a);
                }
                try {
                    boolean zExists = defpackage.p40.a(gl2Var.e, "google_mobile_ads_ad_cache_manifest.pb").exists();
                    e9 e9Var = gl2Var.d;
                    if (e9Var.b) {
                        z = true;
                    } else {
                        e9Var.b = e9Var.a.exists();
                        z = e9Var.b;
                    }
                    if (!zExists && !z) {
                        return new q01(j03.a);
                    }
                    s11 s11Var = s11.CUI_NAME_PERSISTENT_CACHE_INIT;
                    WeakHashMap weakHashMap = hs3.a;
                    A = hs3.a(s11Var, tv.l(), true);
                    try {
                        im2 im2Var = gl2Var.g;
                        if (im2Var != null) {
                            fl2Var.a = gl2Var;
                            fl2Var.b = A;
                            fl2Var.c = A;
                            fl2Var.f = 1;
                        }
                        r2 = A;
                        gl2Var2 = gl2Var;
                    } catch (Exception e3) {
                        e = e3;
                        rr3Var = A;
                        r2 = rr3Var;
                        j01Var = new j01(e, null, null, 6);
                        if (j01Var instanceof i01) {
                        }
                        fu.a((Closeable) A, (Throwable) null);
                        return j01Var;
                    } catch (Throwable th4) {
                        th2 = th4;
                        r0 = A;
                        A.b(th2);
                        if (!(th2 instanceof la4)) {
                        }
                    }
                } catch (Exception e4) {
                    return new j01(e4, null, null, 6);
                }
            } else {
                if (r2 != 1) {
                    if (r2 == 2) {
                        ?? r11 = fl2Var.c;
                        rr3 rr3Var3 = (rr3) fl2Var.b;
                        gl2Var3 = (gl2) fl2Var.a;
                        n32.b(obj);
                        r2 = rr3Var3;
                        gl2Var = r11;
                        A = gl2Var;
                        gl2Var4 = gl2Var3;
                        r2 = r2;
                        fl2Var.a = r2;
                        fl2Var.b = A;
                        fl2Var.c = null;
                        fl2Var.f = 3;
                        gl2Var4.getClass();
                        objA = a(gl2Var4, fl2Var);
                        if (objA != objF) {
                            Closeable closeable2 = A;
                            obj = objA;
                            closeable = closeable2;
                            rr3Var = r2;
                            q01Var = (ja4) obj;
                            if (q01Var instanceof i01) {
                            }
                            Object obj2 = q01Var;
                            A = closeable;
                            j01Var = obj2;
                            r2 = rr3Var;
                            if (j01Var instanceof i01) {
                            }
                            fu.a((Closeable) A, (Throwable) null);
                            return j01Var;
                        }
                        return objF;
                    }
                    if (r2 != 3) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    closeable = fl2Var.b;
                    rr3Var = (rr3) fl2Var.a;
                    try {
                        n32.b(obj);
                        closeable = closeable;
                        q01Var = (ja4) obj;
                        if (q01Var instanceof i01) {
                            q01Var = new q01(j03.a);
                        }
                        Object obj22 = q01Var;
                        A = closeable;
                        j01Var = obj22;
                        r2 = rr3Var;
                    } catch (Exception e5) {
                        A = closeable;
                        e = e5;
                        try {
                            r2 = rr3Var;
                            j01Var = new j01(e, null, null, 6);
                            if (j01Var instanceof i01) {
                            }
                            fu.a((Closeable) A, (Throwable) null);
                            return j01Var;
                        } catch (Throwable th5) {
                            Closeable closeable3 = A;
                            th = th5;
                            closeable = closeable3;
                            rr3 rr3Var4 = rr3Var;
                            r0 = closeable;
                            th2 = th;
                            A = rr3Var4;
                            A.b(th2);
                            if (!(th2 instanceof la4)) {
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        rr3 rr3Var42 = rr3Var;
                        r0 = closeable;
                        th2 = th;
                        A = rr3Var42;
                        A.b(th2);
                        if (!(th2 instanceof la4)) {
                        }
                    }
                    if (j01Var instanceof i01) {
                        xs3.a((i01) j01Var, false);
                    }
                    fu.a((Closeable) A, (Throwable) null);
                    return j01Var;
                }
                Closeable closeable4 = fl2Var.c;
                rr3 rr3Var5 = (rr3) fl2Var.b;
                gl2 gl2Var5 = (gl2) fl2Var.a;
                n32.b(obj);
                A = closeable4;
                gl2Var2 = gl2Var5;
                r2 = rr3Var5;
            }
            if (gl2Var2.d.a().isEmpty()) {
                j01Var = new q01(j03.a);
                r2 = r2;
                if (j01Var instanceof i01) {
                }
                fu.a((Closeable) A, (Throwable) null);
                return j01Var;
            }
            boolean zF = gl2Var2.f.f();
            r2 = r2;
            gl2Var4 = gl2Var2;
            if (zF) {
                im2 im2Var2 = gl2Var2.g;
                r2 = r2;
                gl2Var4 = gl2Var2;
                if (im2Var2 != null) {
                    fl2Var.a = gl2Var2;
                    try {
                        try {
                            fl2Var.b = r2;
                            fl2Var.c = A;
                            fl2Var.f = 2;
                            Object objA2 = im2.a(im2Var2, (r10) fl2Var);
                            if (objA2 != objF) {
                                gl2Var3 = gl2Var2;
                                gl2Var = A;
                                obj = objA2;
                                r2 = r2;
                                A = gl2Var;
                                gl2Var4 = gl2Var3;
                                r2 = r2;
                                fl2Var.a = r2;
                                fl2Var.b = A;
                                fl2Var.c = null;
                                fl2Var.f = 3;
                                gl2Var4.getClass();
                                objA = a(gl2Var4, fl2Var);
                                if (objA != objF) {
                                }
                            }
                        } catch (Exception e6) {
                            e = e6;
                            rr3Var = r2;
                            r2 = rr3Var;
                            j01Var = new j01(e, null, null, 6);
                            if (j01Var instanceof i01) {
                            }
                            fu.a((Closeable) A, (Throwable) null);
                            return j01Var;
                        }
                    } catch (Throwable th7) {
                        th2 = th7;
                        r0 = A;
                        rr3Var2 = r2;
                        A = rr3Var2;
                        A.b(th2);
                        if (!(th2 instanceof la4)) {
                            throw th2;
                        }
                        if (!(th2 instanceof dw2) && !(th2 instanceof CancellationException)) {
                            A.a(th2);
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
                    }
                } else {
                    fl2Var.a = r2;
                    fl2Var.b = A;
                    fl2Var.c = null;
                    fl2Var.f = 3;
                    gl2Var4.getClass();
                    objA = a(gl2Var4, fl2Var);
                    if (objA != objF) {
                    }
                }
                return objF;
            }
            if (j01Var instanceof i01) {
            }
            fu.a((Closeable) A, (Throwable) null);
            return j01Var;
        } catch (Throwable th8) {
            gl2 gl2Var6 = A;
            th = th8;
            gl2Var = gl2Var6;
            r0 = gl2Var;
            th2 = th;
            rr3Var2 = r2;
            A = rr3Var2;
            A.b(th2);
            if (!(th2 instanceof la4)) {
            }
        }
    }

    @Override // ads_mobile_sdk.nc1
    public final Object u(r10 r10Var) {
        return b(this, r10Var);
    }
}
