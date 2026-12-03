package ads_mobile_sdk;

import android.os.Bundle;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.common.AdSourceResponseInfo;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.common.MediationAdError;
import com.google.android.libraries.ads.mobile.sdk.common.ResponseInfo;
import com.google.android.libraries.ads.mobile.sdk.signal.SignalRequest;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import defpackage.bd3;
import defpackage.cn1;
import defpackage.d94;
import defpackage.ng1;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class md1 implements defpackage.hp3, defpackage.bx3 {
    public final if1 a;
    public final j53 b;
    public final Optional c;
    public final String d;
    public final boolean e;
    public final d94 f;
    public final Gson g;
    public final ex0 h;
    public final Optional i;
    public String j;
    public final ng1 k;
    public ed1 l;
    public boolean m;
    public boolean n;
    public JsonObject o;
    public String p;
    public String q;
    public String r;
    public JsonObject s;
    public JsonObject t;
    public i01 u;
    public ResponseInfo v;
    public long w;
    public volatile boolean x;

    public md1(if1 if1Var, j53 j53Var, Optional optional, String str, boolean z, d94 d94Var, Gson gson, ex0 ex0Var, Optional optional2) {
        if1Var.getClass();
        j53Var.getClass();
        optional.getClass();
        str.getClass();
        d94Var.getClass();
        gson.getClass();
        ex0Var.getClass();
        optional2.getClass();
        this.a = if1Var;
        this.b = j53Var;
        this.c = optional;
        this.d = str;
        this.e = z;
        this.f = d94Var;
        this.g = gson;
        this.h = ex0Var;
        this.i = optional2;
        this.k = tg1.b(false, 1, (Object) null);
        this.l = ed1.a;
        this.o = new JsonObject();
        this.p = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        this.q = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        this.r = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        this.s = new JsonObject();
        this.t = new JsonObject();
        this.w = s80.b.c();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object b(md1 md1Var, r10 r10Var) {
        jd1 jd1Var;
        md1 md1Var2;
        String str;
        if (r10Var instanceof jd1) {
            jd1Var = (jd1) r10Var;
            int i = jd1Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                jd1Var.e = i - Integer.MIN_VALUE;
            } else {
                jd1Var = new jd1(md1Var, r10Var);
            }
        }
        Object obj = jd1Var.c;
        Object objF = xz0.f();
        int i2 = jd1Var.e;
        if (i2 == 0) {
            n32.b(obj);
            BaseRequest baseRequest = (BaseRequest) cn1.b(md1Var.c);
            String strS = baseRequest != null ? baseRequest.s() : null;
            boolean z = false;
            boolean z2 = strS == null;
            SignalRequest signalRequest = (SignalRequest) cn1.b(md1Var.i);
            if (signalRequest == null) {
                Object objB = cn1.b(md1Var.c);
                signalRequest = objB instanceof SignalRequest ? (SignalRequest) objB : null;
            }
            boolean z3 = (signalRequest != null ? signalRequest.D() : null) == x11.SCAR_REQUEST_TYPE_GAM_S2S;
            if (md1Var.h.b() && z3) {
                z = true;
            }
            if (z2 && !z) {
                return j03.a;
            }
            if1 if1Var = md1Var.a;
            jd1Var.a = md1Var;
            jd1Var.b = strS;
            jd1Var.e = 1;
            Object objV = if1Var.v(jd1Var);
            if (objV == objF) {
                return objF;
            }
            md1Var2 = md1Var;
            str = strS;
            obj = objV;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = jd1Var.b;
            md1Var2 = jd1Var.a;
            n32.b(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            if (str == null) {
                str = "SERVER_TO_SERVER_AD_UNIT_" + md1Var2.b.name();
            }
            md1Var2.j = str;
            md1Var2.x = true;
        }
        return j03.a;
    }

    public final JsonObject a(ResponseInfo responseInfo) {
        JsonObject jsonObject;
        JsonNull jsonNull;
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.B("winningAdapterClassName", responseInfo.b());
        jsonObject2.z("responseSecsSinceEpoch", Long.valueOf(s80.A(this.w)));
        jsonObject2.B("responseId", responseInfo.c());
        jsonObject2.B("adRequestUrl", this.p);
        jsonObject2.B("postBody", this.r);
        jsonObject2.B("adResponseBody", this.q);
        jsonObject2.y("hasExceededMemoryLimit", Boolean.valueOf(this.m));
        jsonObject2.x("adResponseHeaders", this.t);
        jsonObject2.x("transactionExtras", this.s);
        jsonObject2.x("biddingData", this.o);
        JsonArray jsonArray = new JsonArray();
        for (AdSourceResponseInfo adSourceResponseInfo : responseInfo.a()) {
            JsonObject jsonObject3 = new JsonObject();
            jsonObject3.B("adapterClassName", adSourceResponseInfo.b());
            jsonObject3.z("latencyMillis", Long.valueOf(adSourceResponseInfo.g()));
            Bundle bundleC = adSourceResponseInfo.c();
            ds1 ds1Var = ds1.a;
            try {
                Gson gson = this.g;
                jsonObject = (JsonObject) gson.fromJson(gson.toJson(bundleC), JsonObject.class);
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
                jsonObject = new JsonObject();
            }
            jsonObject3.x("credentials", jsonObject);
            MediationAdError mediationAdErrorA = adSourceResponseInfo.a();
            if (mediationAdErrorA == null) {
                jsonNull = JsonNull.a;
            } else {
                JsonNull jsonObject4 = new JsonObject();
                jsonObject4.B("errorDomain", mediationAdErrorA.b());
                jsonObject4.z("errorCode", mediationAdErrorA.a());
                jsonObject4.B("errorDescription", mediationAdErrorA.c());
                jsonObject4.x("underlyingError", JsonNull.a);
                jsonNull = jsonObject4;
            }
            jsonObject3.x("error", jsonNull);
            jsonArray.x(jsonObject3);
        }
        jsonObject2.x("adNetworks", jsonArray);
        i01 i01Var = this.u;
        if (responseInfo.a().isEmpty() && i01Var != null) {
            JsonArray jsonArray2 = new JsonArray();
            JsonObject jsonObject5 = new JsonObject();
            jsonObject5.B("errorDomain", AdError.GOOGLE_MOBILE_ADS_DOMAIN);
            jsonObject5.B("errorCode", i01Var.a().d().name());
            jsonObject5.B("errorDescription", defpackage.sp3.a(i01Var));
            jsonObject5.x("underlyingError", JsonNull.a);
            jsonArray2.x(jsonObject5);
            jsonObject2.x("errors", jsonArray2);
        }
        return jsonObject2;
    }

    @Override // defpackage.hp3
    public final Object c(r10 r10Var) {
        return b(this, r10Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(r10 r10Var) {
        ld1 ld1Var;
        ng1 ng1Var;
        if (r10Var instanceof ld1) {
            ld1Var = (ld1) r10Var;
            int i = ld1Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ld1Var.e = i - Integer.MIN_VALUE;
            } else {
                ld1Var = new ld1(this, r10Var);
            }
        }
        Object obj = ld1Var.c;
        Object objF = xz0.f();
        int i2 = ld1Var.e;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = this.k;
            ld1Var.a = this;
            ld1Var.b = ng1Var;
            ld1Var.e = 1;
            if (ng1Var.c(null, ld1Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = ld1Var.b;
            md1 md1Var = ld1Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = md1Var;
        }
        try {
            JsonObject jsonObject = new JsonObject();
            jsonObject.B("state", this.l.name());
            String upperCase = this.b.a.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            jsonObject.B("format", upperCase);
            jsonObject.y("isOutOfContext", fn.a(this.e));
            if (this.e) {
                jsonObject.y("shown", fn.a(this.n));
            }
            ResponseInfo responseInfo = this.v;
            if (responseInfo != null) {
                jsonObject.x("responseInfo", this.a(responseInfo));
            }
            ng1Var.b(null);
            return jsonObject;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(r10 r10Var) {
        kd1 kd1Var;
        ng1 ng1Var;
        if (r10Var instanceof kd1) {
            kd1Var = (kd1) r10Var;
            int i = kd1Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                kd1Var.e = i - Integer.MIN_VALUE;
            } else {
                kd1Var = new kd1(this, r10Var);
            }
        }
        Object obj = kd1Var.c;
        Object objF = xz0.f();
        int i2 = kd1Var.e;
        boolean z = true;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = this.k;
            kd1Var.a = this;
            kd1Var.b = ng1Var;
            kd1Var.e = 1;
            if (ng1Var.c(null, kd1Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = kd1Var.b;
            md1 md1Var = kd1Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = md1Var;
        }
        try {
            if (this.l == ed1.a) {
                z = false;
            }
            return fn.a(z);
        } finally {
            ng1Var.b(null);
        }
    }

    @Override // defpackage.bx3
    public final Object a(i01 i01Var, ResponseInfo responseInfo, r10 r10Var) {
        return a(this, i01Var, responseInfo, r10Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b2, code lost:
    
        if (ads_mobile_sdk.if1.d(r7, r0) != r1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(md1 md1Var, i01 i01Var, ResponseInfo responseInfo, r10 r10Var) {
        gd1 gd1Var;
        ng1 ng1Var;
        if (r10Var instanceof gd1) {
            gd1Var = (gd1) r10Var;
            int i = gd1Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                gd1Var.g = i - Integer.MIN_VALUE;
            } else {
                gd1Var = new gd1(md1Var, r10Var);
            }
        }
        Object obj = gd1Var.e;
        Object objF = xz0.f();
        int i2 = gd1Var.g;
        try {
            if (i2 == 0) {
                n32.b(obj);
                if (!md1Var.x) {
                    return j03.a;
                }
                ng1Var = md1Var.k;
                gd1Var.a = md1Var;
                gd1Var.b = i01Var;
                gd1Var.c = responseInfo;
                gd1Var.d = ng1Var;
                gd1Var.g = 1;
                if (ng1Var.c(null, gd1Var) != objF) {
                }
                return objF;
            }
            if (i2 == 1) {
                ng1 ng1Var2 = gd1Var.d;
                responseInfo = gd1Var.c;
                i01Var = gd1Var.b;
                md1 md1Var2 = gd1Var.a;
                n32.b(obj);
                ng1Var = ng1Var2;
                md1Var = md1Var2;
            } else {
                if (i2 != 2) {
                    if (i2 == 3) {
                        n32.b(obj);
                        return j03.a;
                    }
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                md1Var = gd1Var.a;
                n32.b(obj);
                if1 if1Var = md1Var.a;
                gd1Var.a = null;
                gd1Var.g = 3;
                if1Var.getClass();
            }
            md1Var.l = ed1.c;
            md1Var.u = i01Var;
            md1Var.v = responseInfo;
            a aVar = s80.b;
            md1Var.f.getClass();
            md1Var.w = u80.t(System.currentTimeMillis(), defpackage.w80.d);
            j03 j03Var = j03.a;
            ng1Var.b(null);
            if1 if1Var2 = md1Var.a;
            String str = md1Var.j;
            if (str == null) {
                vz0.l("adUnitId");
                str = null;
            }
            gd1Var.a = md1Var;
            gd1Var.b = null;
            gd1Var.c = null;
            gd1Var.d = null;
            gd1Var.g = 2;
            if (if1Var2.a(str, md1Var, (r10) gd1Var) != objF) {
                if1 if1Var3 = md1Var.a;
                gd1Var.a = null;
                gd1Var.g = 3;
                if1Var3.getClass();
            }
            return objF;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    @Override // defpackage.bx3
    public final Object a(ec3 ec3Var, i2 i2Var, ResponseInfo responseInfo, r10 r10Var) {
        return a(this, responseInfo, r10Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00aa, code lost:
    
        if (ads_mobile_sdk.if1.d(r9, r0) != r1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(md1 md1Var, ResponseInfo responseInfo, r10 r10Var) {
        hd1 hd1Var;
        ng1 ng1Var;
        if (r10Var instanceof hd1) {
            hd1Var = (hd1) r10Var;
            int i = hd1Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                hd1Var.f = i - Integer.MIN_VALUE;
            } else {
                hd1Var = new hd1(md1Var, r10Var);
            }
        }
        Object obj = hd1Var.d;
        Object objF = xz0.f();
        int i2 = hd1Var.f;
        try {
            if (i2 == 0) {
                n32.b(obj);
                if (!md1Var.x) {
                    return j03.a;
                }
                ng1Var = md1Var.k;
                hd1Var.a = md1Var;
                hd1Var.b = responseInfo;
                hd1Var.c = ng1Var;
                hd1Var.f = 1;
                if (ng1Var.c(null, hd1Var) != objF) {
                }
                return objF;
            }
            if (i2 == 1) {
                ng1 ng1Var2 = hd1Var.c;
                responseInfo = hd1Var.b;
                md1 md1Var2 = hd1Var.a;
                n32.b(obj);
                ng1Var = ng1Var2;
                md1Var = md1Var2;
            } else {
                if (i2 != 2) {
                    if (i2 == 3) {
                        n32.b(obj);
                        return j03.a;
                    }
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                md1Var = hd1Var.a;
                n32.b(obj);
                if1 if1Var = md1Var.a;
                hd1Var.a = null;
                hd1Var.f = 3;
                if1Var.getClass();
            }
            md1Var.l = ed1.b;
            md1Var.v = responseInfo;
            a aVar = s80.b;
            md1Var.f.getClass();
            md1Var.w = u80.t(System.currentTimeMillis(), defpackage.w80.d);
            j03 j03Var = j03.a;
            ng1Var.b(null);
            if1 if1Var2 = md1Var.a;
            String str = md1Var.j;
            if (str == null) {
                vz0.l("adUnitId");
                str = null;
            }
            hd1Var.a = md1Var;
            hd1Var.b = null;
            hd1Var.c = null;
            hd1Var.f = 2;
            if (if1Var2.a(str, md1Var, (r10) hd1Var) != objF) {
                if1 if1Var3 = md1Var.a;
                hd1Var.a = null;
                hd1Var.f = 3;
                if1Var3.getClass();
            }
            return objF;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    @Override // defpackage.hp3
    public final Object a(ec3 ec3Var, r10 r10Var) {
        return a(this, ec3Var, r10Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00aa A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:13:0x002f, B:31:0x00a2, B:33:0x00aa, B:35:0x00b9, B:34:0x00b7), top: B:42:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b7 A[Catch: all -> 0x0034, TryCatch #0 {all -> 0x0034, blocks: (B:13:0x002f, B:31:0x00a2, B:33:0x00aa, B:35:0x00b9, B:34:0x00b7), top: B:42:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(md1 md1Var, ec3 ec3Var, r10 r10Var) throws Throwable {
        id1 id1Var;
        ng1 ng1Var;
        ng1 ng1Var2;
        md1 md1Var2;
        if (r10Var instanceof id1) {
            id1Var = (id1) r10Var;
            int i = id1Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                id1Var.f = i - Integer.MIN_VALUE;
            } else {
                id1Var = new id1(md1Var, r10Var);
            }
        }
        Object obj = id1Var.d;
        Object objF = xz0.f();
        int i2 = id1Var.f;
        try {
            if (i2 == 0) {
                n32.b(obj);
                if (!md1Var.x) {
                    return j03.a;
                }
                ng1Var = md1Var.k;
                id1Var.a = md1Var;
                id1Var.b = ec3Var;
                id1Var.c = ng1Var;
                id1Var.f = 1;
                if (ng1Var.c(null, id1Var) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1Var2 = id1Var.c;
                ec3Var = id1Var.b;
                md1Var2 = id1Var.a;
                try {
                    n32.b(obj);
                    if (!((Boolean) obj).booleanValue()) {
                        zy zyVar = ec3Var.b.b;
                        md1Var2.t = zyVar.e;
                        md1Var2.q = zyVar.d;
                    } else {
                        md1Var2.m = true;
                    }
                    j03 j03Var = j03.a;
                    ng1Var2.b(null);
                    return j03Var;
                } catch (Throwable th) {
                    th = th;
                    ng1Var2.b(null);
                    throw th;
                }
            }
            ng1 ng1Var3 = id1Var.c;
            ec3Var = id1Var.b;
            md1 md1Var3 = id1Var.a;
            n32.b(obj);
            ng1Var = ng1Var3;
            md1Var = md1Var3;
            zy zyVar2 = ec3Var.b.b;
            md1Var.o = zyVar2.f;
            md1Var.p = zyVar2.c;
            md1Var.r = zyVar2.b;
            md1Var.s = zyVar2.i;
            if1 if1Var = md1Var.a;
            int length = zyVar2.e.toString().length() + ec3Var.b.b.d.length();
            id1Var.a = md1Var;
            id1Var.b = ec3Var;
            id1Var.c = ng1Var;
            id1Var.f = 2;
            Object objA = if1Var.a(length, (r10) id1Var);
            if (objA != objF) {
                md1Var2 = md1Var;
                ng1Var2 = ng1Var;
                obj = objA;
                if (!((Boolean) obj).booleanValue()) {
                }
                j03 j03Var2 = j03.a;
                ng1Var2.b(null);
                return j03Var2;
            }
            return objF;
        } catch (Throwable th2) {
            th = th2;
            ng1Var2 = ng1Var;
            ng1Var2.b(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(md1 md1Var, r10 r10Var) {
        fd1 fd1Var;
        ng1 ng1Var;
        if (r10Var instanceof fd1) {
            fd1Var = (fd1) r10Var;
            int i = fd1Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                fd1Var.e = i - Integer.MIN_VALUE;
            } else {
                fd1Var = new fd1(md1Var, r10Var);
            }
        }
        Object obj = fd1Var.c;
        Object objF = xz0.f();
        int i2 = fd1Var.e;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = md1Var.k;
            fd1Var.a = md1Var;
            fd1Var.b = ng1Var;
            fd1Var.e = 1;
            if (ng1Var.c(null, fd1Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = fd1Var.b;
            md1 md1Var2 = fd1Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            md1Var = md1Var2;
        }
        try {
            md1Var.n = true;
            return j03.a;
        } finally {
            ng1Var.b(null);
        }
    }
}
