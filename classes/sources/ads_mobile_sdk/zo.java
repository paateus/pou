package ads_mobile_sdk;

import android.content.Context;
import android.util.TypedValue;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerRequest;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import defpackage.ja4;
import defpackage.la4;
import defpackage.p24;
import defpackage.rb4;
import defpackage.u04;
import defpackage.xx3;
import java.io.Closeable;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zo extends n2 implements defpackage.ge3 {
    public final Context l;
    public final defpackage.kj3 m;
    public final mb0 n;
    public final iz3 o;
    public final defpackage.xo3 p;
    public final o20 q;
    public final w61 r;
    public final km s;
    public final BannerRequest t;

    /* JADX WARN: Illegal instructions before constructor call */
    public zo(Context context, defpackage.vl3 vl3Var, mb0 mb0Var, iz3 iz3Var, defpackage.xo3 xo3Var, o20 o20Var, w61 w61Var, km kmVar, ks3 ks3Var, BaseRequest baseRequest, j53 j53Var, long j, int i, i2 i2Var, zy zyVar, ec3 ec3Var, String str, BannerRequest bannerRequest, defpackage.vl3 vl3Var2) {
        context.getClass();
        vl3Var.getClass();
        mb0Var.getClass();
        iz3Var.getClass();
        xo3Var.getClass();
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
        bannerRequest.getClass();
        vl3Var2.getClass();
        Object obj = vl3Var2.get();
        obj.getClass();
        super(ks3Var, baseRequest, j53Var, j, i, i2Var, zyVar, ec3Var, str, (eo2) obj);
        this.l = context;
        this.m = vl3Var;
        this.n = mb0Var;
        this.o = iz3Var;
        this.p = xo3Var;
        this.q = o20Var;
        this.r = w61Var;
        this.s = kmVar;
        this.t = bannerRequest;
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x030d, code lost:
    
        if (r14.a(r0, r6) != r15) goto L104;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0335 A[Catch: all -> 0x0341, TryCatch #0 {all -> 0x0341, blocks: (B:108:0x032e, B:110:0x0335, B:112:0x0339, B:114:0x033d, B:117:0x0344, B:119:0x0348, B:121:0x034c, B:123:0x0350, B:124:0x0351, B:125:0x0356, B:126:0x0357, B:127:0x035e, B:128:0x035f, B:129:0x0366, B:130:0x0367), top: B:164:0x032e }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0367 A[Catch: all -> 0x0341, TRY_LEAVE, TryCatch #0 {all -> 0x0341, blocks: (B:108:0x032e, B:110:0x0335, B:112:0x0339, B:114:0x033d, B:117:0x0344, B:119:0x0348, B:121:0x034c, B:123:0x0350, B:124:0x0351, B:125:0x0356, B:126:0x0357, B:127:0x035e, B:128:0x035f, B:129:0x0366, B:130:0x0367), top: B:164:0x032e }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x037b A[Catch: all -> 0x0387, TryCatch #1 {all -> 0x0387, blocks: (B:137:0x0374, B:139:0x037b, B:141:0x037f, B:143:0x0383, B:146:0x038a, B:148:0x038e, B:150:0x0392, B:152:0x0396, B:153:0x0397, B:154:0x039c, B:155:0x039d, B:156:0x03a4, B:157:0x03a5, B:158:0x03ac, B:159:0x03ad), top: B:165:0x0374 }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03ad A[Catch: all -> 0x0387, TRY_LEAVE, TryCatch #1 {all -> 0x0387, blocks: (B:137:0x0374, B:139:0x037b, B:141:0x037f, B:143:0x0383, B:146:0x038a, B:148:0x038e, B:150:0x0392, B:152:0x0396, B:153:0x0397, B:154:0x039c, B:155:0x039d, B:156:0x03a4, B:157:0x03a5, B:158:0x03ac, B:159:0x03ad), top: B:165:0x0374 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0183 A[Catch: all -> 0x00cf, TRY_LEAVE, TryCatch #7 {all -> 0x00cf, blocks: (B:25:0x00c9, B:48:0x017d, B:50:0x0183), top: B:176:0x00c9 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02c1 A[Catch: all -> 0x0068, TRY_LEAVE, TryCatch #2 {all -> 0x0068, blocks: (B:16:0x0060, B:87:0x02bb, B:89:0x02c1), top: B:166:0x0060 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02ce A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02cf  */
    /* JADX WARN: Type inference failed for: r0v33, types: [p24] */
    /* JADX WARN: Type inference failed for: r0v40, types: [p24] */
    /* JADX WARN: Type inference failed for: r13v14, types: [p24] */
    /* JADX WARN: Type inference failed for: r1v30, types: [p24] */
    @Override // ads_mobile_sdk.n2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(boolean z, r10 r10Var) throws Throwable {
        xo xoVar;
        v14 v14Var;
        rr3 rr3Var;
        CancellationException cancellationException;
        Closeable closeable;
        xo xoVar2;
        zo zoVar;
        ja4 ja4Var;
        h41 h41Var;
        zo zoVar2;
        r31 r31Var;
        be0 be0Var;
        e12 e12Var;
        h41 h41Var2;
        zo zoVar3;
        r31 r31Var2;
        e12 e12Var2;
        be0 be0Var2;
        ja4 ja4Var2;
        e12 e12Var3;
        be0 be0Var3;
        r31 r31Var3;
        h41 h41Var3;
        zo zoVar4;
        rr3 rr3VarA;
        rr3 rr3Var2;
        CancellationException cancellationException2;
        Closeable closeable2;
        Object objA;
        zo zoVar5;
        h41 h41Var4;
        String strA;
        ja4 ja4Var3;
        zo zoVar6;
        p24 p24Var;
        q41 q41VarD;
        if (r10Var instanceof xo) {
            xoVar = (xo) r10Var;
            int i = xoVar.i;
            if ((i & Integer.MIN_VALUE) != 0) {
                xoVar.i = i - Integer.MIN_VALUE;
            } else {
                xoVar = new xo(this, r10Var);
            }
        }
        xo xoVar3 = xoVar;
        Object objA2 = xoVar3.g;
        Object objF = xz0.f();
        switch (xoVar3.i) {
            case 0:
                n32.b(objA2);
                Context context = this.l;
                List list = this.f.g;
                context.getClass();
                list.getClass();
                if (list.isEmpty()) {
                    v14Var = null;
                } else {
                    p2 p2Var = (p2) list.get(0);
                    int i2 = p2Var.a;
                    int i3 = p2Var.b;
                    boolean z2 = p2Var.c;
                    if (z2) {
                        i2 = 320;
                        i3 = 50;
                    }
                    context.getClass();
                    context.getClass();
                    context.getResources().getDisplayMetrics().getClass();
                    int iCeil = (int) Math.ceil(TypedValue.applyDimension(1, i2, r3));
                    context.getResources().getDisplayMetrics().getClass();
                    int iCeil2 = (int) Math.ceil(TypedValue.applyDimension(1, i3, r14));
                    v14Var = z2 ? new v14(u14.c, iCeil, iCeil2, true) : new v14(u14.b, iCeil, iCeil2, 8);
                }
                if (v14Var == null) {
                    return new m01("WebViewSize could not be determined from AdConfiguration.adSizes", kk1.a);
                }
                s11 s11Var = s11.CUI_NAME_CREATIVE_WEBVIEW_INITIALIZATION;
                WeakHashMap weakHashMap = hs3.a;
                rr3 rr3VarA2 = hs3.a(s11Var, tv.l(), true);
                try {
                    iz3 iz3Var = this.o;
                    ks3 ks3Var = this.a;
                    mb0 mb0Var = this.n;
                    xoVar2 = xoVar3;
                    eo2 eo2Var = this.j;
                    xoVar2.a = this;
                    xoVar2.b = rr3VarA2;
                    xoVar2.c = rr3VarA2;
                    xoVar2.i = 1;
                    Object objA3 = iz3.a(iz3Var, v14Var, ks3Var, mb0Var, eo2Var, (t91) null, xoVar2, 48);
                    if (objA3 != objF) {
                        rr3Var = rr3VarA2;
                        objA2 = objA3;
                        zoVar = this;
                        closeable = rr3Var;
                        ja4Var = (ja4) objA2;
                        if (ja4Var instanceof i01) {
                            xs3.a((i01) ja4Var, false);
                        }
                        fu.a(closeable, (Throwable) null);
                        if (!(ja4Var instanceof i01)) {
                            return (i01) ja4Var;
                        }
                        ja4Var.getClass();
                        h41 h41Var5 = (h41) ((q01) ja4Var).b;
                        r31 r31Var4 = h41Var5.a;
                        Object obj = zoVar.m.get();
                        obj.getClass();
                        ae0 ae0Var = (ae0) ((defpackage.s04) zoVar.a((rb4) obj, false));
                        ae0Var.p = h41Var5;
                        r31Var4.getClass();
                        ae0Var.r = r31Var4;
                        ae0Var.s = h41Var5;
                        mb0 mb0Var2 = zoVar.n;
                        mb0Var2.getClass();
                        ae0Var.t = mb0Var2;
                        defpackage.xo3 xo3Var = zoVar.p;
                        xo3Var.getClass();
                        ae0Var.q = xo3Var;
                        be0 be0VarA = ae0Var.a();
                        xx3 xx3Var = (xx3) be0VarA.j1.get();
                        u04 u04VarC = r31Var4.c();
                        defpackage.fc3 km0Var = u04VarC instanceof defpackage.fc3 ? (defpackage.fc3) u04VarC : null;
                        if (km0Var == null) {
                            km0Var = new km0(r31Var4);
                        }
                        xoVar2.a = zoVar;
                        xoVar2.b = h41Var5;
                        xoVar2.c = r31Var4;
                        xoVar2.d = be0VarA;
                        xoVar2.i = 2;
                        if (xx3Var.a(km0Var, xoVar2) != objF) {
                            h41Var = h41Var5;
                            zoVar2 = zoVar;
                            r31Var = r31Var4;
                            be0Var = be0VarA;
                            e12Var = new e12();
                            xoVar2.a = zoVar2;
                            xoVar2.b = h41Var;
                            xoVar2.c = r31Var;
                            xoVar2.d = be0Var;
                            xoVar2.e = e12Var;
                            xoVar2.f = e12Var;
                            xoVar2.i = 3;
                            objA2 = zoVar2.a(xoVar2);
                            if (objA2 != objF) {
                                h41Var2 = h41Var;
                                zoVar3 = zoVar2;
                                r31Var2 = r31Var;
                                e12Var2 = e12Var;
                                be0Var2 = be0Var;
                                ja4Var2 = (ja4) objA2;
                                if (!(ja4Var2 instanceof i01)) {
                                    return (i01) ja4Var2;
                                }
                                ja4Var2.getClass();
                                e12Var.a = ((q01) ja4Var2).b;
                                ze2 ze2Var = (ze2) be0Var2.Q.get();
                                xoVar2.a = zoVar3;
                                xoVar2.b = h41Var2;
                                xoVar2.c = r31Var2;
                                xoVar2.d = be0Var2;
                                xoVar2.e = e12Var2;
                                xoVar2.f = null;
                                xoVar2.i = 4;
                                ze2Var.getClass();
                                objA2 = ze2.a(ze2Var, r31Var2, true, xoVar2);
                                if (objA2 != objF) {
                                    e12Var3 = e12Var2;
                                    be0Var3 = be0Var2;
                                    r31Var3 = r31Var2;
                                    h41Var3 = h41Var2;
                                    zoVar4 = zoVar3;
                                    if (((Boolean) objA2).booleanValue() && (strA = zoVar4.r.a(zoVar4.f)) != null) {
                                        w61 w61Var = zoVar4.r;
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
                                        vc1 vc1Var = zoVar4.f.J;
                                        vc1Var.getClass();
                                        String str3 = vc1Var.c;
                                        xoVar2.a = zoVar4;
                                        xoVar2.b = h41Var3;
                                        xoVar2.c = r31Var3;
                                        xoVar2.d = be0Var3;
                                        xoVar2.e = rr3VarA;
                                        xoVar2.f = rr3VarA;
                                        xoVar2.i = 5;
                                        objA = r31.a(r31Var3, str2, str3, true, (r10) xoVar2, 12);
                                        if (objA != objF) {
                                            rr3Var2 = rr3VarA;
                                            zoVar5 = zoVar4;
                                            h41Var4 = h41Var3;
                                            objA2 = objA;
                                            closeable2 = rr3Var2;
                                            ja4Var3 = (ja4) objA2;
                                            if (ja4Var3 instanceof i01) {
                                                xs3.a((i01) ja4Var3, false);
                                            }
                                            fu.a(closeable2, (Throwable) null);
                                            if (!(ja4Var3 instanceof i01)) {
                                                return ja4Var3;
                                            }
                                            a20 coroutineContext = zoVar5.q.getCoroutineContext();
                                            yo yoVar = new yo(zoVar5, h41Var4, be0Var3, null);
                                            xoVar2.a = zoVar5;
                                            xoVar2.b = r31Var3;
                                            xoVar2.c = be0Var3;
                                            xoVar2.d = null;
                                            xoVar2.e = null;
                                            xoVar2.f = null;
                                            xoVar2.i = 6;
                                            if (zn.g(coroutineContext, yoVar, xoVar2) != objF) {
                                                zoVar6 = zoVar5;
                                                p24Var = be0Var3;
                                                q41VarD = r31Var3.d();
                                                if (q41VarD != null && (r0 = zoVar6.t.g()) != null) {
                                                    xoVar2.a = p24Var;
                                                    xoVar2.b = null;
                                                    xoVar2.c = null;
                                                    xoVar2.i = 7;
                                                    break;
                                                }
                                                return new q01(rh0.w(new q01((ck1) ((be0) p24Var).U.get())));
                                            }
                                        }
                                    } catch (Throwable th) {
                                        rr3Var2 = rr3VarA;
                                        cancellationException2 = th;
                                        closeable2 = rr3Var2;
                                        try {
                                            rr3Var2.b(cancellationException2);
                                            if (!(cancellationException2 instanceof la4)) {
                                            }
                                        } finally {
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return objF;
                } catch (Throwable th2) {
                    rr3Var = rr3VarA2;
                    cancellationException = th2;
                    closeable = rr3Var;
                    try {
                        rr3Var.b(cancellationException);
                        if (!(cancellationException instanceof la4)) {
                            throw cancellationException;
                        }
                        if (!(cancellationException instanceof dw2) && !(cancellationException instanceof CancellationException)) {
                            rr3Var.a(cancellationException);
                        }
                        if (cancellationException instanceof dw2) {
                            throw new i21((dw2) cancellationException);
                        }
                        if (cancellationException instanceof CancellationException) {
                            throw new wz0(cancellationException);
                        }
                        if (cancellationException instanceof w01) {
                            throw cancellationException;
                        }
                        throw new b01(cancellationException);
                    } finally {
                        try {
                            throw th;
                        } finally {
                        }
                    }
                }
            case 1:
                closeable = (Closeable) xoVar3.c;
                rr3Var = (rr3) xoVar3.b;
                zoVar = (zo) xoVar3.a;
                try {
                    n32.b(objA2);
                    xoVar2 = xoVar3;
                    ja4Var = (ja4) objA2;
                    if (ja4Var instanceof i01) {
                    }
                    fu.a(closeable, (Throwable) null);
                    if (!(ja4Var instanceof i01)) {
                    }
                } catch (Throwable th3) {
                    cancellationException = th3;
                    rr3Var.b(cancellationException);
                    if (!(cancellationException instanceof la4)) {
                    }
                }
                break;
            case 2:
                ?? r13 = xoVar3.d;
                r31Var = (r31) xoVar3.c;
                h41 h41Var6 = (h41) xoVar3.b;
                zoVar2 = (zo) xoVar3.a;
                n32.b(objA2);
                h41Var = h41Var6;
                xoVar2 = xoVar3;
                be0Var = r13;
                e12Var = new e12();
                xoVar2.a = zoVar2;
                xoVar2.b = h41Var;
                xoVar2.c = r31Var;
                xoVar2.d = be0Var;
                xoVar2.e = e12Var;
                xoVar2.f = e12Var;
                xoVar2.i = 3;
                objA2 = zoVar2.a(xoVar2);
                if (objA2 != objF) {
                }
                return objF;
            case 3:
                e12Var = (e12) xoVar3.f;
                e12Var2 = (e12) xoVar3.e;
                ?? r1 = xoVar3.d;
                r31Var2 = (r31) xoVar3.c;
                h41 h41Var7 = (h41) xoVar3.b;
                zo zoVar7 = (zo) xoVar3.a;
                n32.b(objA2);
                xoVar2 = xoVar3;
                h41Var2 = h41Var7;
                zoVar3 = zoVar7;
                be0Var2 = r1;
                ja4Var2 = (ja4) objA2;
                if (!(ja4Var2 instanceof i01)) {
                }
                break;
            case 4:
                e12Var3 = (e12) xoVar3.e;
                ?? r0 = xoVar3.d;
                r31 r31Var5 = (r31) xoVar3.c;
                h41 h41Var8 = (h41) xoVar3.b;
                zoVar3 = (zo) xoVar3.a;
                n32.b(objA2);
                be0Var3 = r0;
                r31Var3 = r31Var5;
                h41Var3 = h41Var8;
                xoVar2 = xoVar3;
                zoVar4 = zoVar3;
                if (((Boolean) objA2).booleanValue()) {
                    w61 w61Var2 = zoVar4.r;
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
                vc1 vc1Var2 = zoVar4.f.J;
                vc1Var2.getClass();
                String str32 = vc1Var2.c;
                xoVar2.a = zoVar4;
                xoVar2.b = h41Var3;
                xoVar2.c = r31Var3;
                xoVar2.d = be0Var3;
                xoVar2.e = rr3VarA;
                xoVar2.f = rr3VarA;
                xoVar2.i = 5;
                objA = r31.a(r31Var3, str22, str32, true, (r10) xoVar2, 12);
                if (objA != objF) {
                }
                return objF;
            case 5:
                closeable2 = (Closeable) xoVar3.f;
                rr3Var2 = (rr3) xoVar3.e;
                ?? r02 = xoVar3.d;
                r31 r31Var6 = (r31) xoVar3.c;
                h41Var4 = (h41) xoVar3.b;
                zoVar5 = (zo) xoVar3.a;
                try {
                    n32.b(objA2);
                    be0Var3 = r02;
                    r31Var3 = r31Var6;
                    xoVar2 = xoVar3;
                    ja4Var3 = (ja4) objA2;
                    if (ja4Var3 instanceof i01) {
                    }
                    fu.a(closeable2, (Throwable) null);
                    if (!(ja4Var3 instanceof i01)) {
                    }
                } catch (Throwable th4) {
                    cancellationException2 = th4;
                    rr3Var2.b(cancellationException2);
                    if (!(cancellationException2 instanceof la4)) {
                        throw cancellationException2;
                    }
                    if (!(cancellationException2 instanceof dw2) && !(cancellationException2 instanceof CancellationException)) {
                        rr3Var2.a(cancellationException2);
                    }
                    if (cancellationException2 instanceof dw2) {
                        throw new i21((dw2) cancellationException2);
                    }
                    if (cancellationException2 instanceof CancellationException) {
                        throw new wz0(cancellationException2);
                    }
                    if (cancellationException2 instanceof w01) {
                        throw cancellationException2;
                    }
                    throw new b01(cancellationException2);
                }
                break;
            case 6:
                p24Var = (p24) xoVar3.c;
                r31Var3 = (r31) xoVar3.b;
                zoVar6 = (zo) xoVar3.a;
                n32.b(objA2);
                xoVar2 = xoVar3;
                q41VarD = r31Var3.d();
                if (q41VarD != null) {
                    xoVar2.a = p24Var;
                    xoVar2.b = null;
                    xoVar2.c = null;
                    xoVar2.i = 7;
                    break;
                }
                return new q01(rh0.w(new q01((ck1) ((be0) p24Var).U.get())));
            case 7:
                p24Var = (p24) xoVar3.a;
                n32.b(objA2);
                return new q01(rh0.w(new q01((ck1) ((be0) p24Var).U.get())));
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

    @Override // defpackage.ge3
    public final km a() {
        return this.s;
    }
}
