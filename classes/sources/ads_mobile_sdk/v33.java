package ads_mobile_sdk;

import android.os.Bundle;
import android.os.SystemClock;
import com.google.android.gms.ads.AdError;
import com.google.android.libraries.ads.mobile.sdk.common.AdSourceResponseInfo;
import com.google.android.libraries.ads.mobile.sdk.common.MediationAdError;
import com.google.android.libraries.ads.mobile.sdk.common.ResponseInfo;
import defpackage.d94;
import defpackage.ja4;
import defpackage.ng1;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class v33 {
    public final o20 a;
    public final d94 b;
    public final c63 c;
    public final du1 d;
    public final defpackage.hu3 e;
    public final pb f;
    public final int g;
    public long h;
    public ec3 i;
    public final ng1 j;
    public n33[] k;

    public v33(o20 o20Var, d94 d94Var, c63 c63Var, du1 du1Var, defpackage.hu3 hu3Var, pb pbVar, int i) {
        o20Var.getClass();
        d94Var.getClass();
        c63Var.getClass();
        du1Var.getClass();
        hu3Var.getClass();
        pbVar.getClass();
        this.a = o20Var;
        this.b = d94Var;
        this.c = c63Var;
        this.d = du1Var;
        this.e = hu3Var;
        this.f = pbVar;
        this.g = i;
        this.h = s80.b.c();
        this.j = tg1.b(false, 1, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b3 A[Catch: all -> 0x00ba, TryCatch #0 {all -> 0x00ba, blocks: (B:28:0x00af, B:30:0x00b3, B:33:0x00bd, B:35:0x00c2, B:37:0x00c6, B:39:0x00ca, B:45:0x00d6, B:42:0x00cf), top: B:86:0x00af }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c2 A[Catch: all -> 0x00ba, TryCatch #0 {all -> 0x00ba, blocks: (B:28:0x00af, B:30:0x00b3, B:33:0x00bd, B:35:0x00c2, B:37:0x00c6, B:39:0x00ca, B:45:0x00d6, B:42:0x00cf), top: B:86:0x00af }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d6 A[Catch: all -> 0x00ba, TRY_LEAVE, TryCatch #0 {all -> 0x00ba, blocks: (B:28:0x00af, B:30:0x00b3, B:33:0x00bd, B:35:0x00c2, B:37:0x00c6, B:39:0x00ca, B:45:0x00d6, B:42:0x00cf), top: B:86:0x00af }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00d3 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r10 r10Var) {
        p33 p33Var;
        ng1 ng1Var;
        ng1 ng1Var2;
        v33 v33Var;
        long j;
        n33[] n33VarArr;
        int length;
        int i;
        n33 n33Var;
        i2 i2Var;
        long j2;
        defpackage.hu3 hu3Var;
        ec3 ec3Var;
        ResponseInfo responseInfo;
        v33 v33Var2;
        long j3;
        v33 v33Var3 = this;
        if (r10Var instanceof p33) {
            p33Var = (p33) r10Var;
            int i2 = p33Var.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                p33Var.f = i2 - Integer.MIN_VALUE;
            } else {
                p33Var = new p33(v33Var3, r10Var);
            }
        }
        Object obj = p33Var.d;
        Object objF = xz0.f();
        int i3 = p33Var.f;
        try {
            if (i3 == 0) {
                n32.b(obj);
                ng1Var = v33Var3.j;
                p33Var.a = v33Var3;
                p33Var.b = ng1Var;
                p33Var.f = 1;
                if (ng1Var.c(null, p33Var) != objF) {
                }
                return objF;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            t72.a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        j3 = p33Var.c;
                        i2Var = (i2) p33Var.b;
                        v33Var2 = p33Var.a;
                        n32.b(obj);
                        v33Var2.a(bw.i0(i2Var.D, i2Var.e), i2Var, j3);
                        return j03.a;
                    }
                    j2 = p33Var.c;
                    i2Var = (i2) p33Var.b;
                    v33Var = p33Var.a;
                    n32.b(obj);
                    hu3Var = v33Var.e;
                    ec3Var = v33Var.i;
                    if (ec3Var == null) {
                        vz0.l("serverTransaction");
                        ec3Var = null;
                    }
                    pb pbVar = v33Var.f;
                    AdSourceResponseInfo adSourceResponseInfo = pbVar.e;
                    String strB = adSourceResponseInfo == null ? adSourceResponseInfo.b() : null;
                    String str = pbVar.b;
                    Bundle bundleA = pbVar.a(null);
                    AdSourceResponseInfo adSourceResponseInfo2 = pbVar.e;
                    List list = pbVar.f;
                    list.getClass();
                    responseInfo = new ResponseInfo(strB, str, bundleA, adSourceResponseInfo2, list);
                    p33Var.a = v33Var;
                    p33Var.b = i2Var;
                    p33Var.c = j2;
                    p33Var.f = 4;
                    if (hu3Var.a(ec3Var, i2Var, responseInfo, p33Var) != objF) {
                        v33Var2 = v33Var;
                        j3 = j2;
                        v33Var2.a(bw.i0(i2Var.D, i2Var.e), i2Var, j3);
                        return j03.a;
                    }
                    return objF;
                }
                j = p33Var.c;
                ng1 ng1Var3 = (ng1) p33Var.b;
                v33Var = p33Var.a;
                n32.b(obj);
                ng1Var2 = ng1Var3;
                try {
                    n33VarArr = v33Var.k;
                    if (n33VarArr == null) {
                        vz0.l("results");
                        n33VarArr = null;
                    }
                    length = n33VarArr.length;
                    i = 0;
                    while (true) {
                        if (i >= length) {
                            n33Var = null;
                            break;
                        }
                        n33Var = n33VarArr[i];
                        if ((n33Var != null ? n33Var.b : null) == bs0.c) {
                            break;
                        }
                        i++;
                    }
                    i2Var = n33Var == null ? n33Var.a : null;
                    if (i2Var != null) {
                        ec3 ec3Var2 = v33Var.i;
                        if (ec3Var2 == null) {
                            vz0.l("serverTransaction");
                            ec3Var2 = null;
                        }
                        v33Var.a(ec3Var2.b.b.m, (i2) null, j);
                        return j03.a;
                    }
                    pb pbVar2 = v33Var.f;
                    pbVar2.getClass();
                    if (((AdSourceResponseInfo) pbVar2.g.get(i2Var.d)) != null) {
                        AdSourceResponseInfo adSourceResponseInfo3 = (AdSourceResponseInfo) pbVar2.g.get(i2Var.d);
                        pbVar2.e = adSourceResponseInfo3;
                        int iIndexOf = pbVar2.f.indexOf(adSourceResponseInfo3);
                        List list2 = pbVar2.f;
                        list2.getClass();
                        pbVar2.f = bw.n0(list2, new qz0(0, iIndexOf));
                        ex0 ex0Var = pbVar2.a;
                        ex0Var.getClass();
                        if (((Boolean) ex0Var.a("gads:multicall_response_id_fix:enabled", Boolean.TRUE, yr.b)).booleanValue() && !es2.f0(i2Var.f0)) {
                            pbVar2.b = i2Var.f0;
                        }
                        pbVar2.d = i2Var.G0;
                    }
                    p33Var.a = v33Var;
                    p33Var.b = i2Var;
                    p33Var.c = j;
                    p33Var.f = 3;
                    if (v33Var.a(j, i2Var, (r10) p33Var) != objF) {
                        j2 = j;
                        hu3Var = v33Var.e;
                        ec3Var = v33Var.i;
                        if (ec3Var == null) {
                        }
                        pb pbVar3 = v33Var.f;
                        AdSourceResponseInfo adSourceResponseInfo4 = pbVar3.e;
                        if (adSourceResponseInfo4 == null) {
                        }
                        String str2 = pbVar3.b;
                        Bundle bundleA2 = pbVar3.a(null);
                        AdSourceResponseInfo adSourceResponseInfo22 = pbVar3.e;
                        List list3 = pbVar3.f;
                        list3.getClass();
                        responseInfo = new ResponseInfo(strB, str2, bundleA2, adSourceResponseInfo22, list3);
                        p33Var.a = v33Var;
                        p33Var.b = i2Var;
                        p33Var.c = j2;
                        p33Var.f = 4;
                        if (hu3Var.a(ec3Var, i2Var, responseInfo, p33Var) != objF) {
                        }
                    }
                    return objF;
                } catch (Throwable th) {
                    throw th;
                }
            }
            ng1 ng1Var4 = (ng1) p33Var.b;
            v33 v33Var4 = p33Var.a;
            n32.b(obj);
            ng1Var = ng1Var4;
            v33Var3 = v33Var4;
            a aVar = s80.b;
            v33Var3.b.getClass();
            long jN = s80.N(u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d), v33Var3.h);
            ng1Var.b(null);
            ng1Var2 = v33Var3.j;
            p33Var.a = v33Var3;
            p33Var.b = ng1Var2;
            p33Var.c = jN;
            p33Var.f = 2;
            if (ng1Var2.c(null, p33Var) != objF) {
                v33Var = v33Var3;
                j = jN;
                n33VarArr = v33Var.k;
                if (n33VarArr == null) {
                }
                length = n33VarArr.length;
                i = 0;
                while (true) {
                    if (i >= length) {
                    }
                    i++;
                }
                if (n33Var == null) {
                }
                if (i2Var != null) {
                }
            }
            return objF;
        } finally {
            ng1Var.b(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(v33 v33Var, r10 r10Var) {
        o33 o33Var;
        ng1 ng1Var;
        v33Var.getClass();
        if (r10Var instanceof o33) {
            o33Var = (o33) r10Var;
            int i = o33Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                o33Var.e = i - Integer.MIN_VALUE;
            } else {
                o33Var = new o33(v33Var, r10Var);
            }
        }
        Object obj = o33Var.c;
        Object objF = xz0.f();
        int i2 = o33Var.e;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = v33Var.j;
            o33Var.a = v33Var;
            o33Var.b = ng1Var;
            o33Var.e = 1;
            if (ng1Var.c(null, o33Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = o33Var.b;
            v33 v33Var2 = o33Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            v33Var = v33Var2;
        }
        try {
            n33[] n33VarArr = v33Var.k;
            if (n33VarArr == null) {
                vz0.l("results");
                n33VarArr = null;
            }
            List listH = oj.H(n33VarArr);
            ng1Var.b(null);
            return bw.c0(listH, "_", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (nm0) null, 62, (Object) null);
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0133 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ec3 ec3Var, r10 r10Var) {
        q33 q33Var;
        String str;
        ex0 ex0Var;
        String str2;
        ng1 ng1Var;
        if (r10Var instanceof q33) {
            q33Var = (q33) r10Var;
            int i = q33Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                q33Var.f = i - Integer.MIN_VALUE;
            } else {
                q33Var = new q33(this, r10Var);
            }
        }
        Object obj = q33Var.d;
        Object objF = xz0.f();
        int i2 = q33Var.f;
        if (i2 == 0) {
            n32.b(obj);
            this.i = ec3Var;
            a aVar = s80.b;
            this.b.getClass();
            this.h = u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d);
            pb pbVar = this.f;
            pbVar.getClass();
            ec3Var.getClass();
            ac3 ac3Var = ec3Var.b;
            pbVar.c = ac3Var.b;
            i2 i2Var = (i2) bw.W(ac3Var.a);
            if (i2Var != null && (str = i2Var.f0) != null) {
                if (es2.f0(str)) {
                    str = null;
                }
                if (str == null) {
                }
                ex0Var = pbVar.a;
                ex0Var.getClass();
                if (((Boolean) ex0Var.a("gads:multicall_response_id_fix:enabled", Boolean.TRUE, yr.b)).booleanValue()) {
                    pbVar.b = str;
                } else {
                    pbVar.b = str;
                }
                str2 = ec3Var.b.b.a;
                if (es2.f0(str2)) {
                }
                ng1Var = this.j;
                q33Var.a = this;
                q33Var.b = ec3Var;
                q33Var.c = ng1Var;
                q33Var.f = 1;
                if (ng1Var.c(null, q33Var) == objF) {
                }
            } else {
                str = ec3Var.b.b.w;
                if (!es2.f0(str)) {
                    ex0 ex0Var2 = pbVar.a;
                    ex0Var2.getClass();
                    if (!((Boolean) ex0Var2.a("gads:nofill_response_id_fix:enabled", Boolean.TRUE, yr.b)).booleanValue()) {
                        str = null;
                    }
                    ex0Var = pbVar.a;
                    ex0Var.getClass();
                    if (((Boolean) ex0Var.a("gads:multicall_response_id_fix:enabled", Boolean.TRUE, yr.b)).booleanValue() || pbVar.b == null) {
                        pbVar.b = str;
                    }
                    str2 = ec3Var.b.b.a;
                    if (es2.f0(str2)) {
                        str2.getClass();
                        if (pbVar.g.containsKey(str2)) {
                            int iIndexOf = pbVar.f.indexOf((AdSourceResponseInfo) pbVar.g.get(str2));
                            pbVar.f.remove(iIndexOf);
                            pbVar.g.remove(str2);
                            Iterator it = ec3Var.b.a.iterator();
                            while (it.hasNext()) {
                                pbVar.a((i2) it.next(), iIndexOf);
                                iIndexOf++;
                            }
                        }
                    } else {
                        Iterator it2 = ec3Var.b.a.iterator();
                        while (it2.hasNext()) {
                            pbVar.a((i2) it2.next(), pbVar.f.size());
                        }
                    }
                    ng1Var = this.j;
                    q33Var.a = this;
                    q33Var.b = ec3Var;
                    q33Var.c = ng1Var;
                    q33Var.f = 1;
                    if (ng1Var.c(null, q33Var) == objF) {
                        return objF;
                    }
                }
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = q33Var.c;
            ec3Var = q33Var.b;
            v33 v33Var = q33Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = v33Var;
        }
        try {
            this.k = new n33[ec3Var.b.a.size()];
            return j03.a;
        } finally {
            ng1Var.b(null);
        }
    }

    public final void a(List list, i2 i2Var, long j) {
        ec3 ec3Var = this.i;
        if (ec3Var == null) {
            vz0.l("serverTransaction");
            ec3Var = null;
        }
        if (ec3Var.c) {
            return;
        }
        o20 o20Var = this.a;
        r33 r33Var = new r33(this, list, i2Var, j, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(r33Var, null), 2, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ja4 ja4Var, i2 i2Var, long j, r10 r10Var) {
        s33 s33Var;
        ng1 ng1Var;
        bs0 bs0Var;
        long j2;
        i2 i2Var2;
        Integer num;
        MediationAdError mediationAdError;
        n33[] n33VarArr;
        ja4 ja4Var2 = ja4Var;
        if (r10Var instanceof s33) {
            s33Var = (s33) r10Var;
            int i = s33Var.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                s33Var.j = i - Integer.MIN_VALUE;
            } else {
                s33Var = new s33(this, r10Var);
            }
        }
        Object obj = s33Var.h;
        Object objF = xz0.f();
        int i2 = s33Var.j;
        if (i2 == 0) {
            n32.b(obj);
            pb pbVar = this.f;
            pbVar.getClass();
            i2Var.getClass();
            ja4Var2.getClass();
            if (ja4Var2 instanceof q01) {
                pbVar.a(i2Var, j, null);
            } else if (ja4Var2 instanceof l01) {
                pbVar.a(i2Var, j, ((l01) ja4Var2).c);
            } else if (ja4Var2 instanceof i01) {
                int iD = ((i01) ja4Var2).a().d().d();
                ir0 ir0Var = ir0.b;
                pbVar.a(i2Var, j, new MediationAdError(iD, "Internal error.", AdError.GOOGLE_MOBILE_ADS_DOMAIN));
            }
            bs0.b.getClass();
            bs0 bs0VarA = defpackage.ee3.a(ja4Var2);
            l01 l01Var = ja4Var2 instanceof l01 ? (l01) ja4Var2 : null;
            Integer numA = (l01Var == null || (mediationAdError = l01Var.c) == null) ? null : mediationAdError.a();
            ng1Var = this.j;
            s33Var.a = this;
            s33Var.b = ja4Var2;
            s33Var.c = i2Var;
            s33Var.d = bs0VarA;
            s33Var.e = numA;
            s33Var.f = ng1Var;
            s33Var.g = j;
            s33Var.j = 1;
            if (ng1Var.c(null, s33Var) == objF) {
                return objF;
            }
            bs0Var = bs0VarA;
            j2 = j;
            i2Var2 = i2Var;
            num = numA;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j3 = s33Var.g;
            ng1 ng1Var2 = s33Var.f;
            Integer num2 = s33Var.e;
            bs0Var = s33Var.d;
            i2 i2Var3 = s33Var.c;
            ja4 ja4Var3 = s33Var.b;
            v33 v33Var = s33Var.a;
            n32.b(obj);
            num = num2;
            i2Var2 = i2Var3;
            ng1Var = ng1Var2;
            this = v33Var;
            j2 = j3;
            ja4Var2 = ja4Var3;
        }
        try {
            n33[] n33VarArr2 = this.k;
            if (n33VarArr2 == null) {
                vz0.l("results");
                n33VarArr = null;
            } else {
                n33VarArr = n33VarArr2;
            }
            n33VarArr[i2Var2.w] = new n33(i2Var2, bs0Var, j2, num);
            j03 j03Var = j03.a;
            ng1Var.b(null);
            if (ja4Var2 instanceof i01) {
                a aVar = s80.b;
                this.b.getClass();
                this.a(i2Var2.S, i2Var2, s80.N(u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d), this.h));
            }
            return j03Var;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(i2 i2Var, r10 r10Var) {
        t33 t33Var;
        ng1 ng1Var;
        if (r10Var instanceof t33) {
            t33Var = (t33) r10Var;
            int i = t33Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                t33Var.f = i - Integer.MIN_VALUE;
            } else {
                t33Var = new t33(this, r10Var);
            }
        }
        Object obj = t33Var.d;
        Object objF = xz0.f();
        int i2 = t33Var.f;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = this.j;
            t33Var.a = this;
            t33Var.b = i2Var;
            t33Var.c = ng1Var;
            t33Var.f = 1;
            if (ng1Var.c(null, t33Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = t33Var.c;
            i2Var = t33Var.b;
            v33 v33Var = t33Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = v33Var;
        }
        i2 i2Var2 = i2Var;
        try {
            n33[] n33VarArr = this.k;
            if (n33VarArr == null) {
                vz0.l("results");
                n33VarArr = null;
            }
            int i3 = i2Var2.w;
            defpackage.ee3 ee3Var = bs0.b;
            n33VarArr[i3] = new n33(i2Var2, bs0.k, s80.b.c(), null);
            j03 j03Var = j03.a;
            ng1Var.b(null);
            return j03Var;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(long j, i2 i2Var, r10 r10Var) {
        u33 u33Var;
        ng1 ng1Var;
        if (r10Var instanceof u33) {
            u33Var = (u33) r10Var;
            int i = u33Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                u33Var.g = i - Integer.MIN_VALUE;
            } else {
                u33Var = new u33(this, r10Var);
            }
        }
        Object obj = u33Var.e;
        Object objF = xz0.f();
        int i2 = u33Var.g;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = this.j;
            u33Var.a = this;
            u33Var.b = i2Var;
            u33Var.c = ng1Var;
            u33Var.d = j;
            u33Var.g = 1;
            if (ng1Var.c(null, u33Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = u33Var.d;
            ng1 ng1Var2 = u33Var.c;
            i2Var = u33Var.b;
            v33 v33Var = u33Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = v33Var;
        }
        try {
            n33[] n33VarArr = this.k;
            if (n33VarArr == null) {
                vz0.l("results");
                n33VarArr = null;
            }
            int length = n33VarArr.length;
            for (int i3 = i2Var.w + 1; i3 < length; i3++) {
                n33[] n33VarArr2 = this.k;
                if (n33VarArr2 == null) {
                    vz0.l("results");
                    n33VarArr2 = null;
                }
                n33 n33Var = n33VarArr2[i3];
                if ((n33Var != null ? n33Var.b : null) == bs0.c) {
                    n33Var.b = bs0.j;
                    i2 i2Var2 = n33Var.a;
                    this.a(i2Var2.S, i2Var2, j);
                }
            }
            j03 j03Var = j03.a;
            ng1Var.b(null);
            return j03Var;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }
}
