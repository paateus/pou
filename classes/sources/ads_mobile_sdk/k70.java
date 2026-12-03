package ads_mobile_sdk;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import defpackage.aa4;
import defpackage.ab4;
import defpackage.ja4;
import defpackage.la4;
import defpackage.ng1;
import defpackage.vg4;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.chromium.net.ConnectionMigrationOptions;
import org.chromium.net.CronetEngine;
import org.chromium.net.QuicOptions;
import org.chromium.net.UrlRequest;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class k70 implements defpackage.dm3 {
    public final o20 a;
    public final ex0 b;
    public final vg4 c;
    public final Context d;
    public final g83 e;
    public final ja1 f;
    public final cn0 g;
    public final rz h;
    public uv i;
    public ab4 j;
    public final ng1 k;
    public final AtomicReference l;
    public final AtomicReference m;
    public final defpackage.dx n;
    public final defpackage.dx o;
    public final AtomicBoolean p;
    public final AtomicBoolean q;
    public final defpackage.g81 r;

    public k70(o20 o20Var, a20 a20Var, ex0 ex0Var, sz szVar, vg4 vg4Var, Context context, g83 g83Var, ja1 ja1Var, cn0 cn0Var) {
        o20Var.getClass();
        a20Var.getClass();
        szVar.getClass();
        vg4Var.getClass();
        context.getClass();
        this.a = o20Var;
        this.b = ex0Var;
        this.c = vg4Var;
        this.d = context;
        this.e = g83Var;
        this.f = ja1Var;
        this.g = cn0Var;
        this.h = szVar.a();
        this.k = tg1.b(false, 1, (Object) null);
        this.l = new AtomicReference();
        this.m = new AtomicReference();
        this.n = j21.b((b21) null, 1, (Object) null);
        this.o = j21.b((b21) null, 1, (Object) null);
        this.p = new AtomicBoolean();
        this.q = new AtomicBoolean();
        this.r = i81.a(new a70(this));
    }

    /* JADX WARN: Code restructure failed: missing block: B:118:0x0360, code lost:
    
        if (r15.a(r1, r5, (r10) r2) == r3) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x015c, code lost:
    
        if (r8 == r3) goto L119;
     */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01c9 A[LOOP:2: B:57:0x01c3->B:59:0x01c9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x020f -> B:69:0x0218). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(f81 f81Var, CronetEngine cronetEngine, boolean z, boolean z2, r10 r10Var) {
        i70 i70Var;
        UUID uuidRandomUUID;
        CronetEngine cronetEngine2;
        k70 k70Var;
        boolean z3;
        f81 f81Var2;
        boolean z4;
        int i;
        int iY;
        boolean z5;
        CronetEngine cronetEngine3;
        k70 k70Var2;
        f81 f81VarA;
        boolean z6;
        int i2;
        boolean z7;
        UUID uuid;
        int i3;
        CronetEngine cronetEngine4;
        boolean z8;
        boolean z9;
        int i4;
        f81 f81Var3;
        byte[] bArr;
        Object objA;
        boolean z10;
        h81 h81Var;
        boolean z11;
        CronetEngine cronetEngine5;
        int i5;
        int i6;
        if (r10Var instanceof i70) {
            i70Var = (i70) r10Var;
            int i7 = i70Var.l;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                i70Var.l = i7 - Integer.MIN_VALUE;
            } else {
                i70Var = new i70(this, r10Var);
            }
        }
        Object objV = i70Var.j;
        Object objF = xz0.f();
        int i8 = i70Var.l;
        int i9 = 3;
        int i10 = 2;
        boolean z12 = true;
        z12 = true;
        z12 = true;
        if (i8 == 0) {
            n32.b(objV);
            uuidRandomUUID = UUID.randomUUID();
            ex0 ex0Var = this.b;
            if (ex0Var == null || !ex0Var.E()) {
                ab4 ab4Var = this.j;
                if (ab4Var != null) {
                    i70Var.a = this;
                    i70Var.b = f81Var;
                    cronetEngine2 = cronetEngine;
                    i70Var.c = cronetEngine2;
                    i70Var.d = uuidRandomUUID;
                    i70Var.e = z;
                    i70Var.f = z2;
                    i70Var.l = 1;
                    objV = ((if1) ab4Var).v(i70Var);
                    if (objV != objF) {
                        k70Var = this;
                        z3 = z2;
                        f81Var2 = f81Var;
                        z4 = z;
                    }
                    return objF;
                }
                cronetEngine2 = cronetEngine;
                k70Var = this;
                z3 = z2;
                f81Var2 = f81Var;
                z4 = z;
                i = (!z7 || Log.isLoggable("GoogleMobileAdsNetwork", 2)) ? 1 : 0;
                ex0 ex0Var2 = k70Var.b;
                iY = ex0Var2 != null ? ex0Var2.y() : 5;
                CronetEngine cronetEngine6 = cronetEngine2;
                z5 = z3;
                cronetEngine3 = cronetEngine6;
                k70Var2 = k70Var;
                f81VarA = f81Var2;
                z6 = z4;
                i2 = 0;
                if (i2 >= iY) {
                }
            } else {
                f81Var2 = f81Var;
                cronetEngine2 = cronetEngine;
                z4 = z;
                k70Var = this;
                z3 = z2;
                ex0 ex0Var22 = k70Var.b;
                if (ex0Var22 != null) {
                }
                CronetEngine cronetEngine62 = cronetEngine2;
                z5 = z3;
                cronetEngine3 = cronetEngine62;
                k70Var2 = k70Var;
                f81VarA = f81Var2;
                z6 = z4;
                i2 = 0;
                if (i2 >= iY) {
                }
            }
        } else {
            if (i8 != 1) {
                if (i8 == 2) {
                    i4 = i70Var.i;
                    i2 = i70Var.h;
                    int i11 = i70Var.g;
                    boolean z13 = i70Var.f;
                    boolean z14 = i70Var.e;
                    f81VarA = (f81) i70Var.d;
                    uuid = (UUID) i70Var.c;
                    CronetEngine cronetEngine7 = (CronetEngine) i70Var.b;
                    k70Var2 = (k70) i70Var.a;
                    n32.b(objV);
                    i3 = i11;
                    z8 = z14;
                    z9 = z13;
                    cronetEngine4 = cronetEngine7;
                    i70Var.a = k70Var2;
                    i70Var.b = cronetEngine4;
                    i70Var.c = uuid;
                    i70Var.d = f81VarA;
                    i70Var.e = z8;
                    i70Var.f = z9;
                    i70Var.g = i3;
                    i70Var.h = i2;
                    i70Var.i = i4;
                    i70Var.l = i9;
                    k70Var2.getClass();
                    zp zpVar = new zp(wz0.c(i70Var), z12 ? 1 : 0);
                    zpVar.G();
                    boolean z15 = z8;
                    f81 f81Var4 = f81VarA;
                    k70 k70Var3 = k70Var2;
                    f81Var3 = f81Var4;
                    UrlRequest.Builder httpMethod = cronetEngine4.newUrlRequestBuilder(f81Var3.a.toString(), new r60(zpVar, k70Var3, z15, hs3.b().a, f81Var4), k70Var3.h).setHttpMethod(f81Var3.b);
                    while (r12.hasNext()) {
                    }
                    bArr = f81Var3.d;
                    if (bArr != null) {
                    }
                    UrlRequest urlRequestBuild = httpMethod.build();
                    zpVar.i(new o60(urlRequestBuild));
                    urlRequestBuild.start();
                    objA = zpVar.A();
                    if (objA == xz0.f()) {
                    }
                    if (objA != objF) {
                    }
                    return objF;
                }
                if (i8 != 3) {
                    if (i8 != 4) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z11 = i70Var.e;
                    h81Var = (h81) i70Var.a;
                    n32.b(objV);
                    z10 = true;
                    int iB = h81Var.b();
                    return (!h81Var.f() || (((300 <= iB || iB >= 400) ? false : z10) && !z11)) ? new q01(h81Var) : new k01(h81Var.b(), h81Var.d());
                }
                int i12 = i70Var.i;
                i2 = i70Var.h;
                i3 = i70Var.g;
                boolean z16 = i70Var.f;
                boolean z17 = i70Var.e;
                f81Var3 = (f81) i70Var.d;
                UUID uuid2 = (UUID) i70Var.c;
                CronetEngine cronetEngine8 = (CronetEngine) i70Var.b;
                k70 k70Var4 = (k70) i70Var.a;
                n32.b(objV);
                k70Var2 = k70Var4;
                uuidRandomUUID = uuid2;
                int i13 = i12;
                CronetEngine cronetEngine9 = cronetEngine8;
                z5 = z16;
                ja4 ja4Var = (ja4) objV;
                if (!(ja4Var instanceof i01)) {
                    return (i01) ja4Var;
                }
                ja4Var.getClass();
                h81 h81Var2 = (h81) ((q01) ja4Var).a();
                String strE = h81Var2.e();
                if (strE == null || !z5) {
                    z10 = z12;
                    if (i3 != 0) {
                        uuidRandomUUID.getClass();
                        i70Var.a = h81Var2;
                        i70Var.b = null;
                        i70Var.c = null;
                        i70Var.d = null;
                        i70Var.e = z5;
                        i70Var.l = 4;
                    }
                    h81Var = h81Var2;
                    z11 = z5;
                    int iB2 = h81Var.b();
                    if (h81Var.f()) {
                    }
                }
                if (!as2.J(strE, "https://", z12)) {
                    if (strE.length() > 100) {
                        strE = hs2.f1(strE, 97) + "...";
                    }
                    return new o01("Received non-HTTPs redirect: ".concat(strE));
                }
                URL url = new URL(strE);
                e81 e81VarG = f81Var3.g();
                if (vz0.a(f81Var3.f().getHost(), url.getHost())) {
                    cronetEngine5 = cronetEngine9;
                    i5 = i2;
                    i6 = i13;
                } else {
                    Set setKeySet = f81Var3.c().keySet();
                    ArrayList arrayList = new ArrayList();
                    Iterator it = setKeySet.iterator();
                    while (it.hasNext()) {
                        CronetEngine cronetEngine10 = cronetEngine9;
                        Object next = it.next();
                        int i14 = i2;
                        String str = (String) next;
                        int i15 = i13;
                        Iterator it2 = it;
                        if (as2.z(str, "X-Client-Data", true) || as2.z(str, "Authorization", true) || as2.z(str, "Cookie", true)) {
                            arrayList.add(next);
                        }
                        cronetEngine9 = cronetEngine10;
                        i2 = i14;
                        i13 = i15;
                        it = it2;
                    }
                    cronetEngine5 = cronetEngine9;
                    i5 = i2;
                    i6 = i13;
                    int size = arrayList.size();
                    int i16 = 0;
                    while (i16 < size) {
                        Object obj = arrayList.get(i16);
                        i16++;
                        e81VarG.a((String) obj);
                    }
                }
                if (h81Var2.b() == 303 || ((h81Var2.b() == 301 || h81Var2.b() == 302) && vz0.a(f81Var3.e(), "POST"))) {
                    e81VarG.b();
                    e81VarG.a("Content-Type");
                    e81VarG.a("Content-Length");
                }
                ss0 ss0VarB = f81Var3.b();
                if (ss0VarB != null) {
                    e81VarG.a(aa4.a(url, ss0VarB, k70Var2.b));
                } else {
                    e81VarG.a(url);
                }
                f81VarA = e81VarG.a();
                i2 = i5 + 1;
                cronetEngine3 = cronetEngine5;
                i = i3;
                z6 = z17;
                z12 = true;
                i9 = 3;
                i10 = 2;
                iY = i6;
                if (i2 >= iY) {
                    return new p01("Too many redirects. Max redirects: " + iY + ". Last attempted url: " + f81VarA.f());
                }
                if (i != 0) {
                    uuidRandomUUID.getClass();
                    i70Var.a = k70Var2;
                    i70Var.b = cronetEngine3;
                    i70Var.c = uuidRandomUUID;
                    i70Var.d = f81VarA;
                    i70Var.e = z6;
                    i70Var.f = z5;
                    i70Var.g = i;
                    i70Var.h = i2;
                    i70Var.i = iY;
                    i70Var.l = i10;
                    k70Var2.getClass();
                    Object objA2 = k70Var2.a("onNetworkRequest", uuidRandomUUID, defpackage.zz3.a(f81VarA), (r10) i70Var);
                    if (objA2 != xz0.f()) {
                        objA2 = j03.a;
                    }
                }
                boolean z18 = z5;
                cronetEngine4 = cronetEngine3;
                i4 = iY;
                uuid = uuidRandomUUID;
                z8 = z6;
                i3 = i;
                z9 = z18;
                i70Var.a = k70Var2;
                i70Var.b = cronetEngine4;
                i70Var.c = uuid;
                i70Var.d = f81VarA;
                i70Var.e = z8;
                i70Var.f = z9;
                i70Var.g = i3;
                i70Var.h = i2;
                i70Var.i = i4;
                i70Var.l = i9;
                k70Var2.getClass();
                zp zpVar2 = new zp(wz0.c(i70Var), z12 ? 1 : 0);
                zpVar2.G();
                boolean z152 = z8;
                f81 f81Var42 = f81VarA;
                k70 k70Var32 = k70Var2;
                f81Var3 = f81Var42;
                UrlRequest.Builder httpMethod2 = cronetEngine4.newUrlRequestBuilder(f81Var3.a.toString(), new r60(zpVar2, k70Var32, z152, hs3.b().a, f81Var42), k70Var32.h).setHttpMethod(f81Var3.b);
                for (Map.Entry entry : f81Var3.c.entrySet()) {
                    httpMethod2.addHeader((String) entry.getKey(), (String) entry.getValue());
                }
                bArr = f81Var3.d;
                if (bArr != null) {
                    httpMethod2.setUploadDataProvider(j13.d(bArr), k70Var32.h);
                }
                UrlRequest urlRequestBuild2 = httpMethod2.build();
                zpVar2.i(new o60(urlRequestBuild2));
                urlRequestBuild2.start();
                objA = zpVar2.A();
                if (objA == xz0.f()) {
                    t40.c(i70Var);
                }
                if (objA != objF) {
                    i13 = i4;
                    cronetEngine9 = cronetEngine4;
                    z5 = z9;
                    objV = objA;
                    k70Var2 = k70Var32;
                    uuidRandomUUID = uuid;
                    z17 = z152;
                    ja4 ja4Var2 = (ja4) objV;
                    if (!(ja4Var2 instanceof i01)) {
                    }
                }
                return objF;
            }
            z3 = i70Var.f;
            z4 = i70Var.e;
            uuidRandomUUID = (UUID) i70Var.d;
            cronetEngine2 = (CronetEngine) i70Var.c;
            f81Var2 = (f81) i70Var.b;
            k70Var = (k70) i70Var.a;
            n32.b(objV);
        }
        z7 = ((Boolean) objV).booleanValue();
        if (z7) {
        }
        ex0 ex0Var222 = k70Var.b;
        if (ex0Var222 != null) {
        }
        CronetEngine cronetEngine622 = cronetEngine2;
        z5 = z3;
        cronetEngine3 = cronetEngine622;
        k70Var2 = k70Var;
        f81VarA = f81Var2;
        z6 = z4;
        i2 = 0;
        if (i2 >= iY) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(k70 k70Var, CronetEngine.Builder builder, Long l, r10 r10Var) {
        j70 j70Var;
        Object obj;
        Long l2;
        CronetEngine.Builder builder2;
        k70Var.getClass();
        if (r10Var instanceof j70) {
            j70Var = (j70) r10Var;
            int i = j70Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                j70Var.g = i - Integer.MIN_VALUE;
            } else {
                j70Var = new j70(k70Var, r10Var);
            }
        }
        Object obj2 = j70Var.e;
        Object objF = xz0.f();
        int i2 = j70Var.g;
        if (i2 == 0) {
            n32.b(obj2);
            vg4 vg4Var = k70Var.c;
            j70Var.a = k70Var;
            j70Var.b = builder;
            j70Var.c = l;
            j70Var.d = builder;
            j70Var.g = 1;
            Object objA = vg4Var.a(j70Var);
            if (objA == objF) {
                return objF;
            }
            obj = objA;
            l2 = l;
            builder2 = builder;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            builder = j70Var.d;
            Long l3 = j70Var.c;
            CronetEngine.Builder builder3 = j70Var.b;
            k70 k70Var2 = j70Var.a;
            n32.b(obj2);
            builder2 = builder3;
            k70Var = k70Var2;
            obj = obj2;
            l2 = l3;
        }
        CronetEngine.Builder userAgent = builder.setUserAgent((String) obj);
        ex0 ex0Var = k70Var.b;
        CronetEngine.Builder builderEnableQuic = userAgent.enableQuic(ex0Var == null || ((Boolean) ex0Var.a("gads:cronet_quic:enabled", Boolean.TRUE, yr.b)).booleanValue());
        ex0 ex0Var2 = k70Var.b;
        CronetEngine.Builder builderEnableHttp2 = builderEnableQuic.enableHttp2(ex0Var2 == null || ((Boolean) ex0Var2.a("gads:cronet_http2:enabled", Boolean.TRUE, yr.b)).booleanValue());
        ex0 ex0Var3 = k70Var.b;
        builderEnableHttp2.enableBrotli(ex0Var3 == null || ((Boolean) ex0Var3.a("gads:cronet_brotli:enabled", Boolean.TRUE, yr.b)).booleanValue());
        ex0 ex0Var4 = k70Var.b;
        int iIntValue = ex0Var4 != null ? ((Number) ex0Var4.a("gads:cronet_cache_size_bytes", 3145728, yr.f)).intValue() : 10485760;
        if (iIntValue > 0) {
            builder2.enableHttpCache(1, iIntValue);
        }
        QuicOptions.Builder builder4 = QuicOptions.builder();
        ex0 ex0Var5 = k70Var.b;
        QuicOptions.Builder builderEnableTlsZeroRtt = builder4.enableTlsZeroRtt(ex0Var5 == null || ((Boolean) ex0Var5.a("gads:cronet_zero_rtt:enabled", Boolean.TRUE, yr.b)).booleanValue());
        if (l2 != null) {
            builderEnableTlsZeroRtt.setIdleConnectionTimeoutSeconds(l2.longValue() * 60);
        }
        ex0 ex0Var6 = k70Var.b;
        if (ex0Var6 == null || ((Boolean) ex0Var6.a("gads:cronet_bbr:enabled", Boolean.TRUE, yr.b)).booleanValue()) {
            builderEnableTlsZeroRtt.addClientConnectionOption("TBBR");
        }
        builder2.setQuicOptions(builderEnableTlsZeroRtt.build());
        ConnectionMigrationOptions.Builder builder5 = ConnectionMigrationOptions.builder();
        ex0 ex0Var7 = k70Var.b;
        if (ex0Var7 == null || ((Boolean) ex0Var7.a("gads:cronet_server_migration:enabled", Boolean.TRUE, yr.b)).booleanValue()) {
            builder5.allowServerMigration(true);
        }
        ex0 ex0Var8 = k70Var.b;
        if (ex0Var8 == null || ((Boolean) ex0Var8.a("gads:cronet_path_degradation_migration:enabled", Boolean.TRUE, yr.b)).booleanValue()) {
            builder5.enablePathDegradationMigration(true);
        }
        builder2.setConnectionMigrationOptions(builder5.build());
        return builder2;
    }

    @Override // defpackage.dm3
    public final Object a(sl1 sl1Var) {
        if (this.p.getAndSet(true)) {
            return j03.a;
        }
        o20 o20Var = this.a;
        t60 t60Var = new t60(this, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(t60Var, null), 2, (Object) null);
        return j03.a;
    }

    @Override // defpackage.dm3
    public final Object a(int i, long j, m8 m8Var) {
        if (this.q.getAndSet(true)) {
            return j03.a;
        }
        o20 o20Var = this.a;
        u60 u60Var = new u60(this, j, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(u60Var, null), 2, (Object) null);
        return j03.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x0189, code lost:
    
        if (r0.invoke(r7) == r8) goto L123;
     */
    /* JADX WARN: Removed duplicated region for block: B:116:0x017c A[Catch: all -> 0x0156, TRY_LEAVE, TryCatch #4 {all -> 0x0156, blocks: (B:94:0x0143, B:96:0x014a, B:98:0x014e, B:100:0x0152, B:103:0x0159, B:105:0x015d, B:107:0x0161, B:109:0x0165, B:110:0x0166, B:111:0x016b, B:112:0x016c, B:113:0x0173, B:114:0x0174, B:115:0x017b, B:116:0x017c), top: B:133:0x0143 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e6 A[Catch: all -> 0x00f2, TryCatch #2 {all -> 0x00f2, blocks: (B:55:0x00df, B:57:0x00e6, B:59:0x00ea, B:61:0x00ee, B:64:0x00f5, B:66:0x00f9, B:68:0x00fd, B:70:0x0101, B:71:0x0102, B:72:0x0107, B:73:0x0108, B:74:0x010f, B:75:0x0110, B:76:0x0117, B:77:0x0118), top: B:130:0x00df }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0118 A[Catch: all -> 0x00f2, TRY_LEAVE, TryCatch #2 {all -> 0x00f2, blocks: (B:55:0x00df, B:57:0x00e6, B:59:0x00ea, B:61:0x00ee, B:64:0x00f5, B:66:0x00f9, B:68:0x00fd, B:70:0x0101, B:71:0x0102, B:72:0x0107, B:73:0x0108, B:74:0x010f, B:75:0x0110, B:76:0x0117, B:77:0x0118), top: B:130:0x00df }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x014a A[Catch: all -> 0x0156, TryCatch #4 {all -> 0x0156, blocks: (B:94:0x0143, B:96:0x014a, B:98:0x014e, B:100:0x0152, B:103:0x0159, B:105:0x015d, B:107:0x0161, B:109:0x0165, B:110:0x0166, B:111:0x016b, B:112:0x016c, B:113:0x0173, B:114:0x0174, B:115:0x017b, B:116:0x017c), top: B:133:0x0143 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(AtomicReference atomicReference, defpackage.dx dxVar, Long l, r10 r10Var) {
        v60 v60Var;
        ex0 ex0Var;
        rr3 rr3VarA;
        rr3 rr3Var;
        rr3 rr3Var2;
        rr3 rr3VarA2;
        rr3 rr3Var3;
        rr3 rr3Var4;
        InitializationConfig initializationConfigA;
        Bundle bundleD;
        if (r10Var instanceof v60) {
            v60Var = (v60) r10Var;
            int i = v60Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                v60Var.e = i - Integer.MIN_VALUE;
            } else {
                v60Var = new v60(this, r10Var);
            }
        }
        v60 v60Var2 = v60Var;
        Object obj = v60Var2.c;
        Object objF = xz0.f();
        int i2 = v60Var2.e;
        if (i2 == 0) {
            n32.b(obj);
            ja1 ja1Var = this.f;
            z60 z60Var = new z60(!(ja1Var == null || (initializationConfigA = ja1Var.a()) == null || (bundleD = initializationConfigA.d()) == null || !bundleD.getBoolean("force_cronet_java_fallback_provider")) || ((ex0Var = this.b) != null && ((Boolean) ex0Var.a("gads:use_cronet_fallback_provider:enabled", Boolean.FALSE, yr.b)).booleanValue()), this, l, atomicReference, dxVar, null);
            g83 g83Var = this.e;
            if (g83Var != null) {
                s11 s11Var = s11.CUI_NAME_INSTALL_CRONET;
                List listL = tv.l();
                ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
                if (hs3.b().a == null) {
                    rr3VarA2 = g83.a(g83Var, s11Var, listL, ks3Var);
                    try {
                        v60Var2.a = rr3VarA2;
                        v60Var2.b = rr3VarA2;
                        v60Var2.e = 1;
                        if (z60Var.invoke(v60Var2) != objF) {
                            rr3Var4 = rr3VarA2;
                            j03 j03Var = j03.a;
                            fu.a(rr3VarA2, (Throwable) null);
                        }
                    } catch (Throwable th) {
                        th = th;
                        rr3Var3 = rr3VarA2;
                        rr3VarA2.b(th);
                        if (th instanceof la4) {
                        }
                    }
                } else {
                    rr3VarA = hs3.a(s11Var, tv.l(), true);
                    try {
                        v60Var2.a = rr3VarA;
                        v60Var2.b = rr3VarA;
                        v60Var2.e = 2;
                        if (z60Var.invoke(v60Var2) != objF) {
                            rr3Var2 = rr3VarA;
                            j03 j03Var2 = j03.a;
                            fu.a(rr3VarA, (Throwable) null);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        rr3Var = rr3VarA;
                        rr3VarA.b(th);
                        if (th instanceof la4) {
                            if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                rr3VarA.a(th);
                            }
                            if (!(th instanceof dw2)) {
                                if (!(th instanceof CancellationException)) {
                                    if (th instanceof w01) {
                                        throw th;
                                    }
                                    throw new b01(th);
                                }
                                throw new wz0(th);
                            }
                            throw new i21((dw2) th);
                        }
                        throw th;
                    }
                }
            } else {
                v60Var2.e = 3;
            }
            return objF;
        }
        if (i2 == 1) {
            rr3VarA2 = v60Var2.b;
            rr3Var4 = v60Var2.a;
            try {
                n32.b(obj);
                j03 j03Var3 = j03.a;
                fu.a(rr3VarA2, (Throwable) null);
            } catch (Throwable th3) {
                th = th3;
                rr3 rr3Var5 = rr3Var4;
                rr3Var3 = rr3VarA2;
                rr3VarA2 = rr3Var5;
                try {
                    rr3VarA2.b(th);
                    if (th instanceof la4) {
                        if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                            rr3VarA2.a(th);
                        }
                        if (!(th instanceof dw2)) {
                            if (!(th instanceof CancellationException)) {
                                if (th instanceof w01) {
                                    throw th;
                                }
                                throw new b01(th);
                            }
                            throw new wz0(th);
                        }
                        throw new i21((dw2) th);
                    }
                    throw th;
                } finally {
                }
            }
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    n32.b(obj);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rr3VarA = v60Var2.b;
            rr3Var2 = v60Var2.a;
            try {
                n32.b(obj);
                j03 j03Var22 = j03.a;
                fu.a(rr3VarA, (Throwable) null);
            } catch (Throwable th4) {
                th = th4;
                rr3 rr3Var6 = rr3Var2;
                rr3Var = rr3VarA;
                rr3VarA = rr3Var6;
                try {
                    rr3VarA.b(th);
                    if (th instanceof la4) {
                    }
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
        }
        return j03.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, UUID uuid, JsonObject jsonObject, r10 r10Var) {
        b70 b70Var;
        ng1 ng1Var;
        JsonObject jsonObject2;
        if (r10Var instanceof b70) {
            b70Var = (b70) r10Var;
            int i = b70Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                b70Var.e = i - Integer.MIN_VALUE;
            } else {
                b70Var = new b70(this, r10Var);
            }
        }
        Object obj = b70Var.c;
        Object objF = xz0.f();
        int i2 = b70Var.e;
        if (i2 == 0) {
            n32.b(obj);
            JsonObject jsonObject3 = new JsonObject();
            jsonObject3.z("timestamp", fn.d(System.currentTimeMillis()));
            jsonObject3.B("event", str);
            JsonArray jsonArray = new JsonArray();
            jsonArray.y("network_request_" + uuid);
            j03 j03Var = j03.a;
            jsonObject3.x("components", jsonArray);
            jsonObject3.x("params", jsonObject);
            ng1Var = this.k;
            b70Var.a = jsonObject3;
            b70Var.b = ng1Var;
            b70Var.e = 1;
            if (ng1Var.c(null, b70Var) == objF) {
                return objF;
            }
            jsonObject2 = jsonObject3;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1Var = b70Var.b;
            jsonObject2 = b70Var.a;
            n32.b(obj);
        }
        try {
            f01.a("GMA Debug BEGIN", null, "GoogleMobileAdsNetwork", 2);
            f01.a("GMA Debug CONTENT " + jsonObject2, null, "GoogleMobileAdsNetwork", 2);
            f01.a("GMA Debug FINISH", null, "GoogleMobileAdsNetwork", 2);
            return j03.a;
        } finally {
            ng1Var.b(null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00fc, code lost:
    
        if (r0.a("onNetworkRequestError", r2, r3, (r10) r4) == r5) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x015b, code lost:
    
        if (r2.a("onNetworkResponseBody", r0, r3, (r10) r4) == r5) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(h81 h81Var, UUID uuid, r10 r10Var) {
        c70 c70Var;
        k70 k70Var;
        UUID uuid2;
        p53 p53Var;
        k70 k70Var2 = this;
        h81 h81Var2 = h81Var;
        UUID uuid3 = uuid;
        if (r10Var instanceof c70) {
            c70Var = (c70) r10Var;
            int i = c70Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                c70Var.f = i - Integer.MIN_VALUE;
            } else {
                c70Var = new c70(k70Var2, r10Var);
            }
        }
        Object obj = c70Var.d;
        Object objF = xz0.f();
        int i2 = c70Var.f;
        if (i2 == 0) {
            n32.b(obj);
            JsonObject jsonObject = new JsonObject();
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.z("code", Integer.valueOf(h81Var2.a));
            j03 j03Var = j03.a;
            jsonObject.x("firstline", jsonObject2);
            Map map = h81Var2.c;
            if (map != null && !map.isEmpty()) {
                JsonArray jsonArray = new JsonArray();
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    String str2 = (String) entry.getValue();
                    JsonObject jsonObject3 = new JsonObject();
                    jsonObject3.B("name", str);
                    jsonObject3.B("value", str2);
                    jsonArray.x(jsonObject3);
                }
                j03 j03Var2 = j03.a;
                jsonObject.x("headers", jsonArray);
            }
            c70Var.a = k70Var2;
            c70Var.b = h81Var2;
            c70Var.c = uuid3;
            c70Var.f = 1;
            if (k70Var2.a("onNetworkResponse", uuid3, jsonObject, (r10) c70Var) != objF) {
            }
            return objF;
        }
        if (i2 == 1) {
            UUID uuid4 = c70Var.c;
            h81Var2 = c70Var.b;
            k70 k70Var3 = c70Var.a;
            n32.b(obj);
            uuid3 = uuid4;
            k70Var2 = k70Var3;
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    n32.b(obj);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            uuid2 = c70Var.c;
            h81Var2 = c70Var.b;
            k70Var = c70Var.a;
            n32.b(obj);
            p53Var = h81Var2.d;
            if (p53Var == null) {
                String strA = p53.a(p53Var);
                if (es2.f0(strA)) {
                    return j03.a;
                }
                JsonObject jsonObject4 = new JsonObject();
                jsonObject4.z("bodylength", fn.c(strA.length()));
                if (strA.length() < 10000) {
                    byte[] bytes = strA.getBytes(defpackage.zs.b);
                    bytes.getClass();
                    jsonObject4.B("body", Base64.encodeToString(bytes, 0));
                } else {
                    defpackage.wx3 wx3Var = o21.f;
                    jsonObject4.B("bodydigest", defpackage.wx3.m(strA));
                }
                j03 j03Var3 = j03.a;
                c70Var.a = null;
                c70Var.b = null;
                c70Var.c = null;
                c70Var.f = 3;
            } else {
                return j03.a;
            }
        }
        int i3 = h81Var2.a;
        if (200 > i3 || i3 >= 300) {
            JsonObject jsonObject5 = new JsonObject();
            jsonObject5.B("error_description", h81Var2.b);
            j03 j03Var4 = j03.a;
            c70Var.a = k70Var2;
            c70Var.b = h81Var2;
            c70Var.c = uuid3;
            c70Var.f = 2;
        }
        UUID uuid5 = uuid3;
        k70Var = k70Var2;
        uuid2 = uuid5;
        p53Var = h81Var2.d;
        if (p53Var == null) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c3, code lost:
    
        if (r7 == r1) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dm3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, Map map, r10 r10Var) {
        d70 d70Var;
        e81 e81VarA;
        String str2;
        Object obj;
        e81 e81Var;
        if (r10Var instanceof d70) {
            d70Var = (d70) r10Var;
            int i = d70Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                d70Var.g = i - Integer.MIN_VALUE;
            } else {
                d70Var = new d70(this, r10Var);
            }
        }
        Object obj2 = d70Var.e;
        Object objF = xz0.f();
        int i2 = d70Var.g;
        if (i2 == 0) {
            n32.b(obj2);
            e81VarA = new e81().b(str).a("GET", (byte[]) null);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    e81VarA.a((String) entry.getKey(), (String) entry.getValue());
                }
            }
            vg4 vg4Var = this.c;
            d70Var.a = this;
            d70Var.b = e81VarA;
            d70Var.c = e81VarA;
            str2 = "User-Agent";
            d70Var.d = "User-Agent";
            d70Var.g = 1;
            Object objA = vg4Var.a(d70Var);
            if (objA != objF) {
                obj = objA;
                e81Var = e81VarA;
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(obj2);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        String str3 = d70Var.d;
        e81VarA = d70Var.c;
        e81Var = d70Var.b;
        k70 k70Var = d70Var.a;
        n32.b(obj2);
        str2 = str3;
        this = k70Var;
        obj = obj2;
        e81VarA.a(str2, (String) obj);
        f81 f81VarA = e81Var.a();
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        d70Var.a = null;
        d70Var.b = null;
        d70Var.c = null;
        d70Var.d = null;
        d70Var.g = 2;
        this.getClass();
        Object objA2 = this.a("onNetworkRequest", uuidRandomUUID, defpackage.zz3.a(f81VarA), (r10) d70Var);
        if (objA2 != xz0.f()) {
            objA2 = j03.a;
        }
    }

    @Override // defpackage.dm3
    public final Object a(f81 f81Var, s80 s80Var, ja2 ja2Var) {
        return defpackage.dm3.b(this, f81Var, s80Var, true, ja2Var, 20);
    }

    @Override // defpackage.dm3
    public final Object a(URL url, ss0 ss0Var, r10 r10Var) {
        URL url2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        URL urlA = aa4.a(url, ss0Var, this.b);
        urlA.getClass();
        ss0Var.getClass();
        if (arrayList.isEmpty()) {
            url2 = urlA;
        } else {
            String string = urlA.toString();
            string.getClass();
            Uri.Builder builderBuildUpon = Uri.parse(string).buildUpon();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                defpackage.lo1 lo1Var = (defpackage.lo1) obj;
                builderBuildUpon.appendQueryParameter((String) lo1Var.a(), (String) lo1Var.b());
            }
            url2 = new URL(builderBuildUpon.build().toString());
        }
        return defpackage.dm3.b(this, new f81(url2, "GET", dc1.v(linkedHashMap), null, ss0Var, null), null, false, r10Var, 14);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00cd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // defpackage.dm3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(URL url, r10 r10Var) {
        e70 e70Var;
        Object objH0;
        e81 e81VarA;
        k70 k70Var;
        String str;
        CronetEngine cronetEngine;
        if (r10Var instanceof e70) {
            e70Var = (e70) r10Var;
            int i = e70Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                e70Var.f = i - Integer.MIN_VALUE;
            } else {
                e70Var = new e70(this, r10Var);
            }
        }
        e70 e70Var2 = e70Var;
        Object objA = e70Var2.d;
        Object objF = xz0.f();
        int i2 = e70Var2.f;
        if (i2 == 0) {
            n32.b(objA);
            e70Var2.a = this;
            e70Var2.b = url;
            e70Var2.f = 1;
            if (!this.q.get() || (objH0 = this.o.h0(e70Var2)) != xz0.f()) {
                objH0 = j03.a;
            }
            if (objH0 != objF) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    n32.b(objA);
                    return objA;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = e70Var2.c;
            e81VarA = (e81) e70Var2.b;
            k70Var = e70Var2.a;
            n32.b(objA);
            f81 f81VarA = e81VarA.c(str, (String) objA).a();
            cronetEngine = (CronetEngine) k70Var.m.get();
            if (cronetEngine == null) {
                Object obj = k70Var.l.get();
                obj.getClass();
                cronetEngine = (CronetEngine) obj;
            }
            e70Var2.a = null;
            e70Var2.b = null;
            e70Var2.c = null;
            e70Var2.f = 3;
            Object objA2 = k70Var.a(f81VarA, cronetEngine, false, true, (r10) e70Var2);
            return objA2 != objF ? objF : objA2;
        }
        url = (URL) e70Var2.b;
        this = e70Var2.a;
        n32.b(objA);
        e81 e81Var = new e81();
        url.getClass();
        e81Var.a = url;
        e81VarA = e81Var.a("HEAD", (byte[]) null);
        vg4 vg4Var = this.c;
        e70Var2.a = this;
        e70Var2.b = e81VarA;
        e70Var2.c = "User-Agent";
        e70Var2.f = 2;
        objA = vg4Var.a(e70Var2);
        if (objA != objF) {
            k70Var = this;
            str = "User-Agent";
            f81 f81VarA2 = e81VarA.c(str, (String) objA).a();
            cronetEngine = (CronetEngine) k70Var.m.get();
            if (cronetEngine == null) {
            }
            e70Var2.a = null;
            e70Var2.b = null;
            e70Var2.c = null;
            e70Var2.f = 3;
            Object objA22 = k70Var.a(f81VarA2, cronetEngine, false, true, (r10) e70Var2);
            if (objA22 != objF) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x01b8, code lost:
    
        if (r2 != r4) goto L75;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // defpackage.dm3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(f81 f81Var, s80 s80Var, Map map, boolean z, boolean z2, r10 r10Var) {
        f70 f70Var;
        s80 s80Var2;
        Object objH0;
        k70 k70Var;
        Map map2;
        f81 f81Var2;
        boolean z3;
        CronetEngine cronetEngine;
        Map mapA;
        boolean z4;
        e81 e81Var;
        s80 s80Var3;
        String str;
        long jC;
        long jY;
        boolean z5 = z;
        if (r10Var instanceof f70) {
            f70Var = (f70) r10Var;
            int i = f70Var.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                f70Var.j = i - Integer.MIN_VALUE;
            } else {
                f70Var = new f70(this, r10Var);
            }
        }
        Object objG = f70Var.h;
        Object objF = xz0.f();
        int i2 = f70Var.j;
        try {
            if (i2 == 0) {
                n32.b(objG);
                f70Var.a = this;
                f70Var.b = f81Var;
                s80Var2 = s80Var;
                f70Var.c = s80Var2;
                f70Var.d = map;
                f70Var.f = z5;
                f70Var.g = z2;
                f70Var.j = 1;
                if (z5) {
                    if (!this.q.get() || (objH0 = this.o.h0(f70Var)) != xz0.f()) {
                        objH0 = j03.a;
                    }
                    if (objH0 != objF) {
                        k70Var = this;
                        map2 = map;
                        f81Var2 = f81Var;
                        z3 = z2;
                    }
                    return objF;
                }
                if (!this.p.get() || (objH0 = this.n.h0(f70Var)) != xz0.f()) {
                    objH0 = j03.a;
                }
                if (objH0 != objF) {
                }
                return objF;
            }
            if (i2 == 1) {
                boolean z6 = f70Var.g;
                z5 = f70Var.f;
                Map map3 = (Map) f70Var.d;
                s80 s80Var4 = (s80) f70Var.c;
                f81Var2 = (f81) f70Var.b;
                k70Var = f70Var.a;
                n32.b(objG);
                z3 = z6;
                map2 = map3;
                s80Var2 = s80Var4;
            } else {
                if (i2 != 2) {
                    if (i2 == 3) {
                        n32.b(objG);
                        return (ja4) objG;
                    }
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                boolean z7 = f70Var.g;
                z5 = f70Var.f;
                str = f70Var.e;
                e81Var = (e81) f70Var.d;
                cronetEngine = (CronetEngine) f70Var.c;
                s80Var3 = (s80) f70Var.b;
                k70Var = f70Var.a;
                n32.b(objG);
                z4 = z7;
                boolean z8 = z5;
                CronetEngine cronetEngine2 = cronetEngine;
                f81 f81VarA = e81Var.c(str, (String) objG).a();
                if (s80Var3 == null) {
                    jY = s80.y(s80Var3.W());
                } else {
                    ex0 ex0Var = k70Var.b;
                    if (ex0Var != null) {
                        jC = ex0Var.C();
                    } else {
                        jC = ex0.z;
                    }
                    jY = s80.y(jC);
                }
                long j = jY;
                dd0 dd0VarB = fd0.b(k70Var.h);
                h70 h70Var = new h70(j, k70Var, f81VarA, cronetEngine2, z8, z4, null);
                f70Var.a = null;
                f70Var.b = null;
                f70Var.c = null;
                f70Var.d = null;
                f70Var.e = null;
                f70Var.j = 3;
                objG = zn.g(dd0VarB, h70Var, f70Var);
            }
            if (!z5 || (cronetEngine = (CronetEngine) k70Var.m.get()) == null) {
                Object obj = k70Var.l.get();
                obj.getClass();
                cronetEngine = (CronetEngine) obj;
            }
            uv uvVar = k70Var.i;
            if (uvVar != null) {
                String string = f81Var2.f().toString();
                string.getClass();
                mapA = uvVar.a(Uri.parse(string));
            } else {
                mapA = null;
            }
            e81 e81VarG = f81Var2.g();
            if (map2 != null) {
                for (Map.Entry entry : map2.entrySet()) {
                    e81VarG.a((String) entry.getKey(), (String) entry.getValue());
                }
            }
            if (mapA != null) {
                for (Map.Entry entry2 : mapA.entrySet()) {
                    e81VarG.a((String) entry2.getKey(), (String) entry2.getValue());
                }
            }
            vg4 vg4Var = k70Var.c;
            f70Var.a = k70Var;
            f70Var.b = s80Var2;
            f70Var.c = cronetEngine;
            f70Var.d = e81VarG;
            f70Var.e = "User-Agent";
            f70Var.f = z5;
            f70Var.g = z3;
            f70Var.j = 2;
            Object objA = vg4Var.a(f70Var);
            if (objA != objF) {
                z4 = z3;
                e81Var = e81VarG;
                objG = objA;
                s80Var3 = s80Var2;
                str = "User-Agent";
                boolean z82 = z5;
                CronetEngine cronetEngine22 = cronetEngine;
                f81 f81VarA2 = e81Var.c(str, (String) objG).a();
                if (s80Var3 == null) {
                }
                long j2 = jY;
                dd0 dd0VarB2 = fd0.b(k70Var.h);
                h70 h70Var2 = new h70(j2, k70Var, f81VarA2, cronetEngine22, z82, z4, null);
                f70Var.a = null;
                f70Var.b = null;
                f70Var.c = null;
                f70Var.d = null;
                f70Var.e = null;
                f70Var.j = 3;
                objG = zn.g(dd0VarB2, h70Var2, f70Var);
            }
            return objF;
        } catch (dw2 e) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("Cronet request timed out");
            socketTimeoutException.initCause(e);
            return new j01(socketTimeoutException, kk1.e, null, 4);
        } catch (Throwable th) {
            return new o01("Non-retryable Cronet error: " + th.getMessage(), th);
        }
    }

    @Override // defpackage.dm3
    public final Object a(URL url, s80 s80Var, Map map, boolean z, boolean z2, r10 r10Var) {
        URL url2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        url.getClass();
        if (arrayList.isEmpty()) {
            url2 = url;
        } else {
            String string = url.toString();
            string.getClass();
            Uri.Builder builderBuildUpon = Uri.parse(string).buildUpon();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                defpackage.lo1 lo1Var = (defpackage.lo1) obj;
                builderBuildUpon.appendQueryParameter((String) lo1Var.a(), (String) lo1Var.b());
            }
            url2 = new URL(builderBuildUpon.build().toString());
        }
        return a(new f81(url2, "GET", dc1.v(linkedHashMap), null, null, null), s80Var, map, z, z2, r10Var);
    }

    @Override // defpackage.dm3
    public final void a(uv uvVar) {
        uvVar.getClass();
        this.i = uvVar;
    }

    @Override // defpackage.dm3
    public final void a(ab4 ab4Var) {
        ab4Var.getClass();
        this.j = ab4Var;
    }
}
