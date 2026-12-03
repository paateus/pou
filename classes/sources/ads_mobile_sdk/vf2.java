package ads_mobile_sdk;

import android.view.View;
import com.google.common.base.Splitter;
import com.google.gson.JsonObject;
import defpackage.ng1;
import defpackage.rk3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class vf2 extends es implements rk3 {
    public final o20 c;
    public final JsonObject d;
    public final i2 e;
    public final kd2 f;
    public final s02 g;
    public final s93 h;
    public final ng1 i;
    public b21 j;
    public r31 k;
    public defpackage.lv3 l;
    public final boolean m;
    public final List n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vf2(a20 a20Var, o20 o20Var, JsonObject jsonObject, i2 i2Var, kd2 kd2Var, s02 s02Var, ex0 ex0Var, s93 s93Var) {
        super(ex0Var, a20Var);
        a20Var.getClass();
        o20Var.getClass();
        jsonObject.getClass();
        i2Var.getClass();
        kd2Var.getClass();
        s02Var.getClass();
        ex0Var.getClass();
        s93Var.getClass();
        this.c = o20Var;
        this.d = jsonObject;
        this.e = i2Var;
        this.f = kd2Var;
        this.g = s02Var;
        this.h = s93Var;
        this.i = tg1.b(false, 1, (Object) null);
        dg2 dg2Var = s02Var.n;
        this.m = (dg2Var != null ? dg2Var.a : null) == cg2.a;
        this.n = Collections.synchronizedList(new ArrayList());
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00dc, code lost:
    
        if (r12.a((r10) r0) == r1) goto L53;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ce A[Catch: all -> 0x0038, PHI: r2 r11
      0x00ce: PHI (r2v11 ads_mobile_sdk.vf2) = (r2v7 ads_mobile_sdk.vf2), (r2v10 ads_mobile_sdk.vf2), (r2v14 ads_mobile_sdk.vf2) binds: [B:48:0x00cc, B:44:0x00c7, B:22:0x0045] A[DONT_GENERATE, DONT_INLINE]
      0x00ce: PHI (r11v9 ng1) = (r11v6 ng1), (r11v19 ng1), (r11v20 ng1) binds: [B:48:0x00cc, B:44:0x00c7, B:22:0x0045] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0038, blocks: (B:15:0x0033, B:55:0x00e0, B:22:0x0045, B:49:0x00ce, B:51:0x00d2, B:25:0x004e, B:43:0x009e), top: B:61:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d2 A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:15:0x0033, B:55:0x00e0, B:22:0x0045, B:49:0x00ce, B:51:0x00d2, B:25:0x004e, B:43:0x009e), top: B:61:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r11v0, types: [ads_mobile_sdk.vf2] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10, types: [ng1] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object b(vf2 vf2Var, r10 r10Var) throws Throwable {
        mf2 mf2Var;
        ng1 ng1Var;
        Throwable th;
        vf2 vf2Var2;
        vf2 vf2Var3;
        ng1 ng1Var2;
        ng1 ng1Var3;
        long jW;
        r31 r31Var;
        vf2 vf2Var4;
        if (r10Var instanceof mf2) {
            mf2Var = (mf2) r10Var;
            int i = mf2Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                mf2Var.e = i - Integer.MIN_VALUE;
            } else {
                mf2Var = new mf2(vf2Var, r10Var);
            }
        }
        Object obj = mf2Var.c;
        Object objF = xz0.f();
        int i2 = mf2Var.e;
        try {
        } catch (Throwable th2) {
            ng1Var = vf2Var;
            th = th2;
        }
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = vf2Var.i;
                mf2Var.a = vf2Var;
                mf2Var.b = ng1Var;
                mf2Var.e = 1;
                vf2Var2 = vf2Var;
                if (ng1Var.c(null, mf2Var) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    ng1 ng1Var4 = mf2Var.b;
                    vf2Var3 = mf2Var.a;
                    n32.b(obj);
                    ng1Var3 = ng1Var4;
                    ex0 ex0Var = vf2Var3.a;
                    ex0Var.getClass();
                    a aVar = s80.b;
                    jW = ((s80) ex0Var.a("gads:omid:destroy_webview_delay", s80.k(u80.s(2, defpackage.w80.e)), yr.j)).W();
                    mf2Var.a = vf2Var3;
                    mf2Var.b = ng1Var3;
                    mf2Var.e = 3;
                    ng1Var2 = ng1Var3;
                    if (t50.b(jW, mf2Var) == objF) {
                        r31Var = vf2Var3.k;
                        if (r31Var != null) {
                        }
                        vf2Var4 = vf2Var3;
                        vf2Var = ng1Var2;
                        vf2Var4.j = null;
                        vf2Var4.l = null;
                        vf2Var4.k = null;
                        j03 j03Var = j03.a;
                        vf2Var.b(null);
                        return j03Var;
                    }
                    return objF;
                }
                if (i2 != 3) {
                    if (i2 != 4) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ng1 ng1Var5 = mf2Var.b;
                    vf2Var4 = mf2Var.a;
                    n32.b(obj);
                    vf2Var = ng1Var5;
                    vf2Var4.j = null;
                    vf2Var4.l = null;
                    vf2Var4.k = null;
                    j03 j03Var2 = j03.a;
                    vf2Var.b(null);
                    return j03Var2;
                }
                ng1 ng1Var6 = mf2Var.b;
                vf2Var3 = mf2Var.a;
                n32.b(obj);
                ng1Var2 = ng1Var6;
                r31Var = vf2Var3.k;
                if (r31Var != null) {
                    mf2Var.a = vf2Var3;
                    mf2Var.b = ng1Var2;
                    mf2Var.e = 4;
                }
                vf2Var4 = vf2Var3;
                vf2Var = ng1Var2;
                vf2Var4.j = null;
                vf2Var4.l = null;
                vf2Var4.k = null;
                j03 j03Var22 = j03.a;
                vf2Var.b(null);
                return j03Var22;
            }
            ng1 ng1Var7 = mf2Var.b;
            vf2 vf2Var5 = mf2Var.a;
            n32.b(obj);
            ng1Var = ng1Var7;
            vf2Var2 = vf2Var5;
            b21 b21Var = vf2Var2.j;
            if (b21Var != null) {
                a.a(b21Var, (CancellationException) null, 1, (Object) null);
            }
            o50 o50Var = vf2Var2.g.o;
            if (o50Var != null) {
                a.a(o50Var, (CancellationException) null, 1, (Object) null);
            }
            vf2Var2.n.clear();
            defpackage.lv3 lv3Var = vf2Var2.l;
            if (lv3Var == null) {
                vf2Var3 = vf2Var2;
                ng1Var2 = ng1Var;
                r31Var = vf2Var3.k;
                if (r31Var != null) {
                }
                vf2Var4 = vf2Var3;
                vf2Var = ng1Var2;
                vf2Var4.j = null;
                vf2Var4.l = null;
                vf2Var4.k = null;
                j03 j03Var222 = j03.a;
                vf2Var.b(null);
                return j03Var222;
            }
            a20 a20Var = vf2Var2.b;
            nf2 nf2Var = new nf2(vf2Var2, lv3Var, null);
            mf2Var.a = vf2Var2;
            mf2Var.b = ng1Var;
            mf2Var.e = 2;
            if (zn.g(a20Var, nf2Var, mf2Var) != objF) {
                vf2Var3 = vf2Var2;
                ng1Var3 = ng1Var;
                ex0 ex0Var2 = vf2Var3.a;
                ex0Var2.getClass();
                a aVar2 = s80.b;
                jW = ((s80) ex0Var2.a("gads:omid:destroy_webview_delay", s80.k(u80.s(2, defpackage.w80.e)), yr.j)).W();
                mf2Var.a = vf2Var3;
                mf2Var.b = ng1Var3;
                mf2Var.e = 3;
                ng1Var2 = ng1Var3;
                if (t50.b(jW, mf2Var) == objF) {
                }
            }
            return objF;
        } catch (Throwable th3) {
            th = th3;
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object c(vf2 vf2Var, r10 r10Var) {
        of2 of2Var;
        ng1 ng1Var;
        if (r10Var instanceof of2) {
            of2Var = (of2) r10Var;
            int i = of2Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                of2Var.e = i - Integer.MIN_VALUE;
            } else {
                of2Var = new of2(vf2Var, r10Var);
            }
        }
        Object obj = of2Var.c;
        Object objF = xz0.f();
        int i2 = of2Var.e;
        boolean z = true;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = vf2Var.i;
            of2Var.a = vf2Var;
            of2Var.b = ng1Var;
            of2Var.e = 1;
            if (ng1Var.c(null, of2Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = of2Var.b;
            vf2 vf2Var2 = of2Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            vf2Var = vf2Var2;
        }
        try {
            if (vf2Var.l == null && vf2Var.j == null) {
                z = false;
            }
            Boolean boolA = fn.a(z);
            ng1Var.b(null);
            return boolA;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0084, code lost:
    
        if ((r8 != null ? r8.a : null) == ads_mobile_sdk.cg2.b) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0093, code lost:
    
        if (r7.a("Google", true, ads_mobile_sdk.x91.e, (r10) r0) == r1) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object d(vf2 vf2Var, r10 r10Var) {
        sf2 sf2Var;
        if (r10Var instanceof sf2) {
            sf2Var = (sf2) r10Var;
            int i = sf2Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                sf2Var.d = i - Integer.MIN_VALUE;
            } else {
                sf2Var = new sf2(vf2Var, r10Var);
            }
        }
        Object objC = sf2Var.b;
        Object objF = xz0.f();
        int i2 = sf2Var.d;
        if (i2 == 0) {
            n32.b(objC);
            Boolean bool = (Boolean) vf2Var.f.f.b("IsActive", fd2.a);
            if (bool != null && bool.booleanValue()) {
                ds1 ds1Var = ds1.a;
                if (ds1.a(vf2Var.d, "enable_omid", false)) {
                    sf2Var.a = vf2Var;
                    sf2Var.d = 1;
                    objC = c(vf2Var, sf2Var);
                    if (objC != objF) {
                    }
                    return objF;
                }
            }
            return j03.a;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(objC);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        vf2Var = sf2Var.a;
        n32.b(objC);
        if (!((Boolean) objC).booleanValue()) {
            s02 s02Var = vf2Var.g;
            if (s02Var.b == q02.b) {
                dg2 dg2Var = s02Var.n;
            }
            sf2Var.a = null;
            sf2Var.d = 2;
        }
        return j03.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, boolean z, x91 x91Var, r10 r10Var) {
        ff2 ff2Var;
        vf2 vf2Var;
        ng1 ng1Var;
        String str2;
        x91 x91Var2;
        boolean z2;
        if (r10Var instanceof ff2) {
            ff2Var = (ff2) r10Var;
            int i = ff2Var.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                ff2Var.h = i - Integer.MIN_VALUE;
            } else {
                ff2Var = new ff2(this, r10Var);
            }
        }
        Object obj = ff2Var.f;
        Object objF = xz0.f();
        int i2 = ff2Var.h;
        if (i2 == 0) {
            n32.b(obj);
            ng1 ng1Var2 = this.i;
            ff2Var.a = this;
            ff2Var.b = str;
            ff2Var.c = x91Var;
            ff2Var.d = ng1Var2;
            ff2Var.e = z;
            ff2Var.h = 1;
            if (ng1Var2.c(null, ff2Var) == objF) {
                return objF;
            }
            vf2Var = this;
            ng1Var = ng1Var2;
            str2 = str;
            x91Var2 = x91Var;
            z2 = z;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            boolean z3 = ff2Var.e;
            ng1Var = ff2Var.d;
            x91 x91Var3 = ff2Var.c;
            String str3 = ff2Var.b;
            vf2 vf2Var2 = ff2Var.a;
            n32.b(obj);
            z2 = z3;
            vf2Var = vf2Var2;
            x91Var2 = x91Var3;
            str2 = str3;
        }
        try {
            dg2 dg2Var = vf2Var.g.n;
            if (dg2Var == null) {
                return j03.a;
            }
            e12 e12Var = new e12();
            e12 e12Var2 = new e12();
            e12 e12Var3 = new e12();
            int iOrdinal = dg2Var.a.ordinal();
            if (iOrdinal == 0) {
                r31 r31Var = vf2Var.g.j;
                if (r31Var == null) {
                    f01.c("No media webview in OmidNativeMonitor", null);
                    return j03.a;
                }
                if (r31Var.d() == null) {
                    f01.c("No video controller in OmidNativeMonitor", null);
                    return j03.a;
                }
                e12Var.a = cx.b(r31Var);
                vf2Var.k = r31Var;
                e12Var2.a = l40.e;
                e12Var3.a = xh2.c;
            } else {
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        throw new ok1();
                    }
                    f01.c("Unknown media type in OmidNativeMonitor", null);
                    return j03.a;
                }
                o50 o50Var = vf2Var.g.o;
                if (o50Var == null) {
                    f01.c("No omid webview in OmidNativeMonitor", null);
                    return j03.a;
                }
                e12Var.a = o50Var;
                e12Var2.a = l40.d;
                e12Var3.a = xh2.d;
                ex0 ex0Var = vf2Var.a;
                ex0Var.getClass();
                if (((Boolean) ex0Var.a("gads:native_click_protection:enabled", Boolean.FALSE, yr.b)).booleanValue()) {
                    o20 o20Var = vf2Var.c;
                    gf2 gf2Var = new gf2(o50Var, vf2Var, null);
                    sb0 sb0Var = sb0.a;
                    o20Var.getClass();
                    sb0Var.getClass();
                    zn.d(o20Var, sb0Var, (s20) null, new ws3(gf2Var, null), 2, (Object) null);
                }
            }
            o20 o20Var2 = vf2Var.c;
            if2 if2Var = new if2(e12Var, vf2Var, str2, e12Var2, x91Var2, e12Var3, z2, null);
            sb0 sb0Var2 = sb0.a;
            o20Var2.getClass();
            sb0Var2.getClass();
            vf2Var.j = zn.d(o20Var2, sb0Var2, (s20) null, new ws3(if2Var, null), 2, (Object) null);
            return j03.a;
        } finally {
            ng1Var.b(null);
        }
    }

    @Override // defpackage.wd3
    public final Object j(r10 r10Var) {
        return d(this, r10Var);
    }

    @Override // defpackage.rk3
    public final Object m(r10 r10Var) {
        return c(this, r10Var);
    }

    @Override // defpackage.rk3
    public final Object n(r10 r10Var) throws Throwable {
        Object objA = a("measurePreviousView", new pf2(this, null), r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }

    @Override // defpackage.wd3
    public final Object o(r10 r10Var) throws Throwable {
        dg2 dg2Var = this.g.n;
        if ((dg2Var != null ? dg2Var.a : null) != cg2.a) {
            return j03.a;
        }
        Object objA = a("onAdClicked", new qf2(null), r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }

    @Override // defpackage.wd3
    public final Object r(r10 r10Var) throws Throwable {
        Object objA = a("onAdImpression", new rf2(null), r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }

    @Override // defpackage.rk3
    public final Object a(View view, tx0 tx0Var, String str, r10 r10Var) throws Throwable {
        Object objA = a("addFriendlyObstruction", new ef2(this, view, tx0Var, str, null), r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c5 A[Catch: all -> 0x00cb, TRY_LEAVE, TryCatch #3 {all -> 0x00cb, blocks: (B:43:0x00c1, B:45:0x00c5, B:50:0x00cd, B:52:0x00d1, B:55:0x00d7), top: B:80:0x00c1 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cd A[Catch: all -> 0x00cb, TRY_ENTER, TryCatch #3 {all -> 0x00cb, blocks: (B:43:0x00c1, B:45:0x00c5, B:50:0x00cd, B:52:0x00d1, B:55:0x00d7), top: B:80:0x00c1 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00c1 A[EXC_TOP_SPLITTER, PHI: r2 r9 r10 r11
      0x00c1: PHI (r2v6 ads_mobile_sdk.vf2) = (r2v5 ads_mobile_sdk.vf2), (r2v11 ads_mobile_sdk.vf2) binds: [B:41:0x00be, B:22:0x0051] A[DONT_GENERATE, DONT_INLINE]
      0x00c1: PHI (r9v9 ng1) = (r9v8 ng1), (r9v16 ng1) binds: [B:41:0x00be, B:22:0x0051] A[DONT_GENERATE, DONT_INLINE]
      0x00c1: PHI (r10v6 cn0) = (r10v5 cn0), (r10v23 cn0) binds: [B:41:0x00be, B:22:0x0051] A[DONT_GENERATE, DONT_INLINE]
      0x00c1: PHI (r11v6 java.lang.String) = (r11v5 java.lang.String), (r11v16 java.lang.String) binds: [B:41:0x00be, B:22:0x0051] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v0, types: [cn0] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, cn0 cn0Var, r10 r10Var) throws Throwable {
        kf2 kf2Var;
        ng1 ng1Var;
        cn0 cn0Var2;
        String str2;
        cn0 cn0Var3;
        vf2 vf2Var;
        ng1 ng1Var2;
        Throwable th;
        r31 r31Var;
        if (r10Var instanceof kf2) {
            kf2Var = (kf2) r10Var;
            int i = kf2Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                kf2Var.g = i - Integer.MIN_VALUE;
            } else {
                kf2Var = new kf2(this, r10Var);
            }
        }
        Object obj = kf2Var.e;
        Object objF = xz0.f();
        int i2 = kf2Var.g;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = this.i;
                kf2Var.a = this;
                kf2Var.b = str;
                kf2Var.c = cn0Var;
                kf2Var.d = ng1Var;
                kf2Var.g = 1;
                cn0Var2 = cn0Var;
                if (ng1Var.c(null, kf2Var) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    cn0 cn0Var4 = kf2Var.c;
                    str2 = (String) kf2Var.b;
                    vf2 vf2Var2 = (vf2) kf2Var.a;
                    n32.b(obj);
                    vf2Var = vf2Var2;
                    cn0Var3 = cn0Var4;
                    ng1Var2 = vf2Var.i;
                    kf2Var.a = vf2Var;
                    kf2Var.b = str2;
                    kf2Var.c = cn0Var3;
                    kf2Var.d = ng1Var2;
                    kf2Var.g = 3;
                    if (ng1Var2.c(null, kf2Var) != objF) {
                        r31Var = vf2Var.k;
                        if (r31Var != null) {
                        }
                    }
                    return objF;
                }
                if (i2 != 3) {
                    if (i2 != 4) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ng1Var2 = (ng1) kf2Var.b;
                    str = (String) kf2Var.a;
                    try {
                        n32.b(obj);
                        j03 j03Var = j03.a;
                        return j03.a;
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            throw th;
                        } catch (CancellationException unused) {
                            Splitter splitter = f01.a;
                            f01.c("Ad session was cancelled in " + str, null);
                            return j03.a;
                        }
                    }
                }
                ng1Var2 = kf2Var.d;
                cn0Var3 = kf2Var.c;
                str2 = (String) kf2Var.b;
                vf2Var = (vf2) kf2Var.a;
                n32.b(obj);
                try {
                    r31Var = vf2Var.k;
                    if (r31Var != null) {
                        return j03.a;
                    }
                    defpackage.lv3 lv3Var = vf2Var.l;
                    if (lv3Var == null) {
                        return j03.a;
                    }
                    lf2 lf2Var = new lf2(cn0Var3, r31Var, lv3Var, null);
                    kf2Var.a = str2;
                    kf2Var.b = ng1Var2;
                    kf2Var.c = null;
                    kf2Var.d = null;
                    kf2Var.g = 4;
                    if (vf2Var.a(lf2Var, kf2Var) != objF) {
                        str = str2;
                        j03 j03Var2 = j03.a;
                        return j03.a;
                    }
                    return objF;
                } catch (Throwable th3) {
                    String str3 = str2;
                    th = th3;
                    str = str3;
                    throw th;
                }
            }
            ng1 ng1Var3 = kf2Var.d;
            cn0 cn0Var5 = kf2Var.c;
            str = (String) kf2Var.b;
            vf2 vf2Var3 = (vf2) kf2Var.a;
            n32.b(obj);
            ng1Var = ng1Var3;
            this = vf2Var3;
            cn0Var2 = cn0Var5;
            b21 b21Var = this.j;
            if (b21Var == null) {
                return j03.a;
            }
            try {
                kf2Var.a = this;
                kf2Var.b = str;
                kf2Var.c = cn0Var2;
                kf2Var.d = null;
                kf2Var.g = 2;
                if (b21Var.h0(kf2Var) != objF) {
                    cn0 cn0Var6 = cn0Var2;
                    str2 = str;
                    cn0Var3 = cn0Var6;
                    vf2Var = this;
                    ng1Var2 = vf2Var.i;
                    kf2Var.a = vf2Var;
                    kf2Var.b = str2;
                    kf2Var.c = cn0Var3;
                    kf2Var.d = ng1Var2;
                    kf2Var.g = 3;
                    if (ng1Var2.c(null, kf2Var) != objF) {
                    }
                }
                return objF;
            } catch (CancellationException unused2) {
                cn0Var = str;
                str = cn0Var;
                Splitter splitter2 = f01.a;
                f01.c("Ad session was cancelled in " + str, null);
                return j03.a;
            }
        } finally {
            ng1Var.b(null);
        }
    }

    @Override // defpackage.rk3
    public final Object a(c04 c04Var) {
        return b(this, c04Var);
    }

    @Override // defpackage.wd3
    public final Object a(r10 r10Var) throws Throwable {
        Object objB = b(this, r10Var);
        return objB == xz0.f() ? objB : j03.a;
    }

    @Override // defpackage.rk3
    public final Object a(View view, r10 r10Var) throws Throwable {
        if (this.m) {
            return j03.a;
        }
        Object objA = a("updateRegisteredAdView", new uf2(this, view, null), r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }
}
