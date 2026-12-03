package ads_mobile_sdk;

import android.os.Bundle;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerSignalRequest;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.signal.SignalRequest;
import defpackage.d94;
import defpackage.ja4;
import defpackage.la4;
import defpackage.ng1;
import defpackage.x54;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class xe3 {
    public final o20 a;
    public final ex0 b;
    public final d94 c;
    public final g83 d;
    public final defpackage.kj3 e;
    public boolean f;
    public final ng1 g;
    public final LinkedHashMap i;
    public final LinkedHashMap j;

    public xe3(o20 o20Var, ex0 ex0Var, d94 d94Var, g83 g83Var, defpackage.vl3 vl3Var) {
        o20Var.getClass();
        ex0Var.getClass();
        d94Var.getClass();
        g83Var.getClass();
        vl3Var.getClass();
        this.a = o20Var;
        this.b = ex0Var;
        this.c = d94Var;
        this.d = g83Var;
        this.e = vl3Var;
        this.g = tg1.b(false, 1, (Object) null);
        this.i = new LinkedHashMap();
        this.j = new LinkedHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0164 A[Catch: all -> 0x003f, TRY_LEAVE, TryCatch #7 {all -> 0x003f, blocks: (B:15:0x003a, B:99:0x015e, B:100:0x0160, B:102:0x0164, B:22:0x004c, B:91:0x0148), top: B:141:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d2 A[Catch: all -> 0x005a, TRY_LEAVE, TryCatch #4 {all -> 0x005a, blocks: (B:25:0x0055, B:49:0x00cc, B:50:0x00ce, B:52:0x00d2, B:30:0x0061, B:41:0x00b6), top: B:141:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Type inference failed for: r16v0, types: [ads_mobile_sdk.xe3] */
    /* JADX WARN: Type inference failed for: r1v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r2v12, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v22, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r2v25, types: [ads_mobile_sdk.rr3, ads_mobile_sdk.tu2] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r3v21, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r3v22, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r3v23, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r3v24, types: [ads_mobile_sdk.rr3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object b(xe3 xe3Var, boolean z, r10 r10Var) {
        qe3 qe3Var;
        ?? A;
        ?? A2;
        Closeable closeable;
        Closeable closeable2;
        qe3 qe3Var2;
        qe3 qe3Var3;
        qe3 qe3Var4;
        qe3 qe3Var5;
        Object obj;
        ja4 ja4Var;
        Object obj2;
        Object obj3;
        ja4 ja4Var2;
        Object obj4;
        ?? r1 = z;
        if (r10Var instanceof qe3) {
            qe3 qe3Var6 = (qe3) r10Var;
            int i = qe3Var6.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                qe3Var6.e = i - Integer.MIN_VALUE;
                qe3Var = qe3Var6;
            } else {
                qe3Var = new qe3(xe3Var, r10Var);
            }
        }
        Object obj5 = qe3Var.c;
        Object objF = xz0.f();
        int i2 = qe3Var.e;
        try {
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        Object obj6 = qe3Var.b;
                        ?? r3 = qe3Var.a;
                        n32.b(obj5);
                        obj = obj6;
                        qe3Var5 = r3;
                        ja4Var = (ja4) obj5;
                        r1 = obj;
                        qe3Var = qe3Var5;
                        if (ja4Var instanceof i01) {
                        }
                        fu.a((Closeable) r1, (Throwable) null);
                        return ja4Var;
                    }
                    if (i2 == 2) {
                        Object obj7 = qe3Var.b;
                        ?? r32 = qe3Var.a;
                        n32.b(obj5);
                        obj2 = obj7;
                        qe3Var4 = r32;
                        ja4Var = (ja4) obj5;
                        r1 = obj2;
                        qe3Var = qe3Var4;
                        if (ja4Var instanceof i01) {
                            xs3.a((i01) ja4Var, false);
                        }
                        fu.a((Closeable) r1, (Throwable) null);
                        return ja4Var;
                    }
                    if (i2 == 3) {
                        Object obj8 = qe3Var.b;
                        ?? r33 = qe3Var.a;
                        n32.b(obj5);
                        obj3 = obj8;
                        qe3Var3 = r33;
                        ja4Var2 = (ja4) obj5;
                        r1 = obj3;
                        qe3Var = qe3Var3;
                        if (ja4Var2 instanceof i01) {
                        }
                        fu.a((Closeable) r1, (Throwable) null);
                        return ja4Var2;
                    }
                    if (i2 != 4) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Object obj9 = qe3Var.b;
                    ?? r34 = qe3Var.a;
                    n32.b(obj5);
                    obj4 = obj9;
                    qe3Var2 = r34;
                    ja4Var2 = (ja4) obj5;
                    r1 = obj4;
                    qe3Var = qe3Var2;
                    if (ja4Var2 instanceof i01) {
                        xs3.a((i01) ja4Var2, false);
                    }
                    fu.a((Closeable) r1, (Throwable) null);
                    return ja4Var2;
                }
                n32.b(obj5);
                g83 g83Var = xe3Var.d;
                s11 s11Var = s11.CUI_NAME_GET_SIGNAL_FROM_CACHE;
                List listL = tv.l();
                ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
                if (hs3.b().a == null) {
                    A2 = g83.a(g83Var, s11Var, listL, ks3Var);
                    try {
                        hs3.a().a.b.d = x11.SCAR_REQUEST_TYPE_PAW;
                        if (xe3Var.f) {
                            qe3Var.a = A2;
                            qe3Var.b = A2;
                            qe3Var.e = 1;
                            Object objB = xe3Var.b(r1, qe3Var);
                            if (objB != objF) {
                                qe3 qe3Var7 = A2;
                                qe3Var5 = qe3Var7;
                                obj5 = objB;
                                obj = qe3Var7;
                                ja4Var = (ja4) obj5;
                                r1 = obj;
                                qe3Var = qe3Var5;
                                if (ja4Var instanceof i01) {
                                }
                                fu.a((Closeable) r1, (Throwable) null);
                                return ja4Var;
                            }
                        } else {
                            qe3Var.a = A2;
                            qe3Var.b = A2;
                            qe3Var.e = 2;
                            Object objA = xe3Var.a(r1, qe3Var);
                            if (objA != objF) {
                                qe3 qe3Var8 = A2;
                                qe3Var4 = qe3Var8;
                                obj5 = objA;
                                obj2 = qe3Var8;
                                ja4Var = (ja4) obj5;
                                r1 = obj2;
                                qe3Var = qe3Var4;
                                if (ja4Var instanceof i01) {
                                }
                                fu.a((Closeable) r1, (Throwable) null);
                                return ja4Var;
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        closeable2 = A2;
                        try {
                            A2.b(th);
                            if (th instanceof la4) {
                                throw th;
                            }
                            if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                A2.a(th);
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
                    A = hs3.a(s11Var, tv.l(), true);
                    try {
                        hs3.a().a.b.d = x11.SCAR_REQUEST_TYPE_PAW;
                        if (xe3Var.f) {
                            qe3Var.a = A;
                            qe3Var.b = A;
                            qe3Var.e = 3;
                            Object objB2 = xe3Var.b(r1, qe3Var);
                            if (objB2 != objF) {
                                qe3 qe3Var9 = A;
                                qe3Var3 = qe3Var9;
                                obj5 = objB2;
                                obj3 = qe3Var9;
                                ja4Var2 = (ja4) obj5;
                                r1 = obj3;
                                qe3Var = qe3Var3;
                                if (ja4Var2 instanceof i01) {
                                }
                                fu.a((Closeable) r1, (Throwable) null);
                                return ja4Var2;
                            }
                        } else {
                            qe3Var.a = A;
                            qe3Var.b = A;
                            qe3Var.e = 4;
                            Object objA2 = xe3Var.a(r1, qe3Var);
                            if (objA2 != objF) {
                                qe3 qe3Var10 = A;
                                qe3Var2 = qe3Var10;
                                obj5 = objA2;
                                obj4 = qe3Var10;
                                ja4Var2 = (ja4) obj5;
                                r1 = obj4;
                                qe3Var = qe3Var2;
                                if (ja4Var2 instanceof i01) {
                                }
                                fu.a((Closeable) r1, (Throwable) null);
                                return ja4Var2;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        closeable = A;
                        try {
                            A.b(th);
                            if (th instanceof la4) {
                                throw th;
                            }
                            if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                A.a(th);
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
                            try {
                                throw th;
                            } finally {
                            }
                        }
                    }
                }
                return objF;
            } catch (Throwable th3) {
                th = th3;
                A2 = qe3Var;
                closeable2 = r1;
            }
        } catch (Throwable th4) {
            th = th4;
            A = qe3Var;
            closeable = r1;
        }
    }

    public final Object a(boolean z, s10 s10Var) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("accept_3p_cookie", z);
        BannerSignalRequest bannerSignalRequestW = ((BannerSignalRequest.Builder) new BannerSignalRequest.Builder("requester_type_6").s(bundle)).w();
        eh3 eh3VarA = ((x54) this.e.get()).a((BaseRequest) bannerSignalRequestW).a((SignalRequest) bannerSignalRequestW).c().b().a().a();
        eh3VarA.getClass();
        return eh3.a(eh3VarA, (r10) s10Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(boolean z, r10 r10Var) {
        re3 re3Var;
        ax axVarC;
        ng1 ng1Var;
        if (r10Var instanceof re3) {
            re3Var = (re3) r10Var;
            int i = re3Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                re3Var.g = i - Integer.MIN_VALUE;
            } else {
                re3Var = new re3(this, r10Var);
            }
        }
        Object obj = re3Var.e;
        Object objF = xz0.f();
        int i2 = re3Var.g;
        try {
            if (i2 == 0) {
                n32.b(obj);
                axVarC = cx.c((b21) null, 1, (Object) null);
                ng1Var = this.g;
                re3Var.a = this;
                re3Var.b = axVarC;
                re3Var.c = ng1Var;
                re3Var.d = z;
                re3Var.g = 1;
                if (ng1Var.c(null, re3Var) != objF) {
                }
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    n32.b(obj);
                    return obj;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = re3Var.d;
            ng1 ng1Var2 = re3Var.c;
            axVarC = re3Var.b;
            xe3 xe3Var = re3Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = xe3Var;
            defpackage.ae3.a(this.i.get(fn.a(z)));
            uj2 uj2VarE = hs3.a().e();
            kv kvVarV = af3.v();
            kvVarV.getClass();
            kvVarV.getClass();
            kvVarV.i(z);
            kvVarV.h(false);
            vz0 vz0VarB = kvVarV.b();
            vz0VarB.getClass();
            uj2VarE.B = (af3) vz0VarB;
            List arrayList = (List) this.j.get(fn.a(z));
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(axVarC);
            this.j.put(fn.a(z), arrayList);
            j03 j03Var = j03.a;
            ng1Var.b(null);
            re3Var.a = null;
            re3Var.b = null;
            re3Var.c = null;
            re3Var.g = 2;
            Object objG = axVarC.G(re3Var);
            return objG == objF ? objF : objG;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }
}
