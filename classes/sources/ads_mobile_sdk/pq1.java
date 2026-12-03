package ads_mobile_sdk;

import defpackage.ja4;
import defpackage.la4;
import defpackage.o54;
import defpackage.vm3;
import java.io.Closeable;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class pq1 extends lt2 implements bn0 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public int e;
    public int f;
    public final /* synthetic */ String g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ yq1 i;
    public final /* synthetic */ boolean j;
    public final /* synthetic */ e12 k;
    public final /* synthetic */ String l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pq1(String str, boolean z, yq1 yq1Var, boolean z2, e12 e12Var, String str2, r10 r10Var) {
        super(2, r10Var);
        this.g = str;
        this.h = z;
        this.i = yq1Var;
        this.j = z2;
        this.k = e12Var;
        this.l = str2;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new pq1(this.g, this.h, this.i, this.j, this.k, this.l, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02ae A[Catch: all -> 0x02ba, TryCatch #12 {all -> 0x02ba, blocks: (B:103:0x02a7, B:105:0x02ae, B:107:0x02b2, B:109:0x02b6, B:112:0x02bd, B:114:0x02c1, B:116:0x02c5, B:118:0x02c9, B:119:0x02ca, B:120:0x02cf, B:121:0x02d0, B:122:0x02d7, B:123:0x02d8, B:124:0x02df, B:125:0x02e0), top: B:241:0x02a7 }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02e0 A[Catch: all -> 0x02ba, TRY_LEAVE, TryCatch #12 {all -> 0x02ba, blocks: (B:103:0x02a7, B:105:0x02ae, B:107:0x02b2, B:109:0x02b6, B:112:0x02bd, B:114:0x02c1, B:116:0x02c5, B:118:0x02c9, B:119:0x02ca, B:120:0x02cf, B:121:0x02d0, B:122:0x02d7, B:123:0x02d8, B:124:0x02df, B:125:0x02e0), top: B:241:0x02a7 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0313 A[Catch: all -> 0x031a, TRY_LEAVE, TryCatch #11 {all -> 0x031a, blocks: (B:135:0x030d, B:137:0x0313), top: B:239:0x030d }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03bd A[Catch: all -> 0x03c9, TryCatch #5 {all -> 0x03c9, blocks: (B:162:0x03b6, B:164:0x03bd, B:166:0x03c1, B:168:0x03c5, B:171:0x03cc, B:173:0x03d0, B:175:0x03d4, B:177:0x03d8, B:178:0x03d9, B:179:0x03de, B:180:0x03df, B:181:0x03e6, B:182:0x03e7, B:183:0x03ee, B:184:0x03ef), top: B:229:0x03b6 }] */
    /* JADX WARN: Removed duplicated region for block: B:184:0x03ef A[Catch: all -> 0x03c9, TRY_LEAVE, TryCatch #5 {all -> 0x03c9, blocks: (B:162:0x03b6, B:164:0x03bd, B:166:0x03c1, B:168:0x03c5, B:171:0x03cc, B:173:0x03d0, B:175:0x03d4, B:177:0x03d8, B:178:0x03d9, B:179:0x03de, B:180:0x03df, B:181:0x03e6, B:182:0x03e7, B:183:0x03ee, B:184:0x03ef), top: B:229:0x03b6 }] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0405 A[Catch: all -> 0x0411, TryCatch #6 {all -> 0x0411, blocks: (B:192:0x03fe, B:194:0x0405, B:196:0x0409, B:198:0x040d, B:201:0x0414, B:203:0x0418, B:205:0x041c, B:207:0x0420, B:208:0x0421, B:209:0x0426, B:210:0x0427, B:211:0x042e, B:212:0x042f, B:213:0x0436, B:214:0x0437), top: B:230:0x03fe }] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0437 A[Catch: all -> 0x0411, TRY_LEAVE, TryCatch #6 {all -> 0x0411, blocks: (B:192:0x03fe, B:194:0x0405, B:196:0x0409, B:198:0x040d, B:201:0x0414, B:203:0x0418, B:205:0x041c, B:207:0x0420, B:208:0x0421, B:209:0x0426, B:210:0x0427, B:211:0x042e, B:212:0x042f, B:213:0x0436, B:214:0x0437), top: B:230:0x03fe }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0077 A[PHI: r0 r1 r2 r3 r4
      0x0077: PHI (r0v33 int) = (r0v29 int), (r0v39 int) binds: [B:80:0x024b, B:21:0x0066] A[DONT_GENERATE, DONT_INLINE]
      0x0077: PHI (r1v26 ax) = (r1v21 ax), (r1v38 ax) binds: [B:80:0x024b, B:21:0x0066] A[DONT_GENERATE, DONT_INLINE]
      0x0077: PHI (r2v46 ads_mobile_sdk.r31) = (r2v41 ads_mobile_sdk.r31), (r2v53 ads_mobile_sdk.r31) binds: [B:80:0x024b, B:21:0x0066] A[DONT_GENERATE, DONT_INLINE]
      0x0077: PHI (r3v32 e12) = (r3v24 e12), (r3v41 e12) binds: [B:80:0x024b, B:21:0x0066] A[DONT_GENERATE, DONT_INLINE]
      0x0077: PHI (r4v8 ads_mobile_sdk.pq1) = (r4v5 ads_mobile_sdk.pq1), (r4v0 ads_mobile_sdk.pq1) binds: [B:80:0x024b, B:21:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0292 A[Catch: all -> 0x0299, TRY_LEAVE, TryCatch #10 {all -> 0x0299, blocks: (B:92:0x028c, B:94:0x0292), top: B:237:0x028c }] */
    /* JADX WARN: Type inference failed for: r1v47 */
    /* JADX WARN: Type inference failed for: r1v49, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v52, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v54 */
    /* JADX WARN: Type inference failed for: r1v59 */
    /* JADX WARN: Type inference failed for: r1v62, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v72 */
    /* JADX WARN: Type inference failed for: r1v74, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v77, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v78 */
    /* JADX WARN: Type inference failed for: r1v79 */
    /* JADX WARN: Type inference failed for: r1v82 */
    /* JADX WARN: Type inference failed for: r1v83 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        e12 e12Var;
        a12 a12Var;
        int i;
        o50 o50Var;
        Object objA;
        a12 a12Var2;
        int i2;
        Object objA2;
        e12 e12Var2;
        a12 a12Var3;
        e12 e12Var3;
        int i3;
        Object objA3;
        a12 a12Var4;
        e12 e12Var4;
        o50 o50Var2;
        CharSequence charSequence;
        ja4 ja4Var;
        r31 r31Var;
        int i4;
        e12 e12Var5;
        e12 e12Var6;
        String str;
        Object objG;
        ax axVarC;
        defpackage.de3 de3Var;
        jq1 jq1Var;
        int i5;
        ax axVar;
        r31 r31Var2;
        CharSequence charSequence2;
        rr3 rr3VarA;
        rr3 rr3Var;
        Object objC;
        r31 r31Var3;
        rr3 rr3Var2;
        int i6;
        rr3 rr3VarA2;
        rr3 rr3Var3;
        Object objA4;
        ax axVar2;
        rr3 rr3Var4;
        rr3 rr3Var5;
        rr3 rr3Var6;
        ?? r1;
        ja4 ja4Var2;
        ja4 ja4Var3;
        ?? r12;
        r31 r31Var4;
        rr3 rr3Var7;
        rr3 rr3Var8;
        ?? r13;
        pq1 pq1Var = this;
        Object objF = xz0.f();
        switch (pq1Var.f) {
            case 0:
                n32.b(obj);
                a12 a12Var5 = new a12();
                e12Var = new e12();
                String str2 = pq1Var.g;
                e12Var.a = str2;
                if (pq1Var.h && str2 == null) {
                    yq1 yq1Var = pq1Var.i;
                    pq1Var.a = a12Var5;
                    pq1Var.b = e12Var;
                    pq1Var.e = 0;
                    pq1Var.f = 1;
                    objA = yq1.a(yq1Var, (r10) pq1Var);
                    if (objA != objF) {
                        a12Var2 = a12Var5;
                        i2 = 0;
                        if (((Boolean) objA).booleanValue()) {
                            a12Var = a12Var2;
                            a12Var.a = !pq1Var.j && ((charSequence = (CharSequence) e12Var.a) == null || es2.f0(charSequence));
                            yq1 yq1Var2 = pq1Var.i;
                            o20 o20Var = yq1Var2.e;
                            mq1 mq1Var = new mq1(a12Var, yq1Var2, pq1Var.l, e12Var, null);
                            sb0 sb0Var = sb0.a;
                            o20Var.getClass();
                            sb0Var.getClass();
                            o50 o50VarB = zn.b(o20Var, sb0Var, (s20) null, new vs3(mq1Var, null), 2, (Object) null);
                            i = i2;
                            o50Var = o50VarB;
                            e12 e12Var7 = e12Var;
                            iz3 iz3Var = pq1Var.i.k;
                            v14 v14Var = new v14(u14.a, 0, 0, 14);
                            defpackage.de3 de3Var2 = pq1Var.i.m;
                            pq1Var.a = a12Var;
                            pq1Var.b = o50Var;
                            pq1Var.c = e12Var7;
                            pq1Var.e = i;
                            pq1Var.f = 3;
                            objA3 = iz3.a(iz3Var, v14Var, de3Var2, true, (eo2) null, true, (r10) this, 24);
                            pq1Var = this;
                            if (objA3 != objF) {
                            }
                        } else {
                            cb3 cb3Var = pq1Var.i.j;
                            pq1Var.a = a12Var2;
                            pq1Var.b = e12Var;
                            pq1Var.c = e12Var;
                            pq1Var.e = 1;
                            pq1Var.f = 2;
                            cb3Var.getClass();
                            objA2 = cb3.a(cb3Var, pq1Var);
                            if (objA2 != objF) {
                                e12Var2 = e12Var;
                                a12Var3 = a12Var2;
                                e12Var3 = e12Var2;
                                i3 = 1;
                                e12Var2.a = ((ua3) objA2).v();
                                i2 = i3;
                                e12Var = e12Var3;
                                a12Var = a12Var3;
                                a12Var.a = !pq1Var.j && ((charSequence = (CharSequence) e12Var.a) == null || es2.f0(charSequence));
                                yq1 yq1Var22 = pq1Var.i;
                                o20 o20Var2 = yq1Var22.e;
                                mq1 mq1Var2 = new mq1(a12Var, yq1Var22, pq1Var.l, e12Var, null);
                                sb0 sb0Var2 = sb0.a;
                                o20Var2.getClass();
                                sb0Var2.getClass();
                                o50 o50VarB2 = zn.b(o20Var2, sb0Var2, (s20) null, new vs3(mq1Var2, null), 2, (Object) null);
                                i = i2;
                                o50Var = o50VarB2;
                                e12 e12Var72 = e12Var;
                                iz3 iz3Var2 = pq1Var.i.k;
                                v14 v14Var2 = new v14(u14.a, 0, 0, 14);
                                defpackage.de3 de3Var22 = pq1Var.i.m;
                                pq1Var.a = a12Var;
                                pq1Var.b = o50Var;
                                pq1Var.c = e12Var72;
                                pq1Var.e = i;
                                pq1Var.f = 3;
                                objA3 = iz3.a(iz3Var2, v14Var2, de3Var22, true, (eo2) null, true, (r10) this, 24);
                                pq1Var = this;
                                if (objA3 != objF) {
                                }
                            }
                        }
                    }
                    return objF;
                }
                a12Var = a12Var5;
                i = 0;
                o50Var = null;
                e12 e12Var722 = e12Var;
                iz3 iz3Var22 = pq1Var.i.k;
                v14 v14Var22 = new v14(u14.a, 0, 0, 14);
                defpackage.de3 de3Var222 = pq1Var.i.m;
                pq1Var.a = a12Var;
                pq1Var.b = o50Var;
                pq1Var.c = e12Var722;
                pq1Var.e = i;
                pq1Var.f = 3;
                objA3 = iz3.a(iz3Var22, v14Var22, de3Var222, true, (eo2) null, true, (r10) this, 24);
                pq1Var = this;
                if (objA3 != objF) {
                    a12Var4 = a12Var;
                    e12Var4 = e12Var722;
                    o50Var2 = o50Var;
                    ja4Var = (ja4) objA3;
                    if (!(ja4Var instanceof i01)) {
                        return (i01) ja4Var;
                    }
                    ja4Var.getClass();
                    r31 r31Var5 = (r31) ((q01) ja4Var).b;
                    r31Var5.setWillNotDraw(true);
                    pq1Var.k.a = r31Var5;
                    defpackage.ho3 ho3Var = (defpackage.ho3) pq1Var.i.n.get();
                    defpackage.de3 de3Var3 = pq1Var.i.m;
                    pq1Var.a = a12Var4;
                    pq1Var.b = o50Var2;
                    pq1Var.c = e12Var4;
                    pq1Var.d = r31Var5;
                    pq1Var.e = i;
                    pq1Var.f = 4;
                    if (ho3Var.a(de3Var3, pq1Var) != objF) {
                        r31Var = r31Var5;
                        i4 = i;
                        if (pq1Var.h || !a12Var4.a) {
                            e12Var5 = e12Var4;
                            axVarC = cx.c((b21) null, 1, (Object) null);
                            de3Var = pq1Var.i.m;
                            jq1Var = new jq1(axVarC);
                            pq1Var.a = e12Var5;
                            pq1Var.b = r31Var;
                            pq1Var.c = axVarC;
                            pq1Var.d = null;
                            pq1Var.e = i4;
                            pq1Var.f = 6;
                            de3Var.getClass();
                            if (yr1.a((yr1) de3Var, "/jsLoaded", (o54) jq1Var, (r10) pq1Var) != objF) {
                                i5 = i4;
                                axVar = axVarC;
                                r31Var2 = r31Var;
                                charSequence2 = (CharSequence) e12Var5.a;
                                if (charSequence2 != null || es2.f0(charSequence2)) {
                                    s11 s11Var = s11.CUI_NAME_SDKINIT_SDKCORE_LOAD_URL;
                                    String str3 = pq1Var.l;
                                    WeakHashMap weakHashMap = hs3.a;
                                    rr3VarA = hs3.a(s11Var, tv.l(), true);
                                    try {
                                        pq1Var.a = r31Var2;
                                        pq1Var.b = axVar;
                                        pq1Var.c = rr3VarA;
                                        pq1Var.d = rr3VarA;
                                        pq1Var.e = i5;
                                        pq1Var.f = 7;
                                        objC = r31Var2.c(str3, pq1Var);
                                        if (objC != objF) {
                                            r31Var3 = r31Var2;
                                            rr3Var2 = rr3VarA;
                                            i6 = i5;
                                            r1 = rr3VarA;
                                            try {
                                                ja4Var2 = (ja4) objC;
                                                if (ja4Var2 instanceof i01) {
                                                    xs3.a((i01) ja4Var2, false);
                                                }
                                                fu.a((Closeable) r1, (Throwable) null);
                                                ja4Var3 = ja4Var2;
                                                r31Var4 = r31Var3;
                                                if (!(ja4Var3 instanceof i01)) {
                                                    zn.d(pq1Var.i.d, rk1.b, (s20) null, new nq1(r31Var4, null), 2, (Object) null);
                                                    return ja4Var3;
                                                }
                                                s11 s11Var2 = s11.CUI_NAME_SDKINIT_SDKCORE_JS_LOADED;
                                                yq1 yq1Var3 = pq1Var.i;
                                                WeakHashMap weakHashMap2 = hs3.a;
                                                rr3 rr3VarA3 = hs3.a(s11Var2, tv.l(), true);
                                                try {
                                                    vm3 vm3Var = yq1Var3.f.s;
                                                    vm3Var.getClass();
                                                    a aVar = s80.b;
                                                    long jW = ((s80) vm3Var.a("gads:js_eng_load_gmsg:timeout_millis", s80.k(u80.s(10, defpackage.w80.e)), yr.j)).W();
                                                    oq1 oq1Var = new oq1(axVar, null);
                                                    pq1Var.a = r31Var4;
                                                    pq1Var.b = rr3VarA3;
                                                    pq1Var.c = rr3VarA3;
                                                    pq1Var.d = null;
                                                    pq1Var.e = i6;
                                                    pq1Var.f = 9;
                                                    if (fw2.d(jW, oq1Var, pq1Var) != objF) {
                                                        r13 = rr3VarA3;
                                                        r31 r31Var6 = r31Var4;
                                                        j03 j03Var = j03.a;
                                                        fu.a((Closeable) r13, (Throwable) null);
                                                        yq1 yq1Var4 = pq1Var.i;
                                                        return new q01(new fl1(r31Var6, yq1Var4.d, yq1Var4.e, yq1Var4.l, yq1Var4.f, i6 == 0));
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    rr3Var7 = rr3VarA3;
                                                    rr3Var8 = rr3VarA3;
                                                    try {
                                                        rr3Var8.b(th);
                                                        if (!(th instanceof la4)) {
                                                        }
                                                    } finally {
                                                        try {
                                                            throw th;
                                                        } finally {
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                rr3Var6 = rr3Var2;
                                                rr3 rr3Var9 = rr3Var6;
                                                rr3Var = r1;
                                                rr3Var5 = rr3Var9;
                                                try {
                                                    rr3Var5.b(th);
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
                                    } catch (Throwable th3) {
                                        th = th3;
                                        rr3Var = rr3VarA;
                                        rr3Var5 = rr3VarA;
                                        rr3Var5.b(th);
                                        if (th instanceof la4) {
                                        }
                                    }
                                } else {
                                    s11 s11Var3 = s11.CUI_NAME_SDKINIT_SDKCORE_LOAD_HTML;
                                    String str4 = pq1Var.l;
                                    WeakHashMap weakHashMap3 = hs3.a;
                                    rr3VarA2 = hs3.a(s11Var3, tv.l(), true);
                                    try {
                                        String str5 = (String) e12Var5.a;
                                        pq1Var.a = r31Var2;
                                        pq1Var.b = axVar;
                                        pq1Var.c = rr3VarA2;
                                        pq1Var.d = rr3VarA2;
                                        pq1Var.e = i5;
                                        pq1Var.f = 8;
                                        objA4 = r31.a(r31Var2, str5, str4, false, (r10) pq1Var, 12);
                                        if (objA4 != objF) {
                                            r31Var3 = r31Var2;
                                            i6 = i5;
                                            axVar2 = axVar;
                                            rr3Var4 = rr3VarA2;
                                            try {
                                                ja4Var3 = (ja4) objA4;
                                                if (ja4Var3 instanceof i01) {
                                                    xs3.a((i01) ja4Var3, false);
                                                }
                                                fu.a(rr3VarA2, (Throwable) null);
                                                axVar = axVar2;
                                                r31Var4 = r31Var3;
                                                if (!(ja4Var3 instanceof i01)) {
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                r12 = rr3VarA2;
                                                rr3VarA2 = rr3Var4;
                                                rr3Var3 = r12;
                                                try {
                                                    rr3VarA2.b(th);
                                                    if (th instanceof la4) {
                                                    }
                                                } finally {
                                                }
                                            }
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        rr3Var3 = rr3VarA2;
                                        rr3VarA2.b(th);
                                        if (th instanceof la4) {
                                            throw th;
                                        }
                                        if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                            rr3VarA2.a(th);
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
                                }
                            }
                        } else if (o50Var2 != null) {
                            pq1Var.a = e12Var4;
                            pq1Var.b = r31Var;
                            pq1Var.c = e12Var4;
                            pq1Var.d = null;
                            pq1Var.e = i4;
                            pq1Var.f = 5;
                            objG = o50Var2.G(pq1Var);
                            if (objG != objF) {
                                e12Var6 = e12Var4;
                                str = (String) objG;
                                e12Var4.a = str;
                                e12Var5 = e12Var6;
                                axVarC = cx.c((b21) null, 1, (Object) null);
                                de3Var = pq1Var.i.m;
                                jq1Var = new jq1(axVarC);
                                pq1Var.a = e12Var5;
                                pq1Var.b = r31Var;
                                pq1Var.c = axVarC;
                                pq1Var.d = null;
                                pq1Var.e = i4;
                                pq1Var.f = 6;
                                de3Var.getClass();
                                if (yr1.a((yr1) de3Var, "/jsLoaded", (o54) jq1Var, (r10) pq1Var) != objF) {
                                }
                            }
                        } else {
                            e12Var6 = e12Var4;
                            str = null;
                            e12Var4.a = str;
                            e12Var5 = e12Var6;
                            axVarC = cx.c((b21) null, 1, (Object) null);
                            de3Var = pq1Var.i.m;
                            jq1Var = new jq1(axVarC);
                            pq1Var.a = e12Var5;
                            pq1Var.b = r31Var;
                            pq1Var.c = axVarC;
                            pq1Var.d = null;
                            pq1Var.e = i4;
                            pq1Var.f = 6;
                            de3Var.getClass();
                            if (yr1.a((yr1) de3Var, "/jsLoaded", (o54) jq1Var, (r10) pq1Var) != objF) {
                            }
                        }
                    }
                }
                return objF;
            case 1:
                i2 = pq1Var.e;
                e12Var = (e12) pq1Var.b;
                a12 a12Var6 = (a12) pq1Var.a;
                n32.b(obj);
                a12Var2 = a12Var6;
                objA = obj;
                if (((Boolean) objA).booleanValue()) {
                }
                break;
            case 2:
                int i7 = pq1Var.e;
                e12 e12Var8 = (e12) pq1Var.c;
                e12 e12Var9 = (e12) pq1Var.b;
                a12 a12Var7 = (a12) pq1Var.a;
                n32.b(obj);
                a12Var3 = a12Var7;
                e12Var3 = e12Var9;
                e12Var2 = e12Var8;
                i3 = i7;
                objA2 = obj;
                e12Var2.a = ((ua3) objA2).v();
                i2 = i3;
                e12Var = e12Var3;
                a12Var = a12Var3;
                a12Var.a = !pq1Var.j && ((charSequence = (CharSequence) e12Var.a) == null || es2.f0(charSequence));
                yq1 yq1Var222 = pq1Var.i;
                o20 o20Var22 = yq1Var222.e;
                mq1 mq1Var22 = new mq1(a12Var, yq1Var222, pq1Var.l, e12Var, null);
                sb0 sb0Var22 = sb0.a;
                o20Var22.getClass();
                sb0Var22.getClass();
                o50 o50VarB22 = zn.b(o20Var22, sb0Var22, (s20) null, new vs3(mq1Var22, null), 2, (Object) null);
                i = i2;
                o50Var = o50VarB22;
                e12 e12Var7222 = e12Var;
                iz3 iz3Var222 = pq1Var.i.k;
                v14 v14Var222 = new v14(u14.a, 0, 0, 14);
                defpackage.de3 de3Var2222 = pq1Var.i.m;
                pq1Var.a = a12Var;
                pq1Var.b = o50Var;
                pq1Var.c = e12Var7222;
                pq1Var.e = i;
                pq1Var.f = 3;
                objA3 = iz3.a(iz3Var222, v14Var222, de3Var2222, true, (eo2) null, true, (r10) this, 24);
                pq1Var = this;
                if (objA3 != objF) {
                }
                return objF;
            case 3:
                int i8 = pq1Var.e;
                e12Var4 = (e12) pq1Var.c;
                o50 o50Var3 = (o50) pq1Var.b;
                a12 a12Var8 = (a12) pq1Var.a;
                n32.b(obj);
                i = i8;
                a12Var4 = a12Var8;
                objA3 = obj;
                o50Var2 = o50Var3;
                ja4Var = (ja4) objA3;
                if (!(ja4Var instanceof i01)) {
                }
                break;
            case 4:
                i4 = pq1Var.e;
                r31 r31Var7 = (r31) pq1Var.d;
                e12 e12Var10 = (e12) pq1Var.c;
                o50Var2 = (o50) pq1Var.b;
                a12Var4 = (a12) pq1Var.a;
                n32.b(obj);
                r31Var = r31Var7;
                e12Var4 = e12Var10;
                if (pq1Var.h) {
                    break;
                }
                e12Var5 = e12Var4;
                axVarC = cx.c((b21) null, 1, (Object) null);
                de3Var = pq1Var.i.m;
                jq1Var = new jq1(axVarC);
                pq1Var.a = e12Var5;
                pq1Var.b = r31Var;
                pq1Var.c = axVarC;
                pq1Var.d = null;
                pq1Var.e = i4;
                pq1Var.f = 6;
                de3Var.getClass();
                if (yr1.a((yr1) de3Var, "/jsLoaded", (o54) jq1Var, (r10) pq1Var) != objF) {
                }
                return objF;
            case 5:
                i4 = pq1Var.e;
                e12Var4 = (e12) pq1Var.c;
                r31Var = (r31) pq1Var.b;
                e12 e12Var11 = (e12) pq1Var.a;
                n32.b(obj);
                e12Var6 = e12Var11;
                objG = obj;
                str = (String) objG;
                e12Var4.a = str;
                e12Var5 = e12Var6;
                axVarC = cx.c((b21) null, 1, (Object) null);
                de3Var = pq1Var.i.m;
                jq1Var = new jq1(axVarC);
                pq1Var.a = e12Var5;
                pq1Var.b = r31Var;
                pq1Var.c = axVarC;
                pq1Var.d = null;
                pq1Var.e = i4;
                pq1Var.f = 6;
                de3Var.getClass();
                if (yr1.a((yr1) de3Var, "/jsLoaded", (o54) jq1Var, (r10) pq1Var) != objF) {
                }
                return objF;
            case 6:
                i4 = pq1Var.e;
                axVarC = (ax) pq1Var.c;
                r31Var = (r31) pq1Var.b;
                e12Var5 = (e12) pq1Var.a;
                n32.b(obj);
                i5 = i4;
                axVar = axVarC;
                r31Var2 = r31Var;
                charSequence2 = (CharSequence) e12Var5.a;
                if (charSequence2 != null) {
                    break;
                }
                s11 s11Var4 = s11.CUI_NAME_SDKINIT_SDKCORE_LOAD_URL;
                String str32 = pq1Var.l;
                WeakHashMap weakHashMap4 = hs3.a;
                rr3VarA = hs3.a(s11Var4, tv.l(), true);
                pq1Var.a = r31Var2;
                pq1Var.b = axVar;
                pq1Var.c = rr3VarA;
                pq1Var.d = rr3VarA;
                pq1Var.e = i5;
                pq1Var.f = 7;
                objC = r31Var2.c(str32, pq1Var);
                if (objC != objF) {
                }
                return objF;
            case 7:
                i6 = pq1Var.e;
                r1 = (Closeable) pq1Var.d;
                rr3Var6 = (rr3) pq1Var.c;
                ax axVar3 = (ax) pq1Var.b;
                r31Var3 = (r31) pq1Var.a;
                try {
                    n32.b(obj);
                    axVar = axVar3;
                    rr3Var2 = rr3Var6;
                    objC = obj;
                    r1 = r1;
                    ja4Var2 = (ja4) objC;
                    if (ja4Var2 instanceof i01) {
                    }
                    fu.a((Closeable) r1, (Throwable) null);
                    ja4Var3 = ja4Var2;
                    r31Var4 = r31Var3;
                    if (!(ja4Var3 instanceof i01)) {
                    }
                } catch (Throwable th6) {
                    th = th6;
                    rr3 rr3Var92 = rr3Var6;
                    rr3Var = r1;
                    rr3Var5 = rr3Var92;
                    rr3Var5.b(th);
                    if (th instanceof la4) {
                        throw th;
                    }
                    if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                        rr3Var5.a(th);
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
            case 8:
                i6 = pq1Var.e;
                r12 = (Closeable) pq1Var.d;
                rr3Var4 = (rr3) pq1Var.c;
                axVar2 = (ax) pq1Var.b;
                r31Var3 = (r31) pq1Var.a;
                try {
                    n32.b(obj);
                    rr3VarA2 = r12;
                    objA4 = obj;
                    ja4Var3 = (ja4) objA4;
                    if (ja4Var3 instanceof i01) {
                    }
                    fu.a(rr3VarA2, (Throwable) null);
                    axVar = axVar2;
                    r31Var4 = r31Var3;
                    if (!(ja4Var3 instanceof i01)) {
                    }
                } catch (Throwable th7) {
                    th = th7;
                    rr3VarA2 = rr3Var4;
                    rr3Var3 = r12;
                    rr3VarA2.b(th);
                    if (th instanceof la4) {
                    }
                }
                break;
            case 9:
                i6 = pq1Var.e;
                r13 = (Closeable) pq1Var.c;
                rr3 rr3Var10 = (rr3) pq1Var.b;
                r31Var4 = (r31) pq1Var.a;
                try {
                    n32.b(obj);
                    r13 = r13;
                    r31 r31Var62 = r31Var4;
                    j03 j03Var2 = j03.a;
                    fu.a((Closeable) r13, (Throwable) null);
                    yq1 yq1Var42 = pq1Var.i;
                    return new q01(new fl1(r31Var62, yq1Var42.d, yq1Var42.e, yq1Var42.l, yq1Var42.f, i6 == 0));
                } catch (Throwable th8) {
                    th = th8;
                    rr3Var7 = r13;
                    rr3Var8 = rr3Var10;
                    rr3Var8.b(th);
                    if (!(th instanceof la4)) {
                        throw th;
                    }
                    if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                        rr3Var8.a(th);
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
            default:
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
