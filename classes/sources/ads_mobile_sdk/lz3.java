package ads_mobile_sdk;

import androidx.webkit.WebViewCompat;
import defpackage.ab4;
import defpackage.bb4;
import defpackage.f74;
import defpackage.la4;
import defpackage.u04;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class lz3 extends lt2 implements bn0 {
    public r31 a;
    public int b;
    public final /* synthetic */ oz3 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ u04 e;
    public final /* synthetic */ ks3 f;
    public final /* synthetic */ eo2 g;
    public final /* synthetic */ t91 h;
    public final /* synthetic */ boolean i;
    public final /* synthetic */ mb0 j;
    public final /* synthetic */ String k;
    public final /* synthetic */ v14 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lz3(oz3 oz3Var, boolean z, u04 u04Var, ks3 ks3Var, eo2 eo2Var, t91 t91Var, boolean z2, mb0 mb0Var, String str, v14 v14Var, r10 r10Var) {
        super(2, r10Var);
        this.c = oz3Var;
        this.d = z;
        this.e = u04Var;
        this.f = ks3Var;
        this.g = eo2Var;
        this.h = t91Var;
        this.i = z2;
        this.j = mb0Var;
        this.k = str;
        this.l = v14Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new lz3(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object q01Var;
        rr3 rr3VarA;
        r31 r31Var;
        Object objF = xz0.f();
        int i = this.b;
        if (i == 0) {
            n32.b(obj);
            qn qnVar = this.c.p;
            boolean z = this.d;
            rs1 rs1Var = (rs1) qnVar.a;
            ex0 ex0Var = rs1Var.a;
            ex0Var.getClass();
            Boolean bool = Boolean.FALSE;
            ir irVar = yr.b;
            if (!((Boolean) ex0Var.a("gads:webview_capping:enabled", bool, irVar)).booleanValue() || z) {
                int iIncrementAndGet = rs1Var.b.incrementAndGet();
                rs1Var.c = iIncrementAndGet;
                q01Var = new q01(Integer.valueOf(iIncrementAndGet));
            } else {
                ex0 ex0Var2 = rs1Var.a;
                ex0Var2.getClass();
                if (((Boolean) ex0Var2.a("gads:webview_capping:enabled", bool, irVar)).booleanValue()) {
                    int i2 = rs1Var.b.get();
                    ex0 ex0Var3 = rs1Var.a;
                    if (i2 >= ((Number) ex0Var3.a("gads:max_live_webviews", defpackage.hh3.a(ex0Var3, "gads:max_live_webviews", "key", 5), yr.f)).intValue()) {
                        q01Var = t01.c;
                    }
                } else {
                    ex0 ex0Var4 = rs1Var.a;
                    int iIntValue = ((Number) ex0Var4.a("gads:max_live_webviews", defpackage.hh3.a(ex0Var4, "gads:max_live_webviews", "key", 5), yr.f)).intValue();
                    while (true) {
                        int i3 = rs1Var.b.get();
                        if (i3 >= iIntValue) {
                            q01Var = t01.c;
                            break;
                        }
                        int i4 = i3 + 1;
                        if (rs1Var.b.compareAndSet(i3, i4)) {
                            rs1Var.c = i4;
                            q01Var = new q01(Integer.valueOf(i4));
                            break;
                        }
                    }
                }
            }
            if (q01Var instanceof i01) {
                return q01Var;
            }
            s11 s11Var = s11.CUI_NAME_WEBVIEW_INITIALIZATION;
            oz3 oz3Var = this.c;
            mb0 mb0Var = this.j;
            String str = this.k;
            v14 v14Var = this.l;
            WeakHashMap weakHashMap = hs3.a;
            rr3VarA = hs3.a(s11Var, tv.l(), false);
            try {
                r31 r31Var2 = new r31(oz3Var.d, oz3Var.c, oz3Var.b, mb0Var, oz3Var.g, oz3Var.f, oz3Var.a, str, v14Var, oz3Var.m, oz3Var.j, oz3Var.l, oz3Var.p);
                fu.a(rr3VarA, (Throwable) null);
                jz3 jz3Var = new jz3(this.c.p, r31Var2.m);
                bn2 bn2Var = this.c.q;
                this.a = r31Var2;
                this.b = 1;
                bn2Var.getClass();
                if (bn2.a(bn2Var, r31Var2, jz3Var, this) == objF) {
                    return objF;
                }
                r31Var = r31Var2;
            } catch (Throwable th) {
                try {
                    rr3VarA.b(th);
                    if (th instanceof la4) {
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
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } finally {
                    }
                }
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            r31 r31Var3 = this.a;
            n32.b(obj);
            r31Var = r31Var3;
        }
        u04 b04Var = this.e;
        if (b04Var == null) {
            oz3 oz3Var2 = this.c;
            b04Var = new b04(r31Var, oz3Var2.e, this.f, oz3Var2.h, oz3Var2.b, oz3Var2.l);
        }
        f74 f74Var = g41.v;
        oz3 oz3Var3 = this.c;
        o20 o20Var = oz3Var3.b;
        o21 o21Var = oz3Var3.h;
        rb rbVar = oz3Var3.f;
        ex0 ex0Var5 = oz3Var3.l;
        ab4 ab4Var = oz3Var3.r;
        defpackage.dm3 dm3Var = oz3Var3.n;
        f74Var.getClass();
        r31Var.getClass();
        o20Var.getClass();
        o21Var.getClass();
        rbVar.getClass();
        ex0Var5.getClass();
        dm3Var.getClass();
        r31 r31Var4 = r31Var;
        g41 g41Var = new g41(b04Var, r31Var4, o20Var, o21Var, rbVar, ex0Var5, ab4Var, dm3Var);
        bb4 bb4Var = this.c.k;
        ks3 ks3Var = this.f;
        eo2 eo2Var = this.g;
        t91 t91Var = this.h;
        xk1 xk1Var = ((wk1) bb4Var).a;
        r31Var4.addJavascriptInterface(new uk1(r31Var4, ks3Var, eo2Var, t91Var, (g83) xk1Var.a.get(), (rb) xk1Var.b.get(), (ex0) xk1Var.c.get()), "googleAdsJsInterface");
        r31Var4.setWebViewClient(g41Var);
        r31Var4.z = g41Var;
        r31Var4.setWebChromeClient(new u21(g41Var));
        r31Var4.y = b04Var;
        if (!this.i) {
            ex0 ex0Var6 = this.c.l;
            ex0Var6.getClass();
            if (((Boolean) ex0Var6.a("creative_webview_init_set_profile:enabled", Boolean.FALSE, yr.b)).booleanValue()) {
                defpackage.zl3 zl3Var = this.c.m;
                zl3Var.getClass();
                try {
                    if (zl3Var.a()) {
                        s11 s11Var2 = s11.CUI_NAME_WEBVIEW_PROFILE_SET;
                        WeakHashMap weakHashMap2 = hs3.a;
                        rr3VarA = hs3.a(s11Var2, tv.l(), true);
                        try {
                            WebViewCompat.setProfile(r31Var4, "GMA_WEBVIEW_PROFILE");
                            j03 j03Var = j03.a;
                            fu.a(rr3VarA, (Throwable) null);
                        } catch (Throwable th3) {
                            try {
                                rr3VarA.b(th3);
                                if (th3 instanceof la4) {
                                    throw th3;
                                }
                                if (!(th3 instanceof dw2) && !(th3 instanceof CancellationException)) {
                                    rr3VarA.a(th3);
                                }
                                if (th3 instanceof dw2) {
                                    throw new i21((dw2) th3);
                                }
                                if (th3 instanceof CancellationException) {
                                    throw new wz0(th3);
                                }
                                if (th3 instanceof w01) {
                                    throw th3;
                                }
                                throw new b01(th3);
                            } finally {
                            }
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return new q01(r31Var4);
    }
}
