package ads_mobile_sdk;

import defpackage.ja4;
import defpackage.la4;
import defpackage.u04;
import java.io.Closeable;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class t52 {
    public final o20 a;
    public final o20 b;
    public final ex0 c;
    public final iz3 d;
    public final g83 e;
    public final defpackage.kj3 f;
    public final defpackage.n04 g;

    public t52(o20 o20Var, o20 o20Var2, ex0 ex0Var, iz3 iz3Var, g83 g83Var, defpackage.vl3 vl3Var, defpackage.n04 n04Var) {
        o20Var.getClass();
        o20Var2.getClass();
        ex0Var.getClass();
        iz3Var.getClass();
        g83Var.getClass();
        vl3Var.getClass();
        n04Var.getClass();
        this.a = o20Var;
        this.b = o20Var2;
        this.c = ex0Var;
        this.d = iz3Var;
        this.e = g83Var;
        this.f = vl3Var;
        this.g = n04Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00bc A[Catch: all -> 0x0065, TRY_LEAVE, TryCatch #3 {all -> 0x0065, blocks: (B:26:0x0061, B:48:0x00b6, B:50:0x00bc, B:53:0x00c8), top: B:102:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c8 A[Catch: all -> 0x0065, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x0065, blocks: (B:26:0x0061, B:48:0x00b6, B:50:0x00bc, B:53:0x00c8), top: B:102:0x0061 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0119 A[Catch: all -> 0x0041, TryCatch #1 {all -> 0x0041, blocks: (B:14:0x003b, B:61:0x0113, B:63:0x0119, B:64:0x0133), top: B:99:0x003b }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0133 A[Catch: all -> 0x0041, TRY_LEAVE, TryCatch #1 {all -> 0x0041, blocks: (B:14:0x003b, B:61:0x0113, B:63:0x0119, B:64:0x0133), top: B:99:0x003b }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x015d A[Catch: all -> 0x0169, TryCatch #5 {all -> 0x0169, blocks: (B:70:0x0156, B:72:0x015d, B:74:0x0161, B:76:0x0165, B:79:0x016c, B:81:0x0170, B:83:0x0174, B:85:0x0178, B:86:0x0179, B:87:0x017e, B:88:0x017f, B:89:0x0186, B:90:0x0187, B:91:0x018e, B:92:0x018f), top: B:105:0x0156 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x018f A[Catch: all -> 0x0169, TRY_LEAVE, TryCatch #5 {all -> 0x0169, blocks: (B:70:0x0156, B:72:0x015d, B:74:0x0161, B:76:0x0165, B:79:0x016c, B:81:0x0170, B:83:0x0174, B:85:0x0178, B:86:0x0179, B:87:0x017e, B:88:0x017f, B:89:0x0186, B:90:0x0187, B:91:0x018e, B:92:0x018f), top: B:105:0x0156 }] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v13, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v3, types: [ads_mobile_sdk.rr3, java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.io.Closeable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(t52 t52Var, i2 i2Var, r10 r10Var) {
        r52 r52Var;
        vc1 vc1Var;
        ?? A;
        rr3 rr3Var;
        Closeable closeable;
        ja4 ja4Var;
        t52 t52Var2;
        r31 r31Var;
        rr3 rr3Var2;
        t52 t52Var3;
        Closeable closeable2;
        Object q01Var;
        t52 t52Var4 = t52Var;
        if (r10Var instanceof r52) {
            r52Var = (r52) r10Var;
            int i = r52Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                r52Var.g = i - Integer.MIN_VALUE;
            } else {
                r52Var = new r52(t52Var4, r10Var);
            }
        }
        Object objA = r52Var.e;
        Object objF = xz0.f();
        int i2 = r52Var.g;
        if (i2 == 0) {
            n32.b(objA);
            vc1 vc1Var2 = i2Var.J;
            String str = vc1Var2 != null ? vc1Var2.e : null;
            if ((str != null && !es2.f0(str)) || ((vc1Var = i2Var.J) != null && vc1Var.f)) {
                return new q01(t52Var4.f.get());
            }
            s11 s11Var = s11.CUI_NAME_LOAD_NATIVE_JS_ENGINE;
            WeakHashMap weakHashMap = hs3.a;
            A = hs3.a(s11Var, tv.l(), true);
            try {
                iz3 iz3Var = t52Var4.d;
                v14 v14Var = new v14(u14.a, 0, 0, 14);
                r52Var.a = t52Var4;
                r52Var.b = A;
                r52Var.c = A;
                r52Var.g = 1;
                objA = iz3Var.a(v14Var, null, false, r52Var);
                if (objA != objF) {
                    rr3Var = A;
                    closeable = A;
                    ja4Var = (ja4) objA;
                    if (!(ja4Var instanceof i01)) {
                    }
                }
                return objF;
            } catch (Throwable th) {
                th = th;
                rr3Var = A;
                rr3Var.b(th);
                if (!(th instanceof la4)) {
                }
            }
        } else if (i2 == 1) {
            A = r52Var.c;
            rr3Var = r52Var.b;
            t52Var4 = r52Var.a;
            try {
                n32.b(objA);
                closeable = A;
                ja4Var = (ja4) objA;
                if (!(ja4Var instanceof i01)) {
                    i01 i01Var = (i01) ja4Var;
                    xs3.a(i01Var, false);
                    xs3.a(i01Var, false);
                    fu.a(closeable, (Throwable) null);
                    return i01Var;
                }
                ja4Var.getClass();
                r31 r31Var2 = (r31) ((q01) ja4Var).b;
                r31Var2.setWillNotDraw(true);
                defpackage.n04 n04Var = t52Var4.g;
                u04 u04VarC = r31Var2.c();
                r52Var.a = t52Var4;
                r52Var.b = rr3Var;
                r52Var.c = closeable;
                r52Var.d = r31Var2;
                r52Var.g = 2;
                if (n04Var.a(u04VarC, r52Var) != objF) {
                    t52Var2 = t52Var4;
                    r31Var = r31Var2;
                    A = closeable;
                    ex0 ex0Var = t52Var2.c;
                    ex0Var.getClass();
                    String str2 = (String) ex0Var.a("gads:native:engine_url_with_protocol", "https://googleads.g.doubleclick.net/mads/static/mad/sdk/native/native_ads.html", yr.o);
                    r52Var.a = t52Var2;
                    r52Var.b = rr3Var;
                    r52Var.c = A;
                    r52Var.d = r31Var;
                    r52Var.g = 3;
                    objA = r31Var.c(str2, r52Var);
                    if (objA != objF) {
                    }
                }
                return objF;
            } catch (Throwable th2) {
                th = th2;
                rr3Var.b(th);
                if (!(th instanceof la4)) {
                }
            }
        } else if (i2 == 2) {
            r31Var = r52Var.d;
            A = r52Var.c;
            rr3Var = r52Var.b;
            t52Var2 = r52Var.a;
            try {
                n32.b(objA);
                A = A;
                ex0 ex0Var2 = t52Var2.c;
                ex0Var2.getClass();
                String str22 = (String) ex0Var2.a("gads:native:engine_url_with_protocol", "https://googleads.g.doubleclick.net/mads/static/mad/sdk/native/native_ads.html", yr.o);
                r52Var.a = t52Var2;
                r52Var.b = rr3Var;
                r52Var.c = A;
                r52Var.d = r31Var;
                r52Var.g = 3;
                objA = r31Var.c(str22, r52Var);
                if (objA != objF) {
                    t52Var3 = t52Var2;
                    closeable2 = A;
                    r31 r31Var3 = r31Var;
                    q01Var = (ja4) objA;
                    if (q01Var instanceof i01) {
                    }
                    fu.a(closeable2, (Throwable) null);
                    return q01Var;
                }
                return objF;
            } catch (Throwable th3) {
                th = th3;
                rr3Var2 = rr3Var;
                rr3Var = rr3Var2;
                rr3Var.b(th);
                if (!(th instanceof la4)) {
                }
            }
        } else {
            if (i2 != 3) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            r31Var = r52Var.d;
            A = r52Var.c;
            rr3Var2 = r52Var.b;
            t52Var3 = r52Var.a;
            try {
                n32.b(objA);
                closeable2 = A;
                r31 r31Var32 = r31Var;
                q01Var = (ja4) objA;
                if (q01Var instanceof i01) {
                    q01Var = new q01(new qo0(new fl1(r31Var32, t52Var3.a, t52Var3.b, t52Var3.e, t52Var3.c, false)));
                } else {
                    zn.d(t52Var3.a, rk1.b, (s20) null, new s52(r31Var32, null), 2, (Object) null);
                    xs3.a((i01) q01Var, false);
                }
                fu.a(closeable2, (Throwable) null);
                return q01Var;
            } catch (Throwable th4) {
                th = th4;
                rr3Var = rr3Var2;
                try {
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
                } finally {
                }
            }
        }
    }
}
