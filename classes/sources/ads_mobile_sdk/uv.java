package ads_mobile_sdk;

import android.net.Uri;
import android.util.Base64;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewFeature;
import com.google.common.base.Splitter;
import defpackage.la4;
import defpackage.ng1;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class uv extends defpackage.go3 {
    public final o20 c;
    public final defpackage.zl3 d;
    public final g83 e;
    public final ex0 f;
    public final o21 g;
    public final ng1 h;
    public o50 i;
    public mv j;
    public b21 k;

    public uv(o20 o20Var, defpackage.zl3 zl3Var, g83 g83Var, ex0 ex0Var, o21 o21Var) {
        o20Var.getClass();
        zl3Var.getClass();
        g83Var.getClass();
        ex0Var.getClass();
        o21Var.getClass();
        this.c = o20Var;
        this.d = zl3Var;
        this.e = g83Var;
        this.f = ex0Var;
        this.g = o21Var;
        this.h = tg1.b(false, 1, (Object) null);
    }

    public static final mv a(uv uvVar) {
        g83 g83Var = uvVar.e;
        s11 s11Var = s11.CUI_NAME_GET_WEBVIEW_VARIATIONS;
        List listL = tv.l();
        ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
        if (hs3.b().a == null) {
            tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
            try {
                try {
                    uvVar.d.getClass();
                    String variationsHeader = WebViewCompat.getVariationsHeader();
                    variationsHeader.getClass();
                    if (es2.f0(variationsHeader)) {
                        Splitter splitter = f01.a;
                        f01.a(nv.a);
                        fu.a(tu2VarA, (Throwable) null);
                        return null;
                    }
                    try {
                        lv lvVarA = lv.a(Base64.decode(variationsHeader, 0));
                        ex0 ex0Var = uvVar.f;
                        ex0Var.getClass();
                        xw xwVarA = ((Boolean) ex0Var.a("gads:parse_chrome_variations_client_header", Boolean.TRUE, yr.b)).booleanValue() ? xw.a(Base64.decode(variationsHeader, 2), er0.b()) : null;
                        lvVarA.getClass();
                        mv mvVar = new mv(variationsHeader, lvVarA, xwVarA);
                        Splitter splitter2 = f01.a;
                        f01.a(new ov(mvVar));
                        uvVar.j = mvVar;
                        fu.a(tu2VarA, (Throwable) null);
                        return mvVar;
                    } catch (Throwable th) {
                        rr3 rr3VarA = hs3.a();
                        rr3VarA.e().m = false;
                        rr3VarA.a(th);
                        fu.a(tu2VarA, (Throwable) null);
                    }
                } catch (Exception e) {
                    rr3 rr3VarA2 = hs3.a();
                    rr3VarA2.e().m = false;
                    rr3VarA2.a(e);
                    fu.a(tu2VarA, (Throwable) null);
                }
            } catch (Throwable th2) {
                try {
                    tu2VarA.b(th2);
                    if (th2 instanceof la4) {
                        throw th2;
                    }
                    if (!(th2 instanceof dw2) && !(th2 instanceof CancellationException)) {
                        tu2VarA.a(th2);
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
            rr3 rr3VarA3 = hs3.a(s11Var, tv.l(), true);
            try {
                try {
                    uvVar.d.getClass();
                    String variationsHeader2 = WebViewCompat.getVariationsHeader();
                    variationsHeader2.getClass();
                    if (es2.f0(variationsHeader2)) {
                        Splitter splitter3 = f01.a;
                        f01.a(nv.a);
                        fu.a(rr3VarA3, (Throwable) null);
                        return null;
                    }
                    try {
                        lv lvVarA2 = lv.a(Base64.decode(variationsHeader2, 0));
                        ex0 ex0Var2 = uvVar.f;
                        ex0Var2.getClass();
                        xw xwVarA2 = ((Boolean) ex0Var2.a("gads:parse_chrome_variations_client_header", Boolean.TRUE, yr.b)).booleanValue() ? xw.a(Base64.decode(variationsHeader2, 2), er0.b()) : null;
                        lvVarA2.getClass();
                        mv mvVar2 = new mv(variationsHeader2, lvVarA2, xwVarA2);
                        Splitter splitter4 = f01.a;
                        f01.a(new ov(mvVar2));
                        uvVar.j = mvVar2;
                        fu.a(rr3VarA3, (Throwable) null);
                        return mvVar2;
                    } catch (Throwable th3) {
                        rr3 rr3VarA4 = hs3.a();
                        rr3VarA4.e().m = false;
                        rr3VarA4.a(th3);
                        fu.a(rr3VarA3, (Throwable) null);
                    }
                } catch (Throwable th4) {
                    try {
                        rr3VarA3.b(th4);
                        if (th4 instanceof la4) {
                            throw th4;
                        }
                        if (!(th4 instanceof dw2) && !(th4 instanceof CancellationException)) {
                            rr3VarA3.a(th4);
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
                    } finally {
                    }
                }
            } catch (Exception e2) {
                rr3 rr3VarA5 = hs3.a();
                rr3VarA5.e().m = false;
                rr3VarA5.a(e2);
                fu.a(rr3VarA3, (Throwable) null);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object b(uv uvVar, r10 r10Var) {
        tv tvVar;
        if (r10Var instanceof tv) {
            tvVar = (tv) r10Var;
            int i = tvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                tvVar.c = i - Integer.MIN_VALUE;
            } else {
                tvVar = new tv(uvVar, r10Var);
            }
        }
        Object obj = tvVar.a;
        Object objF = xz0.f();
        int i2 = tvVar.c;
        if (i2 == 0) {
            n32.b(obj);
            ex0 ex0Var = uvVar.f;
            ex0Var.getClass();
            if (((Boolean) ex0Var.a("gads:chrome_variations_initialization_task_enabled", Boolean.TRUE, yr.b)).booleanValue()) {
                tvVar.c = 1;
                if (a(uvVar, tvVar) == objF) {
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

    @Override // ads_mobile_sdk.nc1
    public final Object u(r10 r10Var) {
        return b(this, r10Var);
    }

    public final Map a(Uri uri) {
        String strA;
        uri.getClass();
        ex0 ex0Var = this.f;
        ex0Var.getClass();
        if (!((Boolean) ex0Var.a("gads:parse_chrome_variations_client_header", Boolean.TRUE, yr.b)).booleanValue()) {
            return null;
        }
        if (!this.g.c(uri) && !this.g.a(uri)) {
            o21 o21Var = this.g;
            o21Var.getClass();
            uri.getClass();
            if (o21Var.b(uri)) {
                String string = uri.toString();
                ex0 ex0Var2 = o21Var.c;
                ex0Var2.getClass();
                List listE = sv.e("^[^?]*(/mads/gma|/gampad/ads|/pagead/ads).*");
                listE.getClass();
                List list = (List) ex0Var2.a("gads:ad_request_url_pattern_match", listE, yr.g);
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        i12 i12Var = new i12((String) it.next());
                        string.getClass();
                        if (i12Var.a(string)) {
                        }
                    }
                }
            }
            return null;
        }
        mv mvVar = this.j;
        if (mvVar == null) {
            zn.d(this.c, (a20) null, (s20) null, new sv(this, null), 3, (Object) null);
        }
        if (mvVar == null || (strA = mvVar.a()) == null) {
            return null;
        }
        ex0 ex0Var3 = this.f;
        ex0Var3.getClass();
        return cc1.f(xx2.a((String) ex0Var3.a("gads:client_data_header", "x-client-data", yr.o), strA));
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(uv uvVar, r10 r10Var) {
        pv pvVar;
        ng1 ng1Var;
        ax axVarB;
        if (r10Var instanceof pv) {
            pvVar = (pv) r10Var;
            int i = pvVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                pvVar.e = i - Integer.MIN_VALUE;
            } else {
                pvVar = new pv(uvVar, r10Var);
            }
        }
        Object obj = pvVar.c;
        Object objF = xz0.f();
        int i2 = pvVar.e;
        try {
            if (i2 == 0) {
                n32.b(obj);
                uvVar.d.getClass();
                if (!WebViewFeature.a(WebViewFeature.GET_VARIATIONS_HEADER)) {
                    return null;
                }
                ng1Var = uvVar.h;
                pvVar.a = uvVar;
                pvVar.b = ng1Var;
                pvVar.e = 1;
                if (ng1Var.c(null, pvVar) != objF) {
                }
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    n32.b(obj);
                    return obj;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = pvVar.b;
            uv uvVar2 = pvVar.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            uvVar = uvVar2;
            mv mvVar = uvVar.j;
            if (mvVar != null) {
                axVarB = cx.b(mvVar);
            } else {
                ax axVarB2 = uvVar.i;
                if (axVarB2 == null) {
                    o20 o20Var = uvVar.c;
                    rv rvVar = new rv(uvVar, null);
                    sb0 sb0Var = sb0.a;
                    o20Var.getClass();
                    sb0Var.getClass();
                    axVarB2 = zn.b(o20Var, sb0Var, (s20) null, new vs3(rvVar, null), 2, (Object) null);
                    uvVar.i = axVarB2;
                    ex0 ex0Var = uvVar.f;
                    ex0Var.getClass();
                    if (((Boolean) ex0Var.a("gads:chrome_variations_refresh_enabled", Boolean.TRUE, yr.b)).booleanValue() && uvVar.k == null) {
                        uvVar.k = zn.d(uvVar.c, (a20) null, (s20) null, new qv(uvVar, null), 3, (Object) null);
                    }
                }
                axVarB = axVarB2;
            }
            ng1Var.b(null);
            pvVar.a = null;
            pvVar.b = null;
            pvVar.e = 2;
            Object objG = axVarB.G(pvVar);
            return objG == objF ? objF : objG;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }
}
