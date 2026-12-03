package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import defpackage.la4;
import defpackage.wm3;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ww2 extends lt2 implements bn0 {
    public rr3 a;
    public rr3 b;
    public int c;
    public final /* synthetic */ px2 d;
    public final /* synthetic */ wm3 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ww2(px2 px2Var, wm3 wm3Var, r10 r10Var) {
        super(2, r10Var);
        this.d = px2Var;
        this.e = wm3Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new ww2(this.d, this.e, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new ww2(this.d, this.e, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0145 A[Catch: all -> 0x0151, TryCatch #1 {all -> 0x0151, blocks: (B:101:0x013e, B:103:0x0145, B:105:0x0149, B:107:0x014d, B:110:0x0153, B:112:0x0157, B:114:0x015b, B:116:0x015f, B:117:0x0160, B:118:0x0165, B:119:0x0166, B:120:0x016d, B:121:0x016e, B:122:0x0175, B:123:0x0176), top: B:130:0x013e }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0176 A[Catch: all -> 0x0151, TRY_LEAVE, TryCatch #1 {all -> 0x0151, blocks: (B:101:0x013e, B:103:0x0145, B:105:0x0149, B:107:0x014d, B:110:0x0153, B:112:0x0157, B:114:0x015b, B:116:0x015f, B:117:0x0160, B:118:0x0165, B:119:0x0166, B:120:0x016d, B:121:0x016e, B:122:0x0175, B:123:0x0176), top: B:130:0x013e }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ad A[Catch: all -> 0x00b9, TryCatch #4 {all -> 0x00b9, blocks: (B:46:0x00a6, B:48:0x00ad, B:50:0x00b1, B:52:0x00b5, B:55:0x00bb, B:57:0x00bf, B:59:0x00c3, B:61:0x00c7, B:62:0x00c8, B:63:0x00cd, B:64:0x00ce, B:65:0x00d5, B:66:0x00d6, B:67:0x00dd, B:68:0x00de), top: B:135:0x00a6 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00de A[Catch: all -> 0x00b9, TRY_LEAVE, TryCatch #4 {all -> 0x00b9, blocks: (B:46:0x00a6, B:48:0x00ad, B:50:0x00b1, B:52:0x00b5, B:55:0x00bb, B:57:0x00bf, B:59:0x00c3, B:61:0x00c7, B:62:0x00c8, B:63:0x00cd, B:64:0x00ce, B:65:0x00d5, B:66:0x00d6, B:67:0x00dd, B:68:0x00de), top: B:135:0x00a6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        rr3 rr3Var;
        CancellationException th;
        rr3 rr3Var2;
        rr3 rr3Var3;
        CancellationException th2;
        rr3 rr3Var4;
        Object objF = xz0.f();
        int i = this.c;
        if (i == 0) {
            n32.b(obj);
            px2 px2Var = this.d;
            g83 g83Var = px2Var.e;
            s11 s11Var = s11.CUI_NAME_ADREQUEST;
            List listE = sv.e(px2Var.g.toString());
            px2 px2Var2 = this.d;
            ks3 ks3Var = px2Var2.c;
            wm3 wm3Var = this.e;
            rr3 rr3Var5 = hs3.b().a;
            String str = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            if (rr3Var5 == null) {
                tu2 tu2VarA = g83.a(g83Var, s11Var, listE, ks3Var);
                try {
                    n03 n03Var = px2Var2.c.a;
                    n03Var.a = px2Var2.f;
                    n03Var.c = px2Var2.g;
                    BaseRequest baseRequest = px2Var2.h;
                    String strS = baseRequest != null ? baseRequest.s() : null;
                    if (strS == null) {
                        strS = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                    }
                    n03Var.b = strS;
                    BaseRequest baseRequest2 = px2Var2.h;
                    n03Var.f = baseRequest2 != null ? baseRequest2.C() : false;
                    BaseRequest baseRequest3 = px2Var2.h;
                    String strB = baseRequest3 != null ? baseRequest3.B() : null;
                    if (strB != null) {
                        str = strB;
                    }
                    n03Var.g = str;
                    this.a = tu2VarA;
                    this.b = tu2VarA;
                    this.c = 1;
                    if (px2.a(px2Var2, wm3Var, this) != objF) {
                        rr3Var3 = tu2VarA;
                        j03 j03Var = j03.a;
                        fu.a(rr3Var3, (Throwable) null);
                    }
                } catch (Throwable th3) {
                    rr3Var3 = tu2VarA;
                    th2 = th3;
                    rr3Var4 = rr3Var3;
                    rr3Var4.b(th2);
                    if (!(th2 instanceof la4)) {
                        throw th2;
                    }
                    if (!(th2 instanceof dw2) && !(th2 instanceof CancellationException)) {
                        rr3Var4.a(th2);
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
                    n03 n03Var2 = px2Var2.c.a;
                    n03Var2.a = px2Var2.f;
                    n03Var2.c = px2Var2.g;
                    BaseRequest baseRequest4 = px2Var2.h;
                    String strS2 = baseRequest4 != null ? baseRequest4.s() : null;
                    if (strS2 == null) {
                        strS2 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                    }
                    n03Var2.b = strS2;
                    BaseRequest baseRequest5 = px2Var2.h;
                    n03Var2.f = baseRequest5 != null ? baseRequest5.C() : false;
                    BaseRequest baseRequest6 = px2Var2.h;
                    String strB2 = baseRequest6 != null ? baseRequest6.B() : null;
                    if (strB2 != null) {
                        str = strB2;
                    }
                    n03Var2.g = str;
                    this.a = rr3VarA;
                    this.b = rr3VarA;
                    this.c = 2;
                    if (px2.a(px2Var2, wm3Var, this) != objF) {
                        rr3Var = rr3VarA;
                        j03 j03Var2 = j03.a;
                        fu.a(rr3Var, (Throwable) null);
                    }
                } catch (Throwable th4) {
                    rr3Var = rr3VarA;
                    th = th4;
                    rr3Var2 = rr3Var;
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
            }
            return objF;
        }
        if (i == 1) {
            rr3Var3 = this.b;
            rr3Var4 = this.a;
            try {
                n32.b(obj);
                j03 j03Var3 = j03.a;
                fu.a(rr3Var3, (Throwable) null);
            } catch (Throwable th5) {
                th2 = th5;
                try {
                    rr3Var4.b(th2);
                    if (!(th2 instanceof la4)) {
                    }
                } finally {
                }
            }
        } else {
            if (i != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rr3Var = this.b;
            rr3Var2 = this.a;
            try {
                n32.b(obj);
                j03 j03Var22 = j03.a;
                fu.a(rr3Var, (Throwable) null);
            } catch (Throwable th6) {
                th = th6;
                try {
                    rr3Var2.b(th);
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
        return j03.a;
    }
}
