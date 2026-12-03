package ads_mobile_sdk;

import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.common.FullScreenContentError;
import com.google.android.libraries.ads.mobile.sdk.common.MediationAdError;
import com.google.android.libraries.ads.mobile.sdk.rewarded.RewardItem;
import com.google.android.libraries.ads.mobile.sdk.rewarded.ServerSideVerificationOptions;
import defpackage.bq3;
import defpackage.cn1;
import defpackage.d94;
import defpackage.la4;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class lt3 implements defpackage.wd3, bq3 {
    public final g83 a;
    public final du1 b;
    public final rb c;
    public final d63 d;
    public final Optional e;
    public final ec3 f;
    public final i2 g;
    public final ks3 h;
    public final int i;
    public final d94 j;
    public final bc3 k;
    public final qs0 l;
    public final eo2 m;
    public final defpackage.kj3 n;
    public final vn o;
    public final Set p;
    public final ex0 q;
    public final t91 r;
    public final p02 s;

    public lt3(g83 g83Var, du1 du1Var, rb rbVar, d63 d63Var, Optional optional, ec3 ec3Var, i2 i2Var, ks3 ks3Var, int i, d94 d94Var, bc3 bc3Var, qs0 qs0Var, eo2 eo2Var, defpackage.vl3 vl3Var, vn vnVar, Set set, ex0 ex0Var, t91 t91Var) {
        g83Var.getClass();
        du1Var.getClass();
        rbVar.getClass();
        d63Var.getClass();
        optional.getClass();
        ec3Var.getClass();
        i2Var.getClass();
        ks3Var.getClass();
        d94Var.getClass();
        bc3Var.getClass();
        qs0Var.getClass();
        eo2Var.getClass();
        vl3Var.getClass();
        vnVar.getClass();
        set.getClass();
        ex0Var.getClass();
        t91Var.getClass();
        this.a = g83Var;
        this.b = du1Var;
        this.c = rbVar;
        this.d = d63Var;
        this.e = optional;
        this.f = ec3Var;
        this.g = i2Var;
        this.h = ks3Var;
        this.i = i;
        this.j = d94Var;
        this.k = bc3Var;
        this.l = qs0Var;
        this.m = eo2Var;
        this.n = vl3Var;
        this.o = vnVar;
        this.p = set;
        this.q = ex0Var;
        this.r = t91Var;
        this.s = new p02(null);
    }

    @Override // defpackage.bq3
    public final Object a(RewardItem rewardItem, r10 r10Var) {
        du1 du1Var = this.b;
        List list = this.g.g0;
        this.j.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        bc3 bc3Var = this.k;
        tn3 tn3Var = bc3Var.a;
        v61[] v61VarArr = bc3.b;
        ServerSideVerificationOptions serverSideVerificationOptions = (ServerSideVerificationOptions) tn3Var.getValue(bc3Var, v61VarArr[0]);
        String strB = serverSideVerificationOptions != null ? serverSideVerificationOptions.b() : null;
        bc3 bc3Var2 = this.k;
        ServerSideVerificationOptions serverSideVerificationOptions2 = (ServerSideVerificationOptions) bc3Var2.a.getValue(bc3Var2, v61VarArr[0]);
        String strA = serverSideVerificationOptions2 != null ? serverSideVerificationOptions2.a() : null;
        du1Var.getClass();
        list.getClass();
        rewardItem.getClass();
        ArrayList arrayList = new ArrayList(uv.w(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String string = ((Uri) it.next()).toString();
            string.getClass();
            String str = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            String strEncode = Uri.encode(strB == null ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : strB);
            strEncode.getClass();
            String strH = as2.H(string, "@gw_rwd_userid@", strEncode, false, 4, (Object) null);
            if (strA != null) {
                str = strA;
            }
            String strEncode2 = Uri.encode(str);
            strEncode2.getClass();
            String strH2 = as2.H(as2.H(strH, "@gw_rwd_custom_data@", strEncode2, false, 4, (Object) null), "@gw_tmstmp@", String.valueOf(jElapsedRealtime), false, 4, (Object) null);
            String strEncode3 = Uri.encode(rewardItem.getType());
            strEncode3.getClass();
            arrayList.add(Uri.parse(as2.H(as2.H(as2.H(strH2, "@gw_rwd_itm@", strEncode3, false, 4, (Object) null), "@gw_rwd_amt@", String.valueOf(rewardItem.getAmount()), false, 4, (Object) null), "@gw_sdkver@", du1Var.b, false, 4, (Object) null)));
        }
        a(this, arrayList);
        return j03.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.bq3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(r10 r10Var) {
        jt3 jt3Var;
        lt3 lt3Var = this;
        if (r10Var instanceof jt3) {
            jt3Var = (jt3) r10Var;
            int i = jt3Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                jt3Var.d = i - Integer.MIN_VALUE;
            } else {
                jt3Var = new jt3(lt3Var, r10Var);
            }
        }
        Object obj = jt3Var.b;
        Object objF = xz0.f();
        int i2 = jt3Var.d;
        if (i2 == 0) {
            n32.b(obj);
            du1 du1Var = lt3Var.b;
            i2 i2Var = lt3Var.g;
            List list = i2Var.j0;
            ec3 ec3Var = lt3Var.f;
            Integer numC = fn.c(lt3Var.i);
            jt3Var.a = lt3Var;
            jt3Var.d = 1;
            Object objA = du1Var.a(list, ec3Var, i2Var, (4080 & 8) != 0 ? null : numC, (4080 & 16) != 0 ? null : null, (4080 & 32) != 0 ? null : null, (4080 & 64) != 0 ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : null, (4080 & 128) != 0 ? null : null, (4080 & 256) != 0 ? null : null, (4080 & 512) != 0 ? null : null, (4080 & 1024) != 0 ? null : null, (4080 & 2048) != 0 ? null : null, (r10) jt3Var);
            if (objA == objF) {
                return objF;
            }
            obj = objA;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lt3Var = jt3Var.a;
            n32.b(obj);
        }
        a(lt3Var, (List) obj);
        return j03.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01a3 A[Catch: all -> 0x017d, TRY_LEAVE, TryCatch #9 {all -> 0x017d, blocks: (B:89:0x016a, B:91:0x0171, B:93:0x0175, B:95:0x0179, B:98:0x0180, B:100:0x0184, B:102:0x0188, B:104:0x018c, B:105:0x018d, B:106:0x0192, B:107:0x0193, B:108:0x019a, B:109:0x019b, B:110:0x01a2, B:111:0x01a3), top: B:133:0x016a }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d1 A[Catch: all -> 0x00dd, TryCatch #8 {all -> 0x00dd, blocks: (B:43:0x00ca, B:45:0x00d1, B:47:0x00d5, B:49:0x00d9, B:52:0x00e0, B:54:0x00e4, B:56:0x00e8, B:58:0x00ec, B:59:0x00ed, B:60:0x00f2, B:61:0x00f3, B:62:0x00fa, B:63:0x00fb, B:64:0x0102, B:65:0x0103), top: B:132:0x00ca }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0103 A[Catch: all -> 0x00dd, TRY_LEAVE, TryCatch #8 {all -> 0x00dd, blocks: (B:43:0x00ca, B:45:0x00d1, B:47:0x00d5, B:49:0x00d9, B:52:0x00e0, B:54:0x00e4, B:56:0x00e8, B:58:0x00ec, B:59:0x00ed, B:60:0x00f2, B:61:0x00f3, B:62:0x00fa, B:63:0x00fb, B:64:0x0102, B:65:0x0103), top: B:132:0x00ca }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0171 A[Catch: all -> 0x017d, TryCatch #9 {all -> 0x017d, blocks: (B:89:0x016a, B:91:0x0171, B:93:0x0175, B:95:0x0179, B:98:0x0180, B:100:0x0184, B:102:0x0188, B:104:0x018c, B:105:0x018d, B:106:0x0192, B:107:0x0193, B:108:0x019a, B:109:0x019b, B:110:0x01a2, B:111:0x01a3), top: B:133:0x016a }] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v15, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    @Override // defpackage.wd3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(r10 r10Var) {
        ht3 ht3Var;
        Object obj;
        Throwable th;
        rr3 rr3Var;
        rr3 rr3Var2;
        rr3 rr3Var3;
        Object objA;
        rr3 rr3Var4;
        rr3 rr3Var5;
        tu2 tu2Var;
        tu2 tu2Var2;
        Closeable closeable;
        Throwable th2;
        Object objA2;
        Closeable closeable2;
        ?? r2;
        lt3 lt3Var = this;
        if (r10Var instanceof ht3) {
            ht3Var = (ht3) r10Var;
            int i = ht3Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                ht3Var.f = i - Integer.MIN_VALUE;
            } else {
                ht3Var = new ht3(lt3Var, r10Var);
            }
        }
        Object obj2 = ht3Var.d;
        Object objF = xz0.f();
        int i2 = ht3Var.f;
        if (i2 == 0) {
            n32.b(obj2);
            g83 g83Var = lt3Var.a;
            s11 s11Var = s11.CUI_NAME_PRESENTATION;
            List listL = tv.l();
            ks3 ks3Var = lt3Var.h;
            if (hs3.b().a == null) {
                tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                try {
                    du1 du1Var = lt3Var.b;
                    i2 i2Var = lt3Var.g;
                    List list = i2Var.V;
                    ec3 ec3Var = lt3Var.f;
                    Integer numC = fn.c(lt3Var.i);
                    ht3Var.a = tu2VarA;
                    ht3Var.b = tu2VarA;
                    ht3Var.c = lt3Var;
                    ht3Var.f = 1;
                    tu2Var = tu2VarA;
                    th2 = null;
                    ht3 ht3Var2 = ht3Var;
                    obj = objF;
                    try {
                        objA2 = du1Var.a(list, ec3Var, i2Var, (4080 & 8) != 0 ? null : numC, (4080 & 16) != 0 ? null : null, (4080 & 32) != 0 ? null : null, (4080 & 64) != 0 ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : null, (4080 & 128) != 0 ? null : null, (4080 & 256) != 0 ? null : null, (4080 & 512) != 0 ? null : null, (4080 & 1024) != 0 ? null : null, (4080 & 2048) != 0 ? null : null, (r10) ht3Var2);
                        if (objA2 != obj) {
                            Closeable closeable3 = tu2Var;
                            closeable2 = closeable3;
                            r2 = closeable3;
                            a(lt3Var, (List) objA2);
                            j03 j03Var = j03.a;
                            fu.a(closeable2, th2);
                            return j03.a;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        tu2Var2 = tu2Var;
                        closeable = tu2Var2;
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
                    }
                } catch (Throwable th4) {
                    th = th4;
                    tu2Var = tu2VarA;
                }
            } else {
                ht3 ht3Var3 = ht3Var;
                obj = objF;
                th = null;
                rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
                try {
                    du1 du1Var2 = lt3Var.b;
                    i2 i2Var2 = lt3Var.g;
                    List list2 = i2Var2.V;
                    ec3 ec3Var2 = lt3Var.f;
                    Integer numC2 = fn.c(lt3Var.i);
                    ht3Var3.a = rr3VarA;
                    ht3Var3.b = rr3VarA;
                    ht3Var3.c = lt3Var;
                    ht3Var3.f = 2;
                    rr3Var = rr3VarA;
                    try {
                        objA = du1Var2.a(list2, ec3Var2, i2Var2, (4080 & 8) != 0 ? null : numC2, (4080 & 16) != 0 ? null : null, (4080 & 32) != 0 ? null : null, (4080 & 64) != 0 ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : null, (4080 & 128) != 0 ? null : null, (4080 & 256) != 0 ? null : null, (4080 & 512) != 0 ? null : null, (4080 & 1024) != 0 ? null : null, (4080 & 2048) != 0 ? null : null, (r10) ht3Var3);
                        if (objA != obj) {
                            rr3Var4 = rr3Var;
                            rr3Var5 = rr3Var4;
                            a(lt3Var, (List) objA);
                            j03 j03Var2 = j03.a;
                            fu.a(rr3Var5, th);
                            return j03.a;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        rr3Var2 = rr3Var;
                        rr3Var3 = rr3Var2;
                        rr3Var3.b(th);
                        if (th instanceof la4) {
                            throw th;
                        }
                        if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                            rr3Var3.a(th);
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
                } catch (Throwable th6) {
                    th = th6;
                    rr3Var = rr3VarA;
                }
            }
            return obj;
        }
        if (i2 == 1) {
            lt3Var = ht3Var.c;
            closeable = ht3Var.b;
            r2 = ht3Var.a;
            try {
                n32.b(obj2);
                closeable2 = closeable;
                objA2 = obj2;
                th2 = null;
                r2 = r2;
            } catch (Throwable th7) {
                th = th7;
                tu2Var2 = r2;
                try {
                    tu2Var2.b(th);
                    if (th instanceof la4) {
                    }
                } finally {
                }
            }
            try {
                a(lt3Var, (List) objA2);
                j03 j03Var3 = j03.a;
                fu.a(closeable2, th2);
                return j03.a;
            } catch (Throwable th8) {
                th = th8;
                closeable = closeable2;
                tu2Var2 = r2;
                tu2Var2.b(th);
                if (th instanceof la4) {
                }
            }
        } else {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lt3Var = ht3Var.c;
            rr3Var2 = ht3Var.b;
            rr3Var4 = ht3Var.a;
            try {
                n32.b(obj2);
                rr3Var5 = rr3Var2;
                objA = obj2;
                th = null;
            } catch (Throwable th9) {
                th = th9;
                rr3Var3 = rr3Var4;
                try {
                    rr3Var3.b(th);
                    if (th instanceof la4) {
                    }
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            try {
                a(lt3Var, (List) objA);
                j03 j03Var22 = j03.a;
                fu.a(rr3Var5, th);
                return j03.a;
            } catch (Throwable th10) {
                th = th10;
                rr3Var2 = rr3Var5;
                rr3Var3 = rr3Var4;
                rr3Var3.b(th);
                if (th instanceof la4) {
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.bq3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(r10 r10Var) {
        kt3 kt3Var;
        lt3 lt3Var = this;
        if (r10Var instanceof kt3) {
            kt3Var = (kt3) r10Var;
            int i = kt3Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                kt3Var.d = i - Integer.MIN_VALUE;
            } else {
                kt3Var = new kt3(lt3Var, r10Var);
            }
        }
        Object obj = kt3Var.b;
        Object objF = xz0.f();
        int i2 = kt3Var.d;
        if (i2 == 0) {
            n32.b(obj);
            du1 du1Var = lt3Var.b;
            i2 i2Var = lt3Var.g;
            List list = i2Var.k0;
            ec3 ec3Var = lt3Var.f;
            Integer numC = fn.c(lt3Var.i);
            kt3Var.a = lt3Var;
            kt3Var.d = 1;
            Object objA = du1Var.a(list, ec3Var, i2Var, (4080 & 8) != 0 ? null : numC, (4080 & 16) != 0 ? null : null, (4080 & 32) != 0 ? null : null, (4080 & 64) != 0 ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : null, (4080 & 128) != 0 ? null : null, (4080 & 256) != 0 ? null : null, (4080 & 512) != 0 ? null : null, (4080 & 1024) != 0 ? null : null, (4080 & 2048) != 0 ? null : null, (r10) kt3Var);
            if (objA == objF) {
                return objF;
            }
            obj = objA;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lt3Var = kt3Var.a;
            n32.b(obj);
        }
        a(lt3Var, (List) obj);
        return j03.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x014c, code lost:
    
        if (r1 == r3) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x0112 -> B:59:0x0114). Please report as a decompilation issue!!! */
    @Override // defpackage.wd3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(r10 r10Var) {
        et3 et3Var;
        String strA;
        Collection arrayList;
        String str;
        Iterator it;
        lt3 lt3Var = this;
        if (r10Var instanceof et3) {
            et3Var = (et3) r10Var;
            int i = et3Var.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                et3Var.h = i - Integer.MIN_VALUE;
            } else {
                et3Var = new et3(lt3Var, r10Var);
            }
        }
        Object objA = et3Var.f;
        Object objF = xz0.f();
        int i2 = et3Var.h;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                lt3Var = et3Var.a;
                n32.b(objA);
                a(lt3Var, (List) objA);
                return j03.a;
            }
            Collection collection = et3Var.e;
            it = et3Var.d;
            arrayList = et3Var.c;
            str = et3Var.b;
            lt3 lt3Var2 = et3Var.a;
            n32.b(objA);
            collection.add((Uri) objA);
            lt3Var = lt3Var2;
            if (it.hasNext()) {
                Uri uri = (Uri) it.next();
                qs0 qs0Var = lt3Var.l;
                is0 is0Var = is0.b;
                Bundle bundle = lt3Var.g.q;
                et3Var.a = lt3Var;
                et3Var.b = str;
                et3Var.c = arrayList;
                et3Var.d = it;
                et3Var.e = arrayList;
                et3Var.h = 1;
                objA = qs0Var.a(uri, is0Var, bundle, et3Var);
                if (objA != objF) {
                    lt3Var2 = lt3Var;
                    collection = arrayList;
                    collection.add((Uri) objA);
                    lt3Var = lt3Var2;
                    if (it.hasNext()) {
                        String str2 = str;
                        du1 du1Var = lt3Var.b;
                        ec3 ec3Var = lt3Var.f;
                        i2 i2Var = lt3Var.g;
                        Integer numC = fn.c(lt3Var.i);
                        et3Var.a = lt3Var;
                        et3Var.b = null;
                        et3Var.c = null;
                        et3Var.d = null;
                        et3Var.e = null;
                        et3Var.h = 2;
                        objA = du1Var.a((List) arrayList, ec3Var, i2Var, (4080 & 8) != 0 ? null : numC, (4080 & 16) != 0 ? null : null, (4080 & 32) != 0 ? null : null, (4080 & 64) != 0 ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : str2, (4080 & 128) != 0 ? null : null, (4080 & 256) != 0 ? null : null, (4080 & 512) != 0 ? null : null, (4080 & 1024) != 0 ? null : null, (4080 & 2048) != 0 ? null : null, (r10) et3Var);
                    }
                }
            }
            return objF;
        }
        n32.b(objA);
        g83 g83Var = lt3Var.a;
        s11 s11Var = s11.CUI_NAME_CLICK;
        List listL = tv.l();
        ks3 ks3Var = lt3Var.h;
        if (hs3.b().a == null) {
            tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
            try {
                strA = lt3Var.c.a(lt3Var.g.v, (View) cn1.b(lt3Var.e));
                fu.a(tu2VarA, (Throwable) null);
            } catch (Throwable th) {
                try {
                    tu2VarA.b(th);
                    if (th instanceof la4) {
                        throw th;
                    }
                    if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                        tu2VarA.a(th);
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
            rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
            try {
                strA = lt3Var.c.a(lt3Var.g.v, (View) cn1.b(lt3Var.e));
                fu.a(rr3VarA, (Throwable) null);
            } catch (Throwable th2) {
                try {
                    rr3VarA.b(th2);
                    if (th2 instanceof la4) {
                        throw th2;
                    }
                    if (!(th2 instanceof dw2) && !(th2 instanceof CancellationException)) {
                        rr3VarA.a(th2);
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
        }
        List list = lt3Var.g.v;
        arrayList = new ArrayList(uv.w(list, 10));
        str = strA;
        it = list.iterator();
        if (it.hasNext()) {
        }
        return objF;
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x01e3, code lost:
    
        if (r1 != r3) goto L72;
     */
    /* JADX WARN: Removed duplicated region for block: B:57:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0150 -> B:61:0x0155). Please report as a decompilation issue!!! */
    @Override // defpackage.wd3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(r10 r10Var) {
        gt3 gt3Var;
        String strB;
        Collection arrayList;
        Iterator it;
        String str;
        boolean z;
        i2 i2Var;
        du1 du1Var;
        ec3 ec3Var;
        List list;
        String str2;
        eo2 eo2Var;
        Integer num;
        lt3 lt3Var = this;
        if (r10Var instanceof gt3) {
            gt3Var = (gt3) r10Var;
            int i = gt3Var.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                gt3Var.k = i - Integer.MIN_VALUE;
            } else {
                gt3Var = new gt3(lt3Var, r10Var);
            }
        }
        Object objA = gt3Var.i;
        Object objF = xz0.f();
        int i2 = gt3Var.k;
        if (i2 == 0) {
            n32.b(objA);
            g83 g83Var = lt3Var.a;
            s11 s11Var = s11.CUI_NAME_IMPRESSION;
            List listL = tv.l();
            ks3 ks3Var = lt3Var.h;
            if (hs3.b().a == null) {
                tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                try {
                    strB = lt3Var.c.b(lt3Var.g.I, (View) cn1.b(lt3Var.e));
                    fu.a(tu2VarA, (Throwable) null);
                } catch (Throwable th) {
                    try {
                        tu2VarA.b(th);
                        if (th instanceof la4) {
                            throw th;
                        }
                        if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                            tu2VarA.a(th);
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
                rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
                try {
                    strB = lt3Var.c.b(lt3Var.g.I, (View) cn1.b(lt3Var.e));
                    fu.a(rr3VarA, (Throwable) null);
                } catch (Throwable th2) {
                    try {
                        rr3VarA.b(th2);
                        if (th2 instanceof la4) {
                            throw th2;
                        }
                        if (!(th2 instanceof dw2) && !(th2 instanceof CancellationException)) {
                            rr3VarA.a(th2);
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
            }
            List list2 = lt3Var.g.I;
            arrayList = new ArrayList(uv.w(list2, 10));
            String str3 = strB;
            it = list2.iterator();
            str = str3;
            if (it.hasNext()) {
            }
            return objF;
        }
        if (i2 == 1) {
            Collection collection = (Collection) gt3Var.e;
            it = (Iterator) gt3Var.d;
            arrayList = gt3Var.c;
            String str4 = (String) gt3Var.b;
            lt3 lt3Var2 = gt3Var.a;
            n32.b(objA);
            collection.add((Uri) objA);
            str = str4;
            lt3Var = lt3Var2;
            if (it.hasNext()) {
                Uri uri = (Uri) it.next();
                qs0 qs0Var = lt3Var.l;
                is0 is0Var = is0.c;
                Bundle bundle = lt3Var.g.q;
                gt3Var.a = lt3Var;
                gt3Var.b = str;
                gt3Var.c = arrayList;
                gt3Var.d = it;
                gt3Var.e = arrayList;
                gt3Var.k = 1;
                Object objA2 = qs0Var.a(uri, is0Var, bundle, gt3Var);
                if (objA2 != objF) {
                    str4 = str;
                    objA = objA2;
                    lt3Var2 = lt3Var;
                    collection = arrayList;
                    collection.add((Uri) objA);
                    str = str4;
                    lt3Var = lt3Var2;
                    if (it.hasNext()) {
                        List list3 = (List) arrayList;
                        du1 du1Var2 = lt3Var.b;
                        ec3 ec3Var2 = lt3Var.f;
                        i2 i2Var2 = lt3Var.g;
                        Integer numC = fn.c(lt3Var.i);
                        eo2 eo2Var2 = lt3Var.m;
                        gt3Var.a = lt3Var;
                        gt3Var.b = du1Var2;
                        gt3Var.c = list3;
                        gt3Var.d = ec3Var2;
                        gt3Var.e = i2Var2;
                        gt3Var.f = numC;
                        gt3Var.g = str;
                        gt3Var.h = eo2Var2;
                        gt3Var.k = 2;
                        ex0 ex0Var = lt3Var.q;
                        ex0Var.getClass();
                        z = true;
                        Object objA3 = !((Boolean) ex0Var.a("gads:enable_impression_sequence:enabled", Boolean.FALSE, yr.b)).booleanValue() ? null : lt3Var.s.a(ct3.a, new dt3(lt3Var, null), gt3Var);
                        if (objA3 != objF) {
                            i2Var = i2Var2;
                            du1Var = du1Var2;
                            ec3Var = ec3Var2;
                            list = list3;
                            str2 = str;
                            objA = objA3;
                            eo2Var = eo2Var2;
                            num = numC;
                            w91 w91Var = (w91) objA;
                            t91 t91Var = lt3Var.r;
                            gt3Var.a = lt3Var;
                            gt3Var.b = null;
                            gt3Var.c = null;
                            gt3Var.d = null;
                            gt3Var.e = null;
                            gt3Var.f = null;
                            gt3Var.g = null;
                            gt3Var.h = null;
                            gt3Var.k = 3;
                            objA = du1Var.a(list, ec3Var, i2Var, (4080 & 8) != 0 ? null : num, (4080 & 16) != 0 ? null : null, (4080 & 32) != 0 ? null : null, (4080 & 64) != 0 ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : str2, (4080 & 128) != 0 ? null : eo2Var, (4080 & 256) != 0 ? null : w91Var, (4080 & 512) != 0 ? null : t91Var, (4080 & 1024) != 0 ? null : null, (4080 & 2048) != 0 ? null : null, (r10) gt3Var);
                        }
                    }
                }
            }
            return objF;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lt3Var = gt3Var.a;
            n32.b(objA);
            z = true;
            List list4 = (List) objA;
            v3 v3Var = (v3) lt3Var.n.get();
            Boolean boolA = fn.a(z);
            d63 d63Var = lt3Var.d;
            d63Var.getClass();
            list4.getClass();
            c63.a(d63Var.c, list4, d63Var.a, d63Var.b, v3Var, boolA, 32);
            return j03.a;
        }
        eo2 eo2Var3 = gt3Var.h;
        String str5 = gt3Var.g;
        Integer num2 = gt3Var.f;
        i2 i2Var3 = (i2) gt3Var.e;
        ec3 ec3Var3 = (ec3) gt3Var.d;
        List list5 = (List) gt3Var.c;
        du1 du1Var3 = (du1) gt3Var.b;
        lt3 lt3Var3 = gt3Var.a;
        n32.b(objA);
        i2Var = i2Var3;
        du1Var = du1Var3;
        ec3Var = ec3Var3;
        list = list5;
        eo2Var = eo2Var3;
        str2 = str5;
        z = true;
        lt3Var = lt3Var3;
        num = num2;
        w91 w91Var2 = (w91) objA;
        t91 t91Var2 = lt3Var.r;
        gt3Var.a = lt3Var;
        gt3Var.b = null;
        gt3Var.c = null;
        gt3Var.d = null;
        gt3Var.e = null;
        gt3Var.f = null;
        gt3Var.g = null;
        gt3Var.h = null;
        gt3Var.k = 3;
        objA = du1Var.a(list, ec3Var, i2Var, (4080 & 8) != 0 ? null : num, (4080 & 16) != 0 ? null : null, (4080 & 32) != 0 ? null : null, (4080 & 64) != 0 ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : str2, (4080 & 128) != 0 ? null : eo2Var, (4080 & 256) != 0 ? null : w91Var2, (4080 & 512) != 0 ? null : t91Var2, (4080 & 1024) != 0 ? null : null, (4080 & 2048) != 0 ? null : null, (r10) gt3Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.wd3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(FullScreenContentError fullScreenContentError, r10 r10Var) {
        ft3 ft3Var;
        lt3 lt3Var = this;
        if (r10Var instanceof ft3) {
            ft3Var = (ft3) r10Var;
            int i = ft3Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ft3Var.d = i - Integer.MIN_VALUE;
            } else {
                ft3Var = new ft3(lt3Var, r10Var);
            }
        }
        Object obj = ft3Var.b;
        Object objF = xz0.f();
        int i2 = ft3Var.d;
        if (i2 == 0) {
            n32.b(obj);
            MediationAdError mediationAdErrorB = fullScreenContentError.b();
            int iIntValue = mediationAdErrorB != null ? mediationAdErrorB.a().intValue() : fullScreenContentError.a().d();
            List list = lt3Var.g.X;
            ArrayList arrayList = new ArrayList(uv.w(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String string = ((Uri) it.next()).toString();
                string.getClass();
                arrayList.add(Uri.parse(as2.H(string, "@gw_mpe@", "2." + iIntValue, false, 4, (Object) null)));
            }
            du1 du1Var = lt3Var.b;
            ec3 ec3Var = lt3Var.f;
            i2 i2Var = lt3Var.g;
            Integer numC = fn.c(lt3Var.i);
            ft3Var.a = lt3Var;
            ft3Var.d = 1;
            Object objA = du1Var.a((List) arrayList, ec3Var, i2Var, (4080 & 8) != 0 ? null : numC, (4080 & 16) != 0 ? null : null, (4080 & 32) != 0 ? null : null, (4080 & 64) != 0 ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : null, (4080 & 128) != 0 ? null : null, (4080 & 256) != 0 ? null : null, (4080 & 512) != 0 ? null : null, (4080 & 1024) != 0 ? null : null, (4080 & 2048) != 0 ? null : null, (r10) ft3Var);
            if (objA == objF) {
                return objF;
            }
            obj = objA;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lt3Var = ft3Var.a;
            n32.b(obj);
        }
        a(lt3Var, (List) obj);
        return j03.a;
    }

    public static void a(lt3 lt3Var, List list) {
        Boolean bool = Boolean.FALSE;
        d63 d63Var = lt3Var.d;
        d63Var.getClass();
        list.getClass();
        c63.a(d63Var.c, list, d63Var.a, d63Var.b, null, bool, 32);
    }
}
