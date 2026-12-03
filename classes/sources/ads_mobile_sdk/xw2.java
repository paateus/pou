package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import defpackage.la4;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class xw2 extends lt2 implements bn0 {
    public rr3 a;
    public rr3 b;
    public int c;
    public final /* synthetic */ px2 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xw2(px2 px2Var, r10 r10Var) {
        super(2, r10Var);
        this.d = px2Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new xw2(this.d, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new xw2(this.d, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x016d A[Catch: all -> 0x0148, TRY_LEAVE, TryCatch #2 {all -> 0x0148, blocks: (B:95:0x0135, B:97:0x013c, B:99:0x0140, B:101:0x0144, B:104:0x014a, B:106:0x014e, B:108:0x0152, B:110:0x0156, B:111:0x0157, B:112:0x015c, B:113:0x015d, B:114:0x0164, B:115:0x0165, B:116:0x016c, B:117:0x016d), top: B:125:0x0135 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0094 A[Catch: all -> 0x002b, TRY_LEAVE, TryCatch #5 {all -> 0x002b, blocks: (B:14:0x0026, B:38:0x008e, B:40:0x0094), top: B:130:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a8 A[Catch: all -> 0x00b4, TryCatch #0 {all -> 0x00b4, blocks: (B:44:0x00a1, B:46:0x00a8, B:48:0x00ac, B:50:0x00b0, B:53:0x00b6, B:55:0x00ba, B:57:0x00be, B:59:0x00c2, B:60:0x00c3, B:61:0x00c8, B:62:0x00c9, B:63:0x00d0, B:64:0x00d1, B:65:0x00d8, B:66:0x00d9), top: B:122:0x00a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d9 A[Catch: all -> 0x00b4, TRY_LEAVE, TryCatch #0 {all -> 0x00b4, blocks: (B:44:0x00a1, B:46:0x00a8, B:48:0x00ac, B:50:0x00b0, B:53:0x00b6, B:55:0x00ba, B:57:0x00be, B:59:0x00c2, B:60:0x00c3, B:61:0x00c8, B:62:0x00c9, B:63:0x00d0, B:64:0x00d1, B:65:0x00d8, B:66:0x00d9), top: B:122:0x00a1 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0128 A[Catch: all -> 0x0019, TRY_LEAVE, TryCatch #3 {all -> 0x0019, blocks: (B:7:0x0014, B:89:0x0122, B:91:0x0128), top: B:126:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x013c A[Catch: all -> 0x0148, TryCatch #2 {all -> 0x0148, blocks: (B:95:0x0135, B:97:0x013c, B:99:0x0140, B:101:0x0144, B:104:0x014a, B:106:0x014e, B:108:0x0152, B:110:0x0156, B:111:0x0157, B:112:0x015c, B:113:0x015d, B:114:0x0164, B:115:0x0165, B:116:0x016c, B:117:0x016d), top: B:125:0x0135 }] */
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
        i01 i01Var;
        i01 i01Var2;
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
                    if (strS != null) {
                        str = strS;
                    }
                    n03Var.b = str;
                    BaseRequest baseRequest2 = px2Var2.h;
                    n03Var.f = baseRequest2 != null ? baseRequest2.C() : false;
                    this.a = tu2VarA;
                    this.b = tu2VarA;
                    this.c = 1;
                    Object objA = px2Var2.a((r10) this);
                    if (objA != objF) {
                        rr3Var3 = tu2VarA;
                        obj = objA;
                        rr3Var4 = rr3Var3;
                        i01Var = (mh0) obj;
                        if (i01Var instanceof i01) {
                        }
                        fu.a(rr3Var3, (Throwable) null);
                        return i01Var;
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
                    BaseRequest baseRequest3 = px2Var2.h;
                    String strS2 = baseRequest3 != null ? baseRequest3.s() : null;
                    if (strS2 != null) {
                        str = strS2;
                    }
                    n03Var2.b = str;
                    BaseRequest baseRequest4 = px2Var2.h;
                    n03Var2.f = baseRequest4 != null ? baseRequest4.C() : false;
                    this.a = rr3VarA;
                    this.b = rr3VarA;
                    this.c = 2;
                    Object objA2 = px2Var2.a((r10) this);
                    if (objA2 != objF) {
                        rr3Var = rr3VarA;
                        obj = objA2;
                        rr3Var2 = rr3Var;
                        i01Var2 = (mh0) obj;
                        if (i01Var2 instanceof i01) {
                        }
                        fu.a(rr3Var, (Throwable) null);
                        return i01Var2;
                    }
                } catch (Throwable th4) {
                    rr3Var = rr3VarA;
                    th = th4;
                    rr3Var2 = rr3Var;
                    rr3Var2.b(th);
                    if (!(th instanceof la4)) {
                    }
                }
            }
            return objF;
        }
        if (i != 1) {
            if (i != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rr3Var = this.b;
            rr3Var2 = this.a;
            try {
                n32.b(obj);
                i01Var2 = (mh0) obj;
                if (i01Var2 instanceof i01) {
                    xs3.a(i01Var2, false);
                }
                fu.a(rr3Var, (Throwable) null);
                return i01Var2;
            } catch (Throwable th5) {
                th = th5;
                try {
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
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
        }
        rr3Var3 = this.b;
        rr3Var4 = this.a;
        try {
            n32.b(obj);
            i01Var = (mh0) obj;
            if (i01Var instanceof i01) {
                xs3.a(i01Var, false);
            }
            fu.a(rr3Var3, (Throwable) null);
            return i01Var;
        } catch (Throwable th6) {
            th2 = th6;
            try {
                rr3Var4.b(th2);
                if (!(th2 instanceof la4)) {
                }
            } finally {
            }
        }
    }
}
