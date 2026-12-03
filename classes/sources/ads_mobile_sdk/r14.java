package ads_mobile_sdk;

import android.content.Context;
import android.net.Uri;
import androidx.webkit.Profile;
import androidx.webkit.WebViewFeature;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.common.util.concurrent.AbstractListeningExecutorService;
import defpackage.b34;
import defpackage.bn3;
import defpackage.d74;
import defpackage.d84;
import defpackage.d94;
import defpackage.la4;
import defpackage.ng1;
import defpackage.vg4;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class r14 extends defpackage.go3 implements b34, defpackage.c44 {
    public final ex0 c;
    public final a20 d;
    public final o20 e;
    public final g83 f;
    public final sz g;
    public final defpackage.kj3 h;
    public final d74 i;
    public final d84 j;
    public final d94 k;
    public final defpackage.kj3 l;
    public Profile m;
    public final ng1 n;
    public final ng1 o;
    public b21 p;
    public long q;
    public b21 r;
    public final defpackage.g81 s;

    public r14(Context context, ex0 ex0Var, a20 a20Var, o20 o20Var, g83 g83Var, vg4 vg4Var, sz szVar, defpackage.vl3 vl3Var, d74 d74Var, d84 d84Var, d94 d94Var, defpackage.vl3 vl3Var2) {
        context.getClass();
        ex0Var.getClass();
        a20Var.getClass();
        o20Var.getClass();
        g83Var.getClass();
        vg4Var.getClass();
        szVar.getClass();
        vl3Var.getClass();
        d74Var.getClass();
        d84Var.getClass();
        d94Var.getClass();
        vl3Var2.getClass();
        this.c = ex0Var;
        this.d = a20Var;
        this.e = o20Var;
        this.f = g83Var;
        this.g = szVar;
        this.h = vl3Var;
        this.i = d74Var;
        this.j = d84Var;
        this.k = d94Var;
        this.l = vl3Var2;
        this.n = tg1.b(false, 1, (Object) null);
        this.o = tg1.b(false, 1, (Object) null);
        this.s = i81.a(new q14(this));
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x011f, code lost:
    
        if (r0.a(r1, (r10) r2) == r3) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01c9, code lost:
    
        if (r0.a(r1, (r10) r2) == r3) goto L136;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01de A[Catch: all -> 0x01ea, TryCatch #4 {all -> 0x01ea, blocks: (B:98:0x01d7, B:100:0x01de, B:102:0x01e2, B:104:0x01e6, B:107:0x01ed, B:109:0x01f1, B:111:0x01f5, B:113:0x01f9, B:114:0x01fa, B:115:0x01ff, B:116:0x0200, B:117:0x0207, B:118:0x0208, B:119:0x020f, B:120:0x0210), top: B:135:0x01d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0210 A[Catch: all -> 0x01ea, TRY_LEAVE, TryCatch #4 {all -> 0x01ea, blocks: (B:98:0x01d7, B:100:0x01de, B:102:0x01e2, B:104:0x01e6, B:107:0x01ed, B:109:0x01f1, B:111:0x01f5, B:113:0x01f9, B:114:0x01fa, B:115:0x01ff, B:116:0x0200, B:117:0x0207, B:118:0x0208, B:119:0x020f, B:120:0x0210), top: B:135:0x01d7 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0136 A[Catch: all -> 0x0142, TryCatch #0 {all -> 0x0142, blocks: (B:55:0x012f, B:57:0x0136, B:59:0x013a, B:61:0x013e, B:64:0x0145, B:66:0x0149, B:68:0x014d, B:70:0x0151, B:71:0x0152, B:72:0x0157, B:73:0x0158, B:74:0x015f, B:75:0x0160, B:76:0x0167, B:77:0x0168), top: B:127:0x012f }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0168 A[Catch: all -> 0x0142, TRY_LEAVE, TryCatch #0 {all -> 0x0142, blocks: (B:55:0x012f, B:57:0x0136, B:59:0x013a, B:61:0x013e, B:64:0x0145, B:66:0x0149, B:68:0x014d, B:70:0x0151, B:71:0x0152, B:72:0x0157, B:73:0x0158, B:74:0x015f, B:75:0x0160, B:76:0x0167, B:77:0x0168), top: B:127:0x012f }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /* JADX WARN: Type inference failed for: r0v27, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r2v14, types: [ads_mobile_sdk.rr3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(r14 r14Var, r10 r10Var) {
        g14 g14Var;
        rr3 rr3VarA;
        tu2 tu2Var;
        rr3 rr3Var;
        tu2 tu2VarA;
        tu2 tu2Var2;
        tu2 tu2Var3;
        r14 r14Var2 = r14Var;
        r14Var2.getClass();
        if (r10Var instanceof g14) {
            g14Var = (g14) r10Var;
            int i = g14Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                g14Var.e = i - Integer.MIN_VALUE;
            } else {
                g14Var = new g14(r14Var2, r10Var);
            }
        }
        Object obj = g14Var.c;
        Object objF = xz0.f();
        int i2 = g14Var.e;
        if (i2 == 0) {
            n32.b(obj);
            ex0 ex0Var = r14Var2.c;
            ex0Var.getClass();
            if (!((Boolean) ex0Var.a("gads:webview_preconnect_enabled", Boolean.TRUE, yr.b)).booleanValue()) {
                return j03.a;
            }
            yz3 yz3Var = (yz3) r14Var2.h.get();
            g14Var.a = r14Var2;
            g14Var.e = 1;
            if (yz3Var.a(g14Var) != objF) {
            }
            return objF;
        }
        if (i2 == 1) {
            r14Var2 = (r14) g14Var.a;
            n32.b(obj);
        } else if (i2 == 2 || i2 == 3) {
            ?? r0 = g14Var.b;
            tu2Var3 = (rr3) g14Var.a;
            tu2Var2 = r0;
            try {
                n32.b(obj);
                j03 j03Var = j03.a;
                fu.a(tu2Var2, (Throwable) null);
                return j03.a;
            } catch (Throwable th) {
                th = th;
                tu2VarA = tu2Var3;
                try {
                    tu2VarA.b(th);
                    if (!(th instanceof la4)) {
                    }
                } finally {
                }
            }
        } else {
            if (i2 != 4 && i2 != 5) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rr3 rr3Var2 = g14Var.b;
            rr3Var = (rr3) g14Var.a;
            tu2Var = rr3Var2;
            try {
                n32.b(obj);
                j03 j03Var2 = j03.a;
                fu.a(tu2Var, (Throwable) null);
                return j03.a;
            } catch (Throwable th2) {
                th = th2;
                rr3VarA = rr3Var;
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
        Profile profile = r14Var2.m;
        if (profile != null) {
            g83 g83Var = r14Var2.f;
            s11 s11Var = s11.CUI_NAME_WEBVIEW_PROFILE_PRECONNECT;
            List listL = tv.l();
            ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
            if (hs3.b().a == null) {
                tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                try {
                    ex0 ex0Var2 = r14Var2.c;
                    ex0Var2.getClass();
                    if (((Boolean) ex0Var2.a("gads:enable_preconnect_timeout", Boolean.FALSE, yr.b)).booleanValue()) {
                        ex0 ex0Var3 = r14Var2.c;
                        ex0Var3.getClass();
                        a aVar = s80.b;
                        long jW = ((s80) ex0Var3.a("gads:webview_profile_preconnect_timeout", s80.k(u80.s(2, defpackage.w80.e)), yr.l)).W();
                        h14 h14Var = new h14(profile, r14Var2, null);
                        g14Var.a = tu2VarA;
                        g14Var.b = tu2VarA;
                        g14Var.e = 2;
                        if (fw2.d(jW, h14Var, g14Var) == objF) {
                        }
                        tu2Var2 = tu2VarA;
                        tu2Var3 = tu2Var2;
                        j03 j03Var3 = j03.a;
                        fu.a(tu2Var2, (Throwable) null);
                    } else {
                        g14Var.a = tu2VarA;
                        g14Var.b = tu2VarA;
                        g14Var.e = 3;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    tu2Var2 = tu2VarA;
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
                    ex0 ex0Var4 = r14Var2.c;
                    ex0Var4.getClass();
                    if (((Boolean) ex0Var4.a("gads:enable_preconnect_timeout", Boolean.FALSE, yr.b)).booleanValue()) {
                        ex0 ex0Var5 = r14Var2.c;
                        ex0Var5.getClass();
                        a aVar2 = s80.b;
                        long jW2 = ((s80) ex0Var5.a("gads:webview_profile_preconnect_timeout", s80.k(u80.s(2, defpackage.w80.e)), yr.l)).W();
                        h14 h14Var2 = new h14(profile, r14Var2, null);
                        g14Var.a = rr3VarA;
                        g14Var.b = rr3VarA;
                        g14Var.e = 4;
                        if (fw2.d(jW2, h14Var2, g14Var) == objF) {
                        }
                        tu2Var = rr3VarA;
                        rr3Var = tu2Var;
                        j03 j03Var22 = j03.a;
                        fu.a(tu2Var, (Throwable) null);
                    } else {
                        g14Var.a = rr3VarA;
                        g14Var.b = rr3VarA;
                        g14Var.e = 5;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    tu2Var = rr3VarA;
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
        return j03.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object d(r14 r14Var, r10 r10Var) {
        c14 c14Var;
        ng1 ng1Var;
        if (r10Var instanceof c14) {
            c14Var = (c14) r10Var;
            int i = c14Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                c14Var.e = i - Integer.MIN_VALUE;
            } else {
                c14Var = new c14(r14Var, r10Var);
            }
        }
        Object obj = c14Var.c;
        Object objF = xz0.f();
        int i2 = c14Var.e;
        if (i2 == 0) {
            n32.b(obj);
            ex0 ex0Var = r14Var.c;
            ex0Var.getClass();
            if (!((Boolean) ex0Var.a("gads:webview_profile:enabled", Boolean.TRUE, yr.b)).booleanValue()) {
                return j03.a;
            }
            ng1Var = r14Var.n;
            c14Var.a = r14Var;
            c14Var.b = ng1Var;
            c14Var.e = 1;
            if (ng1Var.c(null, c14Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = c14Var.b;
            r14 r14Var2 = c14Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            r14Var = r14Var2;
        }
        try {
            if (r14Var.m == null && r14Var.p == null) {
                r14Var.p = zn.d(r14Var.e, (a20) null, (s20) null, new d14(r14Var, null), 3, (Object) null);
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

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object e(r14 r14Var, r10 r10Var) {
        n14 n14Var;
        if (r10Var instanceof n14) {
            n14Var = (n14) r10Var;
            int i = n14Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                n14Var.c = i - Integer.MIN_VALUE;
            } else {
                n14Var = new n14(r14Var, r10Var);
            }
        }
        Object obj = n14Var.a;
        Object objF = xz0.f();
        int i2 = n14Var.c;
        if (i2 == 0) {
            n32.b(obj);
            ex0 ex0Var = r14Var.c;
            ex0Var.getClass();
            if (((Boolean) ex0Var.a("init_profile_in_post_init_task:enabled", Boolean.TRUE, yr.b)).booleanValue()) {
                n14Var.c = 1;
                if (d(r14Var, n14Var) == objF) {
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

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(List list, r10 r10Var) {
        k14 k14Var;
        if (r10Var instanceof k14) {
            k14Var = (k14) r10Var;
            int i = k14Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                k14Var.e = i - Integer.MIN_VALUE;
            } else {
                k14Var = new k14(this, r10Var);
            }
        }
        Object obj = k14Var.c;
        Object objF = xz0.f();
        int i2 = k14Var.e;
        if (i2 == 0) {
            n32.b(obj);
            ex0 ex0Var = this.c;
            ex0Var.getClass();
            if (!((Boolean) ex0Var.a("gads:webview_prefetch_resources_enabled", Boolean.TRUE, yr.b)).booleanValue()) {
                return j03.a;
            }
            yz3 yz3Var = (yz3) this.h.get();
            k14Var.a = this;
            k14Var.b = list;
            k14Var.e = 1;
            if (yz3Var.a(k14Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = k14Var.b;
            this = k14Var.a;
            n32.b(obj);
        }
        g83 g83Var = this.f;
        s11 s11Var = s11.CUI_NAME_WEBVIEW_PROFILE_PREFETCH_RESOURCES;
        List listL = tv.l();
        ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
        if (hs3.b().a == null) {
            tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
            try {
                Profile profile = this.m;
                if (profile == null) {
                    xs3.a("Profile has not been initialized yet", null, 6);
                    j03 j03Var = j03.a;
                    fu.a(tu2VarA, (Throwable) null);
                    return j03Var;
                }
                AtomicBoolean atomicBoolean = az3.a;
                if (!az3.c(this.i)) {
                    xs3.a("Profile prefetch is not supported", null, 6);
                    j03 j03Var2 = j03.a;
                    fu.a(tu2VarA, (Throwable) null);
                    return j03Var2;
                }
                for (String str : list) {
                    o20 o20Var = this.e;
                    l14 l14Var = new l14(profile, str, this, null);
                    sb0 sb0Var = sb0.a;
                    o20Var.getClass();
                    sb0Var.getClass();
                    zn.d(o20Var, sb0Var, (s20) null, new ws3(l14Var, null), 2, (Object) null);
                }
                j03 j03Var3 = j03.a;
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
                Profile profile2 = this.m;
                if (profile2 == null) {
                    xs3.a("Profile has not been initialized yet", null, 6);
                    j03 j03Var4 = j03.a;
                    fu.a(rr3VarA, (Throwable) null);
                    return j03Var4;
                }
                AtomicBoolean atomicBoolean2 = az3.a;
                if (!az3.c(this.i)) {
                    xs3.a("Profile prefetch is not supported", null, 6);
                    j03 j03Var5 = j03.a;
                    fu.a(rr3VarA, (Throwable) null);
                    return j03Var5;
                }
                for (String str2 : list) {
                    o20 o20Var2 = this.e;
                    l14 l14Var2 = new l14(profile2, str2, this, null);
                    sb0 sb0Var2 = sb0.a;
                    o20Var2.getClass();
                    sb0Var2.getClass();
                    zn.d(o20Var2, sb0Var2, (s20) null, new ws3(l14Var2, null), 2, (Object) null);
                }
                j03 j03Var6 = j03.a;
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
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        fu.a(rr3VarA, th3);
                        throw th4;
                    }
                }
            }
        }
        return j03.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01c3 A[Catch: all -> 0x0203, TryCatch #2 {all -> 0x0203, blocks: (B:98:0x01bb, B:100:0x01c3, B:104:0x01d6, B:101:0x01c8, B:103:0x01d2, B:107:0x01de), top: B:148:0x01bb }] */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01c8 A[Catch: all -> 0x0203, TryCatch #2 {all -> 0x0203, blocks: (B:98:0x01bb, B:100:0x01c3, B:104:0x01d6, B:101:0x01c8, B:103:0x01d2, B:107:0x01de), top: B:148:0x01bb }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010e A[Catch: all -> 0x014f, TryCatch #11 {all -> 0x014f, blocks: (B:47:0x0106, B:49:0x010e, B:53:0x0121, B:50:0x0113, B:52:0x011d, B:56:0x0129), top: B:163:0x0106 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0113 A[Catch: all -> 0x014f, TryCatch #11 {all -> 0x014f, blocks: (B:47:0x0106, B:49:0x010e, B:53:0x0121, B:50:0x0113, B:52:0x011d, B:56:0x0129), top: B:163:0x0106 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v13, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v17, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r5v7, types: [ads_mobile_sdk.rr3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(List list, r10 r10Var) {
        r10 m14Var;
        boolean z;
        rr3 rr3VarA;
        ?? r1;
        rr3 rr3Var;
        rr3 rr3Var2;
        tu2 tu2VarA;
        ?? r12;
        rr3 rr3Var3;
        tu2 tu2Var;
        tu2 tu2Var2;
        rr3 rr3Var4;
        r14 r14Var = this;
        List list2 = list;
        if (r10Var instanceof m14) {
            m14Var = (m14) r10Var;
            int i = m14Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                m14Var.g = i - Integer.MIN_VALUE;
            } else {
                m14Var = new m14(r14Var, r10Var);
            }
        }
        Object objC = m14Var.e;
        Object objF = xz0.f();
        int i2 = m14Var.g;
        if (i2 == 0) {
            n32.b(objC);
            ex0 ex0Var = r14Var.c;
            ex0Var.getClass();
            z = false;
            if (!((Boolean) ex0Var.a("gads:webview_prerender_resources_enabled", Boolean.FALSE, yr.b)).booleanValue()) {
                return fn.a(false);
            }
            g83 g83Var = r14Var.f;
            s11 s11Var = s11.CUI_NAME_WEBVIEW_PRERENDER_RESOURCES;
            List listL = tv.l();
            ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
            if (hs3.b().a == null) {
                tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                try {
                    bn3 bn3Var = (defpackage.au3) r14Var.l.get();
                    m14Var.a = r14Var;
                    m14Var.b = list2;
                    m14Var.c = tu2VarA;
                    m14Var.d = tu2VarA;
                    m14Var.g = 1;
                    objC = ((rp0) bn3Var).c(m14Var);
                    if (objC != objF) {
                        tu2Var = tu2VarA;
                        if (((Boolean) objC).booleanValue()) {
                        }
                        Boolean boolA = fn.a(z);
                        fu.a(tu2VarA, (Throwable) null);
                        return boolA;
                    }
                } catch (Throwable th) {
                    th = th;
                    r12 = tu2VarA;
                    rr3Var3 = r12;
                }
            } else {
                rr3VarA = hs3.a(s11Var, tv.l(), true);
                try {
                    bn3 bn3Var2 = (defpackage.au3) r14Var.l.get();
                    m14Var.a = r14Var;
                    m14Var.b = list2;
                    m14Var.c = rr3VarA;
                    m14Var.d = rr3VarA;
                    m14Var.g = 3;
                    objC = ((rp0) bn3Var2).c(m14Var);
                    if (objC != objF) {
                        rr3Var2 = rr3VarA;
                        if (((Boolean) objC).booleanValue()) {
                        }
                        Boolean boolA2 = fn.a(z);
                        fu.a(rr3VarA, (Throwable) null);
                        return boolA2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r1 = rr3VarA;
                    rr3Var = r1;
                }
            }
            return objF;
        }
        if (i2 == 1) {
            r12 = m14Var.d;
            ?? r5 = m14Var.c;
            List list3 = (List) m14Var.b;
            r14 r14Var2 = (r14) m14Var.a;
            try {
                n32.b(objC);
                list2 = list3;
                r14Var = r14Var2;
                tu2Var = r5;
                tu2VarA = r12;
                z = false;
                try {
                    if (((Boolean) objC).booleanValue()) {
                        xs3.a("SDK Core is not loaded", null, 6);
                    } else {
                        AtomicBoolean atomicBoolean = az3.a;
                        if (az3.b(r14Var.i)) {
                            defpackage.au3 au3Var = (defpackage.au3) r14Var.l.get();
                            AbstractListeningExecutorService abstractListeningExecutorService = r14Var.g.d;
                            m14Var.a = tu2Var;
                            m14Var.b = tu2VarA;
                            m14Var.c = null;
                            m14Var.d = null;
                            m14Var.g = 2;
                            objC = ((yq1) au3Var).a(list2, (Executor) abstractListeningExecutorService, m14Var);
                            if (objC != objF) {
                                tu2Var2 = tu2VarA;
                                fu.a(tu2Var2, (Throwable) null);
                                return objC;
                            }
                            return objF;
                        }
                        xs3.a("Prerender is not supported", null, 6);
                    }
                    Boolean boolA3 = fn.a(z);
                    fu.a(tu2VarA, (Throwable) null);
                    return boolA3;
                } catch (Throwable th3) {
                    th = th3;
                    r12 = tu2VarA;
                    rr3Var3 = tu2Var;
                }
            } catch (Throwable th4) {
                th = th4;
                rr3Var3 = r5;
            }
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    r1 = m14Var.d;
                    rr3 rr3Var5 = m14Var.c;
                    List list4 = (List) m14Var.b;
                    r14 r14Var3 = (r14) m14Var.a;
                    try {
                        n32.b(objC);
                        rr3Var2 = rr3Var5;
                        z = false;
                        rr3VarA = r1;
                        list2 = list4;
                        r14Var = r14Var3;
                        try {
                            if (((Boolean) objC).booleanValue()) {
                                xs3.a("SDK Core is not loaded", null, 6);
                            } else {
                                AtomicBoolean atomicBoolean2 = az3.a;
                                if (az3.b(r14Var.i)) {
                                    defpackage.au3 au3Var2 = (defpackage.au3) r14Var.l.get();
                                    AbstractListeningExecutorService abstractListeningExecutorService2 = r14Var.g.d;
                                    m14Var.a = rr3Var2;
                                    m14Var.b = rr3VarA;
                                    m14Var.c = null;
                                    m14Var.d = null;
                                    m14Var.g = 4;
                                    objC = ((yq1) au3Var2).a(list2, (Executor) abstractListeningExecutorService2, m14Var);
                                    if (objC != objF) {
                                        rr3Var4 = rr3VarA;
                                        fu.a(rr3Var4, (Throwable) null);
                                        return objC;
                                    }
                                    return objF;
                                }
                                xs3.a("Prerender is not supported", null, 6);
                            }
                            Boolean boolA22 = fn.a(z);
                            fu.a(rr3VarA, (Throwable) null);
                            return boolA22;
                        } catch (Throwable th5) {
                            th = th5;
                            r1 = rr3VarA;
                            rr3Var = rr3Var2;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        rr3Var = rr3Var5;
                    }
                } else {
                    if (i2 != 4) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    r1 = (Closeable) m14Var.b;
                    rr3Var = (rr3) m14Var.a;
                    try {
                        n32.b(objC);
                        rr3Var4 = r1;
                        fu.a(rr3Var4, (Throwable) null);
                        return objC;
                    } catch (Throwable th7) {
                        th = th7;
                    }
                }
                try {
                    rr3Var.b(th);
                    if (th instanceof la4) {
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
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            r12 = (Closeable) m14Var.b;
            rr3Var3 = (rr3) m14Var.a;
            try {
                n32.b(objC);
                tu2Var2 = r12;
                fu.a(tu2Var2, (Throwable) null);
                return objC;
            } catch (Throwable th8) {
                th = th8;
            }
        }
        try {
            rr3Var3.b(th);
            if (th instanceof la4) {
                throw th;
            }
            if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                rr3Var3.a(th);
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

    public final boolean g() {
        return ((Boolean) this.s.getValue()).booleanValue();
    }

    public final void i() {
        o20 o20Var = this.e;
        f14 f14Var = new f14(this, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(f14Var, null), 2, (Object) null);
    }

    @Override // ads_mobile_sdk.nc1
    public final Object u(r10 r10Var) {
        return e(this, r10Var);
    }

    public final Object a(Profile profile, r10 r10Var) {
        AtomicBoolean atomicBoolean = az3.a;
        d74 d74Var = this.i;
        d74Var.getClass();
        if (az3.c.get()) {
            try {
                d74Var.getClass();
                if (WebViewFeature.a(WebViewFeature.PRECONNECT)) {
                    Object objG = zn.g(this.d, new i14(profile, this, null), r10Var);
                    return objG == xz0.f() ? objG : j03.a;
                }
            } catch (Throwable unused) {
                az3.c.set(false);
            }
        }
        xs3.a("Preconnect is not supported", null, 6);
        return j03.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00cc, code lost:
    
        if (r12.a(r13, (r10) r0) == r1) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e4, code lost:
    
        if (r12.a(r2, (r10) r0) == r1) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(r14 r14Var, List list, r10 r10Var) {
        j14 j14Var;
        List list2;
        boolean zBooleanValue;
        r14 r14Var2;
        List list3;
        if (r10Var instanceof j14) {
            j14Var = (j14) r10Var;
            int i = j14Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                j14Var.f = i - Integer.MIN_VALUE;
            } else {
                j14Var = new j14(r14Var, r10Var);
            }
        }
        Object objB = j14Var.d;
        Object objF = xz0.f();
        int i2 = j14Var.f;
        if (i2 == 0) {
            n32.b(objB);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                String path = Uri.parse((String) obj).getPath();
                if (path == null) {
                    path = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                }
                if (!as2.x(path, ".js", true) && !as2.x(path, ".css", true)) {
                    arrayList2.add(obj);
                } else {
                    arrayList.add(obj);
                }
            }
            defpackage.lo1 lo1Var = new defpackage.lo1(arrayList, arrayList2);
            List list4 = (List) lo1Var.a();
            list2 = (List) lo1Var.b();
            if (!list4.isEmpty()) {
                j14Var.a = r14Var;
                j14Var.b = list;
                j14Var.c = list2;
                j14Var.f = 1;
                objB = r14Var.b(list4, (r10) j14Var);
                if (objB != objF) {
                    r14Var2 = r14Var;
                    list3 = list2;
                }
                return objF;
            }
            zBooleanValue = false;
            if (zBooleanValue) {
                j14Var.a = null;
                j14Var.b = null;
                j14Var.c = null;
                j14Var.f = 2;
            } else {
                if (list2.isEmpty()) {
                    return j03.a;
                }
                j14Var.a = null;
                j14Var.b = null;
                j14Var.c = null;
                j14Var.f = 3;
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(objB);
                return j03.a;
            }
            if (i2 == 3) {
                n32.b(objB);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        list3 = j14Var.c;
        list = j14Var.b;
        r14Var2 = j14Var.a;
        n32.b(objB);
        zBooleanValue = ((Boolean) objB).booleanValue();
        r14 r14Var3 = r14Var2;
        list2 = list3;
        r14Var = r14Var3;
        if (zBooleanValue) {
        }
        return objF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x017e A[Catch: all -> 0x018a, TryCatch #6 {all -> 0x018a, blocks: (B:104:0x0177, B:106:0x017e, B:108:0x0182, B:110:0x0186, B:113:0x018c, B:115:0x0190, B:117:0x0194, B:119:0x0198, B:120:0x0199, B:121:0x019e, B:122:0x019f, B:123:0x01a6, B:124:0x01a7, B:125:0x01ae, B:126:0x01af), top: B:143:0x0177 }] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01af A[Catch: all -> 0x018a, TRY_LEAVE, TryCatch #6 {all -> 0x018a, blocks: (B:104:0x0177, B:106:0x017e, B:108:0x0182, B:110:0x0186, B:113:0x018c, B:115:0x0190, B:117:0x0194, B:119:0x0198, B:120:0x0199, B:121:0x019e, B:122:0x019f, B:123:0x01a6, B:124:0x01a7, B:125:0x01ae, B:126:0x01af), top: B:143:0x0177 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ff A[Catch: all -> 0x010b, TryCatch #8 {all -> 0x010b, blocks: (B:57:0x00f8, B:59:0x00ff, B:61:0x0103, B:63:0x0107, B:66:0x010d, B:68:0x0111, B:70:0x0115, B:72:0x0119, B:73:0x011a, B:74:0x011f, B:75:0x0120, B:76:0x0127, B:77:0x0128, B:78:0x012f, B:79:0x0130), top: B:146:0x00f8 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0130 A[Catch: all -> 0x010b, TRY_LEAVE, TryCatch #8 {all -> 0x010b, blocks: (B:57:0x00f8, B:59:0x00ff, B:61:0x0103, B:63:0x0107, B:66:0x010d, B:68:0x0111, B:70:0x0115, B:72:0x0119, B:73:0x011a, B:74:0x011f, B:75:0x0120, B:76:0x0127, B:77:0x0128, B:78:0x012f, B:79:0x0130), top: B:146:0x00f8 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v30, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(r14 r14Var, r10 r10Var) {
        w04 w04Var;
        rr3 rr3VarA;
        CancellationException th;
        rr3 rr3Var;
        rr3 rr3Var2;
        tu2 tu2VarA;
        CancellationException th2;
        rr3 rr3Var3;
        ?? r0;
        r14Var.getClass();
        if (r10Var instanceof w04) {
            w04Var = (w04) r10Var;
            int i = w04Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                w04Var.e = i - Integer.MIN_VALUE;
            } else {
                w04Var = new w04(r14Var, r10Var);
            }
        }
        Object obj = w04Var.c;
        Object objF = xz0.f();
        int i2 = w04Var.e;
        if (i2 == 0) {
            n32.b(obj);
            ex0 ex0Var = r14Var.c;
            ex0Var.getClass();
            if (!((Boolean) ex0Var.a("gads:webview_quic_hints_enabled", Boolean.TRUE, yr.b)).booleanValue()) {
                return j03.a;
            }
            yz3 yz3Var = (yz3) r14Var.h.get();
            w04Var.a = r14Var;
            w04Var.e = 1;
            if (yz3Var.a(w04Var) != objF) {
            }
            return objF;
        }
        if (i2 == 1) {
            r14Var = (r14) w04Var.a;
            n32.b(obj);
        } else if (i2 == 2) {
            rr3Var3 = w04Var.b;
            r0 = (rr3) w04Var.a;
            try {
                n32.b(obj);
                r0 = r0;
                j03 j03Var = j03.a;
                fu.a(rr3Var3, (Throwable) null);
                return j03.a;
            } catch (Throwable th3) {
                th2 = th3;
                tu2VarA = r0;
                try {
                    tu2VarA.b(th2);
                    if (th2 instanceof la4) {
                    }
                } finally {
                }
            }
        } else {
            if (i2 != 3) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rr3Var = w04Var.b;
            rr3Var2 = (rr3) w04Var.a;
            try {
                n32.b(obj);
                j03 j03Var2 = j03.a;
                fu.a(rr3Var, (Throwable) null);
                return j03.a;
            } catch (Throwable th4) {
                th = th4;
                rr3VarA = rr3Var2;
                try {
                    rr3VarA.b(th);
                    if (th instanceof la4) {
                    }
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
        }
        Profile profile = r14Var.m;
        if (profile != null) {
            g83 g83Var = r14Var.f;
            s11 s11Var = s11.CUI_NAME_WEBVIEW_PROFILE_QUIC_HINTS;
            List listL = tv.l();
            ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
            if (hs3.b().a == null) {
                tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                try {
                    AtomicBoolean atomicBoolean = az3.a;
                    if (!az3.a(r14Var.i)) {
                        xs3.a("Quic hints are not supported", null, 6);
                        j03 j03Var3 = j03.a;
                        fu.a(tu2VarA, (Throwable) null);
                        return j03Var3;
                    }
                    a20 a20Var = r14Var.d;
                    x04 x04Var = new x04(profile, r14Var, null);
                    w04Var.a = tu2VarA;
                    try {
                        w04Var.b = tu2VarA;
                        w04Var.e = 2;
                        if (zn.g(a20Var, x04Var, w04Var) != objF) {
                            rr3Var3 = tu2VarA;
                            r0 = rr3Var3;
                            j03 j03Var4 = j03.a;
                            fu.a(rr3Var3, (Throwable) null);
                        }
                    } catch (Throwable th5) {
                        th2 = th5;
                        rr3Var3 = tu2VarA;
                        tu2VarA.b(th2);
                        if (th2 instanceof la4) {
                            if (!(th2 instanceof dw2) && !(th2 instanceof CancellationException)) {
                                tu2VarA.a(th2);
                            }
                            if (!(th2 instanceof dw2)) {
                                if (!(th2 instanceof CancellationException)) {
                                    if (th2 instanceof w01) {
                                        throw th2;
                                    }
                                    throw new b01(th2);
                                }
                                throw new wz0(th2);
                            }
                            throw new i21((dw2) th2);
                        }
                        throw th2;
                    }
                } catch (Throwable th6) {
                    th2 = th6;
                }
            } else {
                rr3VarA = hs3.a(s11Var, tv.l(), true);
                try {
                    AtomicBoolean atomicBoolean2 = az3.a;
                    if (!az3.a(r14Var.i)) {
                        xs3.a("Quic hints are not supported", null, 6);
                        j03 j03Var5 = j03.a;
                        fu.a(rr3VarA, (Throwable) null);
                        return j03Var5;
                    }
                    a20 a20Var2 = r14Var.d;
                    x04 x04Var2 = new x04(profile, r14Var, null);
                    w04Var.a = rr3VarA;
                    try {
                        w04Var.b = rr3VarA;
                        w04Var.e = 3;
                        if (zn.g(a20Var2, x04Var2, w04Var) != objF) {
                            rr3Var = rr3VarA;
                            rr3Var2 = rr3Var;
                            j03 j03Var22 = j03.a;
                            fu.a(rr3Var, (Throwable) null);
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        rr3Var = rr3VarA;
                        rr3VarA.b(th);
                        if (th instanceof la4) {
                            if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                rr3VarA.a(th);
                            }
                            if (!(th instanceof dw2)) {
                                if (!(th instanceof CancellationException)) {
                                    if (th instanceof w01) {
                                        throw th;
                                    }
                                    throw new b01(th);
                                }
                                throw new wz0(th);
                            }
                            throw new i21((dw2) th);
                        }
                        throw th;
                    }
                } catch (Throwable th8) {
                    th = th8;
                }
            }
            return objF;
        }
        return j03.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00c9 A[Catch: all -> 0x00d5, TryCatch #2 {all -> 0x00d5, blocks: (B:35:0x00c2, B:37:0x00c9, B:39:0x00cd, B:41:0x00d1, B:44:0x00d8, B:46:0x00dc, B:48:0x00e0, B:50:0x00e4, B:51:0x00e5, B:52:0x00ea, B:53:0x00eb, B:54:0x00f2, B:55:0x00f3, B:56:0x00fa, B:57:0x00fb), top: B:104:0x00c2 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fb A[Catch: all -> 0x00d5, TRY_LEAVE, TryCatch #2 {all -> 0x00d5, blocks: (B:35:0x00c2, B:37:0x00c9, B:39:0x00cd, B:41:0x00d1, B:44:0x00d8, B:46:0x00dc, B:48:0x00e0, B:50:0x00e4, B:51:0x00e5, B:52:0x00ea, B:53:0x00eb, B:54:0x00f2, B:55:0x00f3, B:56:0x00fa, B:57:0x00fb), top: B:104:0x00c2 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x016f A[Catch: all -> 0x017b, TryCatch #5 {all -> 0x017b, blocks: (B:73:0x0168, B:75:0x016f, B:77:0x0173, B:79:0x0177, B:82:0x017e, B:84:0x0182, B:86:0x0186, B:88:0x018a, B:89:0x018b, B:90:0x0190, B:91:0x0191, B:92:0x0198, B:93:0x0199, B:94:0x01a0, B:95:0x01a1), top: B:109:0x0168 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01a1 A[Catch: all -> 0x017b, TRY_LEAVE, TryCatch #5 {all -> 0x017b, blocks: (B:73:0x0168, B:75:0x016f, B:77:0x0173, B:79:0x0177, B:82:0x017e, B:84:0x0182, B:86:0x0186, B:88:0x018a, B:89:0x018b, B:90:0x0190, B:91:0x0191, B:92:0x0198, B:93:0x0199, B:94:0x01a0, B:95:0x01a1), top: B:109:0x0168 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(r14 r14Var, r10 r10Var) {
        y04 y04Var;
        rr3 rr3Var;
        CancellationException cancellationException;
        rr3 rr3Var2;
        r14 r14Var2;
        rr3 rr3Var3;
        CancellationException cancellationException2;
        rr3 rr3Var4;
        r14Var.getClass();
        if (r10Var instanceof y04) {
            y04Var = (y04) r10Var;
            int i = y04Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                y04Var.f = i - Integer.MIN_VALUE;
            } else {
                y04Var = new y04(r14Var, r10Var);
            }
        }
        Object obj = y04Var.d;
        Object objF = xz0.f();
        int i2 = y04Var.f;
        if (i2 == 0) {
            n32.b(obj);
            g83 g83Var = r14Var.f;
            s11 s11Var = s11.CUI_NAME_WEBVIEW_PROFILE_INIT;
            List listL = tv.l();
            ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
            if (hs3.b().a == null) {
                tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                try {
                    ex0 ex0Var = r14Var.c;
                    ex0Var.getClass();
                    a aVar = s80.b;
                    long jW = ((s80) ex0Var.a("gads:webview_profile_timeout", s80.k(u80.s(2, defpackage.w80.e)), yr.l)).W();
                    a14 a14Var = new a14(r14Var, null);
                    y04Var.a = r14Var;
                    y04Var.b = tu2VarA;
                    y04Var.c = tu2VarA;
                    y04Var.f = 1;
                    if (fw2.d(jW, a14Var, y04Var) != objF) {
                        r14Var2 = r14Var;
                        rr3Var4 = tu2VarA;
                        rr3Var3 = rr3Var4;
                        j03 j03Var = j03.a;
                        fu.a(rr3Var4, (Throwable) null);
                    }
                } catch (Throwable th) {
                    rr3Var3 = tu2VarA;
                    cancellationException2 = th;
                    rr3Var4 = rr3Var3;
                    rr3Var3.b(cancellationException2);
                    if (cancellationException2 instanceof la4) {
                    }
                }
            } else {
                rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
                try {
                    ex0 ex0Var2 = r14Var.c;
                    ex0Var2.getClass();
                    a aVar2 = s80.b;
                    long jW2 = ((s80) ex0Var2.a("gads:webview_profile_timeout", s80.k(u80.s(2, defpackage.w80.e)), yr.l)).W();
                    a14 a14Var2 = new a14(r14Var, null);
                    y04Var.a = r14Var;
                    y04Var.b = rr3VarA;
                    y04Var.c = rr3VarA;
                    y04Var.f = 2;
                    if (fw2.d(jW2, a14Var2, y04Var) != objF) {
                        r14Var2 = r14Var;
                        rr3Var2 = rr3VarA;
                        rr3Var = rr3Var2;
                        j03 j03Var2 = j03.a;
                        fu.a(rr3Var2, (Throwable) null);
                    }
                } catch (Throwable th2) {
                    rr3Var = rr3VarA;
                    cancellationException = th2;
                    rr3Var2 = rr3Var;
                    rr3Var.b(cancellationException);
                    if (cancellationException instanceof la4) {
                        if (!(cancellationException instanceof dw2) && !(cancellationException instanceof CancellationException)) {
                            rr3Var.a(cancellationException);
                        }
                        if (!(cancellationException instanceof dw2)) {
                            if (!(cancellationException instanceof CancellationException)) {
                                if (cancellationException instanceof w01) {
                                    throw cancellationException;
                                }
                                throw new b01(cancellationException);
                            }
                            throw new wz0(cancellationException);
                        }
                        throw new i21((dw2) cancellationException);
                    }
                    throw cancellationException;
                }
            }
            return objF;
        }
        if (i2 == 1) {
            rr3Var4 = y04Var.c;
            rr3Var3 = y04Var.b;
            r14Var2 = y04Var.a;
            try {
                n32.b(obj);
                j03 j03Var3 = j03.a;
                fu.a(rr3Var4, (Throwable) null);
            } catch (Throwable th3) {
                cancellationException2 = th3;
                try {
                    rr3Var3.b(cancellationException2);
                    if (cancellationException2 instanceof la4) {
                        if (!(cancellationException2 instanceof dw2) && !(cancellationException2 instanceof CancellationException)) {
                            rr3Var3.a(cancellationException2);
                        }
                        if (!(cancellationException2 instanceof dw2)) {
                            if (!(cancellationException2 instanceof CancellationException)) {
                                if (cancellationException2 instanceof w01) {
                                    throw cancellationException2;
                                }
                                throw new b01(cancellationException2);
                            }
                            throw new wz0(cancellationException2);
                        }
                        throw new i21((dw2) cancellationException2);
                    }
                    throw cancellationException2;
                } finally {
                }
            }
        } else {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rr3Var2 = y04Var.c;
            rr3Var = y04Var.b;
            r14Var2 = y04Var.a;
            try {
                n32.b(obj);
                j03 j03Var22 = j03.a;
                fu.a(rr3Var2, (Throwable) null);
            } catch (Throwable th4) {
                cancellationException = th4;
                try {
                    rr3Var.b(cancellationException);
                    if (cancellationException instanceof la4) {
                    }
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
        }
        o20 o20Var = r14Var2.e;
        b14 b14Var = new b14(r14Var2, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(b14Var, null), 2, (Object) null);
        r14Var2.i();
        return j03.a;
    }
}
