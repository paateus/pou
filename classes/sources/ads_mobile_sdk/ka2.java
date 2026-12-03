package ads_mobile_sdk;

import android.os.SystemClock;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import defpackage.bn3;
import defpackage.cn1;
import defpackage.d94;
import defpackage.hc4;
import defpackage.ja4;
import defpackage.la4;
import defpackage.vg4;
import defpackage.xm3;
import defpackage.z94;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CancellationException;
import java.util.zip.GZIPOutputStream;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ka2 {
    public final defpackage.au3 a;
    public final g30 b;
    public final defpackage.dm3 c;
    public final vg4 d;
    public final ex0 e;
    public final d94 f;
    public final Gson g;
    public final xm3 h;
    public final Optional i;
    public final z94 j;

    public ka2(defpackage.au3 au3Var, g30 g30Var, defpackage.dm3 dm3Var, vg4 vg4Var, ex0 ex0Var, d94 d94Var, Gson gson, xm3 xm3Var, Optional optional, z94 z94Var) {
        au3Var.getClass();
        g30Var.getClass();
        dm3Var.getClass();
        vg4Var.getClass();
        ex0Var.getClass();
        d94Var.getClass();
        gson.getClass();
        xm3Var.getClass();
        optional.getClass();
        z94Var.getClass();
        this.a = au3Var;
        this.b = g30Var;
        this.c = dm3Var;
        this.d = vg4Var;
        this.e = ex0Var;
        this.f = d94Var;
        this.g = gson;
        this.h = xm3Var;
        this.i = optional;
        this.j = z94Var;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0262 A[Catch: all -> 0x023c, TRY_LEAVE, TryCatch #11 {all -> 0x023c, blocks: (B:86:0x0229, B:88:0x0230, B:90:0x0234, B:92:0x0238, B:95:0x023f, B:97:0x0243, B:99:0x0247, B:101:0x024b, B:102:0x024c, B:103:0x0251, B:104:0x0252, B:105:0x0259, B:106:0x025a, B:107:0x0261, B:108:0x0262), top: B:164:0x0229 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0290 A[Catch: all -> 0x029c, TryCatch #10 {all -> 0x029c, blocks: (B:121:0x0289, B:123:0x0290, B:125:0x0294, B:127:0x0298, B:130:0x029f, B:132:0x02a3, B:134:0x02a7, B:136:0x02ab, B:137:0x02ac, B:138:0x02b1, B:139:0x02b2, B:140:0x02b9, B:141:0x02ba, B:142:0x02c1, B:143:0x02c2), top: B:163:0x0289 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02c2 A[Catch: all -> 0x029c, TRY_LEAVE, TryCatch #10 {all -> 0x029c, blocks: (B:121:0x0289, B:123:0x0290, B:125:0x0294, B:127:0x0298, B:130:0x029f, B:132:0x02a3, B:134:0x02a7, B:136:0x02ab, B:137:0x02ac, B:138:0x02b1, B:139:0x02b2, B:140:0x02b9, B:141:0x02ba, B:142:0x02c1, B:143:0x02c2), top: B:163:0x0289 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a9 A[Catch: all -> 0x00b2, TRY_LEAVE, TryCatch #1 {all -> 0x00b2, blocks: (B:29:0x00a3, B:31:0x00a9, B:36:0x00b5), top: B:148:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b5 A[Catch: all -> 0x00b2, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x00b2, blocks: (B:29:0x00a3, B:31:0x00a9, B:36:0x00b5), top: B:148:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01c2 A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #2 {all -> 0x0042, blocks: (B:13:0x003d, B:60:0x01bc, B:62:0x01c2), top: B:149:0x003d }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0230 A[Catch: all -> 0x023c, TryCatch #11 {all -> 0x023c, blocks: (B:86:0x0229, B:88:0x0230, B:90:0x0234, B:92:0x0238, B:95:0x023f, B:97:0x0243, B:99:0x0247, B:101:0x024b, B:102:0x024c, B:103:0x0251, B:104:0x0252, B:105:0x0259, B:106:0x025a, B:107:0x0261, B:108:0x0262), top: B:164:0x0229 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(ka2 ka2Var, Signals signals, zt ztVar, r10 r10Var) {
        ia2 ia2Var;
        long jT;
        rr3 rr3VarA;
        rr3 rr3Var;
        Signals signals2;
        ka2 ka2Var2;
        rr3 rr3Var2;
        ja4 ja4Var;
        h81 h81Var;
        String strA;
        rr3 rr3VarA2;
        rr3 rr3Var3;
        rr3 rr3Var4;
        ka2 ka2Var3;
        ja4 ja4Var2;
        Object j01Var;
        zt ztVar2 = ztVar;
        if (r10Var instanceof ia2) {
            ia2Var = (ia2) r10Var;
            int i = ia2Var.i;
            if ((i & Integer.MIN_VALUE) != 0) {
                ia2Var.i = i - Integer.MIN_VALUE;
            } else {
                ia2Var = new ia2(ka2Var, r10Var);
            }
        }
        Object objA = ia2Var.g;
        Object objF = xz0.f();
        int i2 = ia2Var.i;
        if (i2 == 0) {
            n32.b(objA);
            a aVar = s80.b;
            ka2Var.f.getClass();
            jT = u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d);
            rr3VarA = hs3.a(s11.CUI_NAME_ADREQUEST_REQUEST, tv.l(), true);
            try {
                ia2Var.a = ka2Var;
                ia2Var.b = signals;
                ia2Var.c = ztVar2;
                ia2Var.d = rr3VarA;
                ia2Var.e = rr3VarA;
                ia2Var.f = jT;
                ia2Var.i = 1;
                Object objA2 = ka2Var.a(ztVar2, ia2Var);
                if (objA2 != objF) {
                    signals2 = signals;
                    objA = objA2;
                    ka2Var2 = ka2Var;
                    rr3Var2 = rr3VarA;
                    ja4Var = (ja4) objA;
                    if (!(ja4Var instanceof i01)) {
                    }
                }
                return objF;
            } catch (Throwable th) {
                th = th;
                rr3Var = rr3VarA;
                rr3Var.b(th);
                if (th instanceof la4) {
                }
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                rr3VarA2 = ia2Var.d;
                rr3Var4 = (rr3) ia2Var.c;
                h81Var = (h81) ia2Var.b;
                ka2Var3 = ia2Var.a;
                try {
                    n32.b(objA);
                    ja4Var2 = (ja4) objA;
                    if (ja4Var2 instanceof i01) {
                        xs3.a((i01) ja4Var2, false);
                    }
                    fu.a(rr3VarA2, (Throwable) null);
                    if (!(ja4Var2 instanceof i01)) {
                        i01 i01Var = (i01) ja4Var2;
                        xs3.a(i01Var, false);
                        return i01Var;
                    }
                    ja4Var2.getClass();
                    JsonObject jsonObject = (JsonObject) ((q01) ja4Var2).b;
                    o50 o50Var = h81Var.e;
                    ex0 ex0Var = ka2Var3.e;
                    jsonObject.getClass();
                    try {
                        j01Var = new q01(new zb3(ex0Var, jsonObject, o50Var).invoke());
                    } catch (Exception e) {
                        j01Var = new j01(e, null, null, 6);
                    }
                    if (j01Var instanceof i01) {
                        return (i01) j01Var;
                    }
                    ac3 ac3Var = (ac3) ((q01) j01Var).b;
                    Boolean bool = (Boolean) cn1.b(ka2Var3.i);
                    if (bool != null && bool.booleanValue()) {
                        ac3Var.d = jsonObject;
                    }
                    return new q01(ac3Var);
                } catch (Throwable th2) {
                    th = th2;
                    rr3Var3 = rr3VarA2;
                    rr3VarA2 = rr3Var4;
                    try {
                        rr3VarA2.b(th);
                        if (!(th instanceof la4)) {
                            throw th;
                        }
                        if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                            rr3VarA2.a(th);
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
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            fu.a(rr3Var3, th3);
                            throw th4;
                        }
                    }
                }
            }
            long j = ia2Var.f;
            rr3VarA = ia2Var.e;
            rr3Var = ia2Var.d;
            zt ztVar3 = (zt) ia2Var.c;
            signals2 = (Signals) ia2Var.b;
            ka2Var2 = ia2Var.a;
            try {
                n32.b(objA);
                rr3Var2 = rr3Var;
                ztVar2 = ztVar3;
                jT = j;
                try {
                    ja4Var = (ja4) objA;
                    if (!(ja4Var instanceof i01)) {
                        i01 i01Var2 = (i01) ja4Var;
                        xs3.a(i01Var2, false);
                        fu.a(rr3VarA, (Throwable) null);
                        return i01Var2;
                    }
                    ja4Var.getClass();
                    h81Var = (h81) ((q01) ja4Var).b;
                    fu.a(rr3VarA, (Throwable) null);
                    a aVar2 = s80.b;
                    ka2Var2.f.getClass();
                    long jN = s80.N(u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d), jT);
                    p53 p53Var = h81Var.d;
                    if (p53Var == null && h81Var.e == null) {
                        return new m01("HTTP response body is null", kk1.a);
                    }
                    if (p53Var != null) {
                        try {
                            strA = p53.a(p53Var);
                        } catch (InterruptedException e2) {
                            Thread.currentThread().interrupt();
                            CancellationException cancellationException = new CancellationException("Thread interrupted while processing HTTP response body.");
                            cancellationException.initCause(e2);
                            throw cancellationException;
                        } catch (Exception e3) {
                            return new j01(e3, kk1.e, null, 4);
                        }
                    } else {
                        strA = "<html><body></body></html>";
                    }
                    JsonObject jsonObject2 = new JsonObject();
                    JsonObject jsonObject3 = new JsonObject();
                    JsonObject jsonObject4 = new JsonObject();
                    jsonObject3.B("ad_request_url", ztVar2.e);
                    jsonObject3.B("ad_request_post_body", ztVar2.c);
                    jsonObject3.B("base_url", ztVar2.b);
                    jsonObject3.x("signals", ka2Var2.g.toJsonTree(signals2).i());
                    jsonObject4.B("body", strA);
                    jsonObject4.z("response_code", Integer.valueOf(h81Var.a));
                    jsonObject4.z("latency", Long.valueOf(s80.y(jN)));
                    JsonObject jsonObject5 = new JsonObject();
                    for (Map.Entry entry : h81Var.c.entrySet()) {
                        String str = (String) entry.getKey();
                        String str2 = (String) entry.getValue();
                        JsonArray jsonArrayE = ds1.e(jsonObject5, str);
                        if (jsonArrayE == null) {
                            jsonArrayE = new JsonArray();
                        }
                        jsonArrayE.y(str2);
                        jsonObject5.x(str, jsonArrayE);
                    }
                    jsonObject4.x("headers", jsonObject5);
                    jsonObject2.x("request", jsonObject3);
                    jsonObject2.x("response", jsonObject4);
                    rr3VarA2 = hs3.a(s11.CUI_NAME_ADREQUEST_NORMALIZE_RESPONSE, tv.l(), true);
                    try {
                        bn3 bn3Var = ka2Var2.a;
                        ia2Var.a = ka2Var2;
                        ia2Var.b = h81Var;
                        ia2Var.c = rr3VarA2;
                        ia2Var.d = rr3VarA2;
                        ia2Var.e = null;
                        ia2Var.i = 2;
                        bn3Var.getClass();
                        String string = jsonObject2.toString();
                        string.getClass();
                        objA = ((rp0) bn3Var).a("google.afma.response.normalize", string, (r10) ia2Var);
                        if (objA != objF) {
                            rr3Var4 = rr3VarA2;
                            ka2Var3 = ka2Var2;
                            ja4Var2 = (ja4) objA;
                            if (ja4Var2 instanceof i01) {
                            }
                            fu.a(rr3VarA2, (Throwable) null);
                            if (!(ja4Var2 instanceof i01)) {
                            }
                        }
                        return objF;
                    } catch (Throwable th5) {
                        th = th5;
                        rr3Var3 = rr3VarA2;
                        rr3VarA2.b(th);
                        if (!(th instanceof la4)) {
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                    rr3Var = rr3Var2;
                    try {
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
                    } catch (Throwable th7) {
                        try {
                            throw th7;
                        } catch (Throwable th8) {
                            fu.a(rr3VarA, th7);
                            throw th8;
                        }
                    }
                }
            } catch (Throwable th9) {
                th = th9;
                rr3Var.b(th);
                if (th instanceof la4) {
                }
            }
        }
    }

    public final Object a(Signals signals, zt ztVar, xa2 xa2Var) {
        return a(this, signals, ztVar, xa2Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0070, code lost:
    
        if (r12 == r7) goto L80;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(zt ztVar, r10 r10Var) {
        ja2 ja2Var;
        String str;
        Object objA;
        zt ztVar2;
        String str2;
        ka2 ka2Var;
        e81 e81Var;
        String str3;
        e81 e81Var2;
        String str4;
        boolean zBooleanValue;
        String str5;
        String str6;
        byte[] byteArray;
        if (r10Var instanceof ja2) {
            ja2Var = (ja2) r10Var;
            int i = ja2Var.i;
            if ((i & Integer.MIN_VALUE) != 0) {
                ja2Var.i = i - Integer.MIN_VALUE;
            } else {
                ja2Var = new ja2(this, r10Var);
            }
        }
        ja2 ja2Var2 = ja2Var;
        Object objL = ja2Var2.g;
        Object objF = xz0.f();
        int i2 = ja2Var2.i;
        if (i2 == 0) {
            n32.b(objL);
            if (ztVar.d) {
                g30 g30Var = this.b;
                ja2Var2.a = this;
                ja2Var2.b = ztVar;
                ja2Var2.i = 1;
                g30Var.getClass();
                objL = g30.l(g30Var, ja2Var2);
            } else {
                str = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                e81 e81Var3 = new e81();
                e81Var3.b(ztVar.e);
                vg4 vg4Var = this.d;
                ja2Var2.a = this;
                ja2Var2.b = ztVar;
                ja2Var2.c = str;
                ja2Var2.d = e81Var3;
                ja2Var2.e = "User-Agent";
                ja2Var2.f = e81Var3;
                ja2Var2.i = 2;
                objA = vg4Var.a(ja2Var2);
                if (objA != objF) {
                    ztVar2 = ztVar;
                    str2 = "User-Agent";
                    ka2Var = this;
                    e81Var = e81Var3;
                    str3 = str;
                    objL = objA;
                    e81Var2 = e81Var;
                    e81Var.a(str2, (String) objL);
                    if (str3 != null) {
                        e81Var2.a("Cookie", str3);
                    }
                    str4 = ztVar2.c;
                    if (str4 != null) {
                        str5 = ztVar2.i;
                        if (str5 == null) {
                            str6 = "text/plain";
                            if (!ztVar2.h) {
                            }
                        }
                    }
                    e81Var2.f = ka2Var.h;
                    f81 f81VarA = e81Var2.a();
                    ex0 ex0Var = ka2Var.e;
                    ex0Var.getClass();
                    zBooleanValue = ((Boolean) ex0Var.a("gads:ad_request_http_client_enabled", Boolean.TRUE, yr.b)).booleanValue();
                    defpackage.dm3 dm3Var = ka2Var.c;
                    if (!zBooleanValue) {
                    }
                }
                return objF;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        n32.b(objL);
                        return objL;
                    }
                    if (i2 == 4) {
                        n32.b(objL);
                        return objL;
                    }
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                e81Var = ja2Var2.f;
                str2 = ja2Var2.e;
                e81 e81Var4 = ja2Var2.d;
                String str7 = ja2Var2.c;
                ztVar2 = ja2Var2.b;
                ka2Var = ja2Var2.a;
                n32.b(objL);
                e81Var2 = e81Var4;
                str3 = str7;
                e81Var.a(str2, (String) objL);
                if (str3 != null && str3.length() != 0) {
                    e81Var2.a("Cookie", str3);
                }
                str4 = ztVar2.c;
                if (str4 != null && str4.length() != 0) {
                    str5 = ztVar2.i;
                    if (str5 == null && str5.length() != 0) {
                        str6 = ztVar2.i;
                    } else {
                        str6 = "text/plain";
                    }
                    if (!ztVar2.h) {
                        byte[] bytes = str4.getBytes(defpackage.zs.b);
                        bytes.getClass();
                        ka2Var.getClass();
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                            try {
                                gZIPOutputStream.write(bytes);
                                gZIPOutputStream.finish();
                                j03 j03Var = j03.a;
                                fu.a(gZIPOutputStream, (Throwable) null);
                                byteArray = byteArrayOutputStream.toByteArray();
                            } finally {
                            }
                        } catch (IOException e) {
                            ((as3) ka2Var.j).a("gzip compression failed, sending uncompressed.", (Throwable) e);
                            byteArray = null;
                        }
                        if (byteArray != null) {
                            e81Var2.a("Content-Encoding", "gzip");
                            e81Var2.b(str6, byteArray);
                        } else {
                            byte[] bytes2 = str4.getBytes(defpackage.zs.b);
                            bytes2.getClass();
                            e81Var2.b(str6, bytes2);
                        }
                    } else {
                        byte[] bytes3 = str4.getBytes(defpackage.zs.b);
                        bytes3.getClass();
                        e81Var2.b(str6, bytes3);
                    }
                }
                e81Var2.f = ka2Var.h;
                f81 f81VarA2 = e81Var2.a();
                ex0 ex0Var2 = ka2Var.e;
                ex0Var2.getClass();
                zBooleanValue = ((Boolean) ex0Var2.a("gads:ad_request_http_client_enabled", Boolean.TRUE, yr.b)).booleanValue();
                defpackage.dm3 dm3Var2 = ka2Var.c;
                if (!zBooleanValue) {
                    ex0 ex0Var3 = ka2Var.e;
                    ex0Var3.getClass();
                    a aVar = s80.b;
                    s80 s80VarK = s80.k(((s80) ex0Var3.a("gads:http_ad_request:timeout_millis", hc4.a(60, defpackage.w80.e, "gads:http_ad_request:timeout_millis", "key"), yr.j)).W());
                    ja2Var2.a = null;
                    ja2Var2.b = null;
                    ja2Var2.c = null;
                    ja2Var2.d = null;
                    ja2Var2.e = null;
                    ja2Var2.f = null;
                    ja2Var2.i = 3;
                    Object objA2 = dm3Var2.a(f81VarA2, s80VarK, ja2Var2);
                    if (objA2 != objF) {
                        return objA2;
                    }
                } else {
                    ex0 ex0Var4 = ka2Var.e;
                    ex0Var4.getClass();
                    a aVar2 = s80.b;
                    s80 s80VarK2 = s80.k(((s80) ex0Var4.a("gads:http_ad_request:timeout_millis", hc4.a(60, defpackage.w80.e, "gads:http_ad_request:timeout_millis", "key"), yr.j)).W());
                    ja2Var2.a = null;
                    ja2Var2.b = null;
                    ja2Var2.c = null;
                    ja2Var2.d = null;
                    ja2Var2.e = null;
                    ja2Var2.f = null;
                    ja2Var2.i = 4;
                    Object objB = defpackage.dm3.b(dm3Var2, f81VarA2, s80VarK2, false, ja2Var2, 28);
                    if (objB != objF) {
                        return objB;
                    }
                }
                return objF;
            }
            ztVar = ja2Var2.b;
            this = ja2Var2.a;
            n32.b(objL);
        }
        str = (String) objL;
        e81 e81Var32 = new e81();
        e81Var32.b(ztVar.e);
        vg4 vg4Var2 = this.d;
        ja2Var2.a = this;
        ja2Var2.b = ztVar;
        ja2Var2.c = str;
        ja2Var2.d = e81Var32;
        ja2Var2.e = "User-Agent";
        ja2Var2.f = e81Var32;
        ja2Var2.i = 2;
        objA = vg4Var2.a(ja2Var2);
        if (objA != objF) {
        }
        return objF;
    }
}
