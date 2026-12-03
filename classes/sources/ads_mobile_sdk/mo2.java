package ads_mobile_sdk;

import android.app.Activity;
import android.content.Context;
import android.os.IBinder;
import android.view.View;
import android.view.Window;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.play.core.hsdp.service.HsdpPrewarmRequest;
import defpackage.la4;
import defpackage.z94;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class mo2 implements defpackage.wd3 {
    public final i2 a;
    public final ro2 b;
    public final ex0 c;
    public final g83 d;
    public final p61 e;
    public final z94 f;
    public final o20 g;
    public final f0 h;

    public mo2(Context context, i2 i2Var, ro2 ro2Var, ex0 ex0Var, g83 g83Var, p61 p61Var, z94 z94Var, o20 o20Var, f0 f0Var) {
        context.getClass();
        i2Var.getClass();
        ro2Var.getClass();
        ex0Var.getClass();
        g83Var.getClass();
        p61Var.getClass();
        z94Var.getClass();
        o20Var.getClass();
        f0Var.getClass();
        this.a = i2Var;
        this.b = ro2Var;
        this.c = ex0Var;
        this.d = g83Var;
        this.e = p61Var;
        this.f = z94Var;
        this.g = o20Var;
        this.h = f0Var;
    }

    @Override // defpackage.wd3
    public final Object a(r10 r10Var) {
        uo2 uo2Var = this.a.w0;
        if (uo2Var == null) {
            return j03.a;
        }
        String str = uo2Var.e;
        if (f()) {
            ex0 ex0Var = this.c;
            ex0Var.getClass();
            if (((Boolean) ex0Var.a("gads:hsdp_service_end_session:enabled", Boolean.FALSE, yr.b)).booleanValue() && str.length() > 0) {
                g83 g83Var = this.d;
                s11 s11Var = s11.CUI_NAME_HSDP_SERVICE;
                List listL = tv.l();
                ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
                rr3 rr3Var = hs3.b().a;
                String str2 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                if (rr3Var == null) {
                    tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                    try {
                        try {
                            rr3 rr3Var2 = hs3.b().a;
                            uj2 uj2VarE = rr3Var2 != null ? rr3Var2.e() : null;
                            if (uj2VarE != null) {
                                uj2VarE.I = (u61) u61.v().h(t61.DESTROY).b();
                            }
                            this.e.a(str);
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
                    } catch (Exception e) {
                        rr3 rr3Var3 = hs3.b().a;
                        uj2 uj2VarE2 = rr3Var3 != null ? rr3Var3.e() : null;
                        if (uj2VarE2 != null) {
                            nk nkVarH = u61.v().h(t61.DESTROY);
                            String message = e.getMessage();
                            if (message != null) {
                                str2 = message;
                            }
                            uj2VarE2.I = (u61) nkVarH.i(str2).b();
                        }
                        rr3 rr3VarA = hs3.a();
                        rr3VarA.e().m = false;
                        rr3VarA.a(e);
                        ex0 ex0Var2 = this.c;
                        ex0Var2.getClass();
                        boolean zBooleanValue = ((Boolean) ex0Var2.a("gads:hsdp_unsampled_crash_reporting:enabled", Boolean.FALSE, yr.b)).booleanValue();
                        z94 z94Var = this.f;
                        if (zBooleanValue) {
                            ((as3) z94Var).a("HsdpServiceUnsampled.endSession", e);
                        } else {
                            ((as3) z94Var).a("HsdpService.endSession", (Throwable) e);
                        }
                    }
                    j03 j03Var = j03.a;
                    fu.a(tu2VarA, (Throwable) null);
                } else {
                    rr3 rr3VarA2 = hs3.a(s11Var, tv.l(), true);
                    try {
                        try {
                            rr3 rr3Var4 = hs3.b().a;
                            uj2 uj2VarE3 = rr3Var4 != null ? rr3Var4.e() : null;
                            if (uj2VarE3 != null) {
                                uj2VarE3.I = (u61) u61.v().h(t61.DESTROY).b();
                            }
                            this.e.a(str);
                        } catch (Exception e2) {
                            rr3 rr3Var5 = hs3.b().a;
                            uj2 uj2VarE4 = rr3Var5 != null ? rr3Var5.e() : null;
                            if (uj2VarE4 != null) {
                                nk nkVarH2 = u61.v().h(t61.DESTROY);
                                String message2 = e2.getMessage();
                                if (message2 != null) {
                                    str2 = message2;
                                }
                                uj2VarE4.I = (u61) nkVarH2.i(str2).b();
                            }
                            rr3 rr3VarA3 = hs3.a();
                            rr3VarA3.e().m = false;
                            rr3VarA3.a(e2);
                            ex0 ex0Var3 = this.c;
                            ex0Var3.getClass();
                            boolean zBooleanValue2 = ((Boolean) ex0Var3.a("gads:hsdp_unsampled_crash_reporting:enabled", Boolean.FALSE, yr.b)).booleanValue();
                            z94 z94Var2 = this.f;
                            if (zBooleanValue2) {
                                ((as3) z94Var2).a("HsdpServiceUnsampled.endSession", e2);
                            } else {
                                ((as3) z94Var2).a("HsdpService.endSession", (Throwable) e2);
                            }
                        }
                        j03 j03Var2 = j03.a;
                        fu.a(rr3VarA2, (Throwable) null);
                    } catch (Throwable th2) {
                        try {
                            rr3VarA2.b(th2);
                            if (th2 instanceof la4) {
                                throw th2;
                            }
                            if (!(th2 instanceof dw2) && !(th2 instanceof CancellationException)) {
                                rr3VarA2.a(th2);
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
                }
            }
        }
        return j03.a;
    }

    public final boolean f() {
        uo2 uo2Var;
        ex0 ex0Var = this.c;
        ex0Var.getClass();
        return ((Boolean) ex0Var.a("gads:hsdp_service:enabled", Boolean.FALSE, yr.b)).booleanValue() && (uo2Var = this.a.w0) != null && uo2Var.d;
    }

    @Override // defpackage.wd3
    public final Object j(r10 r10Var) {
        uo2 uo2Var = this.a.w0;
        if (uo2Var == null) {
            return j03.a;
        }
        if (f()) {
            if (!a(1)) {
                return j03.a;
            }
            boolean zA = a(2);
            o20 o20Var = this.g;
            lo2 lo2Var = new lo2(this, zA, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(lo2Var, null), 2, (Object) null);
            return j03.a;
        }
        ex0 ex0Var = this.c;
        ex0Var.getClass();
        if (!((Boolean) ex0Var.a("gads:play_prewarm:enabled", Boolean.TRUE, yr.b)).booleanValue()) {
            return j03.a;
        }
        if (!uo2Var.a) {
            return j03.a;
        }
        ro2 ro2Var = this.b;
        String str = uo2Var.b;
        o20 o20Var2 = ro2Var.a;
        qo2 qo2Var = new qo2(ro2Var, str, null);
        sb0 sb0Var2 = sb0.a;
        o20Var2.getClass();
        sb0Var2.getClass();
        zn.d(o20Var2, sb0Var2, (s20) null, new ws3(qo2Var, null), 2, (Object) null);
        j03 j03Var = j03.a;
        xz0.f();
        return j03Var;
    }

    @Override // defpackage.wd3
    public final Object r(r10 r10Var) {
        uo2 uo2Var = this.a.w0;
        if (uo2Var == null) {
            return j03.a;
        }
        if (f()) {
            if (!a(4)) {
                return j03.a;
            }
            boolean zA = a(8);
            s11 s11Var = s11.CUI_NAME_HSDP_SERVICE;
            o20 o20Var = this.g;
            ko2 ko2Var = new ko2(this, s11Var, zA, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(ko2Var, null), 2, (Object) null);
            return j03.a;
        }
        if (!a(256)) {
            return j03.a;
        }
        String str = a(512) ? uo2Var.b : RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        ro2 ro2Var = this.b;
        o20 o20Var2 = ro2Var.a;
        qo2 qo2Var = new qo2(ro2Var, str, null);
        sb0 sb0Var2 = sb0.a;
        o20Var2.getClass();
        sb0Var2.getClass();
        zn.d(o20Var2, sb0Var2, (s20) null, new ws3(qo2Var, null), 2, (Object) null);
        j03 j03Var = j03.a;
        xz0.f();
        return j03Var;
    }

    public final boolean a(int i) {
        uo2 uo2Var = this.a.w0;
        return ((uo2Var != null ? uo2Var.f : 0) & i) != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(mo2 mo2Var, boolean z, r10 r10Var) {
        jo2 jo2Var;
        HsdpPrewarmRequest hsdpPrewarmRequestA;
        t61 t61Var;
        mo2 mo2Var2;
        t61 t61Var2;
        Window window;
        View decorView;
        uj2 uj2VarE;
        boolean zBooleanValue;
        mo2Var.getClass();
        if (r10Var instanceof jo2) {
            jo2Var = (jo2) r10Var;
            int i = jo2Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                jo2Var.e = i - Integer.MIN_VALUE;
            } else {
                jo2Var = new jo2(mo2Var, r10Var);
            }
        }
        Object obj = jo2Var.c;
        Object objF = xz0.f();
        int i2 = jo2Var.e;
        if (i2 == 0) {
            n32.b(obj);
            uo2 uo2Var = mo2Var.a.w0;
            if (uo2Var == null) {
                return j03.a;
            }
            String str = uo2Var.e;
            if (!z || str.length() <= 0) {
                hsdpPrewarmRequestA = null;
            } else {
                HsdpPrewarmRequest.Builder builderD = HsdpPrewarmRequest.a().d(str);
                if (uo2Var.g.length() > 0) {
                    builderD.c(uo2Var.g);
                }
                if (!uo2Var.h.isEmpty()) {
                    builderD.b(uo2Var.h);
                }
                ex0 ex0Var = mo2Var.c;
                ex0Var.getClass();
                if (((Boolean) ex0Var.a("gads:hsdp_service_pass_activity_token:enabled", Boolean.FALSE, yr.b)).booleanValue()) {
                    Activity activityG = mo2Var.h.g();
                    IBinder windowToken = (activityG == null || (window = activityG.getWindow()) == null || (decorView = window.getDecorView()) == null) ? null : decorView.getWindowToken();
                    if (windowToken != null) {
                        builderD.e(windowToken);
                    }
                }
                hsdpPrewarmRequestA = builderD.a();
            }
            if (z && str.length() > 0) {
                t61Var = t61.PREFETCH;
            } else {
                t61Var = t61.PREWARM;
            }
            try {
                p61 p61Var = mo2Var.e;
                jo2Var.a = mo2Var;
                jo2Var.b = t61Var;
                jo2Var.e = 1;
                if (p61Var.a(hsdpPrewarmRequestA, jo2Var) == objF) {
                    return objF;
                }
                t61 t61Var3 = t61Var;
                mo2Var2 = mo2Var;
                t61Var2 = t61Var3;
            } catch (Exception e) {
                e = e;
                rr3 rr3Var = hs3.b().a;
                uj2VarE = rr3Var != null ? rr3Var.e() : null;
                if (uj2VarE != null) {
                    nk nkVarH = u61.v().h(t61Var);
                    String message = e.getMessage();
                    if (message == null) {
                        message = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                    }
                    uj2VarE.I = (u61) nkVarH.i(message).b();
                }
                rr3 rr3VarA = hs3.a();
                rr3VarA.e().m = false;
                rr3VarA.a(e);
                ex0 ex0Var2 = mo2Var.c;
                ex0Var2.getClass();
                zBooleanValue = ((Boolean) ex0Var2.a("gads:hsdp_unsampled_crash_reporting:enabled", Boolean.FALSE, yr.b)).booleanValue();
                z94 z94Var = mo2Var.f;
                if (!zBooleanValue) {
                    ((as3) z94Var).a("HsdpServiceUnsampled.prewarm", e);
                } else {
                    ((as3) z94Var).a("HsdpService.prewarm", (Throwable) e);
                }
                return j03.a;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            t61Var2 = jo2Var.b;
            mo2Var2 = jo2Var.a;
            try {
                n32.b(obj);
            } catch (Exception e2) {
                e = e2;
                mo2 mo2Var3 = mo2Var2;
                t61Var = t61Var2;
                mo2Var = mo2Var3;
                rr3 rr3Var2 = hs3.b().a;
                if (rr3Var2 != null) {
                }
                if (uj2VarE != null) {
                }
                rr3 rr3VarA2 = hs3.a();
                rr3VarA2.e().m = false;
                rr3VarA2.a(e);
                ex0 ex0Var22 = mo2Var.c;
                ex0Var22.getClass();
                zBooleanValue = ((Boolean) ex0Var22.a("gads:hsdp_unsampled_crash_reporting:enabled", Boolean.FALSE, yr.b)).booleanValue();
                z94 z94Var2 = mo2Var.f;
                if (!zBooleanValue) {
                }
                return j03.a;
            }
        }
        rr3 rr3Var3 = hs3.b().a;
        uj2 uj2VarE2 = rr3Var3 != null ? rr3Var3.e() : null;
        if (uj2VarE2 != null) {
            uj2VarE2.I = (u61) u61.v().h(t61Var2).b();
        }
        return j03.a;
    }
}
