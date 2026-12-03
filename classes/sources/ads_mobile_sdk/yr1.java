package ads_mobile_sdk;

import android.net.Uri;
import com.google.common.base.Splitter;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import defpackage.bd3;
import defpackage.la4;
import defpackage.ng1;
import defpackage.o54;
import defpackage.u04;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class yr1 implements u04 {
    public final g83 a;
    public final ks3 b;
    public final o21 c;
    public final o20 d;
    public final ex0 e;
    public final ng1 f;
    public final LinkedHashMap g;
    public final LinkedHashMap h;
    public final p02 i;

    public yr1(g83 g83Var, ks3 ks3Var, o21 o21Var, o20 o20Var, ex0 ex0Var) {
        g83Var.getClass();
        ks3Var.getClass();
        o21Var.getClass();
        o20Var.getClass();
        ex0Var.getClass();
        this.a = g83Var;
        this.b = ks3Var;
        this.c = o21Var;
        this.d = o20Var;
        this.e = ex0Var;
        this.f = tg1.b(false, 1, (Object) null);
        this.g = new LinkedHashMap();
        this.h = new LinkedHashMap();
        this.i = new p02(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00cc, code lost:
    
        if (r4 == r6) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x016b, code lost:
    
        if (r4.c(null, r5) == r6) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01c2, code lost:
    
        if (r14.invoke(r5) == r6) goto L65;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x010e A[Catch: all -> 0x0115, TryCatch #3 {all -> 0x0115, blocks: (B:38:0x0104, B:40:0x010e, B:45:0x011a, B:47:0x0120, B:49:0x0135, B:51:0x013d), top: B:148:0x0104 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(yr1 yr1Var, r31 r31Var, Uri uri, r10 r10Var) {
        qr1 qr1Var;
        String path;
        String queryParameter;
        e12 e12Var;
        ng1 ng1Var;
        ng1 ng1Var2;
        yr1 yr1Var2;
        e12 e12Var2;
        Object objA;
        yr1 yr1Var3;
        r31 r31Var2;
        Uri uri2;
        o54 o54Var;
        WeakReference weakReference;
        yr1 yr1Var4 = yr1Var;
        r31 r31Var3 = r31Var;
        Uri uri3 = uri;
        if (r10Var instanceof qr1) {
            qr1Var = (qr1) r10Var;
            int i = qr1Var.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                qr1Var.j = i - Integer.MIN_VALUE;
            } else {
                qr1Var = new qr1(yr1Var4, r10Var);
            }
        }
        Object obj = qr1Var.h;
        Object objF = xz0.f();
        int i2 = qr1Var.j;
        if (i2 == 0) {
            n32.b(obj);
            path = uri3.getPath();
            if (path == null) {
                return j03.a;
            }
            queryParameter = uri3.getQueryParameter("ad_mid");
            e12Var = new e12();
            e12Var.a = "Unknown/Unexpected GMSG without a handler: ".concat(path);
            if (vz0.a(path, "/result")) {
                p02 p02Var = yr1Var4.i;
                qr1Var.a = yr1Var4;
                qr1Var.b = r31Var3;
                qr1Var.c = uri3;
                qr1Var.d = path;
                qr1Var.e = queryParameter;
                qr1Var.f = e12Var;
                qr1Var.j = 1;
                objA = p02Var.a(qr1Var);
            } else if (queryParameter == null || es2.f0(queryParameter)) {
                ng1Var = yr1Var4.f;
                qr1Var.a = yr1Var4;
                qr1Var.b = r31Var3;
                qr1Var.c = uri3;
                qr1Var.d = path;
                qr1Var.e = queryParameter;
                qr1Var.f = e12Var;
                qr1Var.g = ng1Var;
                qr1Var.j = 3;
            } else {
                ng1Var2 = yr1Var4.f;
                qr1Var.a = yr1Var4;
                qr1Var.b = r31Var3;
                qr1Var.c = uri3;
                qr1Var.d = path;
                qr1Var.e = queryParameter;
                qr1Var.f = e12Var;
                qr1Var.g = ng1Var2;
                qr1Var.j = 2;
                if (ng1Var2.c(null, qr1Var) != objF) {
                    yr1Var2 = yr1Var4;
                    e12Var2 = e12Var;
                    Map map = (Map) yr1Var2.h.get(queryParameter);
                    if (map == null) {
                    }
                    if (weakReference != null) {
                        e12Var2.a = "GMSG handler for: " + path + " has been garbage collected";
                    }
                    if (weakReference != null) {
                    }
                    o54 o54Var2 = (o54) yr1Var2.g.get(path);
                    ng1Var.b(null);
                    r31Var2 = r31Var3;
                    uri2 = uri3;
                    o54Var = o54Var2;
                    yr1Var3 = yr1Var2;
                    e12Var = e12Var2;
                }
            }
            return objF;
        }
        if (i2 == 1) {
            e12 e12Var3 = qr1Var.f;
            String str = qr1Var.e;
            String str2 = qr1Var.d;
            Uri uri4 = qr1Var.c;
            r31 r31Var4 = qr1Var.b;
            yr1 yr1Var5 = qr1Var.a;
            n32.b(obj);
            queryParameter = str;
            r31Var3 = r31Var4;
            path = str2;
            uri3 = uri4;
            objA = obj;
            e12Var = e12Var3;
            yr1Var4 = yr1Var5;
            yr1Var3 = yr1Var4;
            r31Var2 = r31Var3;
            uri2 = uri3;
            o54Var = (o54) objA;
        } else if (i2 == 2) {
            ng1 ng1Var3 = qr1Var.g;
            e12 e12Var4 = qr1Var.f;
            String str3 = qr1Var.e;
            String str4 = qr1Var.d;
            Uri uri5 = qr1Var.c;
            r31 r31Var5 = qr1Var.b;
            yr1Var2 = qr1Var.a;
            n32.b(obj);
            path = str4;
            queryParameter = str3;
            uri3 = uri5;
            ng1Var2 = ng1Var3;
            e12Var2 = e12Var4;
            r31Var3 = r31Var5;
            try {
                Map map2 = (Map) yr1Var2.h.get(queryParameter);
                weakReference = map2 == null ? (WeakReference) map2.get(path) : null;
                if (weakReference != null && weakReference.get() == null) {
                    e12Var2.a = "GMSG handler for: " + path + " has been garbage collected";
                }
                if (weakReference != null || (o54Var2 = (o54) weakReference.get()) == null) {
                    o54 o54Var22 = (o54) yr1Var2.g.get(path);
                }
                ng1Var.b(null);
                r31Var2 = r31Var3;
                uri2 = uri3;
                o54Var = o54Var22;
                yr1Var3 = yr1Var2;
                e12Var = e12Var2;
            } catch (Throwable th) {
                throw th;
            }
        } else {
            if (i2 != 3) {
                if (i2 == 4) {
                    n32.b(obj);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var4 = qr1Var.g;
            e12 e12Var5 = qr1Var.f;
            String str5 = qr1Var.e;
            String str6 = qr1Var.d;
            Uri uri6 = qr1Var.c;
            r31 r31Var6 = qr1Var.b;
            yr1 yr1Var6 = qr1Var.a;
            n32.b(obj);
            queryParameter = str5;
            uri3 = uri6;
            e12Var = e12Var5;
            path = str6;
            r31Var3 = r31Var6;
            ng1Var = ng1Var4;
            yr1Var4 = yr1Var6;
            try {
                o54 o54Var3 = (o54) yr1Var4.g.get(path);
                ng1Var.b(null);
                yr1Var3 = yr1Var4;
                r31Var2 = r31Var3;
                uri2 = uri3;
                o54Var = o54Var3;
            } finally {
                ng1Var.b(null);
            }
        }
        if (o54Var != null) {
            Splitter splitter = f01.a;
            f01.b("Dispatching gmsg: " + uri2.getPath() + " " + queryParameter, null);
            sr1 sr1Var = new sr1(yr1Var3, o54Var, r31Var2, uri2, null);
            if (o54Var.i()) {
                qr1Var.a = null;
                qr1Var.b = null;
                qr1Var.c = null;
                qr1Var.d = null;
                qr1Var.e = null;
                qr1Var.f = null;
                qr1Var.g = null;
                qr1Var.j = 4;
            } else {
                zn.d(yr1Var3.d, (a20) null, (s20) null, new rr1(sr1Var, null), 3, (Object) null);
            }
        } else {
            if (yr1Var3.e.T().g().contains(path)) {
                return j03.a;
            }
            g83 g83Var = yr1Var3.a;
            s11 s11Var = s11.CUI_NAME_GMSG;
            List listL = tv.l();
            ks3 ks3Var = yr1Var3.b;
            if (hs3.c() == null) {
                tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                try {
                    hs3.a().e().l = u11.GMSG_NAME_UNKNOWN;
                    Splitter splitter2 = f01.a;
                    f01.c((String) e12Var.a, null);
                    xs3.a(e12Var.a + ". Ad Key: " + queryParameter, null, 6);
                    j03 j03Var = j03.a;
                    fu.a(tu2VarA, (Throwable) null);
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
                rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
                try {
                    hs3.a().e().l = u11.GMSG_NAME_UNKNOWN;
                    Splitter splitter3 = f01.a;
                    f01.c((String) e12Var.a, null);
                    xs3.a(e12Var.a + ". Ad Key: " + queryParameter, null, 6);
                    j03 j03Var2 = j03.a;
                    fu.a(rr3VarA, (Throwable) null);
                } catch (Throwable th3) {
                    try {
                        rr3VarA.b(th3);
                        if (th3 instanceof la4) {
                            throw th3;
                        }
                        if (!(th3 instanceof dw2) && !(th3 instanceof CancellationException)) {
                            rr3VarA.a(th3);
                        }
                        if (th3 instanceof dw2) {
                            throw new i21((dw2) th3);
                        }
                        if (th3 instanceof CancellationException) {
                            throw new wz0(th3);
                        }
                        if (th3 instanceof w01) {
                            throw th3;
                        }
                        throw new b01(th3);
                    } finally {
                    }
                }
            }
        }
        return j03.a;
    }

    @Override // defpackage.u04
    public final Object a(r31 r31Var, Uri uri, r10 r10Var) {
        return a(this, r31Var, uri, r10Var);
    }

    @Override // defpackage.u04
    public final Object a(r31 r31Var, String str, r10 r10Var) {
        return a(this, str, r10Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(yr1 yr1Var, String str, r10 r10Var) {
        tr1 tr1Var;
        JsonObject jsonObject;
        if (r10Var instanceof tr1) {
            tr1Var = (tr1) r10Var;
            int i = tr1Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                tr1Var.e = i - Integer.MIN_VALUE;
            } else {
                tr1Var = new tr1(yr1Var, r10Var);
            }
        }
        Object objA = tr1Var.c;
        Object objF = xz0.f();
        int i2 = tr1Var.e;
        if (i2 == 0) {
            n32.b(objA);
            p02 p02Var = yr1Var.i;
            tr1Var.a = yr1Var;
            tr1Var.b = str;
            tr1Var.e = 1;
            objA = p02Var.a(tr1Var);
            if (objA == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    n32.b(objA);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = tr1Var.b;
            yr1Var = tr1Var.a;
            n32.b(objA);
        }
        t53 t53Var = (t53) objA;
        if (t53Var == null) {
            f01.c("Unknown/Unexpected GMSG without a handler: result", null);
            xs3.a("Unknown/Unexpected GMSG without a handler: result", null, 6);
            return j03.a;
        }
        ds1 ds1Var = ds1.a;
        try {
            jsonObject = (JsonObject) new Gson().fromJson(str, JsonObject.class);
        } catch (Exception e) {
            List list = bd3.a(e, "t", e).s;
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getName();
            }
            list.add(message);
            jsonObject = null;
        }
        if (jsonObject == null) {
            return j03.a;
        }
        zn.d(yr1Var.d, (a20) null, (s20) null, new ur1(new vr1(yr1Var, t53Var, jsonObject, null), null), 3, (Object) null);
        return j03.a;
    }

    @Override // defpackage.u04
    public final Object a(String str, o54 o54Var, r10 r10Var) {
        return a(this, str, o54Var, r10Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x006c, code lost:
    
        if (r7.a(r10, r0) == r1) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a1 A[Catch: all -> 0x00a7, TryCatch #1 {all -> 0x00a7, blocks: (B:34:0x0097, B:36:0x00a1, B:39:0x00a9), top: B:56:0x0097 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(yr1 yr1Var, String str, o54 o54Var, r10 r10Var) {
        wr1 wr1Var;
        o54 o54VarF;
        yr1 yr1Var2;
        ng1 ng1Var;
        ng1 ng1Var2;
        String str2;
        String str3;
        o54 o54Var2;
        Map linkedHashMap;
        if (r10Var instanceof wr1) {
            wr1Var = (wr1) r10Var;
            int i = wr1Var.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                wr1Var.h = i - Integer.MIN_VALUE;
            } else {
                wr1Var = new wr1(yr1Var, r10Var);
            }
        }
        Object obj = wr1Var.f;
        Object objF = xz0.f();
        int i2 = wr1Var.h;
        if (i2 == 0) {
            n32.b(obj);
            o54VarF = o54Var.f();
            if (o54VarF instanceof t53) {
                p02 p02Var = yr1Var.i;
                wr1Var.h = 1;
            } else {
                String strK = o54Var.k();
                if (strK != null && !es2.f0(strK)) {
                    ng1Var2 = yr1Var.f;
                    wr1Var.a = yr1Var;
                    wr1Var.b = str;
                    wr1Var.c = o54VarF;
                    wr1Var.d = strK;
                    wr1Var.e = ng1Var2;
                    wr1Var.h = 2;
                    if (ng1Var2.c(null, wr1Var) != objF) {
                        str2 = str;
                        str3 = strK;
                        o54Var2 = o54VarF;
                        linkedHashMap = (Map) yr1Var.h.get(str3);
                        if (linkedHashMap == null) {
                        }
                        linkedHashMap.put(str2, new WeakReference(o54Var2));
                        yr1Var.h.put(str3, linkedHashMap);
                        j03 j03Var = j03.a;
                        ng1Var.b(null);
                    }
                } else {
                    ng1 ng1Var3 = yr1Var.f;
                    wr1Var.a = yr1Var;
                    wr1Var.b = str;
                    wr1Var.c = o54VarF;
                    wr1Var.d = ng1Var3;
                    wr1Var.h = 3;
                    if (ng1Var3.c(null, wr1Var) != objF) {
                        yr1Var2 = yr1Var;
                        ng1Var = ng1Var3;
                        yr1Var2.g.put(str, o54VarF);
                        j03 j03Var2 = j03.a;
                    }
                }
            }
            return objF;
        }
        if (i2 == 1) {
            n32.b(obj);
            return j03.a;
        }
        if (i2 == 2) {
            ng1 ng1Var4 = wr1Var.e;
            str3 = (String) wr1Var.d;
            o54Var2 = wr1Var.c;
            str2 = wr1Var.b;
            yr1 yr1Var3 = wr1Var.a;
            n32.b(obj);
            ng1Var2 = ng1Var4;
            yr1Var = yr1Var3;
            try {
                linkedHashMap = (Map) yr1Var.h.get(str3);
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                }
                linkedHashMap.put(str2, new WeakReference(o54Var2));
                yr1Var.h.put(str3, linkedHashMap);
                j03 j03Var3 = j03.a;
                ng1Var.b(null);
            } catch (Throwable th) {
                throw th;
            }
        } else {
            if (i2 != 3) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1Var = (ng1) wr1Var.d;
            o54 o54Var3 = wr1Var.c;
            String str4 = wr1Var.b;
            yr1Var2 = wr1Var.a;
            n32.b(obj);
            o54VarF = o54Var3;
            str = str4;
            try {
                yr1Var2.g.put(str, o54VarF);
                j03 j03Var22 = j03.a;
            } finally {
                ng1Var.b(null);
            }
        }
        return j03.a;
    }

    @Override // defpackage.u04
    public final Object a(String str, ax axVar, w21 w21Var) {
        return a(this, str, axVar, (r10) w21Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0061, code lost:
    
        if (r9.a(r7, r8, (r10) r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(yr1 yr1Var, String str, ax axVar, r10 r10Var) {
        xr1 xr1Var;
        if (r10Var instanceof xr1) {
            xr1Var = (xr1) r10Var;
            int i = xr1Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                xr1Var.e = i - Integer.MIN_VALUE;
            } else {
                xr1Var = new xr1(yr1Var, r10Var);
            }
        }
        Object objA = xr1Var.c;
        Object objF = xz0.f();
        int i2 = xr1Var.e;
        if (i2 == 0) {
            n32.b(objA);
            p02 p02Var = yr1Var.i;
            xr1Var.a = str;
            xr1Var.b = axVar;
            xr1Var.e = 1;
            objA = p02Var.a(xr1Var);
            if (objA != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(objA);
                return fn.a(true);
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        axVar = xr1Var.b;
        str = xr1Var.a;
        n32.b(objA);
        t53 t53Var = (t53) objA;
        if (t53Var == null) {
            return fn.a(false);
        }
        xr1Var.a = null;
        xr1Var.b = null;
        xr1Var.e = 2;
    }
}
