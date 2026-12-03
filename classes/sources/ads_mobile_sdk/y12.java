package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.internal.webview.PerAdNativeJavscriptEngineJsContext;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import defpackage.ja4;
import defpackage.la4;
import java.io.Closeable;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class y12 extends lt2 implements bn0 {
    public int a;
    public Object b;
    public Object c;
    public Object d;
    public rr3 e;
    public Closeable f;
    public Object g;
    public Object h;
    public int i;
    public final /* synthetic */ c22 j;
    public final /* synthetic */ int k;
    public final /* synthetic */ int l;
    public final /* synthetic */ JsonArray m;
    public final /* synthetic */ tx1 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y12(c22 c22Var, int i, int i2, JsonArray jsonArray, tx1 tx1Var, r10 r10Var) {
        super(2, r10Var);
        this.j = c22Var;
        this.k = i;
        this.l = i2;
        this.m = jsonArray;
        this.n = tx1Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new y12(this.j, this.k, this.l, this.m, this.n, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x030c, code lost:
    
        if (r8.k((ads_mobile_sdk.i01) r4, r17) == r1) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01c9, code lost:
    
        if (r9.k((ads_mobile_sdk.i01) r5, r17) == r1) goto L164;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0277 A[Catch: all -> 0x0283, TryCatch #2 {all -> 0x0283, blocks: (B:101:0x0270, B:103:0x0277, B:105:0x027b, B:107:0x027f, B:110:0x0286, B:112:0x028a, B:114:0x028e, B:116:0x0292, B:117:0x0293, B:118:0x0298, B:119:0x0299, B:120:0x02a0, B:121:0x02a1, B:122:0x02a8, B:123:0x02a9), top: B:201:0x0270 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02a9 A[Catch: all -> 0x0283, TRY_LEAVE, TryCatch #2 {all -> 0x0283, blocks: (B:101:0x0270, B:103:0x0277, B:105:0x027b, B:107:0x027f, B:110:0x0286, B:112:0x028a, B:114:0x028e, B:116:0x0292, B:117:0x0293, B:118:0x0298, B:119:0x0299, B:120:0x02a0, B:121:0x02a1, B:122:0x02a8, B:123:0x02a9), top: B:201:0x0270 }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02f1 A[Catch: all -> 0x0043, TRY_LEAVE, TryCatch #3 {all -> 0x0043, blocks: (B:14:0x003b, B:138:0x02eb, B:140:0x02f1), top: B:202:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03b2 A[Catch: all -> 0x03be, TryCatch #16 {all -> 0x03be, blocks: (B:171:0x03ab, B:173:0x03b2, B:175:0x03b6, B:177:0x03ba, B:180:0x03c1, B:182:0x03c5, B:184:0x03c9, B:186:0x03cd, B:187:0x03ce, B:188:0x03d3, B:189:0x03d4, B:190:0x03db, B:191:0x03dc, B:192:0x03e3, B:193:0x03e4), top: B:224:0x03ab }] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03e4 A[Catch: all -> 0x03be, TRY_LEAVE, TryCatch #16 {all -> 0x03be, blocks: (B:171:0x03ab, B:173:0x03b2, B:175:0x03b6, B:177:0x03ba, B:180:0x03c1, B:182:0x03c5, B:184:0x03c9, B:186:0x03cd, B:187:0x03ce, B:188:0x03d3, B:189:0x03d4, B:190:0x03db, B:191:0x03dc, B:192:0x03e3, B:193:0x03e4), top: B:224:0x03ab }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01af A[Catch: all -> 0x01cd, TRY_LEAVE, TryCatch #15 {all -> 0x01cd, blocks: (B:67:0x01a9, B:69:0x01af), top: B:222:0x01a9 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0241  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v26, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v50, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v51 */
    /* JADX WARN: Type inference failed for: r2v52 */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v7, types: [ads_mobile_sdk.rr3, java.io.Closeable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v8, types: [ads_mobile_sdk.rr3, ads_mobile_sdk.tu2, java.io.Closeable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v4, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v44, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v48 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ?? A;
        rr3 rr3Var;
        c22 c22Var;
        int i;
        JsonArray jsonArray;
        rr3 rr3Var2;
        Object objA;
        String str;
        c22 c22Var2;
        JsonArray jsonArray2;
        tx1 tx1Var;
        rr3 rr3Var3;
        rr3 rr3Var4;
        Object objA2;
        String str2;
        tx1 tx1Var2;
        rr3 rr3Var5;
        ja4 ja4Var;
        Closeable closeable;
        int i2;
        c22 c22Var3;
        tx1 tx1Var3;
        defpackage.g44 g44Var;
        PerAdNativeJavscriptEngineJsContext perAdNativeJavscriptEngineJsContext;
        defpackage.xg3 xg3Var;
        Closeable closeable2;
        PerAdNativeJavscriptEngineJsContext perAdNativeJavscriptEngineJsContext2;
        rr3 rr3Var6;
        tx1 tx1Var4;
        Object objA3;
        Closeable closeable3;
        rr3 rr3Var7;
        Closeable closeable4;
        ja4 ja4Var2;
        JsonArray jsonArray3;
        c22 c22Var4;
        Closeable closeable5;
        int i3;
        rr3 rr3Var8;
        ja4 ja4Var3;
        PerAdNativeJavscriptEngineJsContext perAdNativeJavscriptEngineJsContext3;
        defpackage.xg3 xg3Var2;
        defpackage.g44 g44Var2;
        PerAdNativeJavscriptEngineJsContext perAdNativeJavscriptEngineJsContext4;
        tx1 tx1Var5;
        Object objA4;
        Closeable closeable6;
        rr3 rr3Var9;
        Object objF = xz0.f();
        ?? A2 = this.i;
        ?? r3 = 3;
        try {
            try {
                try {
                    switch (A2) {
                        case 0:
                            n32.b(obj);
                            c22Var = this.j;
                            g83 g83Var = c22Var.s;
                            s11 s11Var = s11.CUI_NAME_LOAD_NATIVE_JSON_FROM_ARRAY;
                            ks3 ks3Var = c22Var.a;
                            i = this.k;
                            int i4 = this.l;
                            jsonArray = this.m;
                            tx1 tx1Var6 = this.n;
                            List listL = tv.l();
                            if (hs3.b().a == null) {
                                A = g83.a(g83Var, s11Var, listL, ks3Var);
                                try {
                                    if (i < i4) {
                                        JsonObject jsonObjectA = ds1.a(jsonArray, i);
                                        String strA = jsonObjectA != null ? ds1.a(jsonObjectA, "ad_mid", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED) : null;
                                        t52 t52Var = c22Var.o;
                                        i2 i2Var = c22Var.f;
                                        this.b = jsonArray;
                                        this.c = c22Var;
                                        this.d = tx1Var6;
                                        this.e = A;
                                        this.f = A;
                                        this.g = strA;
                                        this.a = i;
                                        this.i = 1;
                                        t52Var.getClass();
                                        objA2 = t52.a(t52Var, i2Var, this);
                                        if (objA2 != objF) {
                                            str2 = strA;
                                            tx1Var2 = tx1Var6;
                                            rr3Var5 = A;
                                            A = A;
                                            try {
                                                ja4Var = (ja4) objA2;
                                                if (ja4Var instanceof i01) {
                                                    this.b = jsonArray;
                                                    this.c = c22Var;
                                                    this.d = tx1Var2;
                                                    this.e = rr3Var5;
                                                    this.f = A;
                                                    this.g = str2;
                                                    this.h = ja4Var;
                                                    this.a = i;
                                                    this.i = 2;
                                                    break;
                                                }
                                                int i5 = i;
                                                closeable = A;
                                                i2 = i5;
                                                tx1 tx1Var7 = tx1Var2;
                                                c22Var3 = c22Var;
                                                tx1Var3 = tx1Var7;
                                                try {
                                                    ja4Var.getClass();
                                                    g44Var = (defpackage.g44) ((q01) ja4Var).b;
                                                    perAdNativeJavscriptEngineJsContext = new PerAdNativeJavscriptEngineJsContext(g44Var.a(), str2);
                                                    xg3Var = c22Var3.r;
                                                    this.b = jsonArray;
                                                    this.c = c22Var3;
                                                    this.d = tx1Var3;
                                                    this.e = rr3Var5;
                                                    this.f = closeable;
                                                    this.g = g44Var;
                                                    this.h = perAdNativeJavscriptEngineJsContext;
                                                    this.a = i2;
                                                    this.i = 3;
                                                    if (xg3Var.a(perAdNativeJavscriptEngineJsContext, this) != objF) {
                                                        closeable2 = closeable;
                                                        perAdNativeJavscriptEngineJsContext2 = perAdNativeJavscriptEngineJsContext;
                                                        rr3Var6 = rr3Var5;
                                                        defpackage.g44 g44Var3 = g44Var;
                                                        tx1Var4 = tx1Var3;
                                                        JsonObject jsonObjectA2 = ds1.a(jsonArray, i2);
                                                        this.b = tx1Var4;
                                                        this.c = rr3Var6;
                                                        this.d = closeable2;
                                                        this.e = null;
                                                        this.f = null;
                                                        this.g = null;
                                                        this.h = null;
                                                        this.i = 4;
                                                        objA3 = c22Var3.a(jsonObjectA2, g44Var3, perAdNativeJavscriptEngineJsContext2, (r10) this);
                                                        if (objA3 != objF) {
                                                            rr3Var = rr3Var6;
                                                            try {
                                                                this.b = rr3Var;
                                                                this.c = closeable2;
                                                                this.d = null;
                                                                this.i = 5;
                                                                if (tx1Var4.k((ja4) objA3, this) != objF) {
                                                                    rr3Var4 = rr3Var;
                                                                    A = closeable2;
                                                                    j03 j03Var = j03.a;
                                                                    fu.a((Closeable) A, (Throwable) null);
                                                                    return j03.a;
                                                                }
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                A = closeable2;
                                                                try {
                                                                    rr3Var.b(th);
                                                                    if (th instanceof la4) {
                                                                    }
                                                                } finally {
                                                                }
                                                            }
                                                        }
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    rr3Var = rr3Var5;
                                                    A = closeable;
                                                    rr3Var.b(th);
                                                    if (th instanceof la4) {
                                                    }
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                rr3Var = rr3Var5;
                                                rr3Var.b(th);
                                                if (th instanceof la4) {
                                                }
                                            }
                                        }
                                    } else {
                                        n01 n01Var = new n01((String) null, 3);
                                        this.b = A;
                                        this.c = A;
                                        this.i = 6;
                                        if (tx1Var6.k(n01Var, this) != objF) {
                                            rr3Var4 = A;
                                            A = A;
                                            j03 j03Var2 = j03.a;
                                            fu.a((Closeable) A, (Throwable) null);
                                            return j03.a;
                                        }
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    rr3Var = A;
                                    rr3Var.b(th);
                                    if (th instanceof la4) {
                                        throw th;
                                    }
                                    if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                        rr3Var.a(th);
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
                            } else {
                                A2 = hs3.a(s11Var, tv.l(), true);
                                try {
                                    if (i < i4) {
                                        JsonObject jsonObjectA3 = ds1.a(jsonArray, i);
                                        String strA2 = jsonObjectA3 != null ? ds1.a(jsonObjectA3, "ad_mid", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED) : null;
                                        t52 t52Var2 = c22Var.o;
                                        i2 i2Var2 = c22Var.f;
                                        this.b = jsonArray;
                                        this.c = c22Var;
                                        this.d = tx1Var6;
                                        this.e = A2;
                                        this.f = A2;
                                        this.g = strA2;
                                        this.a = i;
                                        this.i = 7;
                                        t52Var2.getClass();
                                        objA = t52.a(t52Var2, i2Var2, this);
                                        if (objA != objF) {
                                            str = strA2;
                                            c22Var2 = c22Var;
                                            jsonArray2 = jsonArray;
                                            tx1Var = tx1Var6;
                                            rr3Var3 = A2;
                                            closeable4 = A2;
                                            ja4Var2 = (ja4) objA;
                                            if (ja4Var2 instanceof i01) {
                                                this.b = jsonArray2;
                                                this.c = c22Var2;
                                                this.d = tx1Var;
                                                this.e = rr3Var3;
                                                this.f = closeable4;
                                                this.g = str;
                                                this.h = ja4Var2;
                                                this.a = i;
                                                this.i = 8;
                                                break;
                                            }
                                            jsonArray3 = jsonArray2;
                                            c22Var4 = c22Var2;
                                            closeable5 = closeable4;
                                            i3 = i;
                                            rr3Var8 = rr3Var3;
                                            ja4Var3 = ja4Var2;
                                            ja4Var3.getClass();
                                            defpackage.g44 g44Var4 = (defpackage.g44) ((q01) ja4Var3).b;
                                            perAdNativeJavscriptEngineJsContext3 = new PerAdNativeJavscriptEngineJsContext(g44Var4.a(), str);
                                            xg3Var2 = c22Var4.r;
                                            this.b = jsonArray3;
                                            this.c = c22Var4;
                                            this.d = tx1Var;
                                            this.e = rr3Var8;
                                            this.f = closeable5;
                                            this.g = g44Var4;
                                            this.h = perAdNativeJavscriptEngineJsContext3;
                                            this.a = i3;
                                            this.i = 9;
                                            if (xg3Var2.a(perAdNativeJavscriptEngineJsContext3, this) != objF) {
                                                g44Var2 = g44Var4;
                                                perAdNativeJavscriptEngineJsContext4 = perAdNativeJavscriptEngineJsContext3;
                                                tx1Var5 = tx1Var;
                                                JsonObject jsonObjectA4 = ds1.a(jsonArray3, i3);
                                                this.b = tx1Var5;
                                                this.c = rr3Var8;
                                                this.d = closeable5;
                                                this.e = null;
                                                this.f = null;
                                                this.g = null;
                                                this.h = null;
                                                this.i = 10;
                                                objA4 = c22Var4.a(jsonObjectA4, g44Var2, perAdNativeJavscriptEngineJsContext4, (r10) this);
                                                if (objA4 != objF) {
                                                    r3 = rr3Var8;
                                                    try {
                                                        this.b = r3;
                                                        this.c = closeable5;
                                                        this.d = null;
                                                        this.i = 11;
                                                        if (tx1Var5.k((ja4) objA4, this) != objF) {
                                                            rr3Var2 = r3;
                                                            A2 = closeable5;
                                                            j03 j03Var3 = j03.a;
                                                            fu.a((Closeable) A2, (Throwable) null);
                                                            return j03.a;
                                                        }
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        A2 = closeable5;
                                                        try {
                                                            r3.b(th);
                                                            if (!(th instanceof la4)) {
                                                                throw th;
                                                            }
                                                            if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                                                r3.a(th);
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
                                                }
                                            }
                                        }
                                    } else {
                                        n01 n01Var2 = new n01((String) null, 3);
                                        this.b = A2;
                                        this.c = A2;
                                        this.i = 12;
                                        if (tx1Var6.k(n01Var2, this) != objF) {
                                            rr3Var2 = A2;
                                            A2 = A2;
                                            j03 j03Var32 = j03.a;
                                            fu.a((Closeable) A2, (Throwable) null);
                                            return j03.a;
                                        }
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    r3 = A2;
                                    r3.b(th);
                                    if (!(th instanceof la4)) {
                                    }
                                }
                            }
                            return objF;
                        case 1:
                            int i6 = this.a;
                            String str3 = (String) this.g;
                            Closeable closeable7 = this.f;
                            rr3 rr3Var10 = this.e;
                            tx1 tx1Var8 = (tx1) this.d;
                            c22 c22Var5 = (c22) this.c;
                            jsonArray = (JsonArray) this.b;
                            n32.b(obj);
                            tx1Var2 = tx1Var8;
                            c22Var = c22Var5;
                            rr3Var5 = rr3Var10;
                            i = i6;
                            A = closeable7;
                            str2 = str3;
                            objA2 = obj;
                            ja4Var = (ja4) objA2;
                            if (ja4Var instanceof i01) {
                            }
                            int i52 = i;
                            closeable = A;
                            i2 = i52;
                            tx1 tx1Var72 = tx1Var2;
                            c22Var3 = c22Var;
                            tx1Var3 = tx1Var72;
                            ja4Var.getClass();
                            g44Var = (defpackage.g44) ((q01) ja4Var).b;
                            perAdNativeJavscriptEngineJsContext = new PerAdNativeJavscriptEngineJsContext(g44Var.a(), str2);
                            xg3Var = c22Var3.r;
                            this.b = jsonArray;
                            this.c = c22Var3;
                            this.d = tx1Var3;
                            this.e = rr3Var5;
                            this.f = closeable;
                            this.g = g44Var;
                            this.h = perAdNativeJavscriptEngineJsContext;
                            this.a = i2;
                            this.i = 3;
                            if (xg3Var.a(perAdNativeJavscriptEngineJsContext, this) != objF) {
                            }
                            return objF;
                        case 2:
                            i2 = this.a;
                            ja4Var = (ja4) this.h;
                            str2 = (String) this.g;
                            closeable = this.f;
                            rr3 rr3Var11 = this.e;
                            tx1 tx1Var9 = (tx1) this.d;
                            c22 c22Var6 = (c22) this.c;
                            JsonArray jsonArray4 = (JsonArray) this.b;
                            try {
                                n32.b(obj);
                                rr3Var5 = rr3Var11;
                                tx1Var3 = tx1Var9;
                                c22Var3 = c22Var6;
                                jsonArray = jsonArray4;
                                ja4Var.getClass();
                                g44Var = (defpackage.g44) ((q01) ja4Var).b;
                                perAdNativeJavscriptEngineJsContext = new PerAdNativeJavscriptEngineJsContext(g44Var.a(), str2);
                                xg3Var = c22Var3.r;
                                this.b = jsonArray;
                                this.c = c22Var3;
                                this.d = tx1Var3;
                                this.e = rr3Var5;
                                this.f = closeable;
                                this.g = g44Var;
                                this.h = perAdNativeJavscriptEngineJsContext;
                                this.a = i2;
                                this.i = 3;
                                if (xg3Var.a(perAdNativeJavscriptEngineJsContext, this) != objF) {
                                }
                                return objF;
                            } catch (Throwable th7) {
                                th = th7;
                                A = closeable;
                                rr3Var = rr3Var11;
                                rr3Var.b(th);
                                if (th instanceof la4) {
                                }
                            }
                            break;
                        case 3:
                            i2 = this.a;
                            perAdNativeJavscriptEngineJsContext2 = (PerAdNativeJavscriptEngineJsContext) this.h;
                            g44Var = (defpackage.g44) this.g;
                            closeable2 = this.f;
                            rr3Var6 = this.e;
                            tx1Var3 = (tx1) this.d;
                            c22Var3 = (c22) this.c;
                            jsonArray = (JsonArray) this.b;
                            n32.b(obj);
                            defpackage.g44 g44Var32 = g44Var;
                            tx1Var4 = tx1Var3;
                            JsonObject jsonObjectA22 = ds1.a(jsonArray, i2);
                            this.b = tx1Var4;
                            this.c = rr3Var6;
                            this.d = closeable2;
                            this.e = null;
                            this.f = null;
                            this.g = null;
                            this.h = null;
                            this.i = 4;
                            objA3 = c22Var3.a(jsonObjectA22, g44Var32, perAdNativeJavscriptEngineJsContext2, (r10) this);
                            if (objA3 != objF) {
                            }
                            return objF;
                        case 4:
                            A = (Closeable) this.d;
                            rr3Var = (rr3) this.c;
                            tx1Var4 = (tx1) this.b;
                            try {
                                n32.b(obj);
                                closeable2 = A;
                                objA3 = obj;
                                this.b = rr3Var;
                                this.c = closeable2;
                                this.d = null;
                                this.i = 5;
                                if (tx1Var4.k((ja4) objA3, this) != objF) {
                                }
                                return objF;
                            } catch (Throwable th8) {
                                th = th8;
                                rr3Var.b(th);
                                if (th instanceof la4) {
                                }
                            }
                            break;
                        case 5:
                            closeable3 = (Closeable) this.c;
                            rr3Var7 = (rr3) this.b;
                            A = closeable3;
                            rr3Var4 = rr3Var7;
                            try {
                                n32.b(obj);
                                A = A;
                                j03 j03Var22 = j03.a;
                                fu.a((Closeable) A, (Throwable) null);
                                return j03.a;
                            } catch (Throwable th9) {
                                th = th9;
                                rr3Var = rr3Var4;
                                rr3Var.b(th);
                                if (th instanceof la4) {
                                }
                            }
                            break;
                        case 6:
                            closeable3 = (Closeable) this.c;
                            rr3Var7 = (rr3) this.b;
                            A = closeable3;
                            rr3Var4 = rr3Var7;
                            n32.b(obj);
                            A = A;
                            j03 j03Var222 = j03.a;
                            fu.a((Closeable) A, (Throwable) null);
                            return j03.a;
                        case 7:
                            int i7 = this.a;
                            String str4 = (String) this.g;
                            Closeable closeable8 = this.f;
                            rr3 rr3Var12 = this.e;
                            tx1 tx1Var10 = (tx1) this.d;
                            c22 c22Var7 = (c22) this.c;
                            jsonArray2 = (JsonArray) this.b;
                            try {
                                n32.b(obj);
                                i = i7;
                                closeable4 = closeable8;
                                str = str4;
                                rr3Var3 = rr3Var12;
                                c22Var2 = c22Var7;
                                tx1Var = tx1Var10;
                                objA = obj;
                                ja4Var2 = (ja4) objA;
                                if (ja4Var2 instanceof i01) {
                                }
                                jsonArray3 = jsonArray2;
                                c22Var4 = c22Var2;
                                closeable5 = closeable4;
                                i3 = i;
                                rr3Var8 = rr3Var3;
                                ja4Var3 = ja4Var2;
                                ja4Var3.getClass();
                                defpackage.g44 g44Var42 = (defpackage.g44) ((q01) ja4Var3).b;
                                perAdNativeJavscriptEngineJsContext3 = new PerAdNativeJavscriptEngineJsContext(g44Var42.a(), str);
                                xg3Var2 = c22Var4.r;
                                this.b = jsonArray3;
                                this.c = c22Var4;
                                this.d = tx1Var;
                                this.e = rr3Var8;
                                this.f = closeable5;
                                this.g = g44Var42;
                                this.h = perAdNativeJavscriptEngineJsContext3;
                                this.a = i3;
                                this.i = 9;
                                if (xg3Var2.a(perAdNativeJavscriptEngineJsContext3, this) != objF) {
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                A2 = closeable8;
                                r3 = rr3Var12;
                                r3.b(th);
                                if (!(th instanceof la4)) {
                                }
                            }
                            break;
                        case 8:
                            i3 = this.a;
                            ja4Var3 = (ja4) this.h;
                            str = (String) this.g;
                            closeable5 = this.f;
                            rr3Var8 = this.e;
                            tx1Var = (tx1) this.d;
                            c22Var4 = (c22) this.c;
                            jsonArray3 = (JsonArray) this.b;
                            n32.b(obj);
                            ja4Var3.getClass();
                            defpackage.g44 g44Var422 = (defpackage.g44) ((q01) ja4Var3).b;
                            perAdNativeJavscriptEngineJsContext3 = new PerAdNativeJavscriptEngineJsContext(g44Var422.a(), str);
                            xg3Var2 = c22Var4.r;
                            this.b = jsonArray3;
                            this.c = c22Var4;
                            this.d = tx1Var;
                            this.e = rr3Var8;
                            this.f = closeable5;
                            this.g = g44Var422;
                            this.h = perAdNativeJavscriptEngineJsContext3;
                            this.a = i3;
                            this.i = 9;
                            if (xg3Var2.a(perAdNativeJavscriptEngineJsContext3, this) != objF) {
                            }
                            break;
                        case 9:
                            i3 = this.a;
                            perAdNativeJavscriptEngineJsContext4 = (PerAdNativeJavscriptEngineJsContext) this.h;
                            defpackage.g44 g44Var5 = (defpackage.g44) this.g;
                            closeable5 = this.f;
                            rr3Var8 = this.e;
                            tx1Var = (tx1) this.d;
                            c22Var4 = (c22) this.c;
                            jsonArray3 = (JsonArray) this.b;
                            n32.b(obj);
                            g44Var2 = g44Var5;
                            tx1Var5 = tx1Var;
                            JsonObject jsonObjectA42 = ds1.a(jsonArray3, i3);
                            this.b = tx1Var5;
                            this.c = rr3Var8;
                            this.d = closeable5;
                            this.e = null;
                            this.f = null;
                            this.g = null;
                            this.h = null;
                            this.i = 10;
                            objA4 = c22Var4.a(jsonObjectA42, g44Var2, perAdNativeJavscriptEngineJsContext4, (r10) this);
                            if (objA4 != objF) {
                            }
                            return objF;
                        case 10:
                            Closeable closeable9 = (Closeable) this.d;
                            rr3 rr3Var13 = (rr3) this.c;
                            tx1Var5 = (tx1) this.b;
                            n32.b(obj);
                            closeable5 = closeable9;
                            objA4 = obj;
                            r3 = rr3Var13;
                            this.b = r3;
                            this.c = closeable5;
                            this.d = null;
                            this.i = 11;
                            if (tx1Var5.k((ja4) objA4, this) != objF) {
                            }
                            return objF;
                        case 11:
                            closeable6 = (Closeable) this.c;
                            rr3Var9 = (rr3) this.b;
                            A2 = closeable6;
                            rr3Var2 = rr3Var9;
                            try {
                                n32.b(obj);
                                A2 = A2;
                                j03 j03Var322 = j03.a;
                                fu.a((Closeable) A2, (Throwable) null);
                                return j03.a;
                            } catch (Throwable th11) {
                                th = th11;
                                r3 = rr3Var2;
                                r3.b(th);
                                if (!(th instanceof la4)) {
                                }
                            }
                            break;
                        case 12:
                            closeable6 = (Closeable) this.c;
                            rr3Var9 = (rr3) this.b;
                            A2 = closeable6;
                            rr3Var2 = rr3Var9;
                            n32.b(obj);
                            A2 = A2;
                            j03 j03Var3222 = j03.a;
                            fu.a((Closeable) A2, (Throwable) null);
                            return j03.a;
                        default:
                            t72.a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                    }
                } catch (Throwable th12) {
                    th = th12;
                }
            } catch (Throwable th13) {
                th = th13;
                A2 = closeable5;
                r3 = rr3Var8;
            }
        } catch (Throwable th14) {
            th = th14;
            A = closeable2;
            rr3Var = rr3Var6;
        }
    }
}
