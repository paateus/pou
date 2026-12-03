package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig;
import com.google.common.base.Splitter;
import defpackage.bt3;
import defpackage.vg4;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class qq0 extends lt2 implements bn0 {
    public g9 a;
    public tq0 b;
    public String c;
    public String d;
    public String e;
    public String f;
    public rq0 g;
    public m11 h;
    public g11 i;
    public g11 j;
    public m11 k;
    public g11 l;
    public g9 m;
    public int n;
    public int o;
    public /* synthetic */ Object p;
    public final /* synthetic */ rq0 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qq0(rq0 rq0Var, r10 r10Var) {
        super(2, r10Var);
        this.q = rq0Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        qq0 qq0Var = new qq0(this.q, r10Var);
        qq0Var.p = obj;
        return qq0Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        qq0 qq0Var = new qq0(this.q, (r10) obj2);
        qq0Var.p = (o20) obj;
        return qq0Var.invokeSuspend(j03.a);
    }

    /* JADX WARN: Path cross not found for [B:45:0x01c7, B:47:0x01cd], limit reached: 93 */
    /* JADX WARN: Path cross not found for [B:47:0x01cd, B:45:0x01c7], limit reached: 93 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0305  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0209 -> B:56:0x0212). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws ok1, NoSuchAlgorithmException {
        o20 o20Var;
        g9 g9VarV;
        int i;
        tq0 tq0Var;
        String str;
        g9 g9Var;
        int i2;
        o20 o20Var2;
        g9 g9Var2;
        String string;
        String str2;
        String strA;
        Object obj2;
        g11 g11Var;
        InitializationConfig initializationConfigA;
        g30 g30Var;
        Object objI;
        o20 o20Var3;
        tq0 tq0Var2;
        String str3;
        o20 o20Var4;
        Object objA;
        int i3;
        ex0 ex0Var;
        g9 g9Var3;
        tq0 tq0Var3;
        qq0 qq0Var = this;
        Object objF = xz0.f();
        int i4 = qq0Var.o;
        if (i4 == 0) {
            n32.b(obj);
            o20Var = (o20) qq0Var.p;
            g9VarV = l11.v();
            rf rfVarV = nx.v();
            rfVarV.getClass();
            rfVarV.getClass();
            lx.GMA_SDK.getClass();
            rfVarV.h();
            vz0 vz0VarB = rfVarV.b();
            vz0VarB.getClass();
            g9VarV.i((nx) vz0VarB);
            i = 0;
            if (p20.g(o20Var)) {
            }
            Object obj3 = objF;
            if (i > 0) {
            }
            return j03.a;
        }
        if (i4 != 1) {
            if (i4 == 2) {
                str3 = qq0Var.c;
                tq0Var2 = qq0Var.b;
                g9Var = qq0Var.a;
                o20Var3 = (o20) qq0Var.p;
                n32.b(obj);
                g9Var.j();
                str = str3;
                tq0Var = tq0Var2;
                o20Var2 = o20Var3;
                i2 = 0;
                g9Var2 = g9Var;
                Throwable thB = defpackage.zg3.b(tq0Var.a);
                thB.getClass();
                StringWriter stringWriter = new StringWriter();
                thB.printStackTrace(new PrintWriter(stringWriter));
                string = stringWriter.toString();
                string.getClass();
                str2 = (String) Splitter.g('\n').l(string).iterator().next();
                strA = defpackage.zg3.a(string);
                if (strA == null) {
                }
                rq0 rq0Var = qq0Var.q;
                sa saVarV = k11.v();
                saVarV.getClass();
                saVarV.getClass();
                m11 m11Var = new m11(saVarV);
                obj2 = rq0Var.h;
                if (obj2 == null) {
                }
                vz0.a aVarU = ((e11) obj2).u();
                aVarU.getClass();
                k1 k1Var = (k1) aVarU;
                k1Var.getClass();
                g11Var = new g11(k1Var);
                String str4 = tq0Var.b;
                str4.getClass();
                k1Var.c0(str4);
                initializationConfigA = rq0Var.k.a();
                if (initializationConfigA != null) {
                }
                String strC = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                k1Var.G(strC);
                g30Var = rq0Var.e;
                if (g30Var == null) {
                }
                qq0Var.p = o20Var2;
                qq0Var.a = g9Var2;
                qq0Var.b = tq0Var;
                qq0Var.c = str;
                qq0Var.d = string;
                qq0Var.e = str2;
                qq0Var.f = strA;
                qq0Var.g = rq0Var;
                qq0Var.h = m11Var;
                qq0Var.i = g11Var;
                qq0Var.j = g11Var;
                qq0Var.k = m11Var;
                qq0Var.l = g11Var;
                qq0Var.m = g9Var2;
                qq0Var.n = i2;
                qq0Var.o = 3;
                g30Var.getClass();
                objI = g30.i(g30Var, qq0Var);
                if (objI != objF) {
                }
                return objF;
            }
            if (i4 != 3) {
                if (i4 != 4) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                g9Var3 = (g9) qq0Var.p;
                n32.b(obj);
                g9Var3.j();
                return j03.a;
            }
            int i5 = qq0Var.n;
            g9 g9Var4 = qq0Var.m;
            g11 g11Var2 = qq0Var.l;
            m11 m11Var2 = qq0Var.k;
            g11 g11Var3 = qq0Var.j;
            g11 g11Var4 = qq0Var.i;
            m11 m11Var3 = qq0Var.h;
            rq0 rq0Var2 = qq0Var.g;
            String str5 = qq0Var.f;
            str2 = qq0Var.e;
            string = qq0Var.d;
            str = qq0Var.c;
            tq0Var = qq0Var.b;
            g9 g9Var5 = qq0Var.a;
            o20 o20Var5 = (o20) qq0Var.p;
            n32.b(obj);
            objI = obj;
            o20 o20Var6 = o20Var5;
            rq0 rq0Var3 = rq0Var2;
            m11 m11Var4 = m11Var2;
            g9Var2 = g9Var5;
            g11 g11Var5 = g11Var3;
            g9 g9Var6 = g9Var4;
            g11 g11Var6 = g11Var4;
            g11Var = g11Var2;
            strA = str5;
            i2 = i5;
            String str6 = (String) objI;
            if (str6 == null) {
                str6 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            }
            g11Var.getClass();
            g11Var.a.i0(str6);
            g11Var5.a.A(tq0Var.d);
            Object obj4 = objF;
            g11Var5.a.I(tq0Var.e);
            g11Var5.a.U(defpackage.zg3.b(tq0Var.a).getClass().getName());
            str2.getClass();
            str2.getClass();
            g11Var5.a.l0(str2);
            string.getClass();
            g11Var5.a.k0(string);
            strA.getClass();
            g11Var5.a.j0(strA);
            g11Var5.a.C(!tq0Var.g ? g11Var5.a.a0() ? rq0Var3.l : rq0Var3.m : 1L);
            List listT = g11Var5.a.T();
            listT.getClass();
            new lo0(listT);
            List listF0 = es2.F0(rq0Var3.c.s.c(), new String[]{","}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList();
            Iterator it = listF0.iterator();
            while (it.hasNext()) {
                Long lS = zr2.s((String) it.next());
                if (lS != null) {
                    arrayList.add(lS);
                }
            }
            g11Var5.a.z(arrayList);
            if (str != null) {
                g11Var5.a.n0(str);
            }
            g11Var5.a.B(tq0Var.f);
            ks3 ks3Var = tq0Var.c;
            if (ks3Var != null) {
                bt3.a(g11Var5, ks3Var);
            }
            e11 e11VarA = g11Var6.a();
            m11Var4.getClass();
            e11VarA.getClass();
            m11Var4.a.h(e11VarA);
            vz0 vz0VarB2 = m11Var3.a.b();
            vz0VarB2.getClass();
            g9Var6.h((k11) vz0VarB2);
            i = i2 + 1;
            qq0Var = this;
            o20Var = o20Var6;
            g9VarV = g9Var2;
            objF = obj4;
            if (p20.g(o20Var)) {
                rq0 rq0Var4 = qq0Var.q;
                synchronized (rq0Var4) {
                    tq0Var3 = (tq0) rq0Var4.j.pollFirst();
                }
                if (tq0Var3 != null) {
                    vg4 vg4Var = qq0Var.q.d;
                    qq0Var.p = o20Var;
                    qq0Var.a = g9VarV;
                    qq0Var.b = tq0Var3;
                    qq0Var.c = null;
                    qq0Var.d = null;
                    qq0Var.e = null;
                    qq0Var.f = null;
                    qq0Var.g = null;
                    qq0Var.h = null;
                    qq0Var.i = null;
                    qq0Var.j = null;
                    qq0Var.k = null;
                    qq0Var.l = null;
                    qq0Var.m = null;
                    qq0Var.n = i;
                    qq0Var.o = 1;
                    vg4Var.getClass();
                    objA = vg4.a(vg4Var, qq0Var);
                    if (objA != objF) {
                        o20Var4 = o20Var;
                        i3 = i;
                        g9Var = g9VarV;
                        tq0Var2 = tq0Var3;
                        String str7 = (String) objA;
                        ex0Var = qq0Var.q.c;
                        if (i3 < ((Number) ex0Var.a("gads:exception_buffer_size", defpackage.hh3.a(ex0Var, "gads:exception_buffer_size", "key", 1000), yr.f)).intValue()) {
                            byte[] bArrC = ((l11) g9Var.b()).c();
                            rq0 rq0Var5 = qq0Var.q;
                            bArrC.getClass();
                            qq0Var.p = o20Var4;
                            qq0Var.a = g9Var;
                            qq0Var.b = tq0Var2;
                            qq0Var.c = str7;
                            qq0Var.o = 2;
                            if (rq0Var5.a(bArrC, qq0Var) != objF) {
                                str3 = str7;
                                o20Var3 = o20Var4;
                                g9Var.j();
                                str = str3;
                                tq0Var = tq0Var2;
                                o20Var2 = o20Var3;
                                i2 = 0;
                                g9Var2 = g9Var;
                                Throwable thB2 = defpackage.zg3.b(tq0Var.a);
                                thB2.getClass();
                                StringWriter stringWriter2 = new StringWriter();
                                thB2.printStackTrace(new PrintWriter(stringWriter2));
                                string = stringWriter2.toString();
                                string.getClass();
                                str2 = (String) Splitter.g('\n').l(string).iterator().next();
                                strA = defpackage.zg3.a(string);
                                if (strA == null) {
                                    strA = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                                }
                                rq0 rq0Var6 = qq0Var.q;
                                sa saVarV2 = k11.v();
                                saVarV2.getClass();
                                saVarV2.getClass();
                                m11 m11Var5 = new m11(saVarV2);
                                obj2 = rq0Var6.h;
                                if (obj2 == null) {
                                    vz0.l("baseMessage");
                                    obj2 = j03.a;
                                }
                                vz0.a aVarU2 = ((e11) obj2).u();
                                aVarU2.getClass();
                                k1 k1Var2 = (k1) aVarU2;
                                k1Var2.getClass();
                                g11Var = new g11(k1Var2);
                                String str42 = tq0Var.b;
                                str42.getClass();
                                k1Var2.c0(str42);
                                initializationConfigA = rq0Var6.k.a();
                                if (initializationConfigA != null || (strC = initializationConfigA.c()) == null) {
                                    String strC2 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                                }
                                k1Var2.G(strC2);
                                g30Var = rq0Var6.e;
                                if (g30Var == null) {
                                    vz0.l("consentManager");
                                    g30Var = null;
                                }
                                qq0Var.p = o20Var2;
                                qq0Var.a = g9Var2;
                                qq0Var.b = tq0Var;
                                qq0Var.c = str;
                                qq0Var.d = string;
                                qq0Var.e = str2;
                                qq0Var.f = strA;
                                qq0Var.g = rq0Var6;
                                qq0Var.h = m11Var5;
                                qq0Var.i = g11Var;
                                qq0Var.j = g11Var;
                                qq0Var.k = m11Var5;
                                qq0Var.l = g11Var;
                                qq0Var.m = g9Var2;
                                qq0Var.n = i2;
                                qq0Var.o = 3;
                                g30Var.getClass();
                                objI = g30.i(g30Var, qq0Var);
                                if (objI != objF) {
                                    o20Var6 = o20Var2;
                                    m11Var3 = m11Var5;
                                    g11Var5 = g11Var;
                                    g11Var6 = g11Var5;
                                    rq0Var3 = rq0Var6;
                                    g9Var6 = g9Var2;
                                    m11Var4 = m11Var3;
                                    String str62 = (String) objI;
                                    if (str62 == null) {
                                    }
                                    g11Var.getClass();
                                    g11Var.a.i0(str62);
                                    g11Var5.a.A(tq0Var.d);
                                    Object obj42 = objF;
                                    g11Var5.a.I(tq0Var.e);
                                    g11Var5.a.U(defpackage.zg3.b(tq0Var.a).getClass().getName());
                                    str2.getClass();
                                    str2.getClass();
                                    g11Var5.a.l0(str2);
                                    string.getClass();
                                    g11Var5.a.k0(string);
                                    strA.getClass();
                                    g11Var5.a.j0(strA);
                                    g11Var5.a.C(!tq0Var.g ? g11Var5.a.a0() ? rq0Var3.l : rq0Var3.m : 1L);
                                    List listT2 = g11Var5.a.T();
                                    listT2.getClass();
                                    new lo0(listT2);
                                    List listF02 = es2.F0(rq0Var3.c.s.c(), new String[]{","}, false, 0, 6, (Object) null);
                                    ArrayList arrayList2 = new ArrayList();
                                    Iterator it2 = listF02.iterator();
                                    while (it2.hasNext()) {
                                    }
                                    g11Var5.a.z(arrayList2);
                                    if (str != null) {
                                    }
                                    g11Var5.a.B(tq0Var.f);
                                    ks3 ks3Var2 = tq0Var.c;
                                    if (ks3Var2 != null) {
                                    }
                                    e11 e11VarA2 = g11Var6.a();
                                    m11Var4.getClass();
                                    e11VarA2.getClass();
                                    m11Var4.a.h(e11VarA2);
                                    vz0 vz0VarB22 = m11Var3.a.b();
                                    vz0VarB22.getClass();
                                    g9Var6.h((k11) vz0VarB22);
                                    i = i2 + 1;
                                    qq0Var = this;
                                    o20Var = o20Var6;
                                    g9VarV = g9Var2;
                                    objF = obj42;
                                    if (p20.g(o20Var)) {
                                    }
                                }
                            }
                        } else {
                            tq0Var = tq0Var2;
                            i2 = i3;
                            o20Var2 = o20Var4;
                            str = str7;
                            g9Var2 = g9Var;
                            Throwable thB22 = defpackage.zg3.b(tq0Var.a);
                            thB22.getClass();
                            StringWriter stringWriter22 = new StringWriter();
                            thB22.printStackTrace(new PrintWriter(stringWriter22));
                            string = stringWriter22.toString();
                            string.getClass();
                            str2 = (String) Splitter.g('\n').l(string).iterator().next();
                            strA = defpackage.zg3.a(string);
                            if (strA == null) {
                            }
                            rq0 rq0Var62 = qq0Var.q;
                            sa saVarV22 = k11.v();
                            saVarV22.getClass();
                            saVarV22.getClass();
                            m11 m11Var52 = new m11(saVarV22);
                            obj2 = rq0Var62.h;
                            if (obj2 == null) {
                            }
                            vz0.a aVarU22 = ((e11) obj2).u();
                            aVarU22.getClass();
                            k1 k1Var22 = (k1) aVarU22;
                            k1Var22.getClass();
                            g11Var = new g11(k1Var22);
                            String str422 = tq0Var.b;
                            str422.getClass();
                            k1Var22.c0(str422);
                            initializationConfigA = rq0Var62.k.a();
                            if (initializationConfigA != null) {
                            }
                            String strC22 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                            k1Var22.G(strC22);
                            g30Var = rq0Var62.e;
                            if (g30Var == null) {
                            }
                            qq0Var.p = o20Var2;
                            qq0Var.a = g9Var2;
                            qq0Var.b = tq0Var;
                            qq0Var.c = str;
                            qq0Var.d = string;
                            qq0Var.e = str2;
                            qq0Var.f = strA;
                            qq0Var.g = rq0Var62;
                            qq0Var.h = m11Var52;
                            qq0Var.i = g11Var;
                            qq0Var.j = g11Var;
                            qq0Var.k = m11Var52;
                            qq0Var.l = g11Var;
                            qq0Var.m = g9Var2;
                            qq0Var.n = i2;
                            qq0Var.o = 3;
                            g30Var.getClass();
                            objI = g30.i(g30Var, qq0Var);
                            if (objI != objF) {
                            }
                        }
                    }
                    return objF;
                }
            }
            Object obj32 = objF;
            if (i > 0) {
                rq0 rq0Var7 = this.q;
                byte[] bArrC2 = ((l11) g9VarV.b()).c();
                bArrC2.getClass();
                this.p = g9VarV;
                this.a = null;
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = null;
                this.f = null;
                this.g = null;
                this.h = null;
                this.i = null;
                this.j = null;
                this.k = null;
                this.l = null;
                this.m = null;
                this.o = 4;
                if (rq0Var7.a(bArrC2, this) == obj32) {
                    return obj32;
                }
                g9Var3 = g9VarV;
                g9Var3.j();
            }
            return j03.a;
        }
        i3 = qq0Var.n;
        tq0Var2 = qq0Var.b;
        g9Var = qq0Var.a;
        o20 o20Var7 = (o20) qq0Var.p;
        n32.b(obj);
        o20Var4 = o20Var7;
        objA = obj;
        String str72 = (String) objA;
        ex0Var = qq0Var.q.c;
        if (i3 < ((Number) ex0Var.a("gads:exception_buffer_size", defpackage.hh3.a(ex0Var, "gads:exception_buffer_size", "key", 1000), yr.f)).intValue()) {
        }
    }
}
