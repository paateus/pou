package ads_mobile_sdk;

import android.content.Context;
import android.net.Uri;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import defpackage.d94;
import defpackage.hc4;
import defpackage.ja4;
import defpackage.la4;
import defpackage.md4;
import defpackage.vm3;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class yq1 extends rp0 implements defpackage.au3 {
    public final o20 d;
    public final o20 e;
    public final ex0 f;
    public final d94 g;
    public final defpackage.dm3 h;
    public final uw0 i;
    public final cb3 j;
    public final iz3 k;
    public final g83 l;
    public final defpackage.de3 m;
    public final defpackage.kj3 n;
    public final o21 o;
    public defpackage.wz3 p;

    public yq1(Context context, o20 o20Var, o20 o20Var2, ex0 ex0Var, d94 d94Var, defpackage.dm3 dm3Var, uw0 uw0Var, cb3 cb3Var, md4 md4Var, iz3 iz3Var, g83 g83Var, defpackage.de3 de3Var, defpackage.vl3 vl3Var, o21 o21Var) {
        context.getClass();
        o20Var.getClass();
        o20Var2.getClass();
        ex0Var.getClass();
        d94Var.getClass();
        dm3Var.getClass();
        uw0Var.getClass();
        cb3Var.getClass();
        md4Var.getClass();
        iz3Var.getClass();
        g83Var.getClass();
        de3Var.getClass();
        vl3Var.getClass();
        o21Var.getClass();
        this.d = o20Var;
        this.e = o20Var2;
        this.f = ex0Var;
        this.g = d94Var;
        this.h = dm3Var;
        this.i = uw0Var;
        this.j = cb3Var;
        this.k = iz3Var;
        this.l = g83Var;
        this.m = de3Var;
        this.n = vl3Var;
        this.o = o21Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x008d A[Catch: all -> 0x0044, TRY_LEAVE, TryCatch #3 {all -> 0x0044, blocks: (B:20:0x0040, B:31:0x0087, B:33:0x008d), top: B:110:0x0040 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a2 A[Catch: all -> 0x00ae, TryCatch #7 {all -> 0x00ae, blocks: (B:38:0x009b, B:40:0x00a2, B:42:0x00a6, B:44:0x00aa, B:47:0x00b0, B:49:0x00b4, B:51:0x00b8, B:53:0x00bc, B:54:0x00bd, B:55:0x00c2, B:56:0x00c3, B:57:0x00ca, B:58:0x00cb, B:59:0x00d2, B:60:0x00d3), top: B:117:0x009b }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d3 A[Catch: all -> 0x00ae, TRY_LEAVE, TryCatch #7 {all -> 0x00ae, blocks: (B:38:0x009b, B:40:0x00a2, B:42:0x00a6, B:44:0x00aa, B:47:0x00b0, B:49:0x00b4, B:51:0x00b8, B:53:0x00bc, B:54:0x00bd, B:55:0x00c2, B:56:0x00c3, B:57:0x00ca, B:58:0x00cb, B:59:0x00d2, B:60:0x00d3), top: B:117:0x009b }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f8 A[Catch: all -> 0x0033, TRY_LEAVE, TryCatch #2 {all -> 0x0033, blocks: (B:13:0x002e, B:70:0x00f2, B:72:0x00f8), top: B:108:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x010d A[Catch: all -> 0x0119, TryCatch #6 {all -> 0x0119, blocks: (B:77:0x0106, B:79:0x010d, B:81:0x0111, B:83:0x0115, B:86:0x011b, B:88:0x011f, B:90:0x0123, B:92:0x0127, B:93:0x0128, B:94:0x012d, B:95:0x012e, B:96:0x0135, B:97:0x0136, B:98:0x013d, B:99:0x013e), top: B:116:0x0106 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x013e A[Catch: all -> 0x0119, TRY_LEAVE, TryCatch #6 {all -> 0x0119, blocks: (B:77:0x0106, B:79:0x010d, B:81:0x0111, B:83:0x0115, B:86:0x011b, B:88:0x011f, B:90:0x0123, B:92:0x0127, B:93:0x0128, B:94:0x012d, B:95:0x012e, B:96:0x0135, B:97:0x0136, B:98:0x013d, B:99:0x013e), top: B:116:0x0106 }] */
    @Override // ads_mobile_sdk.rp0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, r10 r10Var) {
        kq1 kq1Var;
        rr3 rr3Var;
        CancellationException th;
        rr3 rr3Var2;
        rr3 rr3Var3;
        CancellationException th2;
        rr3 rr3Var4;
        ja4 ja4Var;
        ja4 ja4Var2;
        if (r10Var instanceof kq1) {
            kq1Var = (kq1) r10Var;
            int i = kq1Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                kq1Var.e = i - Integer.MIN_VALUE;
            } else {
                kq1Var = new kq1(this, r10Var);
            }
        }
        Object obj = kq1Var.c;
        Object objF = xz0.f();
        int i2 = kq1Var.e;
        if (i2 == 0) {
            n32.b(obj);
            g83 g83Var = this.l;
            s11 s11Var = s11.CUI_NAME_SDKINIT_SDKCORE;
            List listL = tv.l();
            ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
            if (hs3.b().a == null) {
                tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                try {
                    kq1Var.a = tu2VarA;
                    kq1Var.b = tu2VarA;
                    kq1Var.e = 1;
                    Object objB = b(str, (r10) kq1Var);
                    if (objB != objF) {
                        rr3Var3 = tu2VarA;
                        obj = objB;
                        rr3Var4 = rr3Var3;
                        ja4Var = (ja4) obj;
                        if (ja4Var instanceof i01) {
                        }
                        fu.a(rr3Var4, (Throwable) null);
                        return ja4Var;
                    }
                } catch (Throwable th3) {
                    rr3Var3 = tu2VarA;
                    th2 = th3;
                    rr3Var4 = rr3Var3;
                    rr3Var3.b(th2);
                    if (!(th2 instanceof la4)) {
                    }
                }
            } else {
                rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
                try {
                    kq1Var.a = rr3VarA;
                    kq1Var.b = rr3VarA;
                    kq1Var.e = 2;
                    Object objB2 = b(str, (r10) kq1Var);
                    if (objB2 != objF) {
                        rr3Var = rr3VarA;
                        obj = objB2;
                        rr3Var2 = rr3Var;
                        ja4Var2 = (ja4) obj;
                        if (ja4Var2 instanceof i01) {
                        }
                        fu.a(rr3Var2, (Throwable) null);
                        return ja4Var2;
                    }
                } catch (Throwable th4) {
                    rr3Var = rr3VarA;
                    th = th4;
                    rr3Var2 = rr3Var;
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
            }
            return objF;
        }
        if (i2 == 1) {
            rr3Var4 = kq1Var.b;
            rr3Var3 = kq1Var.a;
            try {
                n32.b(obj);
                ja4Var = (ja4) obj;
                if (ja4Var instanceof i01) {
                    xs3.a((i01) ja4Var, false);
                }
                fu.a(rr3Var4, (Throwable) null);
                return ja4Var;
            } catch (Throwable th5) {
                th2 = th5;
                try {
                    rr3Var3.b(th2);
                    if (!(th2 instanceof la4)) {
                        throw th2;
                    }
                    if (!(th2 instanceof dw2) && !(th2 instanceof CancellationException)) {
                        rr3Var3.a(th2);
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
        } else {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rr3Var2 = kq1Var.b;
            rr3Var = kq1Var.a;
            try {
                n32.b(obj);
                ja4Var2 = (ja4) obj;
                if (ja4Var2 instanceof i01) {
                    xs3.a((i01) ja4Var2, false);
                }
                fu.a(rr3Var2, (Throwable) null);
                return ja4Var2;
            } catch (Throwable th6) {
                th = th6;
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

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, r10 r10Var) {
        lq1 lq1Var;
        String str2;
        yq1 yq1Var;
        e12 e12Var;
        if (r10Var instanceof lq1) {
            lq1Var = (lq1) r10Var;
            int i = lq1Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                lq1Var.e = i - Integer.MIN_VALUE;
            } else {
                lq1Var = new lq1(this, r10Var);
            }
        }
        lq1 lq1Var2 = lq1Var;
        Object objD = lq1Var2.c;
        Object objF = xz0.f();
        int i2 = lq1Var2.e;
        if (i2 == 0) {
            n32.b(objD);
            e12 e12Var2 = new e12();
            boolean zD = this.o.d();
            ex0 ex0Var = this.f;
            if (zD) {
                vm3 vm3Var = ex0Var.s;
                vm3Var.getClass();
                str2 = (String) vm3Var.a("gads:sdk_core_location:decagon", "https://mediation.goog/mads/static/sdk/native/sdk-core-v40.html", yr.o);
            } else {
                vm3 vm3Var2 = ex0Var.s;
                vm3Var2.getClass();
                str2 = (String) vm3Var2.a("gads:sdk_core_location:decagon", "https://googleads.g.doubleclick.net/mads/static/sdk/native/sdk-core-android.html", yr.o);
            }
            Uri.Builder builderBuildUpon = Uri.parse(str2).buildUpon();
            vm3 vm3Var3 = this.f.s;
            vm3Var3.getClass();
            for (Map.Entry entry : ((JsonObject) vm3Var3.a("sdk_core_query_params", new JsonObject(), yr.i)).entrySet()) {
                if (((JsonElement) entry.getValue()).w() && ((JsonElement) entry.getValue()).k().E()) {
                    builderBuildUpon.appendQueryParameter((String) entry.getKey(), ((JsonElement) entry.getValue()).r());
                }
            }
            String string = builderBuildUpon.build().toString();
            string.getClass();
            vm3 vm3Var4 = this.f.s;
            vm3Var4.getClass();
            Boolean bool = Boolean.TRUE;
            ir irVar = yr.b;
            boolean zBooleanValue = ((Boolean) vm3Var4.a("gads:cache_sdk_core:enabled", bool, irVar)).booleanValue();
            vm3 vm3Var5 = this.f.s;
            vm3Var5.getClass();
            boolean zBooleanValue2 = ((Boolean) vm3Var5.a("gads:fetch_initial_sdk_core_separately:enabled", Boolean.FALSE, irVar)).booleanValue();
            try {
                long jF = this.f.s.f();
                pq1 pq1Var = new pq1(str, zBooleanValue, this, zBooleanValue2, e12Var2, string, null);
                lq1Var2.a = this;
                lq1Var2.b = e12Var2;
                lq1Var2.e = 1;
                objD = fw2.d(jF, pq1Var, lq1Var2);
                if (objD == objF) {
                    return objF;
                }
                yq1Var = this;
                e12Var = e12Var2;
            } catch (dw2 e) {
                e = e;
                yq1Var = this;
                e12Var = e12Var2;
                zn.d(yq1Var.d, rk1.b, (s20) null, new qq1(e12Var, null), 2, (Object) null);
                return new r01("Timed out waiting on /jsLoaded gmsg while loading a JavascriptEngine", (Throwable) e);
            } catch (i21 e2) {
                e = e2;
                yq1Var = this;
                e12Var = e12Var2;
                zn.d(yq1Var.d, rk1.b, (s20) null, new rq1(e12Var, null), 2, (Object) null);
                return new r01("Timed out waiting on /jsLoaded gmsg while loading a JavascriptEngine", e);
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            e12Var = lq1Var2.b;
            yq1Var = lq1Var2.a;
            try {
                n32.b(objD);
            } catch (dw2 e3) {
                e = e3;
                zn.d(yq1Var.d, rk1.b, (s20) null, new qq1(e12Var, null), 2, (Object) null);
                return new r01("Timed out waiting on /jsLoaded gmsg while loading a JavascriptEngine", (Throwable) e);
            } catch (i21 e4) {
                e = e4;
                zn.d(yq1Var.d, rk1.b, (s20) null, new rq1(e12Var, null), 2, (Object) null);
                return new r01("Timed out waiting on /jsLoaded gmsg while loading a JavascriptEngine", e);
            }
        }
        return (ja4) objD;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0096 A[Catch: all -> 0x0044, TRY_LEAVE, TryCatch #4 {all -> 0x0044, blocks: (B:20:0x0040, B:31:0x0090, B:33:0x0096), top: B:112:0x0040 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ab A[Catch: all -> 0x00b7, TryCatch #5 {all -> 0x00b7, blocks: (B:38:0x00a4, B:40:0x00ab, B:42:0x00af, B:44:0x00b3, B:47:0x00b9, B:49:0x00bd, B:51:0x00c1, B:53:0x00c5, B:54:0x00c6, B:55:0x00cb, B:56:0x00cc, B:57:0x00d3, B:58:0x00d4, B:59:0x00db, B:60:0x00dc), top: B:114:0x00a4 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00dc A[Catch: all -> 0x00b7, TRY_LEAVE, TryCatch #5 {all -> 0x00b7, blocks: (B:38:0x00a4, B:40:0x00ab, B:42:0x00af, B:44:0x00b3, B:47:0x00b9, B:49:0x00bd, B:51:0x00c1, B:53:0x00c5, B:54:0x00c6, B:55:0x00cb, B:56:0x00cc, B:57:0x00d3, B:58:0x00d4, B:59:0x00db, B:60:0x00dc), top: B:114:0x00a4 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0108 A[Catch: all -> 0x0033, TRY_LEAVE, TryCatch #3 {all -> 0x0033, blocks: (B:13:0x002e, B:70:0x0102, B:72:0x0108), top: B:110:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x011d A[Catch: all -> 0x0129, TryCatch #6 {all -> 0x0129, blocks: (B:77:0x0116, B:79:0x011d, B:81:0x0121, B:83:0x0125, B:86:0x012b, B:88:0x012f, B:90:0x0133, B:92:0x0137, B:93:0x0138, B:94:0x013d, B:95:0x013e, B:96:0x0145, B:97:0x0146, B:98:0x014d, B:99:0x014e), top: B:115:0x0116 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x014e A[Catch: all -> 0x0129, TRY_LEAVE, TryCatch #6 {all -> 0x0129, blocks: (B:77:0x0116, B:79:0x011d, B:81:0x0121, B:83:0x0125, B:86:0x012b, B:88:0x012f, B:90:0x0133, B:92:0x0137, B:93:0x0138, B:94:0x013d, B:95:0x013e, B:96:0x0145, B:97:0x0146, B:98:0x014d, B:99:0x014e), top: B:115:0x0116 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, r10 r10Var) {
        uq1 uq1Var;
        rr3 rr3Var;
        CancellationException th;
        rr3 rr3Var2;
        rr3 rr3Var3;
        CancellationException th2;
        rr3 rr3Var4;
        ja4 ja4Var;
        ja4 ja4Var2;
        if (r10Var instanceof uq1) {
            uq1Var = (uq1) r10Var;
            int i = uq1Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                uq1Var.e = i - Integer.MIN_VALUE;
            } else {
                uq1Var = new uq1(this, r10Var);
            }
        }
        Object obj = uq1Var.c;
        Object objF = xz0.f();
        int i2 = uq1Var.e;
        if (i2 == 0) {
            n32.b(obj);
            g83 g83Var = this.l;
            s11 s11Var = s11.CUI_NAME_SDKINIT_SDKCORE_REQUEST;
            List listL = tv.l();
            ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
            if (hs3.b().a == null) {
                tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                try {
                    defpackage.dm3 dm3Var = this.h;
                    URL url = new URL(str);
                    uq1Var.a = tu2VarA;
                    uq1Var.b = tu2VarA;
                    uq1Var.e = 1;
                    Object objA = defpackage.dm3.a(dm3Var, url, null, uq1Var, 30);
                    if (objA != objF) {
                        rr3Var3 = tu2VarA;
                        obj = objA;
                        rr3Var4 = rr3Var3;
                        ja4Var = (ja4) obj;
                        if (ja4Var instanceof i01) {
                        }
                        fu.a(rr3Var4, (Throwable) null);
                        return ja4Var;
                    }
                } catch (Throwable th3) {
                    rr3Var3 = tu2VarA;
                    th2 = th3;
                    rr3Var4 = rr3Var3;
                    rr3Var3.b(th2);
                    if (!(th2 instanceof la4)) {
                        throw th2;
                    }
                    if (!(th2 instanceof dw2) && !(th2 instanceof CancellationException)) {
                        rr3Var3.a(th2);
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
                rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
                try {
                    defpackage.dm3 dm3Var2 = this.h;
                    URL url2 = new URL(str);
                    uq1Var.a = rr3VarA;
                    uq1Var.b = rr3VarA;
                    uq1Var.e = 2;
                    Object objA2 = defpackage.dm3.a(dm3Var2, url2, null, uq1Var, 30);
                    if (objA2 != objF) {
                        rr3Var = rr3VarA;
                        obj = objA2;
                        rr3Var2 = rr3Var;
                        ja4Var2 = (ja4) obj;
                        if (ja4Var2 instanceof i01) {
                        }
                        fu.a(rr3Var2, (Throwable) null);
                        return ja4Var2;
                    }
                } catch (Throwable th4) {
                    rr3Var = rr3VarA;
                    th = th4;
                    rr3Var2 = rr3Var;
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
            }
            return objF;
        }
        if (i2 == 1) {
            rr3Var4 = uq1Var.b;
            rr3Var3 = uq1Var.a;
            try {
                n32.b(obj);
                ja4Var = (ja4) obj;
                if (ja4Var instanceof i01) {
                    xs3.a((i01) ja4Var, false);
                }
                fu.a(rr3Var4, (Throwable) null);
                return ja4Var;
            } catch (Throwable th5) {
                th2 = th5;
                try {
                    rr3Var3.b(th2);
                    if (!(th2 instanceof la4)) {
                    }
                } finally {
                }
            }
        } else {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rr3Var2 = uq1Var.b;
            rr3Var = uq1Var.a;
            try {
                n32.b(obj);
                ja4Var2 = (ja4) obj;
                if (ja4Var2 instanceof i01) {
                    xs3.a((i01) ja4Var2, false);
                }
                fu.a(rr3Var2, (Throwable) null);
                return ja4Var2;
            } catch (Throwable th6) {
                th = th6;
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

    /* JADX WARN: Code restructure failed: missing block: B:34:0x008a, code lost:
    
        if (r7 == r1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(r10 r10Var) {
        sq1 sq1Var;
        Object objA;
        if (r10Var instanceof sq1) {
            sq1Var = (sq1) r10Var;
            int i = sq1Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                sq1Var.d = i - Integer.MIN_VALUE;
            } else {
                sq1Var = new sq1(this, r10Var);
            }
        }
        Object objB = sq1Var.b;
        Object objF = xz0.f();
        int i2 = sq1Var.d;
        if (i2 == 0) {
            n32.b(objB);
            ex0 ex0Var = this.f;
            sq1Var.a = this;
            sq1Var.d = 1;
            hr hrVar = (hr) ex0Var.a;
            if (hrVar.o.get() || (objA = hrVar.a((qb0) null, (r10) sq1Var)) != xz0.f()) {
                objA = j03.a;
            }
            if (objA != xz0.f()) {
                objA = j03.a;
            }
            if (objA != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = sq1Var.a;
            n32.b(objB);
            ja4 ja4Var = (ja4) objB;
            if (ja4Var instanceof i01) {
                return (i01) ja4Var;
            }
            ja4Var.getClass();
            return ((hr) this.f.a).o.get() ? new q01(j03.a) : new m01("Failed to get the CSRB flags", kk1.a);
        }
        this = sq1Var.a;
        n32.b(objB);
        if (((hr) this.f.a).o.get()) {
            return new q01(j03.a);
        }
        sq1Var.a = this;
        sq1Var.d = 2;
        objB = this.b(sq1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(yq1 yq1Var, r10 r10Var) {
        vq1 vq1Var;
        long j;
        long jT;
        vm3 vm3Var;
        yq1Var.getClass();
        if (r10Var instanceof vq1) {
            vq1Var = (vq1) r10Var;
            int i = vq1Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                vq1Var.e = i - Integer.MIN_VALUE;
            } else {
                vq1Var = new vq1(yq1Var, r10Var);
            }
        }
        Object objA = vq1Var.c;
        Object objF = xz0.f();
        int i2 = vq1Var.e;
        boolean z = true;
        if (i2 == 0) {
            n32.b(objA);
            cb3 cb3Var = yq1Var.j;
            vq1Var.a = yq1Var;
            vq1Var.e = 1;
            cb3Var.getClass();
            objA = cb3.a(cb3Var, vq1Var);
            if (objA != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = vq1Var.b;
            yq1Var = vq1Var.a;
            n32.b(objA);
            jT = u80.t(((ua3) objA).x(), defpackage.w80.d);
            vm3Var = yq1Var.f.s;
            vm3Var.getClass();
            a aVar = s80.b;
            if (s80.o(j, s80.O(jT, ((s80) vm3Var.a("gads:sdk_core_ttl_seconds", hc4.a(30, defpackage.w80.h, "gads:sdk_core_ttl_seconds", "key"), yr.l)).W())) >= 0) {
                z = false;
            }
            return fn.a(z);
        }
        yq1Var = vq1Var.a;
        n32.b(objA);
        String strV = ((ua3) objA).v();
        strV.getClass();
        if (!es2.f0(strV)) {
            vm3 vm3Var2 = yq1Var.f.s;
            vm3Var2.getClass();
            if (s80.o(((s80) vm3Var2.a("gads:sdk_core_ttl_seconds", hc4.a(30, defpackage.w80.h, "gads:sdk_core_ttl_seconds", "key"), yr.l)).W(), s80.b.c()) > 0) {
                yq1Var.g.getClass();
                long jT2 = u80.t(System.currentTimeMillis(), defpackage.w80.d);
                cb3 cb3Var2 = yq1Var.j;
                vq1Var.a = yq1Var;
                vq1Var.b = jT2;
                vq1Var.e = 2;
                cb3Var2.getClass();
                objA = cb3.a(cb3Var2, vq1Var);
                if (objA != objF) {
                    j = jT2;
                    jT = u80.t(((ua3) objA).x(), defpackage.w80.d);
                    vm3Var = yq1Var.f.s;
                    vm3Var.getClass();
                    a aVar2 = s80.b;
                    if (s80.o(j, s80.O(jT, ((s80) vm3Var.a("gads:sdk_core_ttl_seconds", hc4.a(30, defpackage.w80.h, "gads:sdk_core_ttl_seconds", "key"), yr.l)).W())) >= 0) {
                    }
                }
                return objF;
            }
        }
        return fn.a(z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b8, code lost:
    
        if (ads_mobile_sdk.uw0.a(r14, r13, (com.google.gson.JsonObject) r15, r0) != r1) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ads_mobile_sdk.rp0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fl1 fl1Var, r10 r10Var) {
        hq1 hq1Var;
        fl1 fl1Var2;
        uw0 uw0Var;
        if (r10Var instanceof hq1) {
            hq1Var = (hq1) r10Var;
            int i = hq1Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                hq1Var.e = i - Integer.MIN_VALUE;
            } else {
                hq1Var = new hq1(this, r10Var);
            }
        }
        Object obj = hq1Var.c;
        Object objF = xz0.f();
        int i2 = hq1Var.e;
        if (i2 == 0) {
            n32.b(obj);
            if (fl1Var == null) {
                return j03.a;
            }
            ex0 ex0Var = this.f;
            if ((ex0Var.w || ex0Var.x > 0.0d) && !((hr) ex0Var.a).o.get()) {
                defpackage.wz3 wz3Var = this.p;
                if (wz3Var == null) {
                    vz0.l("consentStringsProvider");
                    wz3Var = null;
                }
                defpackage.dx dxVar = ((g30) wz3Var).C;
                hq1Var.a = this;
                hq1Var.b = fl1Var;
                hq1Var.e = 1;
                if (dxVar.h0(hq1Var) != objF) {
                }
                return objF;
            }
            o20 o20Var = this.e;
            iq1 iq1Var = new iq1(this, fl1Var, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(iq1Var, null), 2, (Object) null);
            return j03.a;
        }
        if (i2 == 1) {
            fl1Var = hq1Var.b;
            this = (yq1) hq1Var.a;
            n32.b(obj);
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    n32.b(obj);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fl1Var2 = hq1Var.b;
            uw0Var = (uw0) hq1Var.a;
            n32.b(obj);
            hq1Var.a = null;
            hq1Var.b = null;
            hq1Var.e = 3;
            uw0Var.getClass();
        }
        uw0 uw0Var2 = this.i;
        defpackage.wz3 wz3Var2 = this.p;
        if (wz3Var2 == null) {
            vz0.l("consentStringsProvider");
            wz3Var2 = null;
        }
        hq1Var.a = uw0Var2;
        hq1Var.b = fl1Var;
        hq1Var.e = 2;
        g30 g30Var = (g30) wz3Var2;
        g30Var.getClass();
        Object objE = g30.e(g30Var, hq1Var);
        if (objE != objF) {
            obj = objE;
            fl1Var2 = fl1Var;
            uw0Var = uw0Var2;
            hq1Var.a = null;
            hq1Var.b = null;
            hq1Var.e = 3;
            uw0Var.getClass();
        }
        return objF;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(yq1 yq1Var, String str, r10 r10Var) {
        xq1 xq1Var;
        yq1Var.getClass();
        if (r10Var instanceof xq1) {
            xq1Var = (xq1) r10Var;
            int i = xq1Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                xq1Var.d = i - Integer.MIN_VALUE;
            } else {
                xq1Var = new xq1(yq1Var, r10Var);
            }
        }
        Object objC = xq1Var.b;
        Object objF = xz0.f();
        int i2 = xq1Var.d;
        if (i2 == 0) {
            n32.b(objC);
            xq1Var.a = yq1Var;
            xq1Var.d = 1;
            objC = yq1Var.c(str, (r10) xq1Var);
            if (objC != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str2 = (String) xq1Var.a;
            n32.b(objC);
            return str2;
        }
        yq1Var = (yq1) xq1Var.a;
        n32.b(objC);
        ja4 ja4Var = (ja4) objC;
        if (ja4Var instanceof i01) {
            return null;
        }
        ja4Var.getClass();
        p53 p53Var = ((h81) ((q01) ja4Var).b).d;
        String strA = p53Var != null ? p53.a(p53Var) : null;
        if (strA != null && !es2.f0(strA)) {
            cb3 cb3Var = yq1Var.j;
            xq1Var.a = strA;
            xq1Var.d = 2;
            cb3Var.getClass();
            if (cb3.b(cb3Var, strA, xq1Var) == objF) {
                return objF;
            }
        }
        return strA;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0064, code lost:
    
        if (r6.c(r7, (r10) r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(yq1 yq1Var, String str, r10 r10Var) {
        tq1 tq1Var;
        yq1Var.getClass();
        if (r10Var instanceof tq1) {
            tq1Var = (tq1) r10Var;
            int i = tq1Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                tq1Var.d = i - Integer.MIN_VALUE;
            } else {
                tq1Var = new tq1(yq1Var, r10Var);
            }
        }
        Object objA = tq1Var.b;
        Object objF = xz0.f();
        int i2 = tq1Var.d;
        if (i2 == 0) {
            n32.b(objA);
            tq1Var.a = yq1Var;
            tq1Var.d = 1;
            objA = yq1Var.a(str, (r10) tq1Var);
            if (objA != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(objA);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yq1Var = tq1Var.a;
        n32.b(objA);
        ja4 ja4Var = (ja4) objA;
        if (ja4Var instanceof i01) {
            return j03.a;
        }
        ja4Var.getClass();
        fl1 fl1Var = (fl1) ((q01) ja4Var).b;
        tq1Var.a = null;
        tq1Var.d = 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(List list, Executor executor, r10 r10Var) throws Throwable {
        wq1 wq1Var;
        Object objG;
        if (r10Var instanceof wq1) {
            wq1Var = (wq1) r10Var;
            int i = wq1Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                wq1Var.e = i - Integer.MIN_VALUE;
            } else {
                wq1Var = new wq1(this, r10Var);
            }
        }
        Object objB = wq1Var.c;
        Object objF = xz0.f();
        int i2 = wq1Var.e;
        if (i2 == 0) {
            n32.b(objB);
            wq1Var.a = list;
            wq1Var.b = executor;
            wq1Var.e = 1;
            objB = b(wq1Var);
            if (objB != objF) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(objB);
                return objB;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        executor = wq1Var.b;
        list = wq1Var.a;
        n32.b(objB);
        ja4 ja4Var = (ja4) objB;
        if (ja4Var instanceof i01) {
            return fn.a(false);
        }
        ja4Var.getClass();
        fl1 fl1Var = (fl1) ((q01) ja4Var).b;
        wq1Var.a = null;
        wq1Var.b = null;
        wq1Var.e = 2;
        r31 r31Var = fl1Var.a;
        if (r31Var == null) {
            objG = fn.a(false);
        } else {
            r31Var.A.offer(list);
            objG = zn.g(fl1Var.b.getCoroutineContext(), new el1(r31Var, executor, null), wq1Var);
        }
        return objG == objF ? objF : objG;
    }
}
