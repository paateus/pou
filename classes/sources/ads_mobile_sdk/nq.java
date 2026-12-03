package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import defpackage.ja4;
import defpackage.la4;
import defpackage.rb4;
import defpackage.u04;
import defpackage.xx3;
import java.io.Closeable;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class nq extends n2 implements defpackage.ge3 {
    public final defpackage.kj3 l;
    public final mb0 m;
    public final iz3 n;
    public final o20 o;
    public final w61 p;
    public final km q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nq(defpackage.vl3 vl3Var, mb0 mb0Var, iz3 iz3Var, o20 o20Var, w61 w61Var, km kmVar, ks3 ks3Var, BaseRequest baseRequest, j53 j53Var, long j, int i, i2 i2Var, zy zyVar, ec3 ec3Var, String str, eo2 eo2Var, t91 t91Var) {
        super(ks3Var, baseRequest, j53Var, j, i, i2Var, zyVar, ec3Var, str, eo2Var, t91Var);
        vl3Var.getClass();
        mb0Var.getClass();
        iz3Var.getClass();
        o20Var.getClass();
        w61Var.getClass();
        kmVar.getClass();
        ks3Var.getClass();
        baseRequest.getClass();
        j53Var.getClass();
        i2Var.getClass();
        zyVar.getClass();
        ec3Var.getClass();
        str.getClass();
        eo2Var.getClass();
        t91Var.getClass();
        this.l = vl3Var;
        this.m = mb0Var;
        this.n = iz3Var;
        this.o = o20Var;
        this.p = w61Var;
        this.q = kmVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02c3 A[Catch: all -> 0x029d, TRY_LEAVE, TryCatch #6 {all -> 0x029d, blocks: (B:86:0x028a, B:88:0x0291, B:90:0x0295, B:92:0x0299, B:95:0x02a0, B:97:0x02a4, B:99:0x02a8, B:101:0x02ac, B:102:0x02ad, B:103:0x02b2, B:104:0x02b3, B:105:0x02ba, B:106:0x02bb, B:107:0x02c2, B:108:0x02c3), top: B:153:0x028a }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02d4 A[Catch: all -> 0x02e0, TryCatch #0 {all -> 0x02e0, blocks: (B:115:0x02cd, B:117:0x02d4, B:119:0x02d8, B:121:0x02dc, B:124:0x02e3, B:126:0x02e7, B:128:0x02eb, B:130:0x02ef, B:131:0x02f0, B:132:0x02f5, B:133:0x02f6, B:134:0x02fd, B:135:0x02fe, B:136:0x0305, B:137:0x0306), top: B:142:0x02cd }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0306 A[Catch: all -> 0x02e0, TRY_LEAVE, TryCatch #0 {all -> 0x02e0, blocks: (B:115:0x02cd, B:117:0x02d4, B:119:0x02d8, B:121:0x02dc, B:124:0x02e3, B:126:0x02e7, B:128:0x02eb, B:130:0x02ef, B:131:0x02f0, B:132:0x02f5, B:133:0x02f6, B:134:0x02fd, B:135:0x02fe, B:136:0x0305, B:137:0x0306), top: B:142:0x02cd }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0108 A[Catch: all -> 0x00c1, TRY_LEAVE, TryCatch #1 {all -> 0x00c1, blocks: (B:23:0x00bd, B:33:0x0102, B:35:0x0108), top: B:143:0x00bd }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0240 A[Catch: all -> 0x005f, TRY_LEAVE, TryCatch #7 {all -> 0x005f, blocks: (B:15:0x0053, B:72:0x023a, B:74:0x0240), top: B:154:0x0053 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x024d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0291 A[Catch: all -> 0x029d, TryCatch #6 {all -> 0x029d, blocks: (B:86:0x028a, B:88:0x0291, B:90:0x0295, B:92:0x0299, B:95:0x02a0, B:97:0x02a4, B:99:0x02a8, B:101:0x02ac, B:102:0x02ad, B:103:0x02b2, B:104:0x02b3, B:105:0x02ba, B:106:0x02bb, B:107:0x02c2, B:108:0x02c3), top: B:153:0x028a }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v36, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r4v37 */
    /* JADX WARN: Type inference failed for: r4v38 */
    /* JADX WARN: Type inference failed for: r4v40, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r4v41 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(nq nqVar, r10 r10Var) throws Throwable {
        lq lqVar;
        ?? r3;
        rr3 rr3Var;
        ja4 ja4Var;
        r31 r31Var;
        defpackage.r24 r24Var;
        nq nqVar2;
        h41 h41Var;
        e12 e12Var;
        r31 r31Var2;
        e12 e12Var2;
        ja4 ja4Var2;
        e12 e12Var3;
        h41 h41Var2;
        nq nqVar3;
        Object obj;
        defpackage.r24 r24Var2;
        r31 r31Var3;
        rr3 rr3VarA;
        Closeable closeable;
        ?? r4;
        Object objA;
        defpackage.r24 r24Var3;
        r31 r31Var4;
        h41 h41Var3;
        nq nqVar4;
        String strA;
        ja4 ja4Var3;
        defpackage.r24 r24Var4;
        nq nqVar5 = nqVar;
        if (r10Var instanceof lq) {
            lqVar = (lq) r10Var;
            int i = lqVar.i;
            if ((i & Integer.MIN_VALUE) != 0) {
                lqVar.i = i - Integer.MIN_VALUE;
            } else {
                lqVar = new lq(nqVar5, r10Var);
            }
        }
        lq lqVar2 = lqVar;
        Object objA2 = lqVar2.g;
        Object objF = xz0.f();
        switch (lqVar2.i) {
            case 0:
                n32.b(objA2);
                s11 s11Var = s11.CUI_NAME_CREATIVE_WEBVIEW_INITIALIZATION;
                WeakHashMap weakHashMap = hs3.a;
                rr3 rr3VarA2 = hs3.a(s11Var, tv.l(), true);
                try {
                    iz3 iz3Var = nqVar5.n;
                    v14 v14Var = new v14(u14.d, 0, 0, 14);
                    ks3 ks3Var = nqVar5.a;
                    mb0 mb0Var = nqVar5.m;
                    eo2 eo2Var = nqVar5.j;
                    t91 t91Var = nqVar5.k;
                    lqVar2.a = nqVar5;
                    lqVar2.b = rr3VarA2;
                    lqVar2.c = rr3VarA2;
                    lqVar2.i = 1;
                    Object objA3 = iz3.a(iz3Var, v14Var, ks3Var, mb0Var, eo2Var, t91Var, lqVar2, 32);
                    lqVar2 = lqVar2;
                    if (objA3 != objF) {
                        rr3Var = rr3VarA2;
                        objA2 = objA3;
                        r3 = rr3Var;
                        ja4Var = (ja4) objA2;
                        if (ja4Var instanceof i01) {
                            xs3.a((i01) ja4Var, false);
                        }
                        fu.a((Closeable) r3, (Throwable) null);
                        if (!(ja4Var instanceof i01)) {
                            return (i01) ja4Var;
                        }
                        ja4Var.getClass();
                        h41 h41Var4 = (h41) ((q01) ja4Var).b;
                        r31Var = h41Var4.a;
                        Object obj2 = nqVar5.l.get();
                        obj2.getClass();
                        r24Var = (defpackage.r24) ((defpackage.x04) ((defpackage.x04) ((defpackage.x04) ((defpackage.x04) ((defpackage.x04) nqVar5.a((rb4) obj2, false)).a(r31Var)).a(nqVar5.m)).b(h41Var4)).a(h41Var4)).a();
                        xx3 xx3VarC = r24Var.c();
                        u04 u04VarC = r31Var.c();
                        defpackage.fc3 km0Var = u04VarC instanceof defpackage.fc3 ? (defpackage.fc3) u04VarC : null;
                        if (km0Var == null) {
                            km0Var = new km0(r31Var);
                        }
                        lqVar2.a = nqVar5;
                        lqVar2.b = h41Var4;
                        lqVar2.c = r31Var;
                        lqVar2.d = r24Var;
                        lqVar2.i = 2;
                        if (xx3VarC.a(km0Var, lqVar2) != objF) {
                            nqVar2 = nqVar5;
                            h41Var = h41Var4;
                            e12Var = new e12();
                            lqVar2.a = nqVar2;
                            lqVar2.b = h41Var;
                            lqVar2.c = r31Var;
                            lqVar2.d = r24Var;
                            lqVar2.e = e12Var;
                            lqVar2.f = e12Var;
                            lqVar2.i = 3;
                            objA2 = nqVar2.a(lqVar2);
                            if (objA2 != objF) {
                                r31Var2 = r31Var;
                                e12Var2 = e12Var;
                                ja4Var2 = (ja4) objA2;
                                if (!(ja4Var2 instanceof i01)) {
                                    return (i01) ja4Var2;
                                }
                                ja4Var2.getClass();
                                e12Var.a = ((q01) ja4Var2).b;
                                ze2 ze2VarE = r24Var.e();
                                lqVar2.a = nqVar2;
                                lqVar2.b = h41Var;
                                lqVar2.c = r31Var2;
                                lqVar2.d = r24Var;
                                lqVar2.e = e12Var2;
                                lqVar2.f = null;
                                lqVar2.i = 4;
                                ze2VarE.getClass();
                                Object objA4 = ze2.a(ze2VarE, r31Var2, true, lqVar2);
                                if (objA4 != objF) {
                                    e12Var3 = e12Var2;
                                    h41Var2 = h41Var;
                                    nqVar3 = nqVar2;
                                    obj = objA4;
                                    r24Var2 = r24Var;
                                    r31Var3 = r31Var2;
                                    if (((Boolean) obj).booleanValue() && (strA = nqVar3.p.a(nqVar3.f)) != null) {
                                        w61 w61Var = nqVar3.p;
                                        String str = (String) e12Var3.a;
                                        w61Var.getClass();
                                        str.getClass();
                                        e12Var3.a = w61.a(str, sv.e(strA));
                                    }
                                    s11 s11Var2 = s11.CUI_NAME_CREATIVE_WEBVIEW_LOAD;
                                    WeakHashMap weakHashMap2 = hs3.a;
                                    rr3VarA = hs3.a(s11Var2, tv.l(), true);
                                    try {
                                        String str2 = (String) e12Var3.a;
                                        vc1 vc1Var = nqVar3.f.J;
                                        vc1Var.getClass();
                                        String str3 = vc1Var.c;
                                        lqVar2.a = nqVar3;
                                        lqVar2.b = h41Var2;
                                        lqVar2.c = r31Var3;
                                        lqVar2.d = r24Var2;
                                        lqVar2.e = rr3VarA;
                                        lqVar2.f = rr3VarA;
                                        lqVar2.i = 5;
                                        r31 r31Var5 = r31Var3;
                                        objA = r31.a(r31Var5, str2, str3, true, (r10) lqVar2, 12);
                                        if (objA != objF) {
                                            r24Var3 = r24Var2;
                                            r31Var4 = r31Var5;
                                            h41Var3 = h41Var2;
                                            nqVar4 = nqVar3;
                                            closeable = rr3VarA;
                                            r4 = closeable;
                                            objA2 = objA;
                                            ja4Var3 = (ja4) objA2;
                                            if (ja4Var3 instanceof i01) {
                                                xs3.a((i01) ja4Var3, false);
                                            }
                                            fu.a(closeable, (Throwable) null);
                                            if (!(ja4Var3 instanceof i01)) {
                                                return ja4Var3;
                                            }
                                            a20 coroutineContext = nqVar4.o.getCoroutineContext();
                                            mq mqVar = new mq(nqVar4, h41Var3, r24Var3, r31Var4, null);
                                            defpackage.r24 r24Var5 = r24Var3;
                                            lqVar2.a = r24Var5;
                                            lqVar2.b = null;
                                            lqVar2.c = null;
                                            lqVar2.d = null;
                                            lqVar2.e = null;
                                            lqVar2.f = null;
                                            lqVar2.i = 6;
                                            if (zn.g(coroutineContext, mqVar, lqVar2) != objF) {
                                                r24Var4 = r24Var5;
                                                return new q01(rh0.w(new q01(r24Var4.a())));
                                            }
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        closeable = rr3VarA;
                                        r4 = closeable;
                                        try {
                                            r4.b(th);
                                            if (!(th instanceof la4)) {
                                                throw th;
                                            }
                                            if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                                r4.a(th);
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
                                }
                            }
                        }
                    }
                    return objF;
                } catch (Throwable th2) {
                    th = th2;
                    r3 = rr3VarA2;
                    rr3Var = r3;
                    try {
                        rr3Var.b(th);
                        if (!(th instanceof la4)) {
                        }
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
                break;
            case 1:
                r3 = (Closeable) lqVar2.c;
                rr3Var = (rr3) lqVar2.b;
                nqVar5 = (nq) lqVar2.a;
                try {
                    n32.b(objA2);
                    r3 = r3;
                    ja4Var = (ja4) objA2;
                    if (ja4Var instanceof i01) {
                    }
                    fu.a((Closeable) r3, (Throwable) null);
                    if (!(ja4Var instanceof i01)) {
                    }
                } catch (Throwable th3) {
                    th = th3;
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
                break;
            case 2:
                defpackage.r24 r24Var6 = lqVar2.d;
                r31Var = (r31) lqVar2.c;
                h41 h41Var5 = (h41) lqVar2.b;
                nq nqVar6 = (nq) lqVar2.a;
                n32.b(objA2);
                h41Var = h41Var5;
                nqVar2 = nqVar6;
                r24Var = r24Var6;
                e12Var = new e12();
                lqVar2.a = nqVar2;
                lqVar2.b = h41Var;
                lqVar2.c = r31Var;
                lqVar2.d = r24Var;
                lqVar2.e = e12Var;
                lqVar2.f = e12Var;
                lqVar2.i = 3;
                objA2 = nqVar2.a(lqVar2);
                if (objA2 != objF) {
                }
                return objF;
            case 3:
                e12Var = (e12) lqVar2.f;
                e12Var2 = (e12) lqVar2.e;
                r24Var = lqVar2.d;
                r31Var2 = (r31) lqVar2.c;
                h41Var = (h41) lqVar2.b;
                nqVar2 = (nq) lqVar2.a;
                n32.b(objA2);
                ja4Var2 = (ja4) objA2;
                if (!(ja4Var2 instanceof i01)) {
                }
                break;
            case 4:
                e12Var3 = (e12) lqVar2.e;
                defpackage.r24 r24Var7 = lqVar2.d;
                r31Var3 = (r31) lqVar2.c;
                h41 h41Var6 = (h41) lqVar2.b;
                nq nqVar7 = (nq) lqVar2.a;
                n32.b(objA2);
                obj = objA2;
                r24Var2 = r24Var7;
                h41Var2 = h41Var6;
                nqVar3 = nqVar7;
                if (((Boolean) obj).booleanValue()) {
                    w61 w61Var2 = nqVar3.p;
                    String str4 = (String) e12Var3.a;
                    w61Var2.getClass();
                    str4.getClass();
                    e12Var3.a = w61.a(str4, sv.e(strA));
                    break;
                }
                s11 s11Var22 = s11.CUI_NAME_CREATIVE_WEBVIEW_LOAD;
                WeakHashMap weakHashMap22 = hs3.a;
                rr3VarA = hs3.a(s11Var22, tv.l(), true);
                String str22 = (String) e12Var3.a;
                vc1 vc1Var2 = nqVar3.f.J;
                vc1Var2.getClass();
                String str32 = vc1Var2.c;
                lqVar2.a = nqVar3;
                lqVar2.b = h41Var2;
                lqVar2.c = r31Var3;
                lqVar2.d = r24Var2;
                lqVar2.e = rr3VarA;
                lqVar2.f = rr3VarA;
                lqVar2.i = 5;
                r31 r31Var52 = r31Var3;
                objA = r31.a(r31Var52, str22, str32, true, (r10) lqVar2, 12);
                if (objA != objF) {
                }
                return objF;
            case 5:
                closeable = (Closeable) lqVar2.f;
                r4 = (rr3) lqVar2.e;
                defpackage.r24 r24Var8 = lqVar2.d;
                r31 r31Var6 = (r31) lqVar2.c;
                h41 h41Var7 = (h41) lqVar2.b;
                nq nqVar8 = (nq) lqVar2.a;
                try {
                    n32.b(objA2);
                    r24Var3 = r24Var8;
                    r31Var4 = r31Var6;
                    h41Var3 = h41Var7;
                    nqVar4 = nqVar8;
                    r4 = r4;
                    ja4Var3 = (ja4) objA2;
                    if (ja4Var3 instanceof i01) {
                    }
                    fu.a(closeable, (Throwable) null);
                    if (!(ja4Var3 instanceof i01)) {
                    }
                } catch (Throwable th4) {
                    th = th4;
                    r4.b(th);
                    if (!(th instanceof la4)) {
                    }
                }
                break;
            case 6:
                r24Var4 = (defpackage.r24) lqVar2.a;
                n32.b(objA2);
                return new q01(rh0.w(new q01(r24Var4.a())));
            default:
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    @Override // defpackage.vt3
    public final boolean b() {
        vc1 vc1Var = this.f.J;
        if ((vc1Var != null ? vc1Var.a : null) == null) {
            return (vc1Var != null ? vc1Var.b : null) != null;
        }
        return true;
    }

    public /* synthetic */ nq(defpackage.vl3 vl3Var, mb0 mb0Var, iz3 iz3Var, o20 o20Var, w61 w61Var, km kmVar, ks3 ks3Var, BaseRequest baseRequest, j53 j53Var, long j, int i, i2 i2Var, zy zyVar, ec3 ec3Var, String str, eo2 eo2Var) {
        this(vl3Var, mb0Var, iz3Var, o20Var, w61Var, kmVar, ks3Var, baseRequest, j53Var, j, i, i2Var, zyVar, ec3Var, str, eo2Var, new t91());
    }

    @Override // ads_mobile_sdk.n2
    public final Object a(boolean z, r10 r10Var) {
        return a(this, r10Var);
    }

    @Override // defpackage.ge3
    public final km a() {
        return this.q;
    }
}
