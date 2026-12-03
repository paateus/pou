package ads_mobile_sdk;

import ads_mobile_sdk.yh1;
import android.net.Uri;
import android.util.Base64;
import defpackage.la4;
import defpackage.ta4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class w7 implements ta4 {
    public final vw3 a;
    public final ex0 b;
    public final g83 c;

    public w7(vw3 vw3Var, ex0 ex0Var, g83 g83Var) {
        vw3Var.getClass();
        ex0Var.getClass();
        g83Var.getClass();
        this.a = vw3Var;
        this.b = ex0Var;
        this.c = g83Var;
    }

    /* JADX WARN: Finally extract failed */
    public final boolean a(o6 o6Var) {
        rr3 rr3VarA;
        o6Var.getClass();
        yh1.f<String> fVarV = o6Var.v();
        if (fVarV.isEmpty()) {
            return true;
        }
        g83 g83Var = this.c;
        s11 s11Var = s11.CUI_NAME_AQM_URL_PING;
        List listL = tv.l();
        ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
        if (hs3.b().a == null) {
            tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
            try {
                String strEncodeToString = Base64.encodeToString(((o6) ((vf) o6Var.u()).v().b()).c(), 10);
                ArrayList arrayList = new ArrayList();
                rr3VarA = hs3.a(s11.CUI_NAME_AQM_URL_MACRO_EXPAND, tv.l(), true);
                try {
                    for (String str : fVarV) {
                        str.getClass();
                        ex0 ex0Var = this.b;
                        ex0Var.getClass();
                        String str2 = (String) ex0Var.a("gads:ad_quality_macro", "@gw_aq_data@", yr.o);
                        strEncodeToString.getClass();
                        arrayList.add(Uri.parse(as2.H(str, str2, strEncodeToString, false, 4, (Object) null)));
                    }
                    j03 j03Var = j03.a;
                    fu.a(rr3VarA, (Throwable) null);
                    vw3 vw3Var = this.a;
                    List listV0 = bw.v0(arrayList);
                    vw3Var.getClass();
                    listV0.getClass();
                    Iterator it = listV0.iterator();
                    while (it.hasNext()) {
                        vw3Var.e.u(new defpackage.lo1((Uri) it.next(), null));
                    }
                    fu.a(tu2VarA, (Throwable) null);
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
                    } finally {
                    }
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
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        fu.a(tu2VarA, th3);
                        throw th4;
                    }
                }
            }
        } else {
            rr3VarA = hs3.a(s11Var, tv.l(), true);
            try {
                String strEncodeToString2 = Base64.encodeToString(((o6) ((vf) o6Var.u()).v().b()).c(), 10);
                ArrayList arrayList2 = new ArrayList();
                rr3VarA = hs3.a(s11.CUI_NAME_AQM_URL_MACRO_EXPAND, tv.l(), true);
                try {
                    for (String str3 : fVarV) {
                        str3.getClass();
                        ex0 ex0Var2 = this.b;
                        ex0Var2.getClass();
                        String str4 = (String) ex0Var2.a("gads:ad_quality_macro", "@gw_aq_data@", yr.o);
                        strEncodeToString2.getClass();
                        arrayList2.add(Uri.parse(as2.H(str3, str4, strEncodeToString2, false, 4, (Object) null)));
                    }
                    j03 j03Var2 = j03.a;
                    fu.a(rr3VarA, (Throwable) null);
                    vw3 vw3Var2 = this.a;
                    List listV02 = bw.v0(arrayList2);
                    vw3Var2.getClass();
                    listV02.getClass();
                    Iterator it2 = listV02.iterator();
                    while (it2.hasNext()) {
                        vw3Var2.e.u(new defpackage.lo1((Uri) it2.next(), null));
                    }
                    fu.a(rr3VarA, (Throwable) null);
                } catch (Throwable th5) {
                    try {
                        rr3VarA.b(th5);
                        if (th5 instanceof la4) {
                            throw th5;
                        }
                        if (!(th5 instanceof dw2) && !(th5 instanceof CancellationException)) {
                            rr3VarA.a(th5);
                        }
                        if (th5 instanceof dw2) {
                            throw new i21((dw2) th5);
                        }
                        if (th5 instanceof CancellationException) {
                            throw new wz0(th5);
                        }
                        if (th5 instanceof w01) {
                            throw th5;
                        }
                        throw new b01(th5);
                    } catch (Throwable th6) {
                        try {
                            throw th6;
                        } finally {
                        }
                    }
                }
            } catch (Throwable th7) {
                try {
                    rr3VarA.b(th7);
                    if (th7 instanceof la4) {
                        throw th7;
                    }
                    if (!(th7 instanceof dw2) && !(th7 instanceof CancellationException)) {
                        rr3VarA.a(th7);
                    }
                    if (th7 instanceof dw2) {
                        throw new i21((dw2) th7);
                    }
                    if (th7 instanceof CancellationException) {
                        throw new wz0(th7);
                    }
                    if (th7 instanceof w01) {
                        throw th7;
                    }
                    throw new b01(th7);
                } catch (Throwable th62) {
                    try {
                        throw th62;
                    } finally {
                    }
                }
            }
        }
        return true;
    }
}
