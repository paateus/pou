package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.appopen.AppOpenAdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import com.google.android.libraries.ads.mobile.sdk.iconad.IconAdRequest;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAdRequest;
import com.google.gson.JsonObject;
import defpackage.d94;
import defpackage.gg4;
import defpackage.hc4;
import defpackage.id4;
import defpackage.ja4;
import defpackage.la4;
import defpackage.md4;
import defpackage.ng1;
import java.io.Closeable;
import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class im2 {
    public final r1 a;
    public final e9 b;
    public final defpackage.cj3 c;
    public final d94 d;
    public final Context e;
    public final md4 f;
    public final g83 g;
    public final defpackage.kj3 h;
    public final defpackage.kj3 i;
    public final ng1 j;
    public volatile boolean k;
    public final ConcurrentHashMap l;

    public im2(r1 r1Var, e9 e9Var, defpackage.cj3 cj3Var, d94 d94Var, Context context, md4 md4Var, g83 g83Var, defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2) {
        r1Var.getClass();
        e9Var.getClass();
        cj3Var.getClass();
        d94Var.getClass();
        context.getClass();
        md4Var.getClass();
        g83Var.getClass();
        vl3Var.getClass();
        vl3Var2.getClass();
        this.a = r1Var;
        this.b = e9Var;
        this.c = cj3Var;
        this.d = d94Var;
        this.e = context;
        this.f = md4Var;
        this.g = g83Var;
        this.h = vl3Var;
        this.i = vl3Var2;
        this.j = tg1.b(false, 1, (Object) null);
        this.l = new ConcurrentHashMap();
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0253 A[Catch: all -> 0x022d, TRY_LEAVE, TryCatch #5 {all -> 0x022d, blocks: (B:85:0x021a, B:87:0x0221, B:89:0x0225, B:91:0x0229, B:94:0x0230, B:96:0x0234, B:98:0x0238, B:100:0x023c, B:101:0x023d, B:102:0x0242, B:103:0x0243, B:104:0x024a, B:105:0x024b, B:106:0x0252, B:107:0x0253), top: B:176:0x021a }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02dd A[Catch: all -> 0x004c, LOOP:0: B:128:0x02d7->B:130:0x02dd, LOOP_END, TryCatch #4 {all -> 0x004c, blocks: (B:15:0x0047, B:127:0x02cd, B:128:0x02d7, B:130:0x02dd, B:131:0x02e7), top: B:174:0x0047 }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02fa A[Catch: all -> 0x0306, TryCatch #2 {all -> 0x0306, blocks: (B:138:0x02f3, B:140:0x02fa, B:142:0x02fe, B:144:0x0302, B:147:0x0309, B:149:0x030d, B:151:0x0311, B:153:0x0315, B:154:0x0316, B:155:0x031b, B:156:0x031c, B:157:0x0323, B:158:0x0324, B:159:0x032b, B:160:0x032c), top: B:170:0x02f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x032c A[Catch: all -> 0x0306, TRY_LEAVE, TryCatch #2 {all -> 0x0306, blocks: (B:138:0x02f3, B:140:0x02fa, B:142:0x02fe, B:144:0x0302, B:147:0x0309, B:149:0x030d, B:151:0x0311, B:153:0x0315, B:154:0x0316, B:155:0x031b, B:156:0x031c, B:157:0x0323, B:158:0x0324, B:159:0x032b, B:160:0x032c), top: B:170:0x02f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0205 A[Catch: all -> 0x007e, LOOP:1: B:77:0x01ff->B:79:0x0205, LOOP_END, TryCatch #7 {all -> 0x007e, blocks: (B:27:0x0079, B:76:0x01f5, B:77:0x01ff, B:79:0x0205, B:80:0x020f), top: B:179:0x0079 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0221 A[Catch: all -> 0x022d, TryCatch #5 {all -> 0x022d, blocks: (B:85:0x021a, B:87:0x0221, B:89:0x0225, B:91:0x0229, B:94:0x0230, B:96:0x0234, B:98:0x0238, B:100:0x023c, B:101:0x023d, B:102:0x0242, B:103:0x0243, B:104:0x024a, B:105:0x024b, B:106:0x0252, B:107:0x0253), top: B:176:0x021a }] */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v24, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v30, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v46, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v12, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v6, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v25, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v28, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8, types: [ads_mobile_sdk.rr3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(im2 im2Var, jk2 jk2Var, boolean z, r10 r10Var) {
        ol2 ol2Var;
        int i;
        Object obj;
        jk2 jk2Var2;
        Iterator it;
        rr3 rr3VarA;
        rr3 rr3Var;
        rr3 rr3Var2;
        ?? r4;
        tu2 tu2VarA;
        tu2 tu2Var;
        ?? r3;
        ?? r42;
        ?? r5;
        r1 r1Var;
        pl2 pl2Var;
        ?? r0;
        im2 im2Var2;
        tu2 tu2Var2;
        Iterator it2;
        r1 r1Var2;
        pl2 pl2Var2;
        im2 im2Var3;
        Iterator it3;
        rr3 rr3Var3;
        im2 im2Var4 = im2Var;
        if (r10Var instanceof ol2) {
            ol2Var = (ol2) r10Var;
            int i2 = ol2Var.g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ol2Var.g = i2 - Integer.MIN_VALUE;
            } else {
                ol2Var = new ol2(im2Var4, r10Var);
            }
        }
        Object objA = ol2Var.e;
        Object objF = xz0.f();
        switch (ol2Var.g) {
            case 0:
                n32.b(objA);
                ek2 ek2Var = (ek2) ((gg4) im2Var4.i.get());
                Iterator it4 = ek2Var.g.values().iterator();
                while (it4.hasNext()) {
                    a.a(((ko) it4.next()).h, (CancellationException) null, 1, (Object) null);
                }
                ek2Var.g.clear();
                i = (z && ((k30) ((hr) im2Var4.f).k.get()).w().w().contains(s00.API_PERSISTENT_CACHE)) ? 1 : 0;
                mh0 data = ((defpackage.n40) im2Var4.a.a.get()).getData();
                ol2Var.a = im2Var4;
                ol2Var.b = jk2Var;
                ol2Var.d = i;
                ol2Var.g = 1;
                Object objR = rh0.r(data, ol2Var);
                if (objR != objF) {
                    obj = objR;
                    jk2Var2 = jk2Var;
                    im2Var4.getClass();
                    it = ((o1) obj).A().values().iterator();
                    int i3 = 0;
                    while (it.hasNext()) {
                        Iterator it5 = ((rx0) it.next()).v().values().iterator();
                        int iX = 0;
                        while (it5.hasNext()) {
                            iX += ((j9) it5.next()).x();
                        }
                        i3 += iX;
                    }
                    g83 g83Var = im2Var4.g;
                    s11 s11Var = s11.CUI_NAME_PERSISTENT_CACHE_CLEAR;
                    List listL = tv.l();
                    ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
                    if (hs3.b().a != null) {
                        tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                        try {
                            uj2 uj2VarE = hs3.a().e();
                            s8 s8VarV = kk2.v();
                            s8VarV.getClass();
                            s8VarV.getClass();
                            jk2Var2.getClass();
                            s8VarV.j(jk2Var2);
                            s8VarV.h(i3);
                            vz0 vz0VarB = s8VarV.b();
                            vz0VarB.getClass();
                            uj2VarE.N = (kk2) vz0VarB;
                            if (i != 0) {
                                ol2Var.a = im2Var4;
                                ol2Var.b = tu2VarA;
                                ol2Var.c = tu2VarA;
                                ol2Var.g = 2;
                                objA = im2Var4.a((r10) ol2Var);
                                tu2VarA = tu2VarA;
                                if (objA != objF) {
                                    r42 = tu2VarA;
                                    r5 = tu2VarA;
                                    r1Var = im2Var4.a;
                                    pl2Var = new pl2((String) objA);
                                    ol2Var.a = im2Var4;
                                    ol2Var.b = r5;
                                    ol2Var.c = r42;
                                    ol2Var.g = 3;
                                    tu2VarA = r5;
                                    if (r1Var.a(pl2Var, ol2Var) != objF) {
                                        tu2Var = r42;
                                        r3 = r5;
                                        it2 = im2Var4.b.a().iterator();
                                        while (it2.hasNext()) {
                                            ((File) it2.next()).delete();
                                        }
                                        j03 j03Var = j03.a;
                                        fu.a(tu2Var, (Throwable) null);
                                        return j03.a;
                                    }
                                }
                            } else {
                                r1 r1Var3 = im2Var4.a;
                                ql2 ql2Var = ql2.a;
                                ol2Var.a = im2Var4;
                                ol2Var.b = tu2VarA;
                                ol2Var.c = tu2VarA;
                                ol2Var.g = 4;
                                tu2VarA = tu2VarA;
                                if (r1Var3.a(ql2Var, ol2Var) != objF) {
                                    tu2Var = tu2VarA;
                                    r3 = tu2Var;
                                    it2 = im2Var4.b.a().iterator();
                                    while (it2.hasNext()) {
                                    }
                                    j03 j03Var2 = j03.a;
                                    fu.a(tu2Var, (Throwable) null);
                                    return j03.a;
                                }
                            }
                        } catch (Throwable th) {
                            th = th;
                            tu2Var = tu2VarA;
                            tu2Var2 = tu2VarA;
                            try {
                                tu2Var2.b(th);
                                if (th instanceof la4) {
                                    throw th;
                                }
                                if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                    tu2Var2.a(th);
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
                    } else {
                        rr3VarA = hs3.a(s11Var, tv.l(), true);
                        try {
                            uj2 uj2VarE2 = hs3.a().e();
                            s8 s8VarV2 = kk2.v();
                            s8VarV2.getClass();
                            s8VarV2.getClass();
                            jk2Var2.getClass();
                            s8VarV2.j(jk2Var2);
                            s8VarV2.h(i3);
                            vz0 vz0VarB2 = s8VarV2.b();
                            vz0VarB2.getClass();
                            uj2VarE2.N = (kk2) vz0VarB2;
                            if (i != 0) {
                                ol2Var.a = im2Var4;
                                ol2Var.b = rr3VarA;
                                ol2Var.c = rr3VarA;
                                ol2Var.g = 5;
                                objA = im2Var4.a((r10) ol2Var);
                                if (objA != objF) {
                                    r4 = rr3VarA;
                                    r1Var2 = im2Var4.a;
                                    pl2Var2 = new pl2((String) objA);
                                    ol2Var.a = im2Var4;
                                    ol2Var.b = rr3VarA;
                                    ol2Var.c = r4;
                                    ol2Var.g = 6;
                                    if (r1Var2.a(pl2Var2, ol2Var) != objF) {
                                        rr3Var = r4;
                                        rr3Var2 = rr3VarA;
                                        it3 = im2Var4.b.a().iterator();
                                        while (it3.hasNext()) {
                                            ((File) it3.next()).delete();
                                        }
                                        j03 j03Var3 = j03.a;
                                        fu.a(rr3Var, (Throwable) null);
                                        return j03.a;
                                    }
                                }
                            } else {
                                r1 r1Var4 = im2Var4.a;
                                ql2 ql2Var2 = ql2.a;
                                ol2Var.a = im2Var4;
                                ol2Var.b = rr3VarA;
                                ol2Var.c = rr3VarA;
                                ol2Var.g = 7;
                                if (r1Var4.a(ql2Var2, ol2Var) != objF) {
                                    rr3Var = rr3VarA;
                                    rr3Var2 = rr3Var;
                                    it3 = im2Var4.b.a().iterator();
                                    while (it3.hasNext()) {
                                    }
                                    j03 j03Var32 = j03.a;
                                    fu.a(rr3Var, (Throwable) null);
                                    return j03.a;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            rr3Var = rr3VarA;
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
                            } catch (Throwable th3) {
                                try {
                                    throw th3;
                                } finally {
                                }
                            }
                        }
                    }
                }
                return objF;
            case 1:
                int i4 = ol2Var.d;
                jk2Var2 = (jk2) ol2Var.b;
                im2 im2Var5 = ol2Var.a;
                n32.b(objA);
                i = i4;
                im2Var4 = im2Var5;
                obj = objA;
                im2Var4.getClass();
                it = ((o1) obj).A().values().iterator();
                int i32 = 0;
                while (it.hasNext()) {
                }
                g83 g83Var2 = im2Var4.g;
                s11 s11Var2 = s11.CUI_NAME_PERSISTENT_CACHE_CLEAR;
                List listL2 = tv.l();
                ks3 ks3Var2 = new ks3(new n03(), new tn1(), new m33(), new zb());
                if (hs3.b().a != null) {
                }
                break;
            case 2:
                r42 = ol2Var.c;
                r5 = (rr3) ol2Var.b;
                im2Var4 = ol2Var.a;
                try {
                    n32.b(objA);
                    r5 = r5;
                    r1Var = im2Var4.a;
                    pl2Var = new pl2((String) objA);
                    ol2Var.a = im2Var4;
                    ol2Var.b = r5;
                    ol2Var.c = r42;
                    ol2Var.g = 3;
                    tu2VarA = r5;
                    if (r1Var.a(pl2Var, ol2Var) != objF) {
                    }
                    return objF;
                } catch (Throwable th4) {
                    th = th4;
                    tu2Var = r42;
                    r3 = r5;
                    tu2Var2 = r3;
                    tu2Var2.b(th);
                    if (th instanceof la4) {
                    }
                }
                break;
            case 3:
                r0 = ol2Var.c;
                r3 = (rr3) ol2Var.b;
                im2Var2 = ol2Var.a;
                im2 im2Var6 = im2Var2;
                tu2Var = r0;
                im2Var4 = im2Var6;
                try {
                    n32.b(objA);
                    it2 = im2Var4.b.a().iterator();
                    while (it2.hasNext()) {
                    }
                    j03 j03Var22 = j03.a;
                    fu.a(tu2Var, (Throwable) null);
                    return j03.a;
                } catch (Throwable th5) {
                    th = th5;
                    tu2Var2 = r3;
                    tu2Var2.b(th);
                    if (th instanceof la4) {
                    }
                }
                break;
            case 4:
                r0 = ol2Var.c;
                r3 = (rr3) ol2Var.b;
                im2Var2 = ol2Var.a;
                im2 im2Var62 = im2Var2;
                tu2Var = r0;
                im2Var4 = im2Var62;
                n32.b(objA);
                it2 = im2Var4.b.a().iterator();
                while (it2.hasNext()) {
                }
                j03 j03Var222 = j03.a;
                fu.a(tu2Var, (Throwable) null);
                return j03.a;
            case 5:
                r4 = ol2Var.c;
                rr3VarA = (rr3) ol2Var.b;
                im2Var4 = ol2Var.a;
                try {
                    n32.b(objA);
                    r4 = r4;
                    r1Var2 = im2Var4.a;
                    pl2Var2 = new pl2((String) objA);
                    ol2Var.a = im2Var4;
                    ol2Var.b = rr3VarA;
                    ol2Var.c = r4;
                    ol2Var.g = 6;
                    if (r1Var2.a(pl2Var2, ol2Var) != objF) {
                    }
                    return objF;
                } catch (Throwable th6) {
                    th = th6;
                    rr3Var = r4;
                    rr3Var2 = rr3VarA;
                    rr3VarA = rr3Var2;
                    rr3VarA.b(th);
                    if (th instanceof la4) {
                    }
                }
                break;
            case 6:
                ?? r02 = ol2Var.c;
                rr3Var2 = (rr3) ol2Var.b;
                im2Var3 = ol2Var.a;
                rr3Var3 = r02;
                im2 im2Var7 = im2Var3;
                rr3Var = rr3Var3;
                im2Var4 = im2Var7;
                try {
                    n32.b(objA);
                    it3 = im2Var4.b.a().iterator();
                    while (it3.hasNext()) {
                    }
                    j03 j03Var322 = j03.a;
                    fu.a(rr3Var, (Throwable) null);
                    return j03.a;
                } catch (Throwable th7) {
                    th = th7;
                    rr3VarA = rr3Var2;
                    rr3VarA.b(th);
                    if (th instanceof la4) {
                    }
                }
                break;
            case 7:
                ?? r03 = ol2Var.c;
                rr3Var2 = (rr3) ol2Var.b;
                im2Var3 = ol2Var.a;
                rr3Var3 = r03;
                im2 im2Var72 = im2Var3;
                rr3Var = rr3Var3;
                im2Var4 = im2Var72;
                n32.b(objA);
                it3 = im2Var4.b.a().iterator();
                while (it3.hasNext()) {
                }
                j03 j03Var3222 = j03.a;
                fu.a(rr3Var, (Throwable) null);
                return j03.a;
            default:
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:162|(1:(4:(1:(1:(2:14|15)(4:16|164|17|113))(8:21|166|22|23|24|153|83|(8:85|(2:87|(1:89))|90|(1:92)(1:93)|94|95|96|97)(6:99|100|(1:45)(1:46)|47|(4:50|157|51|(4:(1:(1:55)(1:56))|57|96|97)(15:58|(1:60)(1:61)|62|160|63|64|158|65|(1:67)(1:70)|(1:72)(1:73)|74|75|(1:77)(1:78)|79|(5:82|24|153|83|(0)(0))))|111)))(7:27|151|28|29|157|51|(0)(0))|163|120|(4:122|(1:126)|129|(2:131|(2:133|(1:135)(2:136|137))(2:138|139))(2:140|141))(1:142))(3:32|33|34))(3:37|38|(2:40|111))|41|155|42|43|(0)(0)|47|(0)|111|(2:(0)|(1:150))) */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0283, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0284, code lost:
    
        r5 = r8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0140 A[Catch: all -> 0x0245, TryCatch #4 {all -> 0x0245, blocks: (B:51:0x0119, B:55:0x012e, B:57:0x0132, B:58:0x0140, B:62:0x0162, B:75:0x0198, B:79:0x01a3, B:105:0x024a, B:109:0x0255), top: B:157:0x0119 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01e5 A[Catch: all -> 0x0281, TryCatch #2 {all -> 0x0281, blocks: (B:83:0x01e1, B:85:0x01e5, B:87:0x01ed, B:89:0x0204, B:90:0x0218, B:94:0x022b, B:99:0x023f, B:47:0x00ee), top: B:153:0x01e1 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x023f A[Catch: all -> 0x0281, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x0281, blocks: (B:83:0x01e1, B:85:0x01e5, B:87:0x01ed, B:89:0x0204, B:90:0x0218, B:94:0x022b, B:99:0x023f, B:47:0x00ee), top: B:153:0x01e1 }] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r8v0, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:82:0x01d5 -> B:24:0x0079). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(j53 j53Var, String str, r10 r10Var) {
        vl2 vl2Var;
        j53 j53Var2;
        String str2;
        ?? A;
        rr3 rr3Var;
        int i;
        im2 im2Var;
        Closeable closeable;
        mm2 mm2Var;
        j53 j53Var3;
        String str3;
        int i2;
        Closeable closeable2;
        vl2 vl2Var2;
        rr3 rr3Var2;
        d9 d9Var;
        om2 om2Var;
        long jCurrentTimeMillis;
        long jW;
        e12 e12Var;
        e12 e12Var2;
        om2 om2Var2;
        Closeable closeable3;
        q01 q01Var;
        Throwable th;
        rr3 rr3Var3;
        Object objA;
        im2 im2Var2 = this;
        if (r10Var instanceof vl2) {
            vl2Var = (vl2) r10Var;
            int i3 = vl2Var.n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                vl2Var.n = i3 - Integer.MIN_VALUE;
            } else {
                vl2Var = new vl2(im2Var2, r10Var);
            }
        }
        Object obj = vl2Var.l;
        Object objF = xz0.f();
        int i4 = vl2Var.n;
        boolean z = true;
        try {
            if (i4 == 0) {
                n32.b(obj);
                vl2Var.a = im2Var2;
                j53Var2 = j53Var;
                vl2Var.b = j53Var2;
                str2 = str;
                vl2Var.c = str2;
                vl2Var.n = 1;
                if (im2Var2.b(vl2Var) == objF) {
                    return objF;
                }
            } else if (i4 != 1) {
                if (i4 == 2) {
                    int i5 = vl2Var.i;
                    mm2 mm2Var2 = (mm2) vl2Var.f;
                    closeable2 = vl2Var.e;
                    rr3 rr3Var4 = vl2Var.d;
                    str3 = (String) vl2Var.c;
                    j53Var3 = (j53) vl2Var.b;
                    im2Var = (im2) vl2Var.a;
                    try {
                        n32.b(obj);
                        i2 = i5;
                        mm2Var = mm2Var2;
                        vl2Var2 = vl2Var;
                        rr3Var2 = rr3Var4;
                        defpackage.lo1 lo1Var = (defpackage.lo1) obj;
                        d9Var = (d9) lo1Var.a();
                        mm2 mm2Var3 = (mm2) lo1Var.b();
                        if (d9Var != null) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        A = closeable2;
                        rr3Var = rr3Var4;
                    }
                } else if (i4 == 3) {
                    long j = vl2Var.k;
                    int i6 = vl2Var.j;
                    int i7 = vl2Var.i;
                    e12 e12Var3 = vl2Var.h;
                    om2 om2Var3 = vl2Var.g;
                    d9Var = (d9) vl2Var.f;
                    A = vl2Var.e;
                    rr3Var = vl2Var.d;
                    String str4 = (String) vl2Var.c;
                    j53 j53Var4 = (j53) vl2Var.b;
                    im2Var = (im2) vl2Var.a;
                    try {
                        n32.b(obj);
                        i = i7;
                        str2 = str4;
                        closeable = A;
                        rr3 rr3Var5 = rr3Var;
                        int i8 = i6;
                        j53Var2 = j53Var4;
                        long j2 = j;
                        om2 om2Var4 = om2Var3;
                        try {
                            if (e12Var3.a == null) {
                                if (im2Var.c.f()) {
                                    defpackage.cj3 cj3Var = im2Var.c;
                                    cj3Var.getClass();
                                    if (!((Boolean) cj3Var.a("gads:pc:enable_auto_refresh_on_claimed_ad", Boolean.TRUE, yr.b)).booleanValue()) {
                                        gg4 gg4Var = (gg4) im2Var.i.get();
                                        String strX = d9Var.x();
                                        strX.getClass();
                                        ((ek2) gg4Var).a(strX);
                                    }
                                }
                                th = null;
                                q01Var = new q01(new eu(new ct1((String) e12Var3.a, om2Var4, i8 != 0, j2), null));
                                closeable2 = closeable;
                                fu.a(closeable2, th);
                                return q01Var;
                            }
                            mm2Var = mm2.MISS_REASON_CORRUPTED;
                            z = true;
                            rr3Var3 = rr3Var5;
                            boolean z2 = i == 0 ? z : false;
                            vl2Var.a = im2Var;
                            vl2Var.b = j53Var2;
                            vl2Var.c = str2;
                            vl2Var.d = rr3Var3;
                            vl2Var.e = closeable;
                            vl2Var.f = mm2Var;
                            vl2Var.g = null;
                            vl2Var.h = null;
                            vl2Var.i = i;
                            vl2Var.n = 2;
                            objA = im2Var.a(j53Var2, str2, z2, (r10) vl2Var);
                            if (objA != objF) {
                                rr3 rr3Var6 = rr3Var3;
                                j53Var3 = j53Var2;
                                obj = objA;
                                str3 = str2;
                                vl2Var2 = vl2Var;
                                rr3Var2 = rr3Var6;
                                Closeable closeable4 = closeable;
                                i2 = i;
                                closeable2 = closeable4;
                                try {
                                    defpackage.lo1 lo1Var2 = (defpackage.lo1) obj;
                                    d9Var = (d9) lo1Var2.a();
                                    mm2 mm2Var32 = (mm2) lo1Var2.b();
                                    if (d9Var != null) {
                                        if (mm2Var == null) {
                                            mm2Var = mm2Var32 == null ? mm2.MISS_REASON_EMPTY : mm2Var32;
                                        }
                                        q01Var = new q01(new eu(null, mm2Var));
                                        th = null;
                                        fu.a(closeable2, th);
                                        return q01Var;
                                    }
                                    try {
                                        try {
                                            String strX2 = d9Var.x();
                                            strX2.getClass();
                                            om2Var = new om2(strX2, j53Var3, str3);
                                            im2Var.d.getClass();
                                            jCurrentTimeMillis = System.currentTimeMillis();
                                            ?? r0 = d9Var.w() < id4.a ? z : 0;
                                            e9 e9Var = im2Var.b;
                                            String strX3 = d9Var.x();
                                            strX3.getClass();
                                            ja4 ja4VarA = e9Var.a(strX3, d9Var.v());
                                            q01 q01Var2 = ja4VarA instanceof q01 ? (q01) ja4VarA : null;
                                            e12Var.a = q01Var2 != null ? (String) q01Var2.b : null;
                                            rk1 rk1Var = rk1.b;
                                            wl2 wl2Var = new wl2(i2 != 0, e12Var, im2Var, om2Var, null);
                                            om2Var3 = om2Var;
                                            vl2Var2.a = im2Var;
                                            vl2Var2.b = j53Var3;
                                            vl2Var2.c = str3;
                                            vl2Var2.d = rr3Var2;
                                            vl2Var2.e = closeable2;
                                            vl2Var2.f = d9Var;
                                            vl2Var2.g = om2Var3;
                                            vl2Var2.h = e12Var;
                                            vl2Var2.i = i2;
                                            vl2Var2.j = r0;
                                            vl2Var2.k = jW;
                                            i8 = r0;
                                            vl2Var2.n = 3;
                                            if (zn.g(rk1Var, wl2Var, vl2Var2) != objF) {
                                                int i9 = i2;
                                                closeable = closeable2;
                                                i = i9;
                                                j53Var2 = j53Var3;
                                                j2 = jW;
                                                rr3Var5 = rr3Var2;
                                                vl2Var = vl2Var2;
                                                str2 = str3;
                                                e12Var3 = e12Var;
                                                om2 om2Var42 = om2Var3;
                                                if (e12Var3.a == null) {
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            e12Var2 = e12Var;
                                            om2Var2 = om2Var;
                                            rk1 rk1Var2 = rk1.b;
                                            wl2 wl2Var2 = new wl2(i2 != 0, e12Var2, im2Var, om2Var2, null);
                                            vl2Var2.a = rr3Var2;
                                            vl2Var2.b = closeable2;
                                            vl2Var2.c = th;
                                            vl2Var2.d = null;
                                            vl2Var2.e = null;
                                            vl2Var2.f = null;
                                            vl2Var2.n = 4;
                                            if (zn.g(rk1Var2, wl2Var2, vl2Var2) != objF) {
                                                closeable3 = closeable2;
                                                throw th;
                                            }
                                            return objF;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        e12Var2 = e12Var;
                                        om2Var2 = om2Var;
                                    }
                                    jW = jCurrentTimeMillis - d9Var.w();
                                    e12Var = new e12();
                                } catch (Throwable th5) {
                                    th = th5;
                                    A = closeable2;
                                    rr3Var = rr3Var2;
                                }
                            }
                            return objF;
                        } catch (Throwable th6) {
                            th = th6;
                            rr3Var = rr3Var5;
                            A = closeable;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                    }
                } else {
                    if (i4 != 4) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    th = (Throwable) vl2Var.c;
                    closeable3 = (Closeable) vl2Var.b;
                    rr3Var2 = (rr3) vl2Var.a;
                    try {
                        n32.b(obj);
                        throw th;
                    } catch (Throwable th8) {
                        th = th8;
                        rr3Var = rr3Var2;
                        A = closeable3;
                    }
                }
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
                } finally {
                }
            } else {
                String str5 = (String) vl2Var.c;
                j53 j53Var5 = (j53) vl2Var.b;
                im2 im2Var3 = (im2) vl2Var.a;
                n32.b(obj);
                j53Var2 = j53Var5;
                str2 = str5;
                im2Var2 = im2Var3;
            }
            s11 s11Var = s11.CUI_NAME_PERSISTENT_CACHE_LOAD;
            WeakHashMap weakHashMap = hs3.a;
            A = hs3.a(s11Var, tv.l(), true);
            i = !im2Var2.c.f() ? 1 : 0;
            im2Var = im2Var2;
            closeable = A;
            mm2Var = null;
            rr3Var3 = A;
            if (i == 0) {
            }
            vl2Var.a = im2Var;
            vl2Var.b = j53Var2;
            vl2Var.c = str2;
            vl2Var.d = rr3Var3;
            vl2Var.e = closeable;
            vl2Var.f = mm2Var;
            vl2Var.g = null;
            vl2Var.h = null;
            vl2Var.i = i;
            vl2Var.n = 2;
            objA = im2Var.a(j53Var2, str2, z2, (r10) vl2Var);
            if (objA != objF) {
            }
            return objF;
        } catch (Exception e) {
            return new j01(e, null, null, 6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0066 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(AdRequest adRequest, j53 j53Var) {
        boolean zE;
        adRequest.getClass();
        j53Var.getClass();
        defpackage.cj3 cj3Var = this.c;
        cj3Var.getClass();
        if (!((Boolean) cj3Var.a("gads:pc:enabled", Boolean.TRUE, yr.b)).booleanValue()) {
            return false;
        }
        int iOrdinal = j53Var.ordinal();
        if (iOrdinal == 1) {
            AppOpenAdRequest appOpenAdRequest = adRequest instanceof AppOpenAdRequest ? (AppOpenAdRequest) adRequest : null;
            if (appOpenAdRequest != null) {
                zE = appOpenAdRequest.E();
                if (!zE) {
                }
            }
            return false;
        }
        if (iOrdinal == 3) {
            IconAdRequest iconAdRequest = adRequest instanceof IconAdRequest ? (IconAdRequest) adRequest : null;
            if (iconAdRequest == null || !iconAdRequest.D() || !iconAdRequest.E().isEmpty()) {
            }
        } else {
            if (iOrdinal != 5) {
                return false;
            }
            NativeAdRequest nativeAdRequest = adRequest instanceof NativeAdRequest ? (NativeAdRequest) adRequest : null;
            if (nativeAdRequest != null) {
                zE = nativeAdRequest.D();
                if (!zE) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009a A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:14:0x0030, B:46:0x00b9, B:50:0x00c0, B:21:0x0043, B:37:0x007d, B:39:0x009a, B:42:0x00a4, B:41:0x00a0), top: B:56:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a0 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:14:0x0030, B:46:0x00b9, B:50:0x00c0, B:21:0x0043, B:37:0x007d, B:39:0x009a, B:42:0x00a4, B:41:0x00a0), top: B:56:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r14v0, types: [ads_mobile_sdk.im2] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10, types: [ng1] */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v5, types: [ads_mobile_sdk.im2] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(r10 r10Var) throws Throwable {
        ul2 ul2Var;
        ng1 ng1Var;
        Throwable th;
        ?? r14;
        im2 im2Var;
        ng1 ng1Var2;
        String packageName;
        int i;
        long longVersionCode;
        long j;
        String str;
        im2 im2Var2;
        ng1 ng1Var3;
        if (r10Var instanceof ul2) {
            ul2Var = (ul2) r10Var;
            int i2 = ul2Var.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ul2Var.e = i2 - Integer.MIN_VALUE;
            } else {
                ul2Var = new ul2(this, r10Var);
            }
        }
        Object obj = ul2Var.c;
        Object objF = xz0.f();
        int i3 = ul2Var.e;
        try {
        } catch (Throwable th2) {
            ng1Var = this;
            th = th2;
        }
        try {
            if (i3 == 0) {
                n32.b(obj);
                if (this.k) {
                    return j03.a;
                }
                ng1Var = this.j;
                ul2Var.a = this;
                ul2Var.b = ng1Var;
                ul2Var.e = 1;
                this = this;
                if (ng1Var.c(null, ul2Var) != objF) {
                }
                return objF;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ng1 ng1Var4 = ul2Var.b;
                    im2Var2 = ul2Var.a;
                    n32.b(obj);
                    ng1Var3 = ng1Var4;
                    im2Var2.k = true;
                    this = ng1Var3;
                    j03 j03Var = j03.a;
                    this.b(null);
                    return j03Var;
                }
                ng1 ng1Var5 = ul2Var.b;
                im2Var = ul2Var.a;
                n32.b(obj);
                ng1Var2 = ng1Var5;
                ul2Var.a = im2Var;
                ul2Var.b = ng1Var2;
                ul2Var.e = 3;
                packageName = im2Var.e.getPackageName();
                PackageInfo packageInfo = im2Var.e.getPackageManager().getPackageInfo(packageName, 0);
                i = Build.VERSION.SDK_INT;
                if (i < 28) {
                    longVersionCode = packageInfo.getLongVersionCode();
                } else {
                    longVersionCode = packageInfo.versionCode;
                }
                j = longVersionCode;
                packageName.getClass();
                str = Build.MODEL;
                str.getClass();
                if (im2Var.a(new up0(packageName, j, str, i), (r10) ul2Var) != objF) {
                    im2Var2 = im2Var;
                    ng1Var3 = ng1Var2;
                    im2Var2.k = true;
                    this = ng1Var3;
                    j03 j03Var2 = j03.a;
                    this.b(null);
                    return j03Var2;
                }
                return objF;
            }
            ng1 ng1Var6 = ul2Var.b;
            im2 im2Var3 = ul2Var.a;
            n32.b(obj);
            ng1Var = ng1Var6;
            r14 = im2Var3;
            if (!r14.k) {
                ul2Var.a = r14;
                ul2Var.b = ng1Var;
                ul2Var.e = 2;
                if (b((im2) r14, (r10) ul2Var) != objF) {
                    im2Var = r14;
                    ng1Var2 = ng1Var;
                    ul2Var.a = im2Var;
                    ul2Var.b = ng1Var2;
                    ul2Var.e = 3;
                    packageName = im2Var.e.getPackageName();
                    PackageInfo packageInfo2 = im2Var.e.getPackageManager().getPackageInfo(packageName, 0);
                    i = Build.VERSION.SDK_INT;
                    if (i < 28) {
                    }
                    j = longVersionCode;
                    packageName.getClass();
                    str = Build.MODEL;
                    str.getClass();
                    if (im2Var.a(new up0(packageName, j, str, i), (r10) ul2Var) != objF) {
                    }
                }
                return objF;
            }
            this = ng1Var;
            j03 j03Var22 = j03.a;
            this.b(null);
            return j03Var22;
        } catch (Throwable th3) {
            th = th3;
            ng1Var.b(null);
            throw th;
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public static java.lang.Object b(ads_mobile_sdk.im2 r16, ads_mobile_sdk.om2 r17, r10 r18) {
        /*
            Method dump skipped, instructions count: 562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ads_mobile_sdk.im2.b(ads_mobile_sdk.im2, ads_mobile_sdk.om2, r10):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c0, code lost:
    
        if (a(r0, r1, false, (r10) r2) == r3) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x019f, code lost:
    
        if (a(r13, r0, (r10) r2) == r3) goto L72;
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object b(im2 im2Var, r10 r10Var) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        hm2 hm2Var;
        long longVersionCode;
        String strY;
        im2 im2Var2;
        int i;
        up0 up0Var;
        String str;
        int i2;
        String str2;
        long j;
        boolean zA;
        jk2 jk2Var;
        im2 im2Var3 = im2Var;
        if (r10Var instanceof hm2) {
            hm2Var = (hm2) r10Var;
            int i3 = hm2Var.k;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                hm2Var.k = i3 - Integer.MIN_VALUE;
            } else {
                hm2Var = new hm2(im2Var3, r10Var);
            }
        }
        Object objR = hm2Var.i;
        Object objF = xz0.f();
        int i4 = hm2Var.k;
        if (i4 == 0) {
            n32.b(objR);
            mh0 data = ((defpackage.n40) im2Var3.a.a.get()).getData();
            hm2Var.a = im2Var3;
            hm2Var.k = 1;
            objR = rh0.r(data, hm2Var);
            if (objR != objF) {
            }
            return objF;
        }
        if (i4 == 1) {
            im2Var3 = hm2Var.a;
            n32.b(objR);
        } else {
            if (i4 == 2) {
                n32.b(objR);
                return j03.a;
            }
            if (i4 != 3) {
                if (i4 == 4) {
                    n32.b(objR);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = hm2Var.g;
            j = hm2Var.h;
            i2 = hm2Var.f;
            str2 = hm2Var.e;
            strY = hm2Var.d;
            str = hm2Var.c;
            up0Var = hm2Var.b;
            im2Var2 = hm2Var.a;
            n32.b(objR);
            zA = vz0.a(str2, objR);
            if (!zA) {
                defpackage.cj3 cj3Var = im2Var2.c;
                cj3Var.getClass();
                ((Boolean) cj3Var.a("gads:pc:enable_consent_hash_validation", Boolean.TRUE, yr.b)).getClass();
            }
            if (vz0.a(str, up0Var.a)) {
                jk2Var = jk2.CLEAR_REASON_PACKAGE_NAME_CHANGE;
            } else if (j != up0Var.b) {
                jk2Var = jk2.CLEAR_REASON_VERSION_CODE_CHANGE;
            } else if (!vz0.a(strY, up0Var.c)) {
                jk2Var = jk2.CLEAR_REASON_DEVICE_MODEL_CHANGE;
            } else if (i != up0Var.d) {
                jk2Var = jk2.CLEAR_REASON_API_VERSION_CHANGE;
            } else {
                defpackage.cj3 cj3Var2 = im2Var2.c;
                cj3Var2.getClass();
                jk2Var = (!((Boolean) cj3Var2.a("gads:pc:enable_consent_hash_validation", Boolean.TRUE, yr.b)).booleanValue() || zA) ? null : jk2.CLEAR_REASON_CONSENT_HASH_CHANGED;
            }
            if (jk2Var == null && i2 == 0) {
                hm2Var.a = null;
                hm2Var.b = null;
                hm2Var.c = null;
                hm2Var.d = null;
                hm2Var.e = null;
                hm2Var.k = 4;
            } else {
                return j03.a;
            }
        }
        o1 o1Var = (o1) objR;
        int i5 = (vz0.a(o1Var, o1.x()) && im2Var3.b.a().isEmpty()) ? 1 : 0;
        if (i5 != 0) {
            return j03.a;
        }
        if (!((k30) ((hr) im2Var3.f).k.get()).w().w().contains(s00.API_PERSISTENT_CACHE)) {
            jk2 jk2Var2 = jk2.CLEAR_REASON_CONSENT_DENIED;
            hm2Var.a = null;
            hm2Var.k = 2;
        } else {
            String packageName = im2Var3.e.getPackageName();
            PackageInfo packageInfo = im2Var3.e.getPackageManager().getPackageInfo(packageName, 0);
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 28) {
                longVersionCode = packageInfo.getLongVersionCode();
            } else {
                longVersionCode = packageInfo.versionCode;
            }
            long j2 = longVersionCode;
            packageName.getClass();
            String str3 = Build.MODEL;
            str3.getClass();
            up0 up0Var2 = new up0(packageName, j2, str3, i6);
            String strZ = o1Var.z();
            long jB = o1Var.B();
            strY = o1Var.y();
            int iV = o1Var.v();
            String strW = o1Var.w();
            hm2Var.a = im2Var3;
            hm2Var.b = up0Var2;
            hm2Var.c = strZ;
            hm2Var.d = strY;
            hm2Var.e = strW;
            hm2Var.f = i5;
            hm2Var.h = jB;
            hm2Var.g = iV;
            hm2Var.k = 3;
            Object objA = im2Var3.a((r10) hm2Var);
            if (objA != objF) {
                im2Var2 = im2Var3;
                i = iV;
                up0Var = up0Var2;
                str = strZ;
                i2 = i5;
                str2 = strW;
                objR = objA;
                j = jB;
                zA = vz0.a(str2, objR);
                if (!zA) {
                }
                if (vz0.a(str, up0Var.a)) {
                }
                if (jk2Var == null) {
                }
                return j03.a;
            }
        }
        return objF;
    }

    public static Object a(im2 im2Var, jk2 jk2Var, r10 r10Var) {
        im2Var.getClass();
        return a(im2Var, jk2Var, false, r10Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00c6, code lost:
    
        if (r0 == r11) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00c6 -> B:27:0x00c9). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(j53 j53Var, String str, boolean z, r10 r10Var) {
        ll2 ll2Var;
        e12 e12Var;
        e12 e12Var2;
        im2 im2Var;
        Collection collection;
        Iterator it;
        if (r10Var instanceof ll2) {
            ll2Var = (ll2) r10Var;
            int i = ll2Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                ll2Var.g = i - Integer.MIN_VALUE;
            } else {
                ll2Var = new ll2(this, r10Var);
            }
        }
        ll2 ll2Var2 = ll2Var;
        Object objG = ll2Var2.e;
        Object objF = xz0.f();
        int i2 = ll2Var2.g;
        if (i2 == 0) {
            n32.b(objG);
            e12 e12Var3 = new e12();
            e12 e12Var4 = new e12();
            this.d.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            ArrayList arrayList = new ArrayList();
            r1 r1Var = this.a;
            nl2 nl2Var = new nl2(arrayList, e12Var3, e12Var4, j53Var, str, this, jCurrentTimeMillis, z);
            ll2Var2.a = this;
            ll2Var2.b = e12Var3;
            ll2Var2.c = e12Var4;
            ll2Var2.d = arrayList;
            ll2Var2.g = 1;
            if (r1Var.a(nl2Var, ll2Var2) != objF) {
                e12Var = e12Var3;
                e12Var2 = e12Var4;
                im2Var = this;
                collection = arrayList;
            }
            return objF;
        }
        if (i2 == 1) {
            Collection collection2 = (List) ll2Var2.d;
            e12Var2 = ll2Var2.c;
            e12Var = ll2Var2.b;
            im2Var = ll2Var2.a;
            n32.b(objG);
            collection = collection2;
        } else {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = (Iterator) ll2Var2.d;
            e12Var2 = ll2Var2.c;
            e12Var = ll2Var2.b;
            im2Var = ll2Var2.a;
            n32.b(objG);
            if (!it.hasNext()) {
                String str2 = (String) it.next();
                ll2Var2.a = im2Var;
                ll2Var2.b = e12Var;
                ll2Var2.c = e12Var2;
                ll2Var2.d = it;
                ll2Var2.g = 2;
                ((ek2) ((gg4) im2Var.i.get())).a(str2);
                objG = zn.g(rk1.b, new rl2(im2Var, str2, null), ll2Var2);
            } else {
                return new defpackage.lo1(e12Var.a, e12Var2.a);
            }
        }
        it = bw.Q(collection).iterator();
        if (!it.hasNext()) {
        }
    }

    public final void a(String str) {
        str.getClass();
        defpackage.wx3 wx3Var = o21.f;
        String strK = defpackage.wx3.k(str);
        if (strK != null) {
            str = strK;
        }
        str.getClass();
        this.l.put(str, Boolean.FALSE);
        ek2 ek2Var = (ek2) ((gg4) this.i.get());
        ek2Var.getClass();
        str.getClass();
        Iterator it = ek2Var.g.entrySet().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            Map.Entry entry = (Map.Entry) next;
            if (vz0.a(((ko) entry.getValue()).a, str)) {
                a.a(((ko) entry.getValue()).h, (CancellationException) null, 1, (Object) null);
                it.remove();
            }
        }
    }

    public final ik2 a(AdRequest adRequest, j53 j53Var) {
        adRequest.getClass();
        j53Var.getClass();
        defpackage.wx3 wx3Var = o21.f;
        String strK = defpackage.wx3.k(adRequest.s());
        if (strK == null) {
            strK = adRequest.s();
        }
        if (vz0.a(this.l.get(strK), Boolean.FALSE)) {
            return ik2.FILL_DISABLED_REASON_WEB_PROPERTY_DISABLED;
        }
        if (!((k30) ((hr) this.f).k.get()).w().w().contains(s00.API_PERSISTENT_CACHE)) {
            return ik2.FILL_DISABLED_REASON_CONSENT_NOT_ALLOWED;
        }
        if (a(j53Var) > 0) {
            defpackage.cj3 cj3Var = this.c;
            cj3Var.getClass();
            nr nrVar = yr.f;
            if (((Number) cj3Var.a("gads:pc:max_total_cached_ads", 10, nrVar)).intValue() > 0) {
                defpackage.cj3 cj3Var2 = this.c;
                cj3Var2.getClass();
                if (((Number) cj3Var2.a("gads:pc:cache_fill_count_per_request", 2, nrVar)).intValue() > 0) {
                    return null;
                }
            }
        }
        return ik2.FILL_DISABLED_REASON_NO_CAPACITY;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006a, code lost:
    
        if (r10 == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r10 r10Var) throws NoSuchAlgorithmException {
        sl2 sl2Var;
        if (r10Var instanceof sl2) {
            sl2Var = (sl2) r10Var;
            int i = sl2Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                sl2Var.d = i - Integer.MIN_VALUE;
            } else {
                sl2Var = new sl2(this, r10Var);
            }
        }
        Object objE = sl2Var.b;
        Object objF = xz0.f();
        int i2 = sl2Var.d;
        if (i2 == 0) {
            n32.b(objE);
            defpackage.dx dxVar = ((g30) ((defpackage.wz3) this.h.get())).C;
            sl2Var.a = this;
            sl2Var.d = 1;
            if (dxVar.h0(sl2Var) != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = sl2Var.a;
            n32.b(objE);
            JsonObject jsonObject = (JsonObject) objE;
            this.getClass();
            jsonObject.getClass();
            Set setEntrySet = jsonObject.entrySet();
            setEntrySet.getClass();
            String strC0 = bw.c0(bw.p0(setEntrySet, new defpackage.us3()), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, kl2.a, 30, (Object) null);
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = strC0.getBytes(defpackage.zs.b);
            bytes.getClass();
            byte[] bArrDigest = messageDigest.digest(bytes);
            bArrDigest.getClass();
            return oj.Y(bArrDigest, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, jl2.a, 30, (Object) null);
        }
        this = sl2Var.a;
        n32.b(objE);
        defpackage.wz3 wz3Var = (defpackage.wz3) this.h.get();
        sl2Var.a = this;
        sl2Var.d = 2;
        g30 g30Var = (g30) wz3Var;
        g30Var.getClass();
        objE = g30.e(g30Var, sl2Var);
    }

    public final int a(j53 j53Var) {
        j53Var.getClass();
        switch (j53Var.ordinal()) {
            case 1:
                defpackage.cj3 cj3Var = this.c;
                cj3Var.getClass();
                return ((Number) cj3Var.a("gads:pc:max_app_open_ads", 2, yr.f)).intValue();
            case 2:
                defpackage.cj3 cj3Var2 = this.c;
                cj3Var2.getClass();
                return ((Number) cj3Var2.a("gads:pc:max_banner_ads", 0, yr.f)).intValue();
            case 3:
                defpackage.cj3 cj3Var3 = this.c;
                cj3Var3.getClass();
                return ((Number) cj3Var3.a("gads:pc:max_icon_ads", 2, yr.f)).intValue();
            case 4:
                defpackage.cj3 cj3Var4 = this.c;
                cj3Var4.getClass();
                return ((Number) cj3Var4.a("gads:pc:max_interstitial_ads", 0, yr.f)).intValue();
            case 5:
                defpackage.cj3 cj3Var5 = this.c;
                cj3Var5.getClass();
                return ((Number) cj3Var5.a("gads:pc:max_native_ads", 2, yr.f)).intValue();
            case 6:
                defpackage.cj3 cj3Var6 = this.c;
                cj3Var6.getClass();
                return ((Number) cj3Var6.a("gads:pc:max_rewarded_ads", 0, yr.f)).intValue();
            case 7:
                defpackage.cj3 cj3Var7 = this.c;
                cj3Var7.getClass();
                return ((Number) cj3Var7.a("gads:pc:max_rewarded_interstitial_ads", 0, yr.f)).intValue();
            case 8:
                defpackage.cj3 cj3Var8 = this.c;
                cj3Var8.getClass();
                return ((Number) cj3Var8.a("gads:pc:max_swipeable_interstitial_ads", 0, yr.f)).intValue();
            default:
                return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(j53 j53Var, String str, r10 r10Var) {
        tl2 tl2Var;
        j9 j9Var;
        if (r10Var instanceof tl2) {
            tl2Var = (tl2) r10Var;
            int i = tl2Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                tl2Var.f = i - Integer.MIN_VALUE;
            } else {
                tl2Var = new tl2(this, r10Var);
            }
        }
        Object objR = tl2Var.d;
        Object objF = xz0.f();
        int i2 = tl2Var.f;
        if (i2 == 0) {
            n32.b(objR);
            mh0 data = ((defpackage.n40) this.a.a.get()).getData();
            tl2Var.a = this;
            tl2Var.b = j53Var;
            tl2Var.c = str;
            tl2Var.f = 1;
            objR = rh0.r(data, tl2Var);
            if (objR == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = tl2Var.c;
            j53Var = tl2Var.b;
            this = tl2Var.a;
            n32.b(objR);
        }
        rx0 rx0Var = (rx0) ((o1) objR).A().get(j53Var.name());
        int i3 = 0;
        if (rx0Var != null && (j9Var = (j9) rx0Var.v().get(str)) != null) {
            this.d.getClass();
            List<d9> list = (List) this.a(j9Var, System.currentTimeMillis()).a();
            if (this.c.f()) {
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    for (d9 d9Var : list) {
                        if (d9Var.y() == b9.AVAILABLE || d9Var.y() == b9.READ) {
                            i3++;
                            if (i3 < 0) {
                                tv.u();
                            }
                        }
                    }
                }
            } else if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (((d9) it.next()).y() == b9.AVAILABLE && (i3 = i3 + 1) < 0) {
                        tv.u();
                    }
                }
            }
            return fn.c(i3);
        }
        return fn.c(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x017f A[Catch: all -> 0x0159, TRY_LEAVE, TryCatch #6 {all -> 0x0159, blocks: (B:96:0x0146, B:98:0x014d, B:100:0x0151, B:102:0x0155, B:105:0x015c, B:107:0x0160, B:109:0x0164, B:111:0x0168, B:112:0x0169, B:113:0x016e, B:114:0x016f, B:115:0x0176, B:116:0x0177, B:117:0x017e, B:118:0x017f), top: B:128:0x0146 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b5 A[Catch: all -> 0x004e, TRY_LEAVE, TryCatch #10 {all -> 0x004e, blocks: (B:22:0x004a, B:35:0x009a, B:44:0x00b0, B:46:0x00b5, B:43:0x00aa), top: B:132:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x013b A[Catch: all -> 0x003a, TRY_LEAVE, TryCatch #7 {all -> 0x003a, blocks: (B:13:0x0035, B:81:0x0120, B:90:0x0136, B:92:0x013b, B:89:0x0130), top: B:125:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x014d A[Catch: all -> 0x0159, TryCatch #6 {all -> 0x0159, blocks: (B:96:0x0146, B:98:0x014d, B:100:0x0151, B:102:0x0155, B:105:0x015c, B:107:0x0160, B:109:0x0164, B:111:0x0168, B:112:0x0169, B:113:0x016e, B:114:0x016f, B:115:0x0176, B:116:0x0177, B:117:0x017e, B:118:0x017f), top: B:128:0x0146 }] */
    /* JADX WARN: Type inference failed for: r1v0, types: [ads_mobile_sdk.om2] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(im2 im2Var, om2 om2Var, r10 r10Var) {
        r10 xl2Var;
        r10 r10VarA;
        r10 r10Var2;
        rr3 rr3VarA;
        rr3 rr3Var;
        rr3 rr3Var2;
        r1 r1Var;
        yl2 yl2Var;
        r10 r10Var3;
        r1 r1Var2;
        yl2 yl2Var2;
        Object j01Var;
        ?? r1 = om2Var;
        if (r10Var instanceof xl2) {
            xl2Var = (xl2) r10Var;
            int i = xl2Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                xl2Var.e = i - Integer.MIN_VALUE;
            } else {
                xl2Var = new xl2(im2Var, r10Var);
            }
        }
        Object obj = xl2Var.c;
        Object objF = xz0.f();
        int i2 = xl2Var.e;
        try {
            if (i2 == 0) {
                n32.b(obj);
                g83 g83Var = im2Var.g;
                s11 s11Var = s11.CUI_NAME_PERSISTENT_CACHE_METADATA_WRITE;
                List listL = tv.l();
                ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
                if (hs3.b().a == null) {
                    r10VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                    try {
                        r1Var2 = im2Var.a;
                        yl2Var2 = new yl2(r1);
                        xl2Var.a = r10VarA;
                        xl2Var.b = r10VarA;
                        xl2Var.e = 1;
                    } catch (Exception e) {
                        e = e;
                        r10Var3 = r10VarA;
                        xl2Var = r10Var3;
                        j01Var = new j01(e, null, null, 6);
                        r1 = r10Var3;
                        if (j01Var instanceof i01) {
                        }
                        fu.a((Closeable) r1, (Throwable) null);
                        return j01Var;
                    } catch (Throwable th) {
                        th = th;
                        r10Var2 = r10VarA;
                        try {
                            r10VarA.b(th);
                            if (!(th instanceof la4)) {
                                if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                    r10VarA.a(th);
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
                    if (r1Var2.a(yl2Var2, xl2Var) != objF) {
                        r10 r10Var4 = r10VarA;
                        xl2Var = r10Var4;
                        r10Var3 = r10Var4;
                        j01Var = new q01(j03.a);
                        r1 = r10Var3;
                        if (j01Var instanceof i01) {
                        }
                        fu.a((Closeable) r1, (Throwable) null);
                    }
                } else {
                    rr3VarA = hs3.a(s11Var, tv.l(), true);
                    try {
                        r1Var = im2Var.a;
                        yl2Var = new yl2(r1);
                        xl2Var.a = rr3VarA;
                        xl2Var.b = rr3VarA;
                        xl2Var.e = 2;
                    } catch (Exception e2) {
                        e = e2;
                        rr3Var = rr3VarA;
                        rr3Var2 = rr3Var;
                        j01Var = new j01(e, null, null, 6);
                        if (j01Var instanceof i01) {
                        }
                        fu.a(rr3Var, (Throwable) null);
                        return j01Var;
                    } catch (Throwable th2) {
                        th = th2;
                        rr3Var = rr3VarA;
                        rr3VarA.b(th);
                        if (th instanceof la4) {
                        }
                    }
                    if (r1Var.a(yl2Var, xl2Var) != objF) {
                        rr3Var = rr3VarA;
                        rr3Var2 = rr3Var;
                        j01Var = new q01(j03.a);
                        if (j01Var instanceof i01) {
                        }
                        fu.a(rr3Var, (Throwable) null);
                    }
                }
                return objF;
            }
            if (i2 == 1) {
                r10Var3 = xl2Var.b;
                xl2Var = xl2Var.a;
                try {
                    n32.b(obj);
                    r10Var3 = r10Var3;
                    j01Var = new q01(j03.a);
                    r1 = r10Var3;
                } catch (Exception e3) {
                    e = e3;
                    j01Var = new j01(e, null, null, 6);
                    r1 = r10Var3;
                    if (j01Var instanceof i01) {
                    }
                    fu.a((Closeable) r1, (Throwable) null);
                    return j01Var;
                }
                if (j01Var instanceof i01) {
                    xs3.a((i01) j01Var, false);
                }
                fu.a((Closeable) r1, (Throwable) null);
            } else {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                rr3Var = xl2Var.b;
                rr3Var2 = xl2Var.a;
                try {
                    try {
                        n32.b(obj);
                        j01Var = new q01(j03.a);
                    } catch (Exception e4) {
                        e = e4;
                        j01Var = new j01(e, null, null, 6);
                        if (j01Var instanceof i01) {
                        }
                        fu.a(rr3Var, (Throwable) null);
                        return j01Var;
                    }
                    if (j01Var instanceof i01) {
                        xs3.a((i01) j01Var, false);
                    }
                    fu.a(rr3Var, (Throwable) null);
                } catch (Throwable th3) {
                    th = th3;
                    rr3VarA = rr3Var2;
                    try {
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
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
            }
            return j01Var;
        } catch (Throwable th4) {
            th = th4;
            r10VarA = xl2Var;
            r10Var2 = r1;
        }
    }

    public final defpackage.lo1 a(j9 j9Var, long j) {
        defpackage.cj3 cj3Var = this.c;
        cj3Var.getClass();
        a aVar = s80.b;
        long jW = ((s80) cj3Var.a("gads:pc:ad_ttl_ms", hc4.a(24, defpackage.w80.g, "gads:pc:ad_ttl_ms", "key"), yr.j)).W();
        long jT = u80.t(j, defpackage.w80.d);
        List listY = j9Var.y();
        listY.getClass();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listY) {
            a aVar2 = s80.b;
            if (s80.o(s80.N(jT, u80.t(((d9) obj).w(), defpackage.w80.d)), jW) <= 0) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        return new defpackage.lo1(arrayList, arrayList2);
    }

    public final Object a(j53 j53Var, String str, String str2, vk2 vk2Var) {
        return a(this, j53Var, str, str2, vk2Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0140, code lost:
    
        if (r1 == r3) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0112 A[Catch: all -> 0x0047, TryCatch #3 {all -> 0x0047, blocks: (B:14:0x0042, B:48:0x0143, B:43:0x010c, B:45:0x0112, B:49:0x0146, B:50:0x0150, B:52:0x0154, B:21:0x0062, B:42:0x0104), top: B:89:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0146 A[Catch: all -> 0x0047, TryCatch #3 {all -> 0x0047, blocks: (B:14:0x0042, B:48:0x0143, B:43:0x010c, B:45:0x0112, B:49:0x0146, B:50:0x0150, B:52:0x0154, B:21:0x0062, B:42:0x0104), top: B:89:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0154 A[Catch: all -> 0x0047, TRY_LEAVE, TryCatch #3 {all -> 0x0047, blocks: (B:14:0x0042, B:48:0x0143, B:43:0x010c, B:45:0x0112, B:49:0x0146, B:50:0x0150, B:52:0x0154, B:21:0x0062, B:42:0x0104), top: B:89:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0140 -> B:48:0x0143). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(im2 im2Var, j53 j53Var, String str, String str2, r10 r10Var) {
        zl2 zl2Var;
        rr3 rr3VarA;
        rr3 rr3Var;
        String str3;
        im2 im2Var2;
        j53 j53Var2;
        String str4;
        String str5;
        String str6;
        String str7;
        rr3 rr3Var2;
        List list;
        im2 im2Var3;
        j53 j53Var3;
        Object q01Var;
        rr3 rr3Var3;
        Iterator it;
        rr3 rr3Var4;
        rr3 rr3Var5;
        if (r10Var instanceof zl2) {
            zl2Var = (zl2) r10Var;
            int i = zl2Var.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                zl2Var.j = i - Integer.MIN_VALUE;
            } else {
                zl2Var = new zl2(im2Var, r10Var);
            }
        }
        Object objG = zl2Var.h;
        Object objF = xz0.f();
        int i2 = zl2Var.j;
        ?? r6 = 2;
        ?? r7 = 1;
        try {
            try {
                try {
                    if (i2 == 0) {
                        n32.b(objG);
                        zl2Var.a = im2Var;
                        zl2Var.b = j53Var;
                        str3 = str;
                        zl2Var.c = str3;
                        zl2Var.d = str2;
                        zl2Var.j = 1;
                        if (im2Var.b(zl2Var) == objF) {
                            return objF;
                        }
                        im2Var2 = im2Var;
                        j53Var2 = j53Var;
                        str4 = str2;
                    } else if (i2 == 1) {
                        str4 = (String) zl2Var.d;
                        str3 = zl2Var.c;
                        j53 j53Var4 = zl2Var.b;
                        im2 im2Var4 = zl2Var.a;
                        n32.b(objG);
                        j53Var2 = j53Var4;
                        im2Var2 = im2Var4;
                    } else if (i2 == 2) {
                        list = (List) zl2Var.g;
                        str7 = zl2Var.f;
                        ?? r62 = zl2Var.e;
                        rr3 rr3Var6 = (rr3) zl2Var.d;
                        str6 = zl2Var.c;
                        j53Var3 = zl2Var.b;
                        im2Var3 = zl2Var.a;
                        n32.b(objG);
                        rr3Var3 = r62;
                        rr3Var2 = rr3Var6;
                        it = bw.Q(list).iterator();
                        rr3Var5 = rr3Var3;
                        rr3Var4 = rr3Var2;
                        if (it.hasNext()) {
                        }
                    } else {
                        if (i2 != 3) {
                            t72.a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        it = (Iterator) zl2Var.g;
                        str7 = zl2Var.f;
                        ?? r63 = zl2Var.e;
                        rr3 rr3Var7 = (rr3) zl2Var.d;
                        str6 = zl2Var.c;
                        j53Var3 = zl2Var.b;
                        im2Var3 = zl2Var.a;
                        n32.b(objG);
                        rr3 rr3Var8 = r63;
                        rr3 rr3Var9 = rr3Var7;
                        rr3Var5 = rr3Var8;
                        rr3Var4 = rr3Var9;
                        if (it.hasNext()) {
                            String str8 = (String) it.next();
                            zl2Var.a = im2Var3;
                            zl2Var.b = j53Var3;
                            zl2Var.c = str6;
                            zl2Var.d = rr3Var4;
                            zl2Var.e = rr3Var5;
                            zl2Var.f = str7;
                            zl2Var.g = it;
                            zl2Var.j = 3;
                            ((ek2) ((gg4) im2Var3.i.get())).a(str8);
                            objG = zn.g(rk1.b, new rl2(im2Var3, str8, null), zl2Var);
                            rr3Var8 = rr3Var5;
                            rr3Var9 = rr3Var4;
                        } else {
                            q01Var = new q01(new om2(str7, j53Var3, str6));
                            r6 = rr3Var5;
                            r7 = rr3Var4;
                            if (q01Var instanceof i01) {
                                xs3.a((i01) q01Var, false);
                            }
                            fu.a((Closeable) r6, (Throwable) null);
                            return q01Var;
                        }
                    }
                    String string = UUID.randomUUID().toString();
                    string.getClass();
                    ja4 ja4VarB = im2Var2.b.b(string, str4);
                    if (!(ja4VarB instanceof i01)) {
                        ja4VarB.getClass();
                        String str9 = (String) ((q01) ja4VarB).b;
                        im2Var2.d.getClass();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        ArrayList arrayList = new ArrayList();
                        r1 r1Var = im2Var2.a;
                        am2 am2Var = new am2(arrayList, im2Var2, j53Var2, jCurrentTimeMillis, str5, string, str9);
                        str6 = str5;
                        str7 = string;
                        zl2Var.a = im2Var2;
                        zl2Var.b = j53Var2;
                        zl2Var.c = str6;
                        zl2Var.d = rr3VarA;
                        zl2Var.e = rr3VarA;
                        zl2Var.f = str7;
                        zl2Var.g = arrayList;
                        zl2Var.j = 2;
                        if (r1Var.a(am2Var, zl2Var) != objF) {
                            rr3 rr3Var10 = rr3VarA;
                            rr3Var2 = rr3Var10;
                            list = arrayList;
                            im2Var3 = im2Var2;
                            j53Var3 = j53Var2;
                            rr3Var3 = rr3Var10;
                            it = bw.Q(list).iterator();
                            rr3Var5 = rr3Var3;
                            rr3Var4 = rr3Var2;
                            if (it.hasNext()) {
                            }
                        }
                        return objF;
                    }
                    q01Var = (i01) ja4VarB;
                    rr3 rr3Var11 = rr3VarA;
                    r7 = rr3Var11;
                    r6 = rr3Var11;
                    if (q01Var instanceof i01) {
                    }
                    fu.a((Closeable) r6, (Throwable) null);
                    return q01Var;
                } catch (Throwable th) {
                    th = th;
                    rr3Var = rr3VarA;
                    try {
                        rr3VarA.b(th);
                        if (!(th instanceof la4)) {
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
                    } finally {
                    }
                }
                str5 = str3;
                s11 s11Var = s11.CUI_NAME_PERSISTENT_CACHE_PUT;
                WeakHashMap weakHashMap = hs3.a;
                rr3VarA = hs3.a(s11Var, tv.l(), true);
            } catch (Exception e) {
                return new j01(e, null, null, 6);
            }
        } catch (Throwable th2) {
            th = th2;
            rr3VarA = r7;
            rr3Var = r6;
        }
    }

    public final Object a(om2 om2Var, vk2 vk2Var) {
        return b(this, om2Var, (r10) vk2Var);
    }

    public final LinkedHashMap a(Map map, long j, List list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            j9 j9Var = (j9) entry.getValue();
            defpackage.lo1 lo1VarA = a(j9Var, j);
            List list2 = (List) lo1VarA.a();
            for (d9 d9Var : (List) lo1VarA.b()) {
                s11 s11Var = s11.CUI_NAME_PERSISTENT_CACHE_EXPIRE;
                WeakHashMap weakHashMap = hs3.a;
                rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
                try {
                    String strX = d9Var.x();
                    strX.getClass();
                    list.add(strX);
                    fu.a(rr3VarA, (Throwable) null);
                } catch (Throwable th) {
                    try {
                        rr3VarA.b(th);
                        if (!(th instanceof la4)) {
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
                    } finally {
                    }
                }
            }
            if (!list2.isEmpty()) {
                vz0.a aVarU = j9Var.u();
                aVarU.getClass();
                x9 x9Var = (x9) aVarU;
                x9Var.getClass();
                List listN = x9Var.n();
                listN.getClass();
                new lo0(listN);
                x9Var.m();
                List listN2 = x9Var.n();
                listN2.getClass();
                new lo0(listN2);
                x9Var.l(list2);
                vz0 vz0VarB = x9Var.b();
                vz0VarB.getClass();
                linkedHashMap.put(str, (j9) vz0VarB);
            }
        }
        return linkedHashMap;
    }

    public static o1 a(o1 o1Var, String str, String str2, String str3) {
        j9 j9Var;
        rx0 rx0Var = (rx0) o1Var.A().get(str);
        if (rx0Var == null || (j9Var = (j9) rx0Var.v().get(str2)) == null) {
            return o1Var;
        }
        List listY = j9Var.y();
        listY.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listY) {
            if (!vz0.a(((d9) obj).x(), str3)) {
                arrayList.add(obj);
            }
        }
        vz0.a aVarU = o1Var.u();
        aVarU.getClass();
        uf ufVar = (uf) aVarU;
        ufVar.getClass();
        if (arrayList.isEmpty()) {
            vz0.a aVarU2 = rx0Var.u();
            aVarU2.getClass();
            uj ujVar = (uj) aVarU2;
            ujVar.getClass();
            Map mapM = ujVar.m();
            mapM.getClass();
            new no0(mapM);
            str2.getClass();
            ujVar.h(str2);
            vz0 vz0VarB = ujVar.b();
            vz0VarB.getClass();
            rx0 rx0Var2 = (rx0) vz0VarB;
            if (rx0Var2.v().isEmpty()) {
                Map mapR = ufVar.r();
                mapR.getClass();
                new no0(mapR);
                str.getClass();
                ufVar.j(str);
            } else {
                Map mapR2 = ufVar.r();
                mapR2.getClass();
                new no0(mapR2);
                str.getClass();
                ufVar.l(str, rx0Var2);
            }
        } else {
            Map mapR3 = ufVar.r();
            mapR3.getClass();
            new no0(mapR3);
            vz0.a aVarU3 = rx0Var.u();
            aVarU3.getClass();
            uj ujVar2 = (uj) aVarU3;
            ujVar2.getClass();
            Map mapM2 = ujVar2.m();
            mapM2.getClass();
            new no0(mapM2);
            vz0.a aVarU4 = j9Var.u();
            aVarU4.getClass();
            x9 x9Var = (x9) aVarU4;
            x9Var.getClass();
            List listN = x9Var.n();
            listN.getClass();
            new lo0(listN);
            x9Var.m();
            List listN2 = x9Var.n();
            listN2.getClass();
            new lo0(listN2);
            x9Var.l(arrayList);
            vz0 vz0VarB2 = x9Var.b();
            vz0VarB2.getClass();
            j9 j9Var2 = (j9) vz0VarB2;
            str2.getClass();
            j9Var2.getClass();
            ujVar2.i(str2, j9Var2);
            vz0 vz0VarB3 = ujVar2.b();
            vz0VarB3.getClass();
            rx0 rx0Var3 = (rx0) vz0VarB3;
            str.getClass();
            rx0Var3.getClass();
            ufVar.l(str, rx0Var3);
        }
        vz0 vz0VarB4 = ufVar.b();
        vz0VarB4.getClass();
        return (o1) vz0VarB4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0176 A[Catch: all -> 0x0150, TRY_LEAVE, TryCatch #0 {all -> 0x0150, blocks: (B:96:0x013d, B:98:0x0144, B:100:0x0148, B:102:0x014c, B:105:0x0153, B:107:0x0157, B:109:0x015b, B:111:0x015f, B:112:0x0160, B:113:0x0165, B:114:0x0166, B:115:0x016d, B:116:0x016e, B:117:0x0175, B:118:0x0176), top: B:123:0x013d }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b0 A[Catch: all -> 0x004c, TRY_LEAVE, TryCatch #7 {all -> 0x004c, blocks: (B:22:0x0048, B:35:0x0095, B:44:0x00ab, B:46:0x00b0, B:43:0x00a5), top: B:124:0x0048 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c3 A[Catch: all -> 0x00cf, TryCatch #11 {all -> 0x00cf, blocks: (B:49:0x00bc, B:51:0x00c3, B:53:0x00c7, B:55:0x00cb, B:58:0x00d2, B:60:0x00d6, B:62:0x00da, B:64:0x00de, B:65:0x00df, B:66:0x00e4, B:67:0x00e5, B:68:0x00ec, B:69:0x00ed, B:70:0x00f4, B:71:0x00f5), top: B:134:0x00bc }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f5 A[Catch: all -> 0x00cf, TRY_LEAVE, TryCatch #11 {all -> 0x00cf, blocks: (B:49:0x00bc, B:51:0x00c3, B:53:0x00c7, B:55:0x00cb, B:58:0x00d2, B:60:0x00d6, B:62:0x00da, B:64:0x00de, B:65:0x00df, B:66:0x00e4, B:67:0x00e5, B:68:0x00ec, B:69:0x00ed, B:70:0x00f4, B:71:0x00f5), top: B:134:0x00bc }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0132 A[Catch: all -> 0x0038, TRY_LEAVE, TryCatch #6 {all -> 0x0038, blocks: (B:13:0x0033, B:81:0x0117, B:90:0x012d, B:92:0x0132, B:89:0x0127), top: B:126:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0144 A[Catch: all -> 0x0150, TryCatch #0 {all -> 0x0150, blocks: (B:96:0x013d, B:98:0x0144, B:100:0x0148, B:102:0x014c, B:105:0x0153, B:107:0x0157, B:109:0x015b, B:111:0x015f, B:112:0x0160, B:113:0x0165, B:114:0x0166, B:115:0x016d, B:116:0x016e, B:117:0x0175, B:118:0x0176), top: B:123:0x013d }] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v23, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(im2 im2Var, r10 r10Var) {
        dm2 dm2Var;
        rr3 rr3VarA;
        rr3 rr3Var;
        rr3 rr3Var2;
        r1 r1Var;
        em2 em2Var;
        tu2 tu2VarA;
        rr3 rr3Var3;
        ?? r2;
        r1 r1Var2;
        em2 em2Var2;
        Object j01Var;
        if (r10Var instanceof dm2) {
            dm2Var = (dm2) r10Var;
            int i = dm2Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                dm2Var.e = i - Integer.MIN_VALUE;
            } else {
                dm2Var = new dm2(im2Var, r10Var);
            }
        }
        Object obj = dm2Var.c;
        Object objF = xz0.f();
        int i2 = dm2Var.e;
        if (i2 == 0) {
            n32.b(obj);
            g83 g83Var = im2Var.g;
            s11 s11Var = s11.CUI_NAME_PERSISTENT_CACHE_METADATA_WRITE;
            List listL = tv.l();
            ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
            if (hs3.b().a == null) {
                tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                try {
                    r1Var2 = im2Var.a;
                    em2Var2 = em2.a;
                    dm2Var.a = tu2VarA;
                    dm2Var.b = tu2VarA;
                    dm2Var.e = 1;
                } catch (Exception e) {
                    e = e;
                    r2 = tu2VarA;
                    rr3Var3 = r2;
                    j01Var = new j01(e, null, null, 6);
                    r2 = r2;
                    if (j01Var instanceof i01) {
                    }
                    fu.a(rr3Var3, (Throwable) null);
                    return j01Var;
                } catch (Throwable th) {
                    th = th;
                    rr3Var3 = tu2VarA;
                    tu2VarA.b(th);
                    if (th instanceof la4) {
                    }
                }
                if (r1Var2.a(em2Var2, dm2Var) != objF) {
                    tu2 tu2Var = tu2VarA;
                    rr3Var3 = tu2Var;
                    r2 = tu2Var;
                    j01Var = new q01(j03.a);
                    r2 = r2;
                    if (j01Var instanceof i01) {
                    }
                    fu.a(rr3Var3, (Throwable) null);
                }
            } else {
                rr3VarA = hs3.a(s11Var, tv.l(), true);
                try {
                    r1Var = im2Var.a;
                    em2Var = em2.a;
                    dm2Var.a = rr3VarA;
                    dm2Var.b = rr3VarA;
                    dm2Var.e = 2;
                } catch (Exception e2) {
                    e = e2;
                    rr3Var2 = rr3VarA;
                    rr3Var = rr3Var2;
                    j01Var = new j01(e, null, null, 6);
                    if (j01Var instanceof i01) {
                    }
                    fu.a(rr3Var, (Throwable) null);
                    return j01Var;
                } catch (Throwable th2) {
                    th = th2;
                    rr3Var = rr3VarA;
                    rr3VarA.b(th);
                    if (th instanceof la4) {
                    }
                }
                if (r1Var.a(em2Var, dm2Var) != objF) {
                    rr3Var2 = rr3VarA;
                    rr3Var = rr3Var2;
                    j01Var = new q01(j03.a);
                    if (j01Var instanceof i01) {
                    }
                    fu.a(rr3Var, (Throwable) null);
                }
            }
            return objF;
        }
        if (i2 == 1) {
            rr3Var3 = dm2Var.b;
            r2 = dm2Var.a;
            try {
                try {
                    n32.b(obj);
                    r2 = r2;
                    j01Var = new q01(j03.a);
                    r2 = r2;
                } catch (Exception e3) {
                    e = e3;
                    j01Var = new j01(e, null, null, 6);
                    r2 = r2;
                    if (j01Var instanceof i01) {
                    }
                    fu.a(rr3Var3, (Throwable) null);
                    return j01Var;
                }
                if (j01Var instanceof i01) {
                    xs3.a((i01) j01Var, false);
                }
                fu.a(rr3Var3, (Throwable) null);
            } catch (Throwable th3) {
                th = th3;
                tu2VarA = r2;
                try {
                    tu2VarA.b(th);
                    if (th instanceof la4) {
                        if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                            tu2VarA.a(th);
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
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            rr3Var = dm2Var.b;
            rr3Var2 = dm2Var.a;
            try {
                try {
                    n32.b(obj);
                    j01Var = new q01(j03.a);
                } catch (Exception e4) {
                    e = e4;
                    j01Var = new j01(e, null, null, 6);
                    if (j01Var instanceof i01) {
                    }
                    fu.a(rr3Var, (Throwable) null);
                    return j01Var;
                }
                if (j01Var instanceof i01) {
                    xs3.a((i01) j01Var, false);
                }
                fu.a(rr3Var, (Throwable) null);
            } catch (Throwable th4) {
                th = th4;
                rr3VarA = rr3Var2;
                try {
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
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
        }
        return j01Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005e, code lost:
    
        if (r6.a(r2, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(up0 up0Var, r10 r10Var) throws NoSuchAlgorithmException {
        fm2 fm2Var;
        if (r10Var instanceof fm2) {
            fm2Var = (fm2) r10Var;
            int i = fm2Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                fm2Var.e = i - Integer.MIN_VALUE;
            } else {
                fm2Var = new fm2(this, r10Var);
            }
        }
        Object objA = fm2Var.c;
        Object objF = xz0.f();
        int i2 = fm2Var.e;
        if (i2 == 0) {
            n32.b(objA);
            fm2Var.a = this;
            fm2Var.b = up0Var;
            fm2Var.e = 1;
            objA = a((r10) fm2Var);
            if (objA != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(objA);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        up0Var = fm2Var.b;
        this = fm2Var.a;
        n32.b(objA);
        r1 r1Var = this.a;
        gm2 gm2Var = new gm2(up0Var, (String) objA);
        fm2Var.a = null;
        fm2Var.b = null;
        fm2Var.e = 2;
    }
}
