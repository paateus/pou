package ads_mobile_sdk;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.common.util.concurrent.AbstractListeningExecutorService;
import com.google.gson.JsonObject;
import defpackage.la4;
import defpackage.m74;
import defpackage.nk3;
import defpackage.wa4;
import defpackage.zf4;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class rb extends nc1 {
    public final Context c;
    public final ex0 d;
    public final o21 e;
    public final f0 f;
    public final sz g;
    public final String h;
    public final g83 i;
    public fa j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb(Context context, ex0 ex0Var, o21 o21Var, f0 f0Var, sz szVar, String str, g83 g83Var) {
        super(s11.CUI_NAME_SDKINIT_INIT_SPAM, 2);
        context.getClass();
        ex0Var.getClass();
        o21Var.getClass();
        f0Var.getClass();
        szVar.getClass();
        str.getClass();
        g83Var.getClass();
        this.c = context;
        this.d = ex0Var;
        this.e = o21Var;
        this.f = f0Var;
        this.g = szVar;
        this.h = str;
        this.i = g83Var;
    }

    public final String a(List list, View view) {
        String strA;
        list.getClass();
        if ((list instanceof Collection) && list.isEmpty()) {
            return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Uri uri = (Uri) it.next();
            o21 o21Var = this.e;
            o21Var.getClass();
            uri.getClass();
            if (o21Var.b(uri) && o21Var.a(uri)) {
                uri.getClass();
                String queryParameter = uri.getQueryParameter("ms");
                if (queryParameter == null || es2.f0(queryParameter)) {
                    g83 g83Var = this.i;
                    s11 s11Var = s11.CUI_NAME_CLICK_SIGNALS;
                    List listL = tv.l();
                    ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
                    if (hs3.b().a == null) {
                        tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                        try {
                            fa faVarG = g();
                            strA = faVarG.a.a(i(), a(list), view, this.f.g());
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
                            } catch (Throwable th2) {
                                try {
                                    throw th2;
                                } catch (Throwable th3) {
                                    fu.a(tu2VarA, th2);
                                    throw th3;
                                }
                            }
                        }
                    } else {
                        rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
                        try {
                            fa faVarG2 = g();
                            strA = faVarG2.a.a(i(), a(list), view, this.f.g());
                            fu.a(rr3VarA, (Throwable) null);
                        } catch (Throwable th4) {
                            try {
                                rr3VarA.b(th4);
                                if (th4 instanceof la4) {
                                    throw th4;
                                }
                                if (!(th4 instanceof dw2) && !(th4 instanceof CancellationException)) {
                                    rr3VarA.a(th4);
                                }
                                if (th4 instanceof dw2) {
                                    throw new i21((dw2) th4);
                                }
                                if (th4 instanceof CancellationException) {
                                    throw new wz0(th4);
                                }
                                if (th4 instanceof w01) {
                                    throw th4;
                                }
                                throw new b01(th4);
                            } catch (Throwable th5) {
                                try {
                                    throw th5;
                                } catch (Throwable th6) {
                                    fu.a(rr3VarA, th5);
                                    throw th6;
                                }
                            }
                        }
                    }
                    strA.getClass();
                    return strA;
                }
            }
        }
        return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    }

    public final String b(List list, View view) {
        String strB;
        list.getClass();
        if ((list instanceof Collection) && list.isEmpty()) {
            return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (this.e.b((Uri) it.next())) {
                g83 g83Var = this.i;
                s11 s11Var = s11.CUI_NAME_VIEW_SIGNALS;
                List listL = tv.l();
                ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
                if (hs3.b().a == null) {
                    tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                    try {
                        fa faVarG = g();
                        strB = faVarG.a.b(i(), a(list), view, this.f.g());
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
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                fu.a(tu2VarA, th2);
                                throw th3;
                            }
                        }
                    }
                } else {
                    rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
                    try {
                        fa faVarG2 = g();
                        strB = faVarG2.a.b(i(), a(list), view, this.f.g());
                        fu.a(rr3VarA, (Throwable) null);
                    } catch (Throwable th4) {
                        try {
                            rr3VarA.b(th4);
                            if (th4 instanceof la4) {
                                throw th4;
                            }
                            if (!(th4 instanceof dw2) && !(th4 instanceof CancellationException)) {
                                rr3VarA.a(th4);
                            }
                            if (th4 instanceof dw2) {
                                throw new i21((dw2) th4);
                            }
                            if (th4 instanceof CancellationException) {
                                throw new wz0(th4);
                            }
                            if (th4 instanceof w01) {
                                throw th4;
                            }
                            throw new b01(th4);
                        } catch (Throwable th5) {
                            try {
                                throw th5;
                            } catch (Throwable th6) {
                                fu.a(rr3VarA, th5);
                                throw th6;
                            }
                        }
                    }
                }
                strB.getClass();
                return strB;
            }
        }
        return RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
    }

    public final fa g() {
        fa faVar = this.j;
        if (faVar != null) {
            return faVar;
        }
        vz0.l("adShieldClient");
        return null;
    }

    public final Context i() {
        Activity activityG = this.f.g();
        return activityG != null ? activityG : this.c;
    }

    @Override // ads_mobile_sdk.nc1
    public final Object u(r10 r10Var) {
        fa faVar;
        Context context = this.c;
        AbstractListeningExecutorService abstractListeningExecutorService = this.g.d;
        m74 m74Var = this.d.u;
        m74Var.getClass();
        wc wcVarW = na.W();
        wcVarW.getClass();
        wcVarW.getClass();
        ma.GMA.getClass();
        wcVarW.E();
        m74Var.getClass();
        Boolean bool = Boolean.TRUE;
        ir irVar = yr.b;
        wcVarW.B(((Boolean) m74Var.a("gads:ad_spam_gass_call:enabled", bool, irVar)).booleanValue());
        wcVarW.n(((Boolean) m74Var.a("gads:as_af:enabled", bool, irVar)).booleanValue());
        Boolean bool2 = Boolean.FALSE;
        wcVarW.s(((Boolean) m74Var.a("gads:as_afsp:enabled", bool2, irVar)).booleanValue());
        wcVarW.I(((Boolean) m74Var.a("gads:as_fisp:enabled", bool, irVar)).booleanValue());
        wcVarW.J(((Boolean) m74Var.a("gads:as_spuwsp:enabled", bool, irVar)).booleanValue());
        nr nrVar = yr.f;
        kb kbVarA = kb.a(((Number) m74Var.a("gads:as_rav", 2, nrVar)).intValue());
        if (kbVarA == null) {
            kbVarA = kb.ADSHIELD_VERSION_1;
        }
        kbVarA.getClass();
        wcVarW.r(kbVarA);
        kb kbVarA2 = kb.a(((Number) m74Var.a("gads:as_fav", 3, nrVar)).intValue());
        if (kbVarA2 == null) {
            kbVarA2 = kb.ADSHIELD_VERSION_1;
        }
        kbVarA2.getClass();
        wcVarW.i(kbVarA2);
        wcVarW.G(((Boolean) m74Var.a("gads:as_emcs:enabled", bool, irVar)).booleanValue());
        fq fqVarA = wt1.A();
        fqVarA.getClass();
        fqVarA.getClass();
        wr wrVar = yr.o;
        String str = (String) m74Var.a("gads:as_rcs", "https://pagead2.googlesyndication.com/pagead/ping?e=2&f=1", wrVar);
        str.getClass();
        fqVarA.j(str);
        fqVarA.h(((Number) m74Var.a("gads:as_lsr", Float.valueOf(0.01f), yr.e)).floatValue());
        rr rrVar = yr.d;
        fqVarA.i(((Number) m74Var.a("gads:as_lbs", 1000L, rrVar)).longValue());
        a aVar = s80.b;
        defpackage.w80 w80Var = defpackage.w80.f;
        fqVarA.l(((Number) m74Var.a("gads:as_li_ms", Long.valueOf(s80.y(u80.s(1, w80Var))), rrVar)).longValue());
        vz0 vz0VarB = fqVarA.b();
        vz0VarB.getClass();
        wt1 wt1Var = (wt1) vz0VarB;
        wt1Var.getClass();
        wcVarW.l(wt1Var);
        wcVarW.H(((Boolean) m74Var.a("gads:as_vsb:enabled", bool2, irVar)).booleanValue());
        defpackage.w80 w80Var2 = defpackage.w80.e;
        wcVarW.C(((Number) m74Var.a("gads:as_st_ms", Long.valueOf(s80.y(u80.s(1, w80Var2))), rrVar)).longValue());
        wcVarW.h(((Number) m74Var.a("gads:as_asqs_ms", 100L, rrVar)).longValue());
        wcVarW.q(((Number) m74Var.a("gads:as_asw_ms", Long.valueOf(s80.y(u80.s(5, w80Var2))), rrVar)).longValue());
        wcVarW.F(((Boolean) m74Var.a("gads:as_emassqs:enabled", bool, irVar)).booleanValue());
        wcVarW.t(((Number) m74Var.a("gads:as_gst_ms", 200L, rrVar)).longValue());
        wcVarW.y(((Number) m74Var.a("gads:as_list_ms", 200L, rrVar)).longValue());
        wcVarW.w(((Number) m74Var.a("gads:as_hrt_ms", Long.valueOf(s80.y(u80.s(10, w80Var))), rrVar)).longValue());
        String str2 = (String) m74Var.a("gads:as_pic", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, wrVar);
        str2.getClass();
        wcVarW.u(str2);
        String str3 = (String) m74Var.a("gads:as_dic", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, wrVar);
        str3.getClass();
        wcVarW.m(str3);
        wcVarW.A(((Number) m74Var.a("gads:as_mt_ms", Long.valueOf(s80.y(u80.s(500, defpackage.w80.d))), rrVar)).longValue());
        wcVarW.x(((Boolean) m74Var.a("gads:as_caau:enabled", bool, irVar)).booleanValue());
        wcVarW.D(((Boolean) m74Var.a("gads:as_ls:enabled", bool2, irVar)).booleanValue());
        wcVarW.z(((Boolean) m74Var.a("gads:as_eaiep:enabled", bool2, irVar)).booleanValue());
        wcVarW.v(((Boolean) m74Var.a("gads:as_cqstot:enabled", bool2, irVar)).booleanValue());
        co coVarD = uv2.D();
        coVarD.getClass();
        coVarD.getClass();
        coVarD.m(((Boolean) m74Var.a("gads:as_ubi:enabled", bool2, irVar)).booleanValue());
        coVarD.h(((Number) m74Var.a("gads:as_aspud_ms", 0L, rrVar)).longValue());
        coVarD.n(((Number) m74Var.a("gads:as_pae_ms", Long.valueOf(s80.y(u80.s(1, defpackage.w80.g))), rrVar)).longValue());
        String str4 = (String) m74Var.a("gads:as_pru", "https://pagead2.googlesyndication.com/mads/asp", wrVar);
        str4.getClass();
        coVarD.i(str4);
        coVarD.j(((Boolean) m74Var.a("gads:as_rpd:enabled", bool2, irVar)).booleanValue());
        coVarD.l(((Number) m74Var.a("gads:as_mrpda", 5L, rrVar)).longValue());
        coVarD.p(((Number) m74Var.a("gads:as_rbi_ms", 60000L, rrVar)).longValue());
        vz0 vz0VarB2 = coVarD.b();
        vz0VarB2.getClass();
        uv2 uv2Var = (uv2) vz0VarB2;
        uv2Var.getClass();
        wcVarW.j(uv2Var);
        vz0 vz0VarB3 = wcVarW.b();
        vz0VarB3.getClass();
        na naVar = (na) ((wc) ((na) vz0VarB3).u()).p(this.h).b();
        synchronized (fa.b) {
            try {
                if (fa.c == null) {
                    context.getClass();
                    abstractListeningExecutorService.getClass();
                    naVar.getClass();
                    fa.c = new fa(new id0(new wa4(), new zf4(), new defpackage.dg3(), new nk3(), abstractListeningExecutorService, context, naVar));
                }
                faVar = fa.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        faVar.getClass();
        faVar.getClass();
        this.j = faVar;
        g().a.a.b();
        return new q01(j03.a);
    }

    public final void b(List list) {
        list.getClass();
        cl3 cl3Var = g().a.c.b;
        synchronized (cl3Var) {
            cl3Var.a.clear();
            cl3Var.a.addAll(list);
        }
    }

    public final String a(ViewGroup viewGroup) {
        fa faVarG = g();
        String strB = faVarG.a.b(i(), null, viewGroup, this.f.g());
        strB.getClass();
        return strB;
    }

    public final String a(r31 r31Var, eo2 eo2Var, t91 t91Var) {
        AtomicLong atomicLong;
        String strA = a(r31Var);
        long j = (eo2Var == null || (atomicLong = eo2Var.a) == null) ? 0L : atomicLong.get();
        String strA2 = t91Var != null ? t91Var.a() : null;
        JsonObject jsonObject = new JsonObject();
        jsonObject.B("ms", strA);
        if (j > 0) {
            jsonObject.z("plcmtid", Long.valueOf(j));
        }
        ex0 ex0Var = this.d;
        ex0Var.getClass();
        if (((Boolean) ex0Var.a("gads:enable_impression_data:enabled", Boolean.TRUE, yr.b)).booleanValue() && strA2 != null && strA2.length() != 0) {
            jsonObject.B("subpn", strA2);
        }
        String string = jsonObject.toString();
        string.getClass();
        return string;
    }

    public final Uri a(Uri uri, View view) {
        uri.getClass();
        view.getClass();
        String strA = a(sv.e(uri), view);
        if (es2.f0(strA)) {
            return uri;
        }
        defpackage.wx3 wx3Var = o21.f;
        return defpackage.wx3.b(uri, strA);
    }

    public final String a(View view, String str) {
        str.getClass();
        fa faVarG = g();
        String strA = faVarG.a.a(i(), str, view, this.f.g());
        strA.getClass();
        return strA;
    }

    public final String a(List list) {
        Object next;
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Uri uri = (Uri) next;
            if (this.e.b(uri) && uri.getQueryParameter("ai") != null) {
                break;
            }
        }
        Uri uri2 = (Uri) next;
        if (uri2 == null) {
            return null;
        }
        return uri2.getQueryParameter("ai");
    }
}
