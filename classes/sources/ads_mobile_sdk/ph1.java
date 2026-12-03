package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;
import defpackage.la4;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ph1 extends lt2 implements bn0 {
    public rr3 a;
    public rr3 b;
    public lh1 c;
    public uj2 d;
    public int e;
    public final /* synthetic */ th1 f;
    public final /* synthetic */ int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ph1(th1 th1Var, int i, r10 r10Var) {
        super(2, r10Var);
        this.f = th1Var;
        this.g = i;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new ph1(this.f, this.g, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new ph1(this.f, this.g, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x023d, code lost:
    
        if (ads_mobile_sdk.zd3.a(r2, r3, r17) == r1) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0129, code lost:
    
        if (ads_mobile_sdk.zd3.a(r2, r3, r17) == r1) goto L117;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0274 A[Catch: all -> 0x0280, TryCatch #0 {all -> 0x0280, blocks: (B:125:0x026d, B:127:0x0274, B:129:0x0278, B:131:0x027c, B:134:0x0283, B:136:0x0287, B:138:0x028b, B:140:0x028f, B:141:0x0290, B:142:0x0295, B:143:0x0296, B:144:0x029d, B:145:0x029e, B:146:0x02a5, B:147:0x02a6), top: B:152:0x026d }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02a6 A[Catch: all -> 0x0280, TRY_LEAVE, TryCatch #0 {all -> 0x0280, blocks: (B:125:0x026d, B:127:0x0274, B:129:0x0278, B:131:0x027c, B:134:0x0283, B:136:0x0287, B:138:0x028b, B:140:0x028f, B:141:0x0290, B:142:0x0295, B:143:0x0296, B:144:0x029d, B:145:0x029e, B:146:0x02a5, B:147:0x02a6), top: B:152:0x026d }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0150 A[Catch: all -> 0x015c, TryCatch #6 {all -> 0x015c, blocks: (B:58:0x0149, B:60:0x0150, B:62:0x0154, B:64:0x0158, B:67:0x015f, B:69:0x0163, B:71:0x0167, B:73:0x016b, B:74:0x016c, B:75:0x0171, B:76:0x0172, B:77:0x0179, B:78:0x017a, B:79:0x0181, B:80:0x0182), top: B:163:0x0149 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0182 A[Catch: all -> 0x015c, TRY_LEAVE, TryCatch #6 {all -> 0x015c, blocks: (B:58:0x0149, B:60:0x0150, B:62:0x0154, B:64:0x0158, B:67:0x015f, B:69:0x0163, B:71:0x0167, B:73:0x016b, B:74:0x016c, B:75:0x0171, B:76:0x0172, B:77:0x0179, B:78:0x017a, B:79:0x0181, B:80:0x0182), top: B:163:0x0149 }] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v17, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        rr3 rr3VarA;
        rr3 rr3Var;
        rr3 rr3Var2;
        uj2 uj2Var;
        lh1 lh1Var;
        tu2 tu2VarA;
        rr3 rr3Var3;
        ?? r4;
        uj2 uj2Var2;
        lh1 lh1Var2;
        r10 r10Var;
        Object objF = xz0.f();
        int i = this.e;
        if (i == 0) {
            n32.b(obj);
            th1 th1Var = this.f;
            g83 g83Var = th1Var.g;
            s11 s11Var = s11.CUI_NAME_INSTALL_REFERRER_DETAILS;
            int i2 = this.g;
            List listL = tv.l();
            ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
            if (hs3.b().a == null) {
                tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                try {
                    uj2 uj2VarE = hs3.a().e();
                    ba baVarV = kh1.v();
                    baVarV.getClass();
                    baVarV.getClass();
                    lh1 lh1Var3 = new lh1(baVarV);
                    jh1 jh1Var = i2 != -1 ? i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? jh1.UNKNOWN : jh1.PERMISSION_ERROR : jh1.DEVELOPER_ERROR : jh1.FEATURE_NOT_SUPPORTED : jh1.SERVICE_UNAVAILABLE : jh1.OK : jh1.SERVICE_DISCONNECTED;
                    jh1Var.getClass();
                    baVarV.i(jh1Var);
                    f23 f23VarA = th1Var.h.a();
                    if (i2 == 0 && f23VarA != null) {
                        String string = f23VarA.a.getString("install_referrer");
                        if (string == null) {
                            string = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                        }
                        baVarV.j(string);
                        baVarV.p(f23VarA.a.getLong("referrer_click_timestamp_seconds"));
                        baVarV.h(f23VarA.a.getLong("install_begin_timestamp_seconds"));
                        baVarV.l(f23VarA.a.getBoolean("google_play_instant"));
                        baVarV.q(f23VarA.a.getLong("referrer_click_timestamp_server_seconds"));
                        baVarV.m(f23VarA.a.getLong("install_begin_timestamp_server_seconds"));
                        String string2 = f23VarA.a.getString("install_version");
                        if (string2 == null) {
                            string2 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                        }
                        baVarV.n(string2);
                        zd3 zd3Var = th1Var.f;
                        nh1 nh1Var = nh1.a;
                        this.a = tu2VarA;
                        this.b = tu2VarA;
                        this.c = lh1Var3;
                        this.d = uj2VarE;
                        this.e = 1;
                        zd3Var.getClass();
                    }
                    rr3Var3 = tu2VarA;
                    r4 = rr3Var3;
                    uj2Var2 = uj2VarE;
                    lh1Var2 = lh1Var3;
                    vz0 vz0VarB = lh1Var2.a.b();
                    vz0VarB.getClass();
                    uj2Var2.J = (kh1) vz0VarB;
                    j03 j03Var = j03.a;
                    r10Var = null;
                    fu.a(rr3Var3, (Throwable) null);
                } catch (Throwable th) {
                    th = th;
                    rr3Var3 = tu2VarA;
                    tu2VarA.b(th);
                    if (!(th instanceof la4)) {
                    }
                }
            } else {
                rr3VarA = hs3.a(s11Var, tv.l(), true);
                try {
                    uj2 uj2VarE2 = hs3.a().e();
                    ba baVarV2 = kh1.v();
                    baVarV2.getClass();
                    baVarV2.getClass();
                    lh1 lh1Var4 = new lh1(baVarV2);
                    jh1 jh1Var2 = i2 != -1 ? i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? jh1.UNKNOWN : jh1.PERMISSION_ERROR : jh1.DEVELOPER_ERROR : jh1.FEATURE_NOT_SUPPORTED : jh1.SERVICE_UNAVAILABLE : jh1.OK : jh1.SERVICE_DISCONNECTED;
                    jh1Var2.getClass();
                    baVarV2.i(jh1Var2);
                    f23 f23VarA2 = th1Var.h.a();
                    if (i2 == 0 && f23VarA2 != null) {
                        String string3 = f23VarA2.a.getString("install_referrer");
                        if (string3 == null) {
                            string3 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                        }
                        baVarV2.j(string3);
                        baVarV2.p(f23VarA2.a.getLong("referrer_click_timestamp_seconds"));
                        baVarV2.h(f23VarA2.a.getLong("install_begin_timestamp_seconds"));
                        baVarV2.l(f23VarA2.a.getBoolean("google_play_instant"));
                        baVarV2.q(f23VarA2.a.getLong("referrer_click_timestamp_server_seconds"));
                        baVarV2.m(f23VarA2.a.getLong("install_begin_timestamp_server_seconds"));
                        String string4 = f23VarA2.a.getString("install_version");
                        if (string4 == null) {
                            string4 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                        }
                        baVarV2.n(string4);
                        zd3 zd3Var2 = th1Var.f;
                        nh1 nh1Var2 = nh1.a;
                        this.a = rr3VarA;
                        this.b = rr3VarA;
                        this.c = lh1Var4;
                        this.d = uj2VarE2;
                        this.e = 2;
                        zd3Var2.getClass();
                    }
                    rr3Var = rr3VarA;
                    rr3Var2 = rr3Var;
                    uj2Var = uj2VarE2;
                    lh1Var = lh1Var4;
                    vz0 vz0VarB2 = lh1Var.a.b();
                    vz0VarB2.getClass();
                    uj2Var.J = (kh1) vz0VarB2;
                    j03 j03Var2 = j03.a;
                    r10Var = null;
                    fu.a(rr3Var, (Throwable) null);
                } catch (Throwable th2) {
                    th = th2;
                    rr3Var = rr3VarA;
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
        if (i == 1) {
            uj2Var2 = this.d;
            lh1Var2 = this.c;
            rr3Var3 = this.b;
            r4 = this.a;
            try {
                n32.b(obj);
                r4 = r4;
                vz0 vz0VarB3 = lh1Var2.a.b();
                vz0VarB3.getClass();
                uj2Var2.J = (kh1) vz0VarB3;
                j03 j03Var3 = j03.a;
                r10Var = null;
                fu.a(rr3Var3, (Throwable) null);
            } catch (Throwable th3) {
                th = th3;
                tu2VarA = r4;
                try {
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
                } finally {
                }
            }
        } else {
            if (i != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            uj2Var = this.d;
            lh1Var = this.c;
            rr3Var = this.b;
            rr3Var2 = this.a;
            try {
                n32.b(obj);
                vz0 vz0VarB22 = lh1Var.a.b();
                vz0VarB22.getClass();
                uj2Var.J = (kh1) vz0VarB22;
                j03 j03Var22 = j03.a;
                r10Var = null;
                fu.a(rr3Var, (Throwable) null);
            } catch (Throwable th4) {
                th = th4;
                rr3VarA = rr3Var2;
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
        th1 th1Var2 = this.f;
        zn.d(th1Var2.d, (a20) null, (s20) null, new oh1(th1Var2, r10Var), 3, (Object) null);
        return j03.a;
    }
}
