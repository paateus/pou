package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;
import defpackage.b74;
import defpackage.db4;
import defpackage.ng1;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class s93 implements defpackage.wd3, db4 {
    public final defpackage.dm3 a;
    public final j53 b;
    public final ex0 c;
    public final o93 d;
    public final ng1 e;
    public final AtomicBoolean f;
    public final AtomicBoolean g;
    public final AtomicBoolean h;
    public final v9 i;
    public final LinkedHashMap j;

    public s93(String str, i2 i2Var, o21 o21Var, defpackage.dm3 dm3Var, j53 j53Var, ex0 ex0Var) {
        String str2;
        String str3;
        str.getClass();
        i2Var.getClass();
        o21Var.getClass();
        dm3Var.getClass();
        j53Var.getClass();
        ex0Var.getClass();
        this.a = dm3Var;
        this.b = j53Var;
        this.c = ex0Var;
        o93 o93Var = i2Var.o0;
        this.d = o93Var;
        this.e = tg1.b(false, 1, (Object) null);
        this.f = new AtomicBoolean(false);
        this.g = new AtomicBoolean(false);
        this.h = new AtomicBoolean(false);
        v9 v9VarP = ra0.v().p();
        vc1 vc1Var = i2Var.J;
        String str4 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        v9 v9VarN = v9VarP.n((vc1Var == null || (str3 = vc1Var.c) == null) ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : str3);
        vc1 vc1Var2 = i2Var.J;
        if (vc1Var2 != null && (str2 = vc1Var2.c) != null) {
            str4 = str2;
        }
        v9 v9VarM = v9VarN.m(str4);
        ya yaVarV = k80.v();
        yaVarV.getClass();
        qx qxVarA = defpackage.z34.a(yaVarV);
        qxVarA.a(o93Var.a);
        j03 j03Var = j03.a;
        v9 v9VarI = v9VarM.i(qxVarA.a());
        dv dvVarV = aa0.v();
        dvVarV.getClass();
        sx sxVarA = b74.a(dvVarV);
        sxVarA.a(str);
        sxVarA.a(o21Var.c());
        this.i = v9VarI.h(sxVarA.a());
        this.j = new LinkedHashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(s93 s93Var, String str, w90 w90Var, Map map, r10 r10Var) {
        p93 p93Var;
        ng1 ng1Var;
        if (r10Var instanceof p93) {
            p93Var = (p93) r10Var;
            int i = p93Var.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                p93Var.h = i - Integer.MIN_VALUE;
            } else {
                p93Var = new p93(s93Var, r10Var);
            }
        }
        Object obj = p93Var.f;
        Object objF = xz0.f();
        int i2 = p93Var.h;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = s93Var.e;
            p93Var.a = s93Var;
            p93Var.b = str;
            p93Var.c = w90Var;
            p93Var.d = map;
            p93Var.e = ng1Var;
            p93Var.h = 1;
            if (ng1Var.c(null, p93Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = p93Var.e;
            map = p93Var.d;
            w90Var = p93Var.c;
            str = p93Var.b;
            s93 s93Var2 = p93Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            s93Var = s93Var2;
        }
        try {
            us usVar = (us) s93Var.j.get(str);
            if (w90Var == w90.AD_RESOURCE_AUTO_CLICK_DESTINATION) {
                if (usVar != null) {
                    usVar.j(w90Var);
                }
                j03 j03Var = j03.a;
                ng1Var.b(null);
                return j03Var;
            }
            LinkedHashMap linkedHashMap = s93Var.j;
            us usVarL = y90.v().j(w90Var).h(s93Var.j.size()).l(str);
            ss ssVarV = a90.v();
            ssVarV.getClass();
            ssVarV.getClass();
            if (!s93Var.d.e.isEmpty()) {
                for (Map.Entry entry : map.entrySet()) {
                    String str2 = (String) entry.getKey();
                    String str3 = (String) entry.getValue();
                    List list = s93Var.d.e;
                    Locale locale = Locale.ENGLISH;
                    locale.getClass();
                    String lowerCase = str2.toLowerCase(locale);
                    lowerCase.getClass();
                    if (list.contains(lowerCase)) {
                        List listI = ssVarV.i();
                        listI.getClass();
                        new lo0(listI);
                        vo voVarV = w80.v();
                        voVarV.getClass();
                        voVarV.getClass();
                        du duVarA = du.a(str2);
                        duVarA.getClass();
                        duVarA.getClass();
                        voVarV.h(duVarA);
                        du duVarA2 = du.a(str3);
                        duVarA2.getClass();
                        duVarA2.getClass();
                        voVarV.i(duVarA2);
                        vz0 vz0VarB = voVarV.b();
                        vz0VarB.getClass();
                        w80 w80Var = (w80) vz0VarB;
                        w80Var.getClass();
                        ssVarV.h(w80Var);
                    }
                }
            }
            vz0 vz0VarB2 = ssVarV.b();
            vz0VarB2.getClass();
            us usVarI = usVarL.i((a90) vz0VarB2);
            usVarI.getClass();
            linkedHashMap.put(str, usVarI);
            j03 j03Var2 = j03.a;
            ng1Var.b(null);
            return j03Var2;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    public final Object b(String str, r10 r10Var) {
        f01.b("Blocked click action", null);
        this.h.set(true);
        Object objA = a(this, str, w90.AD_RESOURCE_AUTO_CLICK_DESTINATION, dc1.i(), r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }

    public final boolean f() {
        j53 j53Var;
        ex0 ex0Var = this.c;
        ex0Var.getClass();
        return (!((Boolean) ex0Var.a("gads:native_click_protection:enabled", Boolean.FALSE, yr.b)).booleanValue() && ((j53Var = this.b) == j53.i || j53Var == j53.g)) || !this.d.d || this.g.get();
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00db, code lost:
    
        if (defpackage.dm3.b(r1, r7, null, false, r5, 30) == r0) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(r10 r10Var) {
        q93 q93Var;
        ng1 ng1Var;
        if (r10Var instanceof q93) {
            q93Var = (q93) r10Var;
            int i = q93Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                q93Var.e = i - Integer.MIN_VALUE;
            } else {
                q93Var = new q93(this, r10Var);
            }
        }
        q93 q93Var2 = q93Var;
        Object obj = q93Var2.c;
        Object objF = xz0.f();
        int i2 = q93Var2.e;
        try {
            if (i2 == 0) {
                n32.b(obj);
                if (this.f.getAndSet(true)) {
                    return j03.a;
                }
                if (!this.h.get() && !this.d.c) {
                    return j03.a;
                }
                if (es2.f0(this.d.b)) {
                    return j03.a;
                }
                ng1Var = this.e;
                q93Var2.a = this;
                q93Var2.b = ng1Var;
                q93Var2.e = 1;
                if (ng1Var.c(null, q93Var2) != objF) {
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
            ng1 ng1Var2 = q93Var2.b;
            s93 s93Var = q93Var2.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = s93Var;
            Iterator it = this.j.entrySet().iterator();
            while (it.hasNext()) {
                this.i.j((us) ((Map.Entry) it.next()).getValue());
            }
            ra0 ra0Var = (ra0) this.i.b();
            ng1Var.b(null);
            defpackage.dm3 dm3Var = this.a;
            e81 e81VarB = new e81().b(this.d.b);
            byte[] bArrC = ra0Var.c();
            bArrC.getClass();
            f81 f81VarA = e81VarB.b("application/x-protobuf", bArrC).a();
            q93Var2.a = null;
            q93Var2.b = null;
            q93Var2.e = 2;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    @Override // defpackage.db4
    public final Object b(r10 r10Var) {
        Object objS = s(r10Var);
        return objS == xz0.f() ? objS : j03.a;
    }

    @Override // defpackage.wd3
    public final Object a(r10 r10Var) {
        Object objS = s(r10Var);
        return objS == xz0.f() ? objS : j03.a;
    }

    public final Object a(String str, xg2 xg2Var) {
        return a(this, str, (r10) xg2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(s93 s93Var, String str, r10 r10Var) {
        r93 r93Var;
        s93 s93Var2;
        ng1 ng1Var;
        if (r10Var instanceof r93) {
            r93Var = (r93) r10Var;
            int i = r93Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                r93Var.f = i - Integer.MIN_VALUE;
            } else {
                r93Var = new r93(s93Var, r10Var);
            }
        }
        Object obj = r93Var.d;
        Object objF = xz0.f();
        int i2 = r93Var.f;
        if (i2 == 0) {
            n32.b(obj);
            ng1 ng1Var2 = s93Var.e;
            r93Var.a = s93Var;
            r93Var.b = str;
            r93Var.c = ng1Var2;
            r93Var.f = 1;
            if (ng1Var2.c(null, r93Var) == objF) {
                return objF;
            }
            s93Var2 = s93Var;
            ng1Var = ng1Var2;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1Var = r93Var.c;
            str = r93Var.b;
            s93Var2 = r93Var.a;
            n32.b(obj);
        }
        try {
            s93Var2.i.l(str);
            ng1Var.b(null);
            return j03.a;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }
}
