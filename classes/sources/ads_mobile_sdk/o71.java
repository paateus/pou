package ads_mobile_sdk;

import android.net.Uri;
import android.util.Base64;
import android.util.Log;
import com.google.common.base.Splitter;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import defpackage.ab4;
import defpackage.ae4;
import defpackage.ja4;
import defpackage.ng1;
import defpackage.vg4;
import defpackage.xm3;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class o71 implements defpackage.dm3 {
    public final ex0 a;
    public final vg4 b;
    public final o20 c;
    public final rz d;
    public uv e;
    public ab4 f;
    public final ng1 g;
    public volatile am1 h;
    public am1 i;

    public o71(ex0 ex0Var, sz szVar, vg4 vg4Var, o20 o20Var) {
        szVar.getClass();
        vg4Var.getClass();
        o20Var.getClass();
        this.a = ex0Var;
        this.b = vg4Var;
        this.c = o20Var;
        this.d = szVar.a();
        this.g = tg1.b(false, 1, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02f4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x032b  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01b9 A[PHI: r0 r1 r4 r5 r13 r14 r15
      0x01b9: PHI (r0v12 int) = (r0v11 int), (r0v34 int) binds: [B:54:0x01b5, B:19:0x0068] A[DONT_GENERATE, DONT_INLINE]
      0x01b9: PHI (r1v24 java.lang.Object) = (r1v23 java.lang.Object), (r1v1 java.lang.Object) binds: [B:54:0x01b5, B:19:0x0068] A[DONT_GENERATE, DONT_INLINE]
      0x01b9: PHI (r4v14 boolean) = (r4v13 boolean), (r4v24 boolean) binds: [B:54:0x01b5, B:19:0x0068] A[DONT_GENERATE, DONT_INLINE]
      0x01b9: PHI (r5v9 ads_mobile_sdk.o71) = (r5v8 ads_mobile_sdk.o71), (r5v19 ads_mobile_sdk.o71) binds: [B:54:0x01b5, B:19:0x0068] A[DONT_GENERATE, DONT_INLINE]
      0x01b9: PHI (r13v13 boolean) = (r13v12 boolean), (r13v23 boolean) binds: [B:54:0x01b5, B:19:0x0068] A[DONT_GENERATE, DONT_INLINE]
      0x01b9: PHI (r14v13 java.util.UUID) = (r14v12 java.util.UUID), (r14v22 java.util.UUID) binds: [B:54:0x01b5, B:19:0x0068] A[DONT_GENERATE, DONT_INLINE]
      0x01b9: PHI (r15v6 ads_mobile_sdk.f81) = (r15v5 ads_mobile_sdk.f81), (r15v14 ads_mobile_sdk.f81) binds: [B:54:0x01b5, B:19:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(t22 t22Var, am1 am1Var, boolean z, f81 f81Var, boolean z2, r10 r10Var) {
        l71 l71Var;
        UUID uuidRandomUUID;
        o71 o71Var;
        boolean z3;
        t22 t22Var2;
        boolean z4;
        am1 am1Var2;
        f81 f81Var2;
        f81 f81Var3;
        UUID uuid;
        boolean z5;
        t22 t22Var3;
        o71 o71Var2;
        boolean z6;
        int i;
        boolean z7;
        ja4 ja4Var;
        h32 h32Var;
        f81 f81Var4;
        o71 o71Var3;
        defpackage.ep3 ep3Var;
        boolean z8;
        UUID uuid2;
        f81 f81Var5;
        boolean z9;
        h32 h32Var2;
        boolean z10;
        o71 o71Var4;
        h32 h32VarC;
        boolean z11;
        g81 g81Var;
        String str;
        boolean z12;
        i32 i32VarA;
        ex0 ex0Var;
        if (r10Var instanceof l71) {
            l71Var = (l71) r10Var;
            int i2 = l71Var.k;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                l71Var.k = i2 - Integer.MIN_VALUE;
            } else {
                l71Var = new l71(this, r10Var);
            }
        }
        Object objA = l71Var.i;
        Object objF = xz0.f();
        int i3 = l71Var.k;
        if (i3 == 0) {
            n32.b(objA);
            uuidRandomUUID = UUID.randomUUID();
            ex0 ex0Var2 = this.a;
            if (ex0Var2 != null && ex0Var2.E()) {
                t22Var2 = t22Var;
                am1Var2 = am1Var;
                z4 = z;
                f81Var2 = f81Var;
                o71Var = this;
                z3 = z2;
                o71 o71Var5 = o71Var;
                uuid = uuidRandomUUID;
                o71Var2 = o71Var5;
                f81Var3 = f81Var2;
                t22Var3 = t22Var2;
                z5 = z4;
                z6 = z3;
                i = 0;
                if (i != 0) {
                }
                gp gpVarA = am1Var2.a(t22Var3);
                l71Var.a = o71Var2;
                l71Var.b = f81Var3;
                l71Var.c = uuid;
                l71Var.d = null;
                l71Var.e = null;
                l71Var.f = z5;
                l71Var.g = z6;
                l71Var.h = i;
                l71Var.k = 3;
                zp zpVar = new zp(wz0.c(l71Var), 1);
                zpVar.G();
                zpVar.i(new u71(gpVarA));
                gpVarA.L(new x71(zpVar));
                objA = zpVar.A();
                if (objA == xz0.f()) {
                }
                if (objA != objF) {
                }
                return objF;
            }
            ab4 ab4Var = this.f;
            if (ab4Var != null) {
                l71Var.a = this;
                l71Var.b = t22Var;
                l71Var.c = am1Var;
                l71Var.d = f81Var;
                l71Var.e = uuidRandomUUID;
                l71Var.f = z;
                l71Var.g = z2;
                l71Var.k = 1;
                objA = if1.a((if1) ab4Var, (r10) l71Var);
                if (objA != objF) {
                    o71Var = this;
                    z3 = z2;
                    t22Var2 = t22Var;
                    z4 = z;
                    am1Var2 = am1Var;
                    f81Var2 = f81Var;
                }
                return objF;
            }
            o71Var = this;
            z3 = z2;
            t22Var2 = t22Var;
            z4 = z;
            am1Var2 = am1Var;
            f81Var2 = f81Var;
            if (!z7 || Log.isLoggable("GoogleMobileAdsNetwork", 2)) {
                o71 o71Var6 = o71Var;
                uuid = uuidRandomUUID;
                o71Var2 = o71Var6;
                f81Var3 = f81Var2;
                t22Var3 = t22Var2;
                z5 = z4;
                z6 = z3;
                i = 1;
            } else {
                o71 o71Var52 = o71Var;
                uuid = uuidRandomUUID;
                o71Var2 = o71Var52;
                f81Var3 = f81Var2;
                t22Var3 = t22Var2;
                z5 = z4;
                z6 = z3;
                i = 0;
            }
            if (i != 0) {
                uuid.getClass();
                l71Var.a = o71Var2;
                l71Var.b = t22Var3;
                l71Var.c = am1Var2;
                l71Var.d = f81Var3;
                l71Var.e = uuid;
                l71Var.f = z5;
                l71Var.g = z6;
                l71Var.h = i;
                l71Var.k = 2;
                o71Var2.getClass();
                Object objA2 = o71Var2.a("onNetworkRequest", uuid, ae4.a(t22Var3), l71Var);
                if (objA2 != xz0.f()) {
                    objA2 = j03.a;
                }
                if (objA2 != objF) {
                }
                return objF;
            }
            gp gpVarA2 = am1Var2.a(t22Var3);
            l71Var.a = o71Var2;
            l71Var.b = f81Var3;
            l71Var.c = uuid;
            l71Var.d = null;
            l71Var.e = null;
            l71Var.f = z5;
            l71Var.g = z6;
            l71Var.h = i;
            l71Var.k = 3;
            zp zpVar2 = new zp(wz0.c(l71Var), 1);
            zpVar2.G();
            zpVar2.i(new u71(gpVarA2));
            gpVarA2.L(new x71(zpVar2));
            objA = zpVar2.A();
            if (objA == xz0.f()) {
            }
            if (objA != objF) {
            }
            return objF;
        }
        if (i3 != 1) {
            if (i3 == 2) {
                i = l71Var.h;
                z6 = l71Var.g;
                z5 = l71Var.f;
                uuid = l71Var.e;
                f81Var3 = (f81) l71Var.d;
                am1Var2 = (am1) l71Var.c;
                t22Var3 = (t22) l71Var.b;
                o71Var2 = l71Var.a;
                n32.b(objA);
                gp gpVarA22 = am1Var2.a(t22Var3);
                l71Var.a = o71Var2;
                l71Var.b = f81Var3;
                l71Var.c = uuid;
                l71Var.d = null;
                l71Var.e = null;
                l71Var.f = z5;
                l71Var.g = z6;
                l71Var.h = i;
                l71Var.k = 3;
                zp zpVar22 = new zp(wz0.c(l71Var), 1);
                zpVar22.G();
                zpVar22.i(new u71(gpVarA22));
                gpVarA22.L(new x71(zpVar22));
                objA = zpVar22.A();
                if (objA == xz0.f()) {
                    t40.c(l71Var);
                }
                if (objA != objF) {
                    ja4Var = (ja4) objA;
                    if (!(ja4Var instanceof i01)) {
                    }
                }
                return objF;
            }
            if (i3 == 3) {
                i = l71Var.h;
                z6 = l71Var.g;
                boolean z13 = l71Var.f;
                UUID uuid3 = (UUID) l71Var.c;
                f81 f81Var6 = (f81) l71Var.b;
                o71 o71Var7 = l71Var.a;
                n32.b(objA);
                o71Var2 = o71Var7;
                f81Var3 = f81Var6;
                uuid = uuid3;
                z5 = z13;
                ja4Var = (ja4) objA;
                if (!(ja4Var instanceof i01)) {
                    return (i01) ja4Var;
                }
                ja4Var.getClass();
                h32Var = (h32) ((q01) ja4Var).b;
                if (f81Var3 == null || (ep3Var = f81Var3.f) == null) {
                    f81Var4 = f81Var3;
                    o71Var3 = o71Var2;
                    if (i != 0) {
                    }
                    z10 = z5;
                    o71Var4 = o71Var3;
                    o71Var4.getClass();
                    int iE = h32Var2.e();
                    if (300 > iE) {
                    }
                    if (h32Var2.m()) {
                    }
                    Map mapT = dc1.t(h32Var2.l());
                    g81Var = new g81();
                    g81Var.a = h32Var2.e();
                    g81Var.b = h32Var2.n();
                    h32Var2.u().toString();
                    if (z11) {
                    }
                    ex0 ex0Var3 = o71Var4.a;
                    if (ex0Var3 == null) {
                    }
                    if (str != null) {
                    }
                    if (z12) {
                    }
                    if (z12) {
                    }
                    mapT.getClass();
                    g81Var.c.clear();
                    g81Var.c.putAll(mapT);
                    return new q01(g81Var.a());
                }
                Map mapT2 = dc1.t(h32Var.l());
                LinkedHashMap linkedHashMap = new LinkedHashMap(cc1.e(mapT2.size()));
                for (Map.Entry entry : mapT2.entrySet()) {
                    Object key = entry.getKey();
                    List listF0 = es2.F0((CharSequence) entry.getValue(), new String[]{","}, false, 0, 6, (Object) null);
                    ArrayList arrayList = new ArrayList(uv.w(listF0, 10));
                    Iterator it = listF0.iterator();
                    while (it.hasNext()) {
                        arrayList.add(es2.a1((String) it.next()).toString());
                    }
                    linkedHashMap.put(key, arrayList);
                }
                l71Var.a = o71Var2;
                l71Var.b = f81Var3;
                l71Var.c = uuid;
                l71Var.d = h32Var;
                l71Var.f = z5;
                l71Var.g = z6;
                l71Var.h = i;
                l71Var.k = 4;
                if (((xm3) ep3Var).a((Map) linkedHashMap, (r10) l71Var) != objF) {
                    z8 = z5;
                    uuid2 = uuid;
                    f81Var5 = f81Var3;
                    o71Var3 = o71Var2;
                    f81Var4 = f81Var5;
                    uuid = uuid2;
                    z5 = z8;
                    if (i != 0) {
                    }
                    z10 = z5;
                    o71Var4 = o71Var3;
                    o71Var4.getClass();
                    int iE2 = h32Var2.e();
                    if (300 > iE2) {
                    }
                    if (h32Var2.m()) {
                    }
                    Map mapT3 = dc1.t(h32Var2.l());
                    g81Var = new g81();
                    g81Var.a = h32Var2.e();
                    g81Var.b = h32Var2.n();
                    h32Var2.u().toString();
                    if (z11) {
                    }
                    ex0 ex0Var32 = o71Var4.a;
                    if (ex0Var32 == null) {
                    }
                    if (str != null) {
                    }
                    if (z12) {
                    }
                    if (z12) {
                    }
                    mapT3.getClass();
                    g81Var.c.clear();
                    g81Var.c.putAll(mapT3);
                    return new q01(g81Var.a());
                }
                return objF;
            }
            if (i3 != 4) {
                if (i3 != 5) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z9 = l71Var.g;
                z10 = l71Var.f;
                h32Var2 = (h32) l71Var.c;
                o71Var4 = l71Var.a;
                n32.b(objA);
                o71Var4.getClass();
                int iE22 = h32Var2.e();
                z11 = 300 > iE22 && iE22 < 400;
                if (h32Var2.m() && (!z11 || z9)) {
                    h32Var2.close();
                    return new k01(h32Var2.e(), h32Var2.n());
                }
                Map mapT32 = dc1.t(h32Var2.l());
                g81Var = new g81();
                g81Var.a = h32Var2.e();
                g81Var.b = h32Var2.n();
                h32Var2.u().toString();
                if (z11) {
                    g81Var.f = h32.k(h32Var2, "Location", (String) null, 2, (Object) null);
                }
                ex0 ex0Var322 = o71Var4.a;
                str = ex0Var322 == null ? (String) ex0Var322.a("gads:html_body_header", "X-Afma-Is-Html-Response", yr.o) : null;
                if (str != null || str.length() == 0 || !z10 || h32Var2.a() == null || mapT32.isEmpty()) {
                    z12 = false;
                } else {
                    for (Map.Entry entry2 : mapT32.entrySet()) {
                        if (as2.z((String) entry2.getKey(), str, true) && Boolean.parseBoolean((String) entry2.getValue())) {
                            z12 = true;
                            break;
                        }
                    }
                    z12 = false;
                }
                if (z12) {
                    hs3.a().a.b.g = true;
                }
                if (z12 || (ex0Var = o71Var4.a) == null || !((Boolean) ex0Var.a("gads:enable_normalization_before_body", Boolean.FALSE, yr.b)).booleanValue()) {
                    try {
                        i32VarA = h32Var2.a();
                        if (i32VarA != null || (bArrBytes = i32VarA.bytes()) == null) {
                            byte[] bArrBytes = new byte[0];
                        }
                        g81Var.d = new p53(bArrBytes);
                    } catch (Exception e) {
                        return new j01(e, null, null, 6);
                    }
                } else {
                    o20 o20Var = o71Var4.c;
                    m71 m71Var = new m71(h32Var2, null);
                    sb0 sb0Var = sb0.a;
                    o20Var.getClass();
                    sb0Var.getClass();
                    g81Var.e = zn.b(o20Var, sb0Var, (s20) null, new vs3(m71Var, null), 2, (Object) null);
                }
                mapT32.getClass();
                g81Var.c.clear();
                g81Var.c.putAll(mapT32);
                return new q01(g81Var.a());
            }
            i = l71Var.h;
            z6 = l71Var.g;
            z8 = l71Var.f;
            h32Var = (h32) l71Var.d;
            uuid2 = (UUID) l71Var.c;
            f81Var5 = (f81) l71Var.b;
            o71Var3 = l71Var.a;
            n32.b(objA);
            f81Var4 = f81Var5;
            uuid = uuid2;
            z5 = z8;
            if (i != 0) {
                i32 i32VarA2 = h32Var.a();
                if (i32VarA2 != null) {
                    try {
                        byte[] bArrBytes2 = i32VarA2.bytes();
                        a aVarP = h32Var.p();
                        b bVar = i32.Companion;
                        h32 h32VarC2 = aVarP.b(bVar.h(bArrBytes2, i32VarA2.contentType())).c();
                        h32VarC = h32Var.p().b(bVar.h(bArrBytes2, i32VarA2.contentType())).c();
                        h32Var = h32VarC2;
                    } catch (Exception e2) {
                        return new j01(e2, null, null, 6);
                    }
                } else {
                    h32VarC = h32Var;
                }
                uuid.getClass();
                l71Var.a = o71Var3;
                l71Var.b = f81Var4;
                l71Var.c = h32VarC;
                l71Var.d = null;
                l71Var.f = z5;
                l71Var.g = z6;
                l71Var.k = 5;
                if (o71Var3.a(h32Var, uuid, (r10) l71Var) != objF) {
                    boolean z14 = z6;
                    h32Var2 = h32VarC;
                    z9 = z14;
                }
                return objF;
            }
            z9 = z6;
            h32Var2 = h32Var;
            z10 = z5;
            o71Var4 = o71Var3;
            o71Var4.getClass();
            int iE222 = h32Var2.e();
            if (300 > iE222) {
            }
            if (h32Var2.m()) {
            }
            Map mapT322 = dc1.t(h32Var2.l());
            g81Var = new g81();
            g81Var.a = h32Var2.e();
            g81Var.b = h32Var2.n();
            h32Var2.u().toString();
            if (z11) {
            }
            ex0 ex0Var3222 = o71Var4.a;
            if (ex0Var3222 == null) {
            }
            if (str != null) {
                z12 = false;
            }
            if (z12) {
            }
            if (z12) {
                i32VarA = h32Var2.a();
                if (i32VarA != null) {
                    byte[] bArrBytes3 = new byte[0];
                    g81Var.d = new p53(bArrBytes3);
                }
            }
            mapT322.getClass();
            g81Var.c.clear();
            g81Var.c.putAll(mapT322);
            return new q01(g81Var.a());
        }
        z3 = l71Var.g;
        z4 = l71Var.f;
        uuidRandomUUID = l71Var.e;
        f81Var2 = (f81) l71Var.d;
        am1Var2 = (am1) l71Var.c;
        t22Var2 = (t22) l71Var.b;
        o71Var = l71Var.a;
        n32.b(objA);
        z7 = ((Boolean) objA).booleanValue();
        if (z7) {
        }
        o71 o71Var62 = o71Var;
        uuid = uuidRandomUUID;
        o71Var2 = o71Var62;
        f81Var3 = f81Var2;
        t22Var3 = t22Var2;
        z5 = z4;
        z6 = z3;
        i = 1;
        if (i != 0) {
        }
        gp gpVarA222 = am1Var2.a(t22Var3);
        l71Var.a = o71Var2;
        l71Var.b = f81Var3;
        l71Var.c = uuid;
        l71Var.d = null;
        l71Var.e = null;
        l71Var.f = z5;
        l71Var.g = z6;
        l71Var.h = i;
        l71Var.k = 3;
        zp zpVar222 = new zp(wz0.c(l71Var), 1);
        zpVar222.G();
        zpVar222.i(new u71(gpVarA222));
        gpVarA222.L(new x71(zpVar222));
        objA = zpVar222.A();
        if (objA == xz0.f()) {
        }
        if (objA != objF) {
        }
        return objF;
    }

    @Override // defpackage.dm3
    public final Object a(sl1 sl1Var) {
        long jS;
        a aVarH = new a().h(new a70(this.d));
        ex0 ex0Var = this.a;
        if (ex0Var != null) {
            jS = ex0Var.C();
        } else {
            a aVar = s80.b;
            jS = u80.s(20, defpackage.w80.e);
        }
        this.h = aVarH.e(s80.y(jS), TimeUnit.MILLISECONDS).c();
        return j03.a;
    }

    @Override // defpackage.dm3
    public final Object a(int i, long j, m8 m8Var) {
        long jS;
        a aVarH = new a().h(new a70(this.d));
        ex0 ex0Var = this.a;
        if (ex0Var != null) {
            jS = ex0Var.C();
        } else {
            a aVar = s80.b;
            jS = u80.s(20, defpackage.w80.e);
        }
        this.i = aVarH.e(s80.y(jS), TimeUnit.MILLISECONDS).g(new zy(i, j, TimeUnit.MINUTES)).c();
        return j03.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, UUID uuid, JsonObject jsonObject, r10 r10Var) {
        b71 b71Var;
        ng1 ng1Var;
        JsonObject jsonObject2;
        if (r10Var instanceof b71) {
            b71Var = (b71) r10Var;
            int i = b71Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                b71Var.e = i - Integer.MIN_VALUE;
            } else {
                b71Var = new b71(this, r10Var);
            }
        }
        Object obj = b71Var.c;
        Object objF = xz0.f();
        int i2 = b71Var.e;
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
            ng1Var = this.g;
            b71Var.a = jsonObject3;
            b71Var.b = ng1Var;
            b71Var.e = 1;
            if (ng1Var.c(null, b71Var) == objF) {
                return objF;
            }
            jsonObject2 = jsonObject3;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1Var = b71Var.b;
            jsonObject2 = b71Var.a;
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

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00f8, code lost:
    
        if (r14.a("onNetworkRequestError", r1, r4, r2) == r3) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0159, code lost:
    
        if (r4.a("onNetworkResponseBody", r14, r1, r2) == r3) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(h32 h32Var, UUID uuid, r10 r10Var) {
        c71 c71Var;
        UUID uuid2;
        h32 h32Var2;
        o71 o71Var;
        UUID uuid3;
        i32 i32VarA;
        String strString;
        if (r10Var instanceof c71) {
            c71Var = (c71) r10Var;
            int i = c71Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                c71Var.f = i - Integer.MIN_VALUE;
            } else {
                c71Var = new c71(this, r10Var);
            }
        }
        Object obj = c71Var.d;
        Object objF = xz0.f();
        int i2 = c71Var.f;
        if (i2 == 0) {
            n32.b(obj);
            JsonObject jsonObject = new JsonObject();
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.z("code", Integer.valueOf(h32Var.e()));
            j03 j03Var = j03.a;
            jsonObject.x("firstline", jsonObject2);
            pu0 pu0VarL = h32Var.l();
            if (pu0VarL.size() > 0) {
                JsonArray jsonArray = new JsonArray();
                Iterator it = pu0VarL.iterator();
                while (it.hasNext()) {
                    defpackage.lo1 lo1Var = (defpackage.lo1) it.next();
                    JsonObject jsonObject3 = new JsonObject();
                    jsonObject3.B("name", (String) lo1Var.c());
                    jsonObject3.B("value", (String) lo1Var.d());
                    jsonArray.x(jsonObject3);
                }
                j03 j03Var2 = j03.a;
                jsonObject.x("headers", jsonArray);
            }
            c71Var.a = this;
            c71Var.b = h32Var;
            c71Var.c = uuid;
            c71Var.f = 1;
            if (a("onNetworkResponse", uuid, jsonObject, c71Var) != objF) {
                uuid2 = uuid;
                h32Var2 = h32Var;
            }
            return objF;
        }
        if (i2 == 1) {
            UUID uuid4 = c71Var.c;
            h32Var2 = c71Var.b;
            o71 o71Var2 = c71Var.a;
            n32.b(obj);
            uuid2 = uuid4;
            this = o71Var2;
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    n32.b(obj);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            uuid3 = c71Var.c;
            h32Var2 = c71Var.b;
            o71Var = c71Var.a;
            n32.b(obj);
            i32VarA = h32Var2.a();
            if (i32VarA == null && (strString = i32VarA.string()) != null) {
                if (es2.f0(strString)) {
                    return j03.a;
                }
                JsonObject jsonObject4 = new JsonObject();
                jsonObject4.z("bodylength", fn.c(strString.length()));
                if (strString.length() < 10000) {
                    byte[] bytes = strString.getBytes(defpackage.zs.b);
                    bytes.getClass();
                    jsonObject4.B("body", Base64.encodeToString(bytes, 0));
                } else {
                    defpackage.wx3 wx3Var = o21.f;
                    jsonObject4.B("bodydigest", defpackage.wx3.m(strString));
                }
                j03 j03Var3 = j03.a;
                c71Var.a = null;
                c71Var.b = null;
                c71Var.c = null;
                c71Var.f = 3;
            } else {
                return j03.a;
            }
        }
        int iE = h32Var2.e();
        if (200 > iE || iE >= 300) {
            JsonObject jsonObject5 = new JsonObject();
            jsonObject5.B("error_description", h32Var2.n());
            j03 j03Var4 = j03.a;
            c71Var.a = this;
            c71Var.b = h32Var2;
            c71Var.c = uuid2;
            c71Var.f = 2;
        }
        o71Var = this;
        uuid3 = uuid2;
        i32VarA = h32Var2.a();
        if (i32VarA == null) {
        }
        return j03.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c1, code lost:
    
        if (r7 == r1) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dm3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, Map map, r10 r10Var) {
        d71 d71Var;
        a aVarC;
        String str2;
        Object obj;
        a aVar;
        if (r10Var instanceof d71) {
            d71Var = (d71) r10Var;
            int i = d71Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                d71Var.g = i - Integer.MIN_VALUE;
            } else {
                d71Var = new d71(this, r10Var);
            }
        }
        Object obj2 = d71Var.e;
        Object objF = xz0.f();
        int i2 = d71Var.g;
        if (i2 == 0) {
            n32.b(obj2);
            aVarC = new a().p(str).c();
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    aVarC.a((String) entry.getKey(), (String) entry.getValue());
                }
            }
            vg4 vg4Var = this.b;
            d71Var.a = this;
            d71Var.b = aVarC;
            d71Var.c = aVarC;
            str2 = "User-Agent";
            d71Var.d = "User-Agent";
            d71Var.g = 1;
            Object objA = vg4Var.a(d71Var);
            if (objA != objF) {
                obj = objA;
                aVar = aVarC;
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
        String str3 = d71Var.d;
        aVarC = d71Var.c;
        aVar = d71Var.b;
        o71 o71Var = d71Var.a;
        n32.b(obj2);
        str2 = str3;
        this = o71Var;
        obj = obj2;
        aVarC.a(str2, (String) obj);
        t22 t22VarB = aVar.b();
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        d71Var.a = null;
        d71Var.b = null;
        d71Var.c = null;
        d71Var.d = null;
        d71Var.g = 2;
        this.getClass();
        Object objA2 = this.a("onNetworkRequest", uuidRandomUUID, ae4.a(t22VarB), d71Var);
        if (objA2 != xz0.f()) {
            objA2 = j03.a;
        }
    }

    @Override // defpackage.dm3
    public final Object a(f81 f81Var, s80 s80Var, ja2 ja2Var) {
        return defpackage.dm3.b(this, f81Var, s80Var, true, ja2Var, 16);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // defpackage.dm3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(URL url, ss0 ss0Var, r10 r10Var) {
        e71 e71Var;
        URL url2;
        o71 o71Var;
        e12 e12Var;
        boolean z;
        e12 e12Var2;
        t22 t22Var;
        if (r10Var instanceof e71) {
            e71Var = (e71) r10Var;
            int i = e71Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                e71Var.f = i - Integer.MIN_VALUE;
            } else {
                e71Var = new e71(this, r10Var);
            }
        }
        e71 e71Var2 = e71Var;
        Object objA = e71Var2.d;
        Object objF = xz0.f();
        int i2 = e71Var2.f;
        if (i2 == 0) {
            n32.b(objA);
            ex0 ex0Var = this.a;
            ts0 ts0Var = ex0Var != null ? new ts0(ss0Var, ex0Var) : null;
            e12 e12Var3 = new e12();
            am1 am1VarC = this.h;
            if (ts0Var != null) {
                if (am1VarC == null) {
                    vz0.l("okHttpClient");
                    am1VarC = null;
                }
                am1VarC = am1VarC.B().b(ts0Var).c();
            } else if (am1VarC == null) {
                vz0.l("okHttpClient");
                am1VarC = null;
            }
            e12Var3.a = am1VarC;
            e12Var3.a = am1VarC.B().i(false).j(false).c();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ArrayList arrayList = new ArrayList();
            url.getClass();
            if (url != null) {
                if (arrayList.isEmpty()) {
                    url2 = url;
                } else {
                    String string = url.toString();
                    string.getClass();
                    Uri.Builder builderBuildUpon = Uri.parse(string).buildUpon();
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        defpackage.lo1 lo1Var = (defpackage.lo1) obj;
                        builderBuildUpon.appendQueryParameter((String) lo1Var.a(), (String) lo1Var.b());
                    }
                    url2 = new URL(builderBuildUpon.build().toString());
                }
                f81 f81Var = new f81(url2, "GET", dc1.v(linkedHashMap), null, null, null);
                e71Var2.a = this;
                e71Var2.b = e12Var3;
                e71Var2.c = false;
                e71Var2.f = 1;
                Object objA2 = a(f81Var, (Map) null, (r10) e71Var2);
                if (objA2 != objF) {
                    o71Var = this;
                    e12Var = e12Var3;
                    objA = objA2;
                    z = false;
                }
                return objF;
            }
            t72.a("HttpRequest.Builder: URL must be set before calling build()");
            return null;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            t22Var = (t22) e71Var2.b;
            e12Var2 = (e12) e71Var2.a;
            n32.b(objA);
            ja4 ja4Var = (ja4) objA;
            Splitter splitter = f01.a;
            f01.a(new g71(e12Var2, t22Var));
            return ja4Var;
        }
        boolean z2 = e71Var2.c;
        e12 e12Var4 = (e12) e71Var2.b;
        o71 o71Var2 = (o71) e71Var2.a;
        n32.b(objA);
        z = z2;
        e12Var = e12Var4;
        o71Var = o71Var2;
        t22 t22VarH = ((f81) objA).h();
        Splitter splitter2 = f01.a;
        f01.a(new f71(e12Var, t22VarH));
        am1 am1Var = (am1) e12Var.a;
        e71Var2.a = e12Var;
        e71Var2.b = t22VarH;
        e71Var2.f = 2;
        objA = o71Var.a(t22VarH, am1Var, false, (f81) null, z, (r10) e71Var2);
        if (objA != objF) {
            e12Var2 = e12Var;
            t22Var = t22VarH;
            ja4 ja4Var2 = (ja4) objA;
            Splitter splitter3 = f01.a;
            f01.a(new g71(e12Var2, t22Var));
            return ja4Var2;
        }
        return objF;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // defpackage.dm3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(URL url, r10 r10Var) {
        h71 h71Var;
        a aVarQ;
        o71 o71Var;
        String str;
        am1 am1Var;
        if (r10Var instanceof h71) {
            h71Var = (h71) r10Var;
            int i = h71Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                h71Var.f = i - Integer.MIN_VALUE;
            } else {
                h71Var = new h71(this, r10Var);
            }
        }
        h71 h71Var2 = h71Var;
        Object objA = h71Var2.d;
        Object objF = xz0.f();
        int i2 = h71Var2.f;
        if (i2 == 0) {
            n32.b(objA);
            aVarQ = new a().q(url);
            vg4 vg4Var = this.b;
            h71Var2.a = this;
            h71Var2.b = aVarQ;
            h71Var2.c = "User-Agent";
            h71Var2.f = 1;
            objA = vg4Var.a(h71Var2);
            if (objA != objF) {
                o71Var = this;
                str = "User-Agent";
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(objA);
                return objA;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        str = h71Var2.c;
        aVarQ = h71Var2.b;
        o71Var = h71Var2.a;
        n32.b(objA);
        t22 t22VarB = aVarQ.a(str, (String) objA).e().b();
        am1 am1Var2 = o71Var.i;
        if (am1Var2 == null && (am1Var2 = o71Var.h) == null) {
            vz0.l("okHttpClient");
            am1Var = null;
        } else {
            am1Var = am1Var2;
        }
        h71Var2.a = null;
        h71Var2.b = null;
        h71Var2.c = null;
        h71Var2.f = 2;
        Object objA2 = o71Var.a(t22VarB, am1Var, false, (f81) null, true, (r10) h71Var2);
        return objA2 == objF ? objF : objA2;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // defpackage.dm3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(f81 f81Var, s80 s80Var, Map map, boolean z, boolean z2, r10 r10Var) {
        i71 i71Var;
        am1 am1VarC;
        e12 e12Var;
        t22 t22Var;
        e12 e12Var2;
        if (r10Var instanceof i71) {
            i71Var = (i71) r10Var;
            int i = i71Var.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                i71Var.h = i - Integer.MIN_VALUE;
            } else {
                i71Var = new i71(this, r10Var);
            }
        }
        i71 i71Var2 = i71Var;
        Object objA = i71Var2.f;
        Object objF = xz0.f();
        int i2 = i71Var2.h;
        if (i2 == 0) {
            n32.b(objA);
            if (!z ? (am1VarC = this.h) == null : (am1VarC = this.i) == null && (am1VarC = this.h) == null) {
                vz0.l("okHttpClient");
                am1VarC = null;
            }
            e12Var = new e12();
            if (s80Var != null) {
                am1VarC = am1VarC.B().e(s80.y(s80Var.W()), TimeUnit.MILLISECONDS).c();
            }
            e12Var.a = am1VarC;
            if (!z2) {
                e12Var.a = am1VarC.B().i(false).j(false).c();
            }
            i71Var2.a = this;
            i71Var2.b = f81Var;
            i71Var2.c = e12Var;
            i71Var2.d = z;
            i71Var2.e = z2;
            i71Var2.h = 1;
            objA = a(f81Var, map, (r10) i71Var2);
            if (objA != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            t22Var = (t22) i71Var2.b;
            e12Var2 = (e12) i71Var2.a;
            n32.b(objA);
            ja4 ja4Var = (ja4) objA;
            Splitter splitter = f01.a;
            f01.a(new k71(e12Var2, t22Var));
            return ja4Var;
        }
        z2 = i71Var2.e;
        z = i71Var2.d;
        e12 e12Var3 = i71Var2.c;
        f81Var = (f81) i71Var2.b;
        o71 o71Var = (o71) i71Var2.a;
        n32.b(objA);
        e12Var = e12Var3;
        this = o71Var;
        boolean z3 = z;
        f81 f81Var2 = f81Var;
        t22 t22VarH = ((f81) objA).h();
        Splitter splitter2 = f01.a;
        f01.a(new j71(e12Var, t22VarH));
        am1 am1Var = (am1) e12Var.a;
        i71Var2.a = e12Var;
        i71Var2.b = t22VarH;
        i71Var2.c = null;
        i71Var2.h = 2;
        objA = this.a(t22VarH, am1Var, z3, f81Var2, z2, (r10) i71Var2);
        if (objA != objF) {
            t22Var = t22VarH;
            e12Var2 = e12Var;
            ja4 ja4Var2 = (ja4) objA;
            Splitter splitter3 = f01.a;
            f01.a(new k71(e12Var2, t22Var));
            return ja4Var2;
        }
        return objF;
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

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(f81 f81Var, Map map, r10 r10Var) {
        a71 a71Var;
        String str;
        e81 e81Var;
        if (r10Var instanceof a71) {
            a71Var = (a71) r10Var;
            int i = a71Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                a71Var.g = i - Integer.MIN_VALUE;
            } else {
                a71Var = new a71(this, r10Var);
            }
        }
        Object obj = a71Var.e;
        Object objF = xz0.f();
        int i2 = a71Var.g;
        Map mapA = null;
        if (i2 == 0) {
            n32.b(obj);
            uv uvVar = this.e;
            if (uvVar != null) {
                String string = f81Var.a.toString();
                string.getClass();
                mapA = uvVar.a(Uri.parse(string));
            }
            f81Var.getClass();
            e81 e81Var2 = new e81(f81Var);
            vg4 vg4Var = this.b;
            a71Var.a = map;
            a71Var.b = mapA;
            a71Var.c = e81Var2;
            a71Var.d = "User-Agent";
            a71Var.g = 1;
            Object objA = vg4Var.a(a71Var);
            if (objA == objF) {
                return objF;
            }
            obj = objA;
            str = "User-Agent";
            e81Var = e81Var2;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = a71Var.d;
            e81Var = a71Var.c;
            Map map2 = a71Var.b;
            Map map3 = a71Var.a;
            n32.b(obj);
            mapA = map2;
            map = map3;
        }
        e81 e81VarA = e81Var.a(str, (String) obj);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                e81VarA.a((String) entry.getKey(), (String) entry.getValue());
            }
        }
        if (mapA != null) {
            for (Map.Entry entry2 : mapA.entrySet()) {
                e81VarA.a((String) entry2.getKey(), (String) entry2.getValue());
            }
        }
        return e81VarA.a();
    }

    @Override // defpackage.dm3
    public final void a(uv uvVar) {
        uvVar.getClass();
        this.e = uvVar;
    }

    @Override // defpackage.dm3
    public final void a(ab4 ab4Var) {
        ab4Var.getClass();
        this.f = ab4Var;
    }
}
