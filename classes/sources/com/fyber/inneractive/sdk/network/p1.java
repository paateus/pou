package com.fyber.inneractive.sdk.network;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.fyber.inneractive.sdk.util.IAlog;
import com.google.android.gms.ads.RequestConfiguration;
import java.io.FilterInputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class p1 extends i implements h {
    public final am1 a = new am1().B().c();

    public static HashMap b(h32 h32Var) {
        HashMap map = new HashMap();
        if (h32Var != null) {
            pu0 pu0VarL = h32Var.l();
            for (int i = 0; i < pu0VarL.size(); i++) {
                String strD = pu0VarL.d(i);
                map.put(strD, Collections.singletonList(pu0VarL.a(strD)));
            }
        }
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00cb A[Catch: all -> 0x0161, Exception -> 0x0164, TRY_ENTER, TRY_LEAVE, TryCatch #5 {Exception -> 0x0164, all -> 0x0161, blocks: (B:16:0x00a4, B:18:0x00b0, B:37:0x00e0, B:39:0x00ea, B:51:0x012e, B:29:0x00cb), top: B:78:0x00a4 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e0 A[Catch: all -> 0x0161, Exception -> 0x0164, TRY_ENTER, TryCatch #5 {Exception -> 0x0164, all -> 0x0161, blocks: (B:16:0x00a4, B:18:0x00b0, B:37:0x00e0, B:39:0x00ea, B:51:0x012e, B:29:0x00cb), top: B:78:0x00a4 }] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair a(String str, t0 t0Var, ArrayList arrayList, String str2, String str3) throws Exception {
        Throwable th;
        Exception exc;
        t0 t0Var2;
        l1 l1VarP = t0Var.p();
        a aVar = new a();
        ?? it = "gzip";
        a(aVar, "Accept-Encoding", "gzip");
        a(aVar, "User-Agent", str2);
        a(aVar, "If-Modified-Since", str3);
        Map mapL = t0Var.l();
        if (mapL != null) {
            it = mapL.keySet().iterator();
            while (it.hasNext()) {
                String str4 = (String) it.next();
                a(aVar, str4, (String) mapL.get(str4));
            }
        }
        aVar.p(str);
        if (t0Var.m() == m0.POST || t0Var.m() == m0.PUT) {
            byte[] bArrF = t0Var.f();
            if (bArrF == null) {
                throw new Exception("Could not create ok http request. post payload is null");
            }
            aVar.i(u22.create(bArrF, nd1.f(t0Var.n())));
        }
        t22 t22VarB = aVar.b();
        boolean z = !(t0Var instanceof h1);
        a aVarJ = this.a.B().i(z).j(z);
        long j = l1VarP.a;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        am1 am1VarC = aVarJ.f(j, timeUnit).P(l1VarP.b, timeUnit).c();
        t0Var.c(System.currentTimeMillis());
        IAlog.a("OkHttpExecutorImpl: start connection timestamp: %s", t0Var.g);
        try {
            try {
                h32 h32VarK = am1VarC.a(t22VarB).k();
                try {
                    if (t0Var instanceof h1) {
                        if (h32VarK.e() > 300) {
                            try {
                                if (h32VarK.e() >= 304) {
                                    if (h32VarK.e() == 307 || h32VarK.e() == 308) {
                                        String strJ = h32VarK.j("Location", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                                        if (strJ != null) {
                                            if (!strJ.startsWith("http") && !strJ.contains("://") && arrayList.size() > 0) {
                                                Uri uri = Uri.parse((String) arrayList.get(arrayList.size() - 1));
                                                strJ = String.format(strJ.startsWith("/") ? "%s://%s%s" : "%s://%s/%s", uri.getScheme(), uri.getHost(), strJ);
                                            }
                                            String str5 = strJ;
                                            arrayList.add(str5);
                                            if (arrayList.size() > 5) {
                                                throw new b("Url chain too big for us");
                                            }
                                            Pair pairA = a(str5, t0Var, arrayList, str2, str3);
                                            t0Var.a(System.currentTimeMillis());
                                            IAlog.a("OkHttpExecutorImpl: end connection timestamp: %s", t0Var.g);
                                            return pairA;
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                exc = e;
                                throw new b(exc);
                            } catch (Throwable th2) {
                                th = th2;
                                t0Var2 = t0Var;
                                t0Var2.a(System.currentTimeMillis());
                                IAlog.a("OkHttpExecutorImpl: end connection timestamp: %s", t0Var2.g);
                                throw th;
                            }
                        }
                    }
                    Pair pair = new Pair(arrayList, h32VarK);
                    t0Var.a(System.currentTimeMillis());
                    IAlog.a("OkHttpExecutorImpl: end connection timestamp: %s", t0Var.g);
                    return pair;
                } catch (Exception e2) {
                    e = e2;
                    exc = e;
                    throw new b(exc);
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
                t0Var2 = it;
                t0Var2.a(System.currentTimeMillis());
                IAlog.a("OkHttpExecutorImpl: end connection timestamp: %s", t0Var2.g);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
        } catch (Throwable th4) {
            th = th4;
            it = t0Var;
            th = th;
            t0Var2 = it;
            t0Var2.a(System.currentTimeMillis());
            IAlog.a("OkHttpExecutorImpl: end connection timestamp: %s", t0Var2.g);
            throw th;
        }
    }

    @Override // com.fyber.inneractive.sdk.network.h
    public final l a(t0 t0Var, String str, String str2) throws Exception {
        IAlog.a("%s okhttp network stack is in use", "OkHttpExecutorImpl");
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(t0Var.r());
            Pair pairA = a(t0Var.r(), t0Var, arrayList, str, str2);
            Object obj = pairA.second;
            String strN = obj != null ? ((h32) obj).n() : RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            FilterInputStream filterInputStreamA = a((h32) pairA.second);
            Object obj2 = pairA.second;
            int iE = obj2 == null ? -1 : ((h32) obj2).e();
            HashMap mapB = b((h32) pairA.second);
            h32 h32Var = (h32) pairA.second;
            o1 o1Var = new o1(i.a(filterInputStreamA, iE, strN, mapB, h32Var != null ? h32Var.l().a("Last-Modified") : null), (h32) pairA.second);
            Iterator it = ((List) pairA.first).iterator();
            while (it.hasNext()) {
                o1Var.f.add((String) it.next());
            }
            return o1Var;
        } catch (b e) {
            IAlog.b("%s cannot connect exception: %s", "OkHttpExecutorImpl", e.getMessage());
            throw e;
        } catch (Exception e2) {
            IAlog.b("%s exception: %s", "OkHttpExecutorImpl", e2.getMessage());
            throw e2;
        }
    }

    public static FilterInputStream a(h32 h32Var) {
        if (h32Var == null) {
            return null;
        }
        try {
            if (h32Var.a() == null) {
                return null;
            }
            return i.a(h32Var.a().byteStream(), TextUtils.equals("gzip", h32Var.l().a("content-encoding")));
        } catch (Exception unused) {
            return null;
        }
    }

    public static void a(a aVar, String str, String str2) {
        IAlog.d("%s %s : %s", "REQUEST_HEADER", str, str2);
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        aVar.a(str, str2);
    }
}
