package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.common.ResponseInfo;
import com.google.gson.JsonObject;
import defpackage.bg4;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class ci1 implements bg4 {
    private final String a;
    private final i2 b;
    private final zy c;
    private final ks3 d;
    private final Optional e;
    private final v3 f;
    private final fm0 g;
    private final bn2 h;
    private final s93 i;
    private final eo2 j;
    public ResponseInfo k;
    private final String l;
    private volatile b21 m;

    public ci1(String str, i2 i2Var, zy zyVar, ks3 ks3Var, Optional optional, v3 v3Var, fm0 fm0Var, bn2 bn2Var, s93 s93Var, eo2 eo2Var, BaseRequest baseRequest) {
        str.getClass();
        i2Var.getClass();
        zyVar.getClass();
        ks3Var.getClass();
        optional.getClass();
        v3Var.getClass();
        fm0Var.getClass();
        bn2Var.getClass();
        s93Var.getClass();
        eo2Var.getClass();
        baseRequest.getClass();
        this.a = str;
        this.b = i2Var;
        this.c = zyVar;
        this.d = ks3Var;
        this.e = optional;
        this.f = v3Var;
        this.g = fm0Var;
        this.h = bn2Var;
        this.i = s93Var;
        this.j = eo2Var;
        String strS = baseRequest.s();
        this.l = strS == null ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : strS;
        a().d.b = f();
        a().d.c = b().f0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0058, code lost:
    
        if (ads_mobile_sdk.bn2.a(r7, r6, r2, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(ci1 ci1Var, r10 r10Var) {
        bi1 bi1Var;
        if (r10Var instanceof bi1) {
            bi1Var = (bi1) r10Var;
            int i = bi1Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                bi1Var.d = i - Integer.MIN_VALUE;
            } else {
                bi1Var = new bi1(ci1Var, r10Var);
            }
        }
        Object obj = bi1Var.b;
        Object objF = xz0.f();
        int i2 = bi1Var.d;
        if (i2 == 0) {
            n32.b(obj);
            v3 v3Var = ci1Var.f;
            bi1Var.a = ci1Var;
            bi1Var.d = 1;
            if (v3Var.j(bi1Var) != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(obj);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ci1Var = bi1Var.a;
        n32.b(obj);
        bn2 bn2Var = ci1Var.h;
        s93 s93Var = ci1Var.i;
        bi1Var.a = null;
        bi1Var.d = 2;
        bn2Var.getClass();
    }

    @Override // defpackage.bg4
    public final i2 b() {
        return this.b;
    }

    public final eo2 c() {
        return this.j;
    }

    @Override // defpackage.bg4
    public void destroy() {
        b21 b21Var = this.m;
        if (b21Var != null) {
            a.a(b21Var, (CancellationException) null, 1, (Object) null);
        }
        this.m = null;
        v3 v3Var = this.f;
        if (v3Var.g.getAndSet(true)) {
            return;
        }
        defpackage.lo1 lo1Var = new defpackage.lo1(dc1.i(), v3Var.b);
        Map map = (Map) lo1Var.a();
        Map map2 = (Map) lo1Var.b();
        if (!map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                defpackage.kz3 kz3Var = (defpackage.kz3) entry.getValue();
                ub3 ub3Var = v3Var.c;
                v2 v2Var = new v2("onAdDestroyed", str, kz3Var, null);
                ub3Var.getClass();
                ub3Var.b.u(v2Var);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            String str2 = (String) entry2.getKey();
            defpackage.kz3 kz3Var2 = (defpackage.kz3) entry2.getValue();
            o20 o20Var = v3Var.a;
            w2 w2Var = new w2("onAdDestroyed", str2, kz3Var2, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(w2Var, null), 2, (Object) null);
        }
    }

    public final String f() {
        return this.a;
    }

    @Override // defpackage.bg4
    public JsonObject g() {
        return null;
    }

    @Override // defpackage.bg4
    public final ResponseInfo getResponseInfo() {
        ResponseInfo responseInfo = this.k;
        if (responseInfo != null) {
            return responseInfo;
        }
        vz0.l("responseInfo");
        return null;
    }

    public final zy i() {
        return this.c;
    }

    public final fm0 j() {
        return this.g;
    }

    public final b21 l() {
        return this.m;
    }

    @Override // defpackage.bg4
    public final j03 a(s10 s10Var) {
        j03 j03VarE = this.f.e();
        return j03VarE == xz0.f() ? j03VarE : j03.a;
    }

    @Override // defpackage.bg4
    public Object a(r10 r10Var) {
        return a(this, r10Var);
    }

    @Override // defpackage.bg4
    public final ks3 a() {
        return this.d;
    }

    public final void a(b21 b21Var) {
        this.m = b21Var;
    }

    @Override // defpackage.bg4
    public final void a(ResponseInfo responseInfo) {
        responseInfo.getClass();
        this.k = responseInfo;
    }
}
