package com.google.android.libraries.ads.mobile.sdk.internal.signals;

import ads_mobile_sdk.ak3;
import ads_mobile_sdk.au;
import ads_mobile_sdk.b01;
import ads_mobile_sdk.bk3;
import ads_mobile_sdk.bu;
import ads_mobile_sdk.ck3;
import ads_mobile_sdk.df3;
import ads_mobile_sdk.dk3;
import ads_mobile_sdk.ex0;
import ads_mobile_sdk.gh3;
import ads_mobile_sdk.hs3;
import ads_mobile_sdk.i01;
import ads_mobile_sdk.i21;
import ads_mobile_sdk.j01;
import ads_mobile_sdk.kk1;
import ads_mobile_sdk.lg3;
import ads_mobile_sdk.m01;
import ads_mobile_sdk.ou;
import ads_mobile_sdk.pu;
import ads_mobile_sdk.q01;
import ads_mobile_sdk.q11;
import ads_mobile_sdk.qf3;
import ads_mobile_sdk.r01;
import ads_mobile_sdk.rr3;
import ads_mobile_sdk.s11;
import ads_mobile_sdk.sh3;
import ads_mobile_sdk.w01;
import ads_mobile_sdk.wz0;
import ads_mobile_sdk.xs3;
import ads_mobile_sdk.y11;
import ads_mobile_sdk.yj3;
import ads_mobile_sdk.yr;
import ads_mobile_sdk.zj3;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import defpackage.dx;
import defpackage.iq3;
import defpackage.ja4;
import defpackage.la4;
import defpackage.lo1;
import defpackage.v14;
import defpackage.xm3;
import defpackage.zw;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a {
    public final Set a;
    public final o20 b;
    public final o20 c;
    public final ex0 d;
    public final BaseRequest e;
    public final xm3 f;

    public a(Set set, o20 o20Var, o20 o20Var2, ex0 ex0Var, BaseRequest baseRequest, xm3 xm3Var) {
        set.getClass();
        o20Var.getClass();
        o20Var2.getClass();
        ex0Var.getClass();
        baseRequest.getClass();
        xm3Var.getClass();
        this.a = set;
        this.b = o20Var;
        this.c = o20Var2;
        this.d = ex0Var;
        this.e = baseRequest;
        this.f = xm3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0211 A[Catch: Exception -> 0x007e, TRY_LEAVE, TryCatch #2 {Exception -> 0x007e, blocks: (B:31:0x0079, B:76:0x01a2, B:78:0x01a6, B:80:0x01cc, B:72:0x0181, B:108:0x020d, B:109:0x0210, B:110:0x0211, B:68:0x0175, B:79:0x01b2, B:83:0x01d1, B:85:0x01d8, B:87:0x01dc, B:89:0x01e0, B:92:0x01e7, B:94:0x01eb, B:96:0x01ef, B:98:0x01f3, B:99:0x01f4, B:100:0x01f9, B:101:0x01fa, B:102:0x0201, B:103:0x0202, B:104:0x0209, B:105:0x020a, B:106:0x020b), top: B:160:0x002d, inners: #0, #3, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02ae A[Catch: Exception -> 0x0063, df3 -> 0x0066, TryCatch #11 {df3 -> 0x0066, Exception -> 0x0063, blocks: (B:24:0x005e, B:134:0x02a8, B:136:0x02ae, B:139:0x02ca), top: B:168:0x005e }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:209:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0181 A[Catch: Exception -> 0x007e, TRY_ENTER, TryCatch #2 {Exception -> 0x007e, blocks: (B:31:0x0079, B:76:0x01a2, B:78:0x01a6, B:80:0x01cc, B:72:0x0181, B:108:0x020d, B:109:0x0210, B:110:0x0211, B:68:0x0175, B:79:0x01b2, B:83:0x01d1, B:85:0x01d8, B:87:0x01dc, B:89:0x01e0, B:92:0x01e7, B:94:0x01eb, B:96:0x01ef, B:98:0x01f3, B:99:0x01f4, B:100:0x01f9, B:101:0x01fa, B:102:0x0201, B:103:0x0202, B:104:0x0209, B:105:0x020a, B:106:0x020b), top: B:160:0x002d, inners: #0, #3, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01a6 A[Catch: Exception -> 0x007e, TRY_LEAVE, TryCatch #2 {Exception -> 0x007e, blocks: (B:31:0x0079, B:76:0x01a2, B:78:0x01a6, B:80:0x01cc, B:72:0x0181, B:108:0x020d, B:109:0x0210, B:110:0x0211, B:68:0x0175, B:79:0x01b2, B:83:0x01d1, B:85:0x01d8, B:87:0x01dc, B:89:0x01e0, B:92:0x01e7, B:94:0x01eb, B:96:0x01ef, B:98:0x01f3, B:99:0x01f4, B:100:0x01f9, B:101:0x01fa, B:102:0x0201, B:103:0x0202, B:104:0x0209, B:105:0x020a, B:106:0x020b), top: B:160:0x002d, inners: #0, #3, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x019f -> B:76:0x01a2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(a aVar, r10 r10Var) {
        ak3 ak3Var;
        dx dxVarB;
        Iterator it;
        Signals signals;
        List list;
        y11 y11VarA;
        dx dxVar;
        List list2;
        Signals signals2;
        dx dxVar2;
        a aVar2;
        Iterator it2;
        o20 o20Var;
        Signals signals3;
        a aVar3 = aVar;
        aVar3.getClass();
        if (r10Var instanceof ak3) {
            ak3Var = (ak3) r10Var;
            int i = ak3Var.i;
            if ((i & Integer.MIN_VALUE) != 0) {
                ak3Var.i = i - Integer.MIN_VALUE;
            } else {
                ak3Var = new ak3(aVar3, r10Var);
            }
        }
        Object obj = ak3Var.g;
        Object objF = xz0.f();
        int i2 = ak3Var.i;
        try {
        } catch (Exception e) {
            e = e;
            a.a(dxVarB, (CancellationException) null, 1, (Object) null);
            return new j01(e, null, null, 6);
        }
        try {
            if (i2 == 0) {
                n32.b(obj);
                xm3 xm3Var = aVar3.f;
                BaseRequest baseRequest = aVar3.e;
                ak3Var.a = aVar3;
                ak3Var.i = 1;
                if (xm3Var.a(baseRequest, (r10) ak3Var) == objF) {
                    return objF;
                }
            } else if (i2 == 1) {
                aVar3 = (a) ak3Var.a;
                n32.b(obj);
            } else {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            t72.a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        signals3 = (Signals) ak3Var.b;
                        dxVar = (dx) ak3Var.a;
                        try {
                            n32.b(obj);
                            return new q01(signals3);
                        } catch (df3 e2) {
                            e = e2;
                            a.a(dxVar, (CancellationException) null, 1, (Object) null);
                            return new m01(e.a, kk1.a);
                        } catch (Exception e3) {
                            e = e3;
                            a.a(dxVar, (CancellationException) null, 1, (Object) null);
                            return new j01(e, null, null, 6);
                        }
                    }
                    it2 = ak3Var.e;
                    list2 = ak3Var.d;
                    signals2 = ak3Var.c;
                    dxVar2 = (dx) ak3Var.b;
                    aVar2 = (a) ak3Var.a;
                    try {
                        n32.b(obj);
                        while (it2.hasNext()) {
                            sh3 sh3Var = (sh3) it2.next();
                            ak3Var.a = aVar2;
                            ak3Var.b = dxVar2;
                            ak3Var.c = signals2;
                            ak3Var.d = list2;
                            ak3Var.e = it2;
                            ak3Var.f = null;
                            ak3Var.i = 3;
                            if (aVar2.b(sh3Var, signals2, ak3Var) == objF) {
                                return objF;
                            }
                        }
                        ak3Var.a = dxVar2;
                        ak3Var.b = signals2;
                        ak3Var.c = null;
                        ak3Var.d = null;
                        ak3Var.e = null;
                        ak3Var.f = null;
                        ak3Var.i = 4;
                        if (xj.a(list2, ak3Var) != objF) {
                            return objF;
                        }
                        signals3 = signals2;
                        return new q01(signals3);
                    } catch (df3 e4) {
                        e = e4;
                        dxVar = dxVar2;
                        a.a(dxVar, (CancellationException) null, 1, (Object) null);
                        return new m01(e.a, kk1.a);
                    } catch (Exception e5) {
                        e = e5;
                        dxVar = dxVar2;
                        a.a(dxVar, (CancellationException) null, 1, (Object) null);
                        return new j01(e, null, null, 6);
                    }
                }
                pu puVar = ak3Var.f;
                it = ak3Var.e;
                list = ak3Var.d;
                signals = ak3Var.c;
                dxVarB = (dx) ak3Var.b;
                a aVar4 = (a) ak3Var.a;
                n32.b(obj);
                v14 v14Var = (v14) obj;
                if (v14Var == null) {
                    s11 s11Var = s11.CUI_NAME_SIGNAL_UPDATE_SIGNALS;
                    WeakHashMap weakHashMap = hs3.a;
                    rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
                    try {
                        hs3.a().e().t = new gh3(puVar.f.f(), (q11) null, 6);
                        v14Var.a(signals);
                        j03 j03Var = j03.a;
                        fu.a(rr3VarA, (Throwable) null);
                    } catch (Throwable th) {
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
                        } finally {
                        }
                    }
                } else {
                    list.add(puVar);
                }
                aVar3 = aVar4;
                if (it.hasNext()) {
                    pu puVar2 = (pu) it.next();
                    ou ouVar = puVar2.f;
                    ak3Var.a = aVar3;
                    ak3Var.b = dxVarB;
                    ak3Var.c = signals;
                    ak3Var.d = list;
                    ak3Var.e = it;
                    ak3Var.f = puVar2;
                    ak3Var.i = 2;
                    Object objV = ouVar.v(ak3Var);
                    if (objV == objF) {
                        return objF;
                    }
                    aVar4 = aVar3;
                    puVar = puVar2;
                    obj = objV;
                    v14 v14Var2 = (v14) obj;
                    if (v14Var2 == null) {
                    }
                    aVar3 = aVar4;
                    if (it.hasNext()) {
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : list) {
                            if (((sh3) obj2).b == qf3.b) {
                                arrayList.add(obj2);
                            } else {
                                arrayList2.add(obj2);
                            }
                        }
                        lo1 lo1Var = new lo1(arrayList, arrayList2);
                        List<sh3> list3 = (List) lo1Var.a();
                        List list4 = (List) lo1Var.b();
                        ArrayList arrayList3 = new ArrayList(uv.w(list3, 10));
                        for (sh3 sh3Var2 : list3) {
                            aVar3.getClass();
                            int iOrdinal = sh3Var2.c.ordinal();
                            if (iOrdinal == 0) {
                                o20Var = aVar3.c;
                            } else {
                                if (iOrdinal != 1) {
                                    iq3.a();
                                    return null;
                                }
                                o20Var = aVar3.b;
                            }
                            arrayList3.add(zn.b(o20Var, dxVarB, (s20) null, new bk3(aVar3, sh3Var2, signals, null), 2, (Object) null));
                        }
                        dx dxVar3 = dxVarB;
                        try {
                            Iterator it3 = list4.iterator();
                            list2 = arrayList3;
                            signals2 = signals;
                            dxVar2 = dxVar3;
                            aVar2 = aVar3;
                            it2 = it3;
                            while (it2.hasNext()) {
                            }
                            ak3Var.a = dxVar2;
                            ak3Var.b = signals2;
                            ak3Var.c = null;
                            ak3Var.d = null;
                            ak3Var.e = null;
                            ak3Var.f = null;
                            ak3Var.i = 4;
                            if (xj.a(list2, ak3Var) != objF) {
                            }
                        } catch (df3 e6) {
                            e = e6;
                            dxVar = dxVar3;
                            a.a(dxVar, (CancellationException) null, 1, (Object) null);
                            return new m01(e.a, kk1.a);
                        } catch (Exception e7) {
                            e = e7;
                            dxVar = dxVar3;
                            a.a(dxVar, (CancellationException) null, 1, (Object) null);
                            return new j01(e, null, null, 6);
                        }
                    }
                }
            }
            if (it.hasNext()) {
            }
        } catch (Exception e8) {
            e = e8;
            a.a(dxVarB, (CancellationException) null, 1, (Object) null);
            return new j01(e, null, null, 6);
        }
        dxVarB = at2.b((b21) null, 1, (Object) null);
        Signals.n2.getClass();
        Signals signals4 = new Signals();
        ex0 ex0Var = aVar3.d;
        ex0Var.getClass();
        Set setZ0 = bw.z0(es2.F0((String) ex0Var.a("gad:signal_ids_to_skip", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, yr.o), new String[]{","}, false, 0, 6, (Object) null));
        ArrayList arrayList4 = new ArrayList();
        Iterator it4 = setZ0.iterator();
        while (it4.hasNext()) {
            try {
                y11VarA = y11.a(Integer.parseInt((String) it4.next()));
            } catch (Exception unused) {
                y11VarA = null;
            }
            if (y11VarA != null) {
                arrayList4.add(y11VarA);
            }
        }
        Set setZ02 = bw.z0(arrayList4);
        Set set = aVar3.a;
        ArrayList arrayList5 = new ArrayList();
        for (Object obj3 : set) {
            lm0 lm0Var = ((sh3) obj3).e;
            if (lm0Var == null || ((Boolean) lm0Var.invoke()).booleanValue()) {
                arrayList5.add(obj3);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        int size = arrayList5.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj4 = arrayList5.get(i3);
            i3++;
            if (!setZ02.contains(((sh3) obj4).b().f())) {
                arrayList6.add(obj4);
            }
        }
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        int size2 = arrayList6.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj5 = arrayList6.get(i4);
            i4++;
            sh3 sh3Var3 = (sh3) obj5;
            if (sh3Var3 instanceof pu) {
                arrayList7.add(sh3Var3);
            } else {
                arrayList8.add(sh3Var3);
            }
        }
        it = arrayList7.iterator();
        signals = signals4;
        list = arrayList8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d3 A[Catch: all -> 0x00df, TryCatch #10 {all -> 0x00df, blocks: (B:56:0x00cc, B:58:0x00d3, B:60:0x00d7, B:62:0x00db, B:65:0x00e1, B:67:0x00e5, B:69:0x00e9, B:71:0x00ed, B:72:0x00ee, B:73:0x00f3, B:74:0x00f4, B:75:0x00fb, B:76:0x00fc, B:77:0x0103, B:78:0x0104), top: B:92:0x00cc }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0104 A[Catch: all -> 0x00df, TRY_LEAVE, TryCatch #10 {all -> 0x00df, blocks: (B:56:0x00cc, B:58:0x00d3, B:60:0x00d7, B:62:0x00db, B:65:0x00e1, B:67:0x00e5, B:69:0x00e9, B:71:0x00ed, B:72:0x00ee, B:73:0x00f3, B:74:0x00f4, B:75:0x00fb, B:76:0x00fc, B:77:0x0103, B:78:0x0104), top: B:92:0x00cc }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object d(a aVar, r10 r10Var) {
        yj3 yj3Var;
        rr3 rr3Var;
        CancellationException th;
        Closeable closeable;
        rr3 rr3Var2;
        Closeable closeable2;
        rr3 rr3Var3;
        ja4 ja4Var;
        xm3 xm3Var;
        ja4 r01Var;
        if (r10Var instanceof yj3) {
            yj3Var = (yj3) r10Var;
            int i = yj3Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                yj3Var.f = i - Integer.MIN_VALUE;
            } else {
                yj3Var = new yj3(aVar, r10Var);
            }
        }
        Object obj = yj3Var.d;
        Object objF = xz0.f();
        int i2 = yj3Var.f;
        if (i2 != 0) {
            if (i2 == 1) {
                closeable = (Closeable) yj3Var.c;
                rr3Var = (rr3) yj3Var.b;
                a aVar2 = (a) yj3Var.a;
                try {
                    n32.b(obj);
                    rr3Var3 = closeable;
                    aVar = aVar2;
                    try {
                        try {
                            ja4Var = (ja4) obj;
                            xm3Var = aVar.f;
                            yj3Var.a = rr3Var;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                        try {
                            yj3Var.b = rr3Var3;
                            yj3Var.c = ja4Var;
                            yj3Var.f = 2;
                            if (xm3Var.j() != objF) {
                                r01Var = ja4Var;
                                rr3Var2 = rr3Var;
                                closeable2 = rr3Var3;
                            }
                            return objF;
                        } catch (Throwable th3) {
                            th = th3;
                            closeable = rr3Var3;
                            rr3Var.b(th);
                            if (!(th instanceof la4)) {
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
                    } catch (dw2 e) {
                        e = e;
                        rr3Var2 = rr3Var;
                        closeable2 = rr3Var3;
                    }
                } catch (dw2 e2) {
                    closeable2 = closeable;
                    e = e2;
                    rr3Var2 = rr3Var;
                } catch (Throwable th4) {
                    th = th4;
                    rr3Var.b(th);
                    if (!(th instanceof la4)) {
                    }
                }
            } else {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                r01Var = (ja4) yj3Var.c;
                closeable2 = yj3Var.b;
                rr3Var2 = (rr3) yj3Var.a;
                try {
                    try {
                        n32.b(obj);
                    } catch (dw2 e3) {
                        e = e3;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    rr3Var = rr3Var2;
                    closeable = closeable2;
                    try {
                        rr3Var.b(th);
                        if (!(th instanceof la4)) {
                        }
                    } finally {
                    }
                }
            }
            r01Var = new r01(e, 1);
        } else {
            n32.b(obj);
            rr3 rr3VarA = hs3.a(s11.CUI_NAME_ADREQUEST_SIGNALS, tv.l(), true);
            try {
                long jH0 = aVar.d.H0();
                zj3 zj3Var = new zj3(aVar, null);
                yj3Var.a = aVar;
                yj3Var.b = rr3VarA;
                yj3Var.c = rr3VarA;
                yj3Var.f = 1;
                Object objD = fw2.d(jH0, zj3Var, yj3Var);
                if (objD != objF) {
                    rr3Var3 = rr3VarA;
                    obj = objD;
                    rr3Var = rr3Var3;
                    ja4Var = (ja4) obj;
                    xm3Var = aVar.f;
                    yj3Var.a = rr3Var;
                    yj3Var.b = rr3Var3;
                    yj3Var.c = ja4Var;
                    yj3Var.f = 2;
                    if (xm3Var.j() != objF) {
                    }
                }
                return objF;
            } catch (dw2 e4) {
                e = e4;
                rr3Var2 = rr3VarA;
                closeable2 = rr3Var2;
            } catch (Throwable th6) {
                rr3Var = rr3VarA;
                th = th6;
                closeable = rr3Var;
                rr3Var.b(th);
                if (!(th instanceof la4)) {
                }
            }
        }
        if (r01Var instanceof i01) {
            xs3.a((i01) r01Var, false);
        }
        fu.a(closeable2, (Throwable) null);
        return r01Var;
    }

    public final Object a(s10 s10Var) {
        return d(this, s10Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(sh3 sh3Var, Signals signals, r10 r10Var) {
        ck3 ck3Var;
        Object j01Var;
        if (r10Var instanceof ck3) {
            ck3Var = (ck3) r10Var;
            int i = ck3Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ck3Var.e = i - Integer.MIN_VALUE;
            } else {
                ck3Var = new ck3(this, r10Var);
            }
        }
        Object objD = ck3Var.c;
        Object objF = xz0.f();
        int i2 = ck3Var.e;
        try {
            if (i2 == 0) {
                n32.b(objD);
                long jC = (au.a() != bu.c || s80.o(this.d.K0(), s80.b.c()) <= 0) ? sh3Var.c() : zw.c(s80.k(sh3Var.c()), s80.k(this.d.K0())).W();
                dk3 dk3Var = new dk3(sh3Var, null);
                ck3Var.a = sh3Var;
                ck3Var.b = signals;
                ck3Var.e = 1;
                objD = fw2.d(jC, dk3Var, ck3Var);
                if (objD == objF) {
                    return objF;
                }
            } else {
                if (i2 != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                signals = ck3Var.b;
                sh3Var = ck3Var.a;
                n32.b(objD);
            }
            j01Var = (ja4) objD;
        } catch (Exception e) {
            j01Var = new j01(e, null, null, 6);
        }
        if (j01Var instanceof q01) {
            s11 s11Var = s11.CUI_NAME_SIGNAL_UPDATE_SIGNALS;
            WeakHashMap weakHashMap = hs3.a;
            rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
            try {
                hs3.a().e().t = new gh3(sh3Var.b().f(), (q11) null, 6);
                ((v14) ((q01) j01Var).a()).a(signals);
                j03 j03Var = j03.a;
                fu.a(rr3VarA, (Throwable) null);
            } catch (Throwable th) {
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
                } finally {
                }
            }
        } else if ((j01Var instanceof i01) && sh3Var.a() == lg3.a) {
            throw new df3("Required signal with id " + sh3Var.b().f().name() + " failed: " + j01Var);
        }
        return j03.a;
    }
}
