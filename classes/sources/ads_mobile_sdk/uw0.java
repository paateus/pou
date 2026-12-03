package ads_mobile_sdk;

import com.google.gson.JsonObject;
import defpackage.ja4;
import defpackage.la4;
import defpackage.md4;
import java.io.Closeable;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class uw0 {
    public final rw0 a;
    public final md4 b;
    public final g83 c;
    public final jw0 d;
    public final xb0 e;
    public final defpackage.kj3 f;

    public uw0(rw0 rw0Var, md4 md4Var, g83 g83Var, jw0 jw0Var, xb0 xb0Var, defpackage.vl3 vl3Var) {
        rw0Var.getClass();
        md4Var.getClass();
        g83Var.getClass();
        jw0Var.getClass();
        xb0Var.getClass();
        vl3Var.getClass();
        this.a = rw0Var;
        this.b = md4Var;
        this.c = g83Var;
        this.d = jw0Var;
        this.e = xb0Var;
        this.f = vl3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:188:0x0453, code lost:
    
        if (ads_mobile_sdk.g30.b(r11, (r10) r4) == r5) goto L268;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0296, code lost:
    
        if (ads_mobile_sdk.g30.b(r11, (r10) r4) == r5) goto L272;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02ae A[Catch: all -> 0x01a9, Exception -> 0x01ac, TRY_ENTER, TryCatch #28 {Exception -> 0x01ac, all -> 0x01a9, blocks: (B:61:0x01a4, B:95:0x02a2, B:97:0x02a8, B:100:0x02ae, B:102:0x02b4, B:105:0x02ba), top: B:296:0x01a4 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x033f A[Catch: all -> 0x0140, Exception -> 0x0143, TRY_LEAVE, TryCatch #25 {Exception -> 0x0143, all -> 0x0140, blocks: (B:50:0x013b, B:113:0x0302, B:116:0x033f, B:57:0x0162), top: B:297:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0360 A[Catch: all -> 0x0270, TRY_ENTER, TryCatch #7 {all -> 0x0270, blocks: (B:79:0x022d, B:81:0x0233, B:82:0x0235, B:84:0x0241, B:91:0x0276, B:134:0x0360, B:136:0x0364), top: B:275:0x022d }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x037f A[Catch: all -> 0x038b, TryCatch #22 {all -> 0x038b, blocks: (B:143:0x0378, B:145:0x037f, B:147:0x0383, B:149:0x0387, B:152:0x038e, B:154:0x0392, B:156:0x0396, B:158:0x039a, B:159:0x039b, B:160:0x03a0, B:161:0x03a1, B:162:0x03a8, B:163:0x03a9, B:164:0x03b0, B:165:0x03b1), top: B:292:0x0378 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03b1 A[Catch: all -> 0x038b, TRY_LEAVE, TryCatch #22 {all -> 0x038b, blocks: (B:143:0x0378, B:145:0x037f, B:147:0x0383, B:149:0x0387, B:152:0x038e, B:154:0x0392, B:156:0x0396, B:158:0x039a, B:159:0x039b, B:160:0x03a0, B:161:0x03a1, B:162:0x03a8, B:163:0x03a9, B:164:0x03b0, B:165:0x03b1), top: B:292:0x0378 }] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x03ec A[Catch: all -> 0x042c, TRY_LEAVE, TryCatch #3 {all -> 0x042c, blocks: (B:175:0x03e6, B:177:0x03ec, B:178:0x03ee, B:180:0x03fc, B:187:0x0432, B:230:0x051e, B:232:0x0522), top: B:271:0x03e6 }] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0465 A[Catch: all -> 0x00d7, Exception -> 0x00da, TRY_LEAVE, TryCatch #26 {Exception -> 0x00da, all -> 0x00d7, blocks: (B:31:0x00d2, B:191:0x045f, B:193:0x0465, B:196:0x046b, B:198:0x0471, B:201:0x0477), top: B:299:0x00d2 }] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x046b A[Catch: all -> 0x00d7, Exception -> 0x00da, TRY_ENTER, TryCatch #26 {Exception -> 0x00da, all -> 0x00d7, blocks: (B:31:0x00d2, B:191:0x045f, B:193:0x0465, B:196:0x046b, B:198:0x0471, B:201:0x0477), top: B:299:0x00d2 }] */
    /* JADX WARN: Removed duplicated region for block: B:208:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x04fe A[Catch: all -> 0x006e, Exception -> 0x0071, TRY_LEAVE, TryCatch #27 {Exception -> 0x0071, all -> 0x006e, blocks: (B:20:0x0069, B:209:0x04c0, B:212:0x04fe, B:27:0x0090), top: B:297:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x051e A[Catch: all -> 0x042c, TRY_ENTER, TryCatch #3 {all -> 0x042c, blocks: (B:175:0x03e6, B:177:0x03ec, B:178:0x03ee, B:180:0x03fc, B:187:0x0432, B:230:0x051e, B:232:0x0522), top: B:271:0x03e6 }] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x053e A[Catch: all -> 0x054a, TryCatch #21 {all -> 0x054a, blocks: (B:241:0x0537, B:243:0x053e, B:245:0x0542, B:247:0x0546, B:250:0x054d, B:252:0x0551, B:254:0x0555, B:256:0x0559, B:257:0x055a, B:258:0x055f, B:259:0x0560, B:260:0x0567, B:261:0x0568, B:262:0x056f, B:263:0x0570), top: B:291:0x0537 }] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0570 A[Catch: all -> 0x054a, TRY_LEAVE, TryCatch #21 {all -> 0x054a, blocks: (B:241:0x0537, B:243:0x053e, B:245:0x0542, B:247:0x0546, B:250:0x054d, B:252:0x0551, B:254:0x0555, B:256:0x0559, B:257:0x055a, B:258:0x055f, B:259:0x0560, B:260:0x0567, B:261:0x0568, B:262:0x056f, B:263:0x0570), top: B:291:0x0537 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0233 A[Catch: all -> 0x0270, TRY_LEAVE, TryCatch #7 {all -> 0x0270, blocks: (B:79:0x022d, B:81:0x0233, B:82:0x0235, B:84:0x0241, B:91:0x0276, B:134:0x0360, B:136:0x0364), top: B:275:0x022d }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02a8 A[Catch: all -> 0x01a9, Exception -> 0x01ac, TRY_LEAVE, TryCatch #28 {Exception -> 0x01ac, all -> 0x01a9, blocks: (B:61:0x01a4, B:95:0x02a2, B:97:0x02a8, B:100:0x02ae, B:102:0x02b4, B:105:0x02ba), top: B:296:0x01a4 }] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v14, types: [ads_mobile_sdk.uw0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19, types: [ads_mobile_sdk.uw0] */
    /* JADX WARN: Type inference failed for: r10v2, types: [ads_mobile_sdk.xs3, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v23, types: [ads_mobile_sdk.xs3, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v31 */
    /* JADX WARN: Type inference failed for: r10v35, types: [ads_mobile_sdk.uw0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v38 */
    /* JADX WARN: Type inference failed for: r10v39 */
    /* JADX WARN: Type inference failed for: r10v40, types: [ads_mobile_sdk.uw0] */
    /* JADX WARN: Type inference failed for: r10v43 */
    /* JADX WARN: Type inference failed for: r10v44 */
    /* JADX WARN: Type inference failed for: r10v45 */
    /* JADX WARN: Type inference failed for: r10v46 */
    /* JADX WARN: Type inference failed for: r10v47 */
    /* JADX WARN: Type inference failed for: r10v48 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v14, types: [ads_mobile_sdk.hr, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17, types: [ads_mobile_sdk.k30, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v23, types: [ads_mobile_sdk.hr, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [ads_mobile_sdk.k30, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0, types: [int] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v34, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v55 */
    /* JADX WARN: Type inference failed for: r6v59, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v62 */
    /* JADX WARN: Type inference failed for: r6v63 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v34, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v42 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v24, types: [ads_mobile_sdk.qb0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v27 */
    /* JADX WARN: Type inference failed for: r9v30, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v36, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v39, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v43 */
    /* JADX WARN: Type inference failed for: r9v47, types: [ads_mobile_sdk.qb0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v48 */
    /* JADX WARN: Type inference failed for: r9v5, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r9v50 */
    /* JADX WARN: Type inference failed for: r9v53, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v56 */
    /* JADX WARN: Type inference failed for: r9v57 */
    /* JADX WARN: Type inference failed for: r9v59, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v62 */
    /* JADX WARN: Type inference failed for: r9v63 */
    /* JADX WARN: Type inference failed for: r9v66 */
    /* JADX WARN: Type inference failed for: r9v67 */
    /* JADX WARN: Type inference failed for: r9v68 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v71 */
    /* JADX WARN: Type inference failed for: r9v8, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r9v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(uw0 uw0Var, fl1 fl1Var, JsonObject jsonObject, r10 r10Var) {
        tw0 tw0Var;
        xs3 xs3Var;
        Closeable closeable;
        xs3 xs3Var2;
        Closeable closeable2;
        ?? D;
        rr3 rr3Var;
        ?? D2;
        rr3 rr3Var2;
        Object objA;
        Object objA2;
        ?? A;
        ja4 ja4Var;
        ?? r10;
        JsonObject jsonObject2;
        xp0 xp0VarE;
        fl1 fl1Var2;
        uw0 uw0Var2;
        JsonObject jsonObject3;
        rr3 rr3Var3;
        JsonObject jsonObject4;
        JsonObject jsonObject5;
        qb0 qb0Var;
        xb0 xb0Var;
        JsonObject jsonObject6;
        k30 k30Var;
        rr3 rr3Var4;
        Object objA3;
        ?? A2;
        ja4 ja4Var2;
        ?? r102;
        JsonObject jsonObject7;
        xp0 xp0VarE2;
        fl1 fl1Var3;
        uw0 uw0Var3;
        JsonObject jsonObject8;
        rr3 rr3Var5;
        JsonObject jsonObject9;
        JsonObject jsonObject10;
        qb0 qb0Var2;
        xb0 xb0Var2;
        JsonObject jsonObject11;
        k30 k30Var2;
        rr3 rr3Var6;
        Object objA4;
        uw0 uw0Var4 = uw0Var;
        fl1 fl1Var4 = fl1Var;
        JsonObject jsonObject12 = jsonObject;
        if (r10Var instanceof tw0) {
            tw0Var = (tw0) r10Var;
            int i = tw0Var.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                tw0Var.j = i - Integer.MIN_VALUE;
            } else {
                tw0Var = new tw0(uw0Var4, r10Var);
            }
        }
        Object obj = tw0Var.h;
        Object objF = xz0.f();
        ?? r6 = tw0Var.j;
        ?? r7 = 1;
         = 1;
        ?? r72 = 1;
        r7 = 1;
        try {
            try {
            } catch (Exception e) {
                e = e;
                xs3Var2 = r6;
                closeable2 = r7;
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            e = e2;
            xs3Var = r6;
            closeable = r72;
        } catch (Throwable th2) {
            th = th2;
        }
        switch (r6) {
            case 0:
                n32.b(obj);
                g83 g83Var = uw0Var4.c;
                s11 s11Var = s11.CUI_NAME_UPDATE_FLAGS;
                List listL = tv.l();
                ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
                if (hs3.b().a == null) {
                    tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                    try {
                        JsonObject jsonObjectA = uw0Var4.a.a(jsonObject12);
                        tw0Var.a = uw0Var4;
                        tw0Var.b = fl1Var4;
                        tw0Var.c = jsonObject12;
                        tw0Var.d = tu2VarA;
                        tw0Var.e = tu2VarA;
                        tw0Var.j = 1;
                        fl1Var4.getClass();
                        String string = jsonObjectA.toString();
                        string.getClass();
                        objA2 = fl1Var4.a("google.afma.sdkConstants.getSdkConstants", string, (r10) tw0Var);
                        if (objA2 != objF) {
                            D = tu2VarA;
                            A = tu2VarA;
                            try {
                                ja4Var = (ja4) objA2;
                                if (ja4Var instanceof q01) {
                                    if (ja4Var instanceof i01) {
                                        xs3.a((i01) ja4Var, false);
                                    }
                                    closeable = A;
                                    rr3Var4 = D;
                                    rr3Var = rr3Var4;
                                    j03 j03Var = j03.a;
                                    fu.a(closeable, (Throwable) null);
                                    return j03.a;
                                }
                                r10 = xs3.a;
                                try {
                                    jsonObject2 = (JsonObject) ((q01) ja4Var).b;
                                    xp0VarE = ma1.e(jsonObject2);
                                } catch (Exception e3) {
                                    e = e3;
                                    closeable = A;
                                    rr3Var = D;
                                    xs3Var = r10;
                                    xs3.a(xs3Var, e);
                                    j03 j03Var2 = j03.a;
                                    fu.a(closeable, (Throwable) null);
                                    return j03.a;
                                }
                                if (xp0VarE == null) {
                                    g30 g30Var = (g30) uw0Var4.f.get();
                                    tw0Var.a = uw0Var4;
                                    tw0Var.b = fl1Var4;
                                    tw0Var.c = jsonObject12;
                                    tw0Var.d = D;
                                    tw0Var.e = A;
                                    tw0Var.f = r10;
                                    tw0Var.g = jsonObject2;
                                    tw0Var.j = 3;
                                    g30Var.getClass();
                                    break;
                                } else {
                                    g30 g30Var2 = (g30) uw0Var4.f.get();
                                    String strW = xp0VarE.w();
                                    strW.getClass();
                                    long jX = xp0VarE.x();
                                    tw0Var.a = uw0Var4;
                                    tw0Var.b = fl1Var4;
                                    tw0Var.c = jsonObject12;
                                    tw0Var.d = D;
                                    tw0Var.e = A;
                                    tw0Var.f = r10;
                                    tw0Var.g = jsonObject2;
                                    tw0Var.j = 2;
                                    g30Var2.getClass();
                                    if (g30.a(g30Var2, strW, jX, (r10) tw0Var) == objF) {
                                    }
                                    fl1Var2 = fl1Var4;
                                    xs3Var = r10;
                                    uw0Var2 = uw0Var4;
                                    jsonObject3 = jsonObject2;
                                    rr3Var3 = D;
                                    jsonObject4 = jsonObject12;
                                    closeable = A;
                                    A = ma1.a(jsonObject3, jsonObject4);
                                    if (A == 0) {
                                        j03 j03Var3 = j03.a;
                                        fu.a(closeable, (Throwable) null);
                                        return j03Var3;
                                    }
                                    D = ma1.d(jsonObject3);
                                    if (D == 0) {
                                        j03 j03Var4 = j03.a;
                                        fu.a(closeable, (Throwable) null);
                                        return j03Var4;
                                    }
                                    jw0 jw0Var = uw0Var2.d;
                                    boolean z = true ^ fl1Var2.f;
                                    tw0Var.a = uw0Var2;
                                    tw0Var.b = rr3Var3;
                                    tw0Var.c = closeable;
                                    tw0Var.d = xs3Var;
                                    tw0Var.e = jsonObject3;
                                    tw0Var.f = A;
                                    tw0Var.g = D;
                                    r10 = 4;
                                    tw0Var.j = 4;
                                    jw0Var.getClass();
                                    if (jw0.a(jw0Var, A, jsonObject3, z, tw0Var) != objF) {
                                        rr3 rr3Var7 = rr3Var3;
                                        jsonObject5 = jsonObject3;
                                        qb0Var = D;
                                        D = rr3Var7;
                                        r10 = uw0Var2;
                                        A = A;
                                        try {
                                            xb0Var = r10.e;
                                            tw0Var.a = r10;
                                            tw0Var.b = D;
                                            tw0Var.c = closeable;
                                            tw0Var.d = xs3Var;
                                            tw0Var.e = jsonObject5;
                                            tw0Var.f = A;
                                            tw0Var.g = qb0Var;
                                            tw0Var.j = 5;
                                            xb0Var.getClass();
                                        } catch (Exception e4) {
                                            e = e4;
                                            rr3Var = D;
                                            xs3.a(xs3Var, e);
                                            j03 j03Var22 = j03.a;
                                            fu.a(closeable, (Throwable) null);
                                            return j03.a;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            r72 = closeable;
                                            try {
                                                D.b(th);
                                                if (!(th instanceof la4)) {
                                                }
                                            } finally {
                                            }
                                        }
                                        if (xb0.a(xb0Var, qb0Var, tw0Var) != objF) {
                                            r72 = closeable;
                                            jsonObject6 = jsonObject5;
                                            r6 = xs3Var;
                                            k30Var = A;
                                            D = D;
                                            r10 = r10;
                                            A = (hr) r10.b;
                                            A.getClass();
                                            jsonObject6.getClass();
                                            k30Var.getClass();
                                            jsonObject6.getClass();
                                            A.j = jsonObject6;
                                            k30Var.getClass();
                                            A.k.set(k30Var);
                                            A.a();
                                            md4 md4Var = r10.b;
                                            tw0Var.a = D;
                                            tw0Var.b = r72;
                                            tw0Var.c = r6;
                                            tw0Var.d = null;
                                            tw0Var.e = null;
                                            tw0Var.f = null;
                                            tw0Var.g = null;
                                            tw0Var.j = 6;
                                            objA3 = ((hr) md4Var).a(qb0Var, (r10) tw0Var);
                                            if (objA3 == xz0.f()) {
                                                objA3 = j03.a;
                                            }
                                            if (objA3 != objF) {
                                                closeable = r72;
                                                rr3Var4 = D;
                                                rr3Var = rr3Var4;
                                                j03 j03Var222 = j03.a;
                                                fu.a(closeable, (Throwable) null);
                                            }
                                        }
                                    }
                                }
                                return j03.a;
                            } catch (Throwable th4) {
                                th = th4;
                                r72 = A;
                                D.b(th);
                                if (!(th instanceof la4)) {
                                    throw th;
                                }
                                if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                    D.a(th);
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
                    } catch (Throwable th5) {
                        th = th5;
                        r72 = tu2VarA;
                        D = r72;
                        D.b(th);
                        if (!(th instanceof la4)) {
                        }
                    }
                } else {
                    rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
                    try {
                        JsonObject jsonObjectA2 = uw0Var4.a.a(jsonObject12);
                        tw0Var.a = uw0Var4;
                        tw0Var.b = fl1Var4;
                        tw0Var.c = jsonObject12;
                        tw0Var.d = rr3VarA;
                        tw0Var.e = rr3VarA;
                        tw0Var.j = 7;
                        fl1Var4.getClass();
                        String string2 = jsonObjectA2.toString();
                        string2.getClass();
                        objA = fl1Var4.a("google.afma.sdkConstants.getSdkConstants", string2, (r10) tw0Var);
                        if (objA != objF) {
                            D2 = rr3VarA;
                            A2 = rr3VarA;
                            try {
                                ja4Var2 = (ja4) objA;
                                if (ja4Var2 instanceof q01) {
                                    if (ja4Var2 instanceof i01) {
                                        xs3.a((i01) ja4Var2, false);
                                    }
                                    closeable2 = A2;
                                    rr3Var6 = D2;
                                    rr3Var2 = rr3Var6;
                                    j03 j03Var5 = j03.a;
                                    fu.a(closeable2, (Throwable) null);
                                    return j03.a;
                                }
                                r102 = xs3.a;
                                try {
                                    jsonObject7 = (JsonObject) ((q01) ja4Var2).a();
                                    xp0VarE2 = ma1.e(jsonObject7);
                                } catch (Exception e5) {
                                    e = e5;
                                    closeable2 = A2;
                                    rr3Var2 = D2;
                                    xs3Var2 = r102;
                                    xs3.a(xs3Var2, e);
                                    j03 j03Var52 = j03.a;
                                    fu.a(closeable2, (Throwable) null);
                                    return j03.a;
                                }
                                if (xp0VarE2 == null) {
                                    g30 g30Var3 = (g30) uw0Var4.f.get();
                                    tw0Var.a = uw0Var4;
                                    tw0Var.b = fl1Var4;
                                    tw0Var.c = jsonObject12;
                                    tw0Var.d = D2;
                                    tw0Var.e = A2;
                                    tw0Var.f = r102;
                                    tw0Var.g = jsonObject7;
                                    tw0Var.j = 9;
                                    g30Var3.getClass();
                                    break;
                                } else {
                                    g30 g30Var4 = (g30) uw0Var4.f.get();
                                    String strW2 = xp0VarE2.w();
                                    strW2.getClass();
                                    long jX2 = xp0VarE2.x();
                                    tw0Var.a = uw0Var4;
                                    tw0Var.b = fl1Var4;
                                    tw0Var.c = jsonObject12;
                                    tw0Var.d = D2;
                                    tw0Var.e = A2;
                                    tw0Var.f = r102;
                                    tw0Var.g = jsonObject7;
                                    tw0Var.j = 8;
                                    g30Var4.getClass();
                                    if (g30.a(g30Var4, strW2, jX2, (r10) tw0Var) == objF) {
                                    }
                                    fl1Var3 = fl1Var4;
                                    xs3Var2 = r102;
                                    uw0Var3 = uw0Var4;
                                    jsonObject8 = jsonObject7;
                                    rr3Var5 = D2;
                                    jsonObject9 = jsonObject12;
                                    closeable2 = A2;
                                    A2 = ma1.a(jsonObject8, jsonObject9);
                                    if (A2 == 0) {
                                        j03 j03Var6 = j03.a;
                                        fu.a(closeable2, (Throwable) null);
                                        return j03Var6;
                                    }
                                    D2 = ma1.d(jsonObject8);
                                    if (D2 == 0) {
                                        j03 j03Var7 = j03.a;
                                        fu.a(closeable2, (Throwable) null);
                                        return j03Var7;
                                    }
                                    jw0 jw0Var2 = uw0Var3.d;
                                    boolean z2 = true ^ fl1Var3.f;
                                    tw0Var.a = uw0Var3;
                                    tw0Var.b = rr3Var5;
                                    tw0Var.c = closeable2;
                                    tw0Var.d = xs3Var2;
                                    tw0Var.e = jsonObject8;
                                    tw0Var.f = A2;
                                    tw0Var.g = D2;
                                    r102 = 10;
                                    tw0Var.j = 10;
                                    jw0Var2.getClass();
                                    if (jw0.a(jw0Var2, A2, jsonObject8, z2, tw0Var) != objF) {
                                        rr3 rr3Var8 = rr3Var5;
                                        jsonObject10 = jsonObject8;
                                        qb0Var2 = D2;
                                        D2 = rr3Var8;
                                        r102 = uw0Var3;
                                        A2 = A2;
                                        try {
                                            xb0Var2 = r102.e;
                                            tw0Var.a = r102;
                                            tw0Var.b = D2;
                                            tw0Var.c = closeable2;
                                            tw0Var.d = xs3Var2;
                                            tw0Var.e = jsonObject10;
                                            tw0Var.f = A2;
                                            tw0Var.g = qb0Var2;
                                            tw0Var.j = 11;
                                            xb0Var2.getClass();
                                        } catch (Exception e6) {
                                            e = e6;
                                            rr3Var2 = D2;
                                            xs3.a(xs3Var2, e);
                                            j03 j03Var522 = j03.a;
                                            fu.a(closeable2, (Throwable) null);
                                            return j03.a;
                                        } catch (Throwable th6) {
                                            th = th6;
                                            r7 = closeable2;
                                            try {
                                                D2.b(th);
                                                if (!(th instanceof la4)) {
                                                }
                                            } finally {
                                                try {
                                                    throw th;
                                                } finally {
                                                }
                                            }
                                        }
                                        if (xb0.a(xb0Var2, qb0Var2, tw0Var) != objF) {
                                            r7 = closeable2;
                                            jsonObject11 = jsonObject10;
                                            r6 = xs3Var2;
                                            k30Var2 = A2;
                                            D2 = D2;
                                            r102 = r102;
                                            A2 = (hr) r102.b;
                                            A2.getClass();
                                            jsonObject11.getClass();
                                            k30Var2.getClass();
                                            jsonObject11.getClass();
                                            A2.j = jsonObject11;
                                            k30Var2.getClass();
                                            A2.k.set(k30Var2);
                                            A2.a();
                                            md4 md4Var2 = r102.b;
                                            tw0Var.a = D2;
                                            tw0Var.b = r7;
                                            tw0Var.c = r6;
                                            tw0Var.d = null;
                                            tw0Var.e = null;
                                            tw0Var.f = null;
                                            tw0Var.g = null;
                                            tw0Var.j = 12;
                                            objA4 = ((hr) md4Var2).a(qb0Var2, (r10) tw0Var);
                                            if (objA4 == xz0.f()) {
                                                objA4 = j03.a;
                                            }
                                            if (objA4 != objF) {
                                                closeable2 = r7;
                                                rr3Var6 = D2;
                                                rr3Var2 = rr3Var6;
                                                j03 j03Var5222 = j03.a;
                                                fu.a(closeable2, (Throwable) null);
                                            }
                                        }
                                    }
                                }
                                return j03.a;
                            } catch (Throwable th7) {
                                th = th7;
                                r7 = A2;
                                D2.b(th);
                                if (!(th instanceof la4)) {
                                    throw th;
                                }
                                if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                    D2.a(th);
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
                    } catch (Throwable th8) {
                        th = th8;
                        r7 = rr3VarA;
                        D2 = r7;
                        D2.b(th);
                        if (!(th instanceof la4)) {
                        }
                    }
                }
                return objF;
            case 1:
                closeable = (Closeable) tw0Var.e;
                rr3 rr3Var9 = (rr3) tw0Var.d;
                JsonObject jsonObject13 = (JsonObject) tw0Var.c;
                fl1 fl1Var5 = (fl1) tw0Var.b;
                uw0 uw0Var5 = (uw0) tw0Var.a;
                try {
                    n32.b(obj);
                    jsonObject12 = jsonObject13;
                    uw0Var4 = uw0Var5;
                    D = rr3Var9;
                    fl1Var4 = fl1Var5;
                    objA2 = obj;
                    A = closeable;
                    ja4Var = (ja4) objA2;
                    if (ja4Var instanceof q01) {
                    }
                } catch (Throwable th9) {
                    th = th9;
                    rr3Var = rr3Var9;
                    r72 = closeable;
                    D = rr3Var;
                    D.b(th);
                    if (!(th instanceof la4)) {
                    }
                }
                break;
            case 2:
                jsonObject3 = (JsonObject) tw0Var.g;
                xs3Var = (xs3) tw0Var.f;
                closeable = (Closeable) tw0Var.e;
                rr3Var3 = (rr3) tw0Var.d;
                jsonObject4 = (JsonObject) tw0Var.c;
                fl1Var2 = (fl1) tw0Var.b;
                uw0Var2 = (uw0) tw0Var.a;
                try {
                    n32.b(obj);
                    A = ma1.a(jsonObject3, jsonObject4);
                    if (A == 0) {
                    }
                } catch (Exception e7) {
                    e = e7;
                    rr3Var = rr3Var3;
                    xs3.a(xs3Var, e);
                    j03 j03Var2222 = j03.a;
                    fu.a(closeable, (Throwable) null);
                    return j03.a;
                } catch (Throwable th10) {
                    th = th10;
                    r72 = closeable;
                    D = rr3Var3;
                    D.b(th);
                    if (!(th instanceof la4)) {
                    }
                }
                break;
            case 3:
                jsonObject3 = (JsonObject) tw0Var.g;
                xs3Var = (xs3) tw0Var.f;
                closeable = (Closeable) tw0Var.e;
                rr3Var3 = (rr3) tw0Var.d;
                jsonObject4 = (JsonObject) tw0Var.c;
                fl1Var2 = (fl1) tw0Var.b;
                uw0Var2 = (uw0) tw0Var.a;
                n32.b(obj);
                A = ma1.a(jsonObject3, jsonObject4);
                if (A == 0) {
                }
                break;
            case 4:
                qb0Var = (qb0) tw0Var.g;
                k30 k30Var3 = (k30) tw0Var.f;
                JsonObject jsonObject14 = (JsonObject) tw0Var.e;
                xs3 xs3Var3 = (xs3) tw0Var.d;
                Closeable closeable3 = (Closeable) tw0Var.c;
                rr3 rr3Var10 = (rr3) tw0Var.b;
                uw0 uw0Var6 = (uw0) tw0Var.a;
                n32.b(obj);
                A = k30Var3;
                xs3Var = xs3Var3;
                jsonObject5 = jsonObject14;
                closeable = closeable3;
                D = rr3Var10;
                r10 = uw0Var6;
                xb0Var = r10.e;
                tw0Var.a = r10;
                tw0Var.b = D;
                tw0Var.c = closeable;
                tw0Var.d = xs3Var;
                tw0Var.e = jsonObject5;
                tw0Var.f = A;
                tw0Var.g = qb0Var;
                tw0Var.j = 5;
                xb0Var.getClass();
                if (xb0.a(xb0Var, qb0Var, tw0Var) != objF) {
                }
                return objF;
            case 5:
                qb0Var = (qb0) tw0Var.g;
                k30Var = (k30) tw0Var.f;
                jsonObject6 = (JsonObject) tw0Var.e;
                xs3 xs3Var4 = (xs3) tw0Var.d;
                Closeable closeable4 = (Closeable) tw0Var.c;
                rr3 rr3Var11 = (rr3) tw0Var.b;
                uw0 uw0Var7 = (uw0) tw0Var.a;
                n32.b(obj);
                r6 = xs3Var4;
                r72 = closeable4;
                D = rr3Var11;
                r10 = uw0Var7;
                A = (hr) r10.b;
                A.getClass();
                jsonObject6.getClass();
                k30Var.getClass();
                jsonObject6.getClass();
                A.j = jsonObject6;
                k30Var.getClass();
                A.k.set(k30Var);
                A.a();
                md4 md4Var3 = r10.b;
                tw0Var.a = D;
                tw0Var.b = r72;
                tw0Var.c = r6;
                tw0Var.d = null;
                tw0Var.e = null;
                tw0Var.f = null;
                tw0Var.g = null;
                tw0Var.j = 6;
                objA3 = ((hr) md4Var3).a(qb0Var, (r10) tw0Var);
                if (objA3 == xz0.f()) {
                }
                if (objA3 != objF) {
                }
                return objF;
            case 6:
                xs3Var = (xs3) tw0Var.c;
                closeable = (Closeable) tw0Var.b;
                rr3Var = (rr3) tw0Var.a;
                try {
                    try {
                        n32.b(obj);
                    } catch (Exception e8) {
                        e = e8;
                        xs3.a(xs3Var, e);
                        j03 j03Var22222 = j03.a;
                        fu.a(closeable, (Throwable) null);
                        return j03.a;
                    }
                    j03 j03Var222222 = j03.a;
                    fu.a(closeable, (Throwable) null);
                    return j03.a;
                } catch (Throwable th11) {
                    th = th11;
                    r72 = closeable;
                    D = rr3Var;
                    D.b(th);
                    if (!(th instanceof la4)) {
                    }
                }
                break;
            case 7:
                closeable2 = (Closeable) tw0Var.e;
                rr3 rr3Var12 = (rr3) tw0Var.d;
                JsonObject jsonObject15 = (JsonObject) tw0Var.c;
                fl1 fl1Var6 = (fl1) tw0Var.b;
                uw0 uw0Var8 = (uw0) tw0Var.a;
                try {
                    n32.b(obj);
                    jsonObject12 = jsonObject15;
                    uw0Var4 = uw0Var8;
                    D2 = rr3Var12;
                    fl1Var4 = fl1Var6;
                    objA = obj;
                    A2 = closeable2;
                    ja4Var2 = (ja4) objA;
                    if (ja4Var2 instanceof q01) {
                    }
                } catch (Throwable th12) {
                    th = th12;
                    rr3Var2 = rr3Var12;
                    r7 = closeable2;
                    D2 = rr3Var2;
                    D2.b(th);
                    if (!(th instanceof la4)) {
                    }
                }
                break;
            case 8:
                jsonObject8 = (JsonObject) tw0Var.g;
                xs3Var2 = (xs3) tw0Var.f;
                closeable2 = (Closeable) tw0Var.e;
                rr3Var5 = (rr3) tw0Var.d;
                jsonObject9 = (JsonObject) tw0Var.c;
                fl1Var3 = (fl1) tw0Var.b;
                uw0Var3 = (uw0) tw0Var.a;
                try {
                    n32.b(obj);
                    A2 = ma1.a(jsonObject8, jsonObject9);
                    if (A2 == 0) {
                    }
                } catch (Exception e9) {
                    e = e9;
                    rr3Var2 = rr3Var5;
                    xs3.a(xs3Var2, e);
                    j03 j03Var52222 = j03.a;
                    fu.a(closeable2, (Throwable) null);
                    return j03.a;
                } catch (Throwable th13) {
                    th = th13;
                    r7 = closeable2;
                    D2 = rr3Var5;
                    D2.b(th);
                    if (!(th instanceof la4)) {
                    }
                }
                break;
            case 9:
                jsonObject8 = (JsonObject) tw0Var.g;
                xs3Var2 = (xs3) tw0Var.f;
                closeable2 = (Closeable) tw0Var.e;
                rr3Var5 = (rr3) tw0Var.d;
                jsonObject9 = (JsonObject) tw0Var.c;
                fl1Var3 = (fl1) tw0Var.b;
                uw0Var3 = (uw0) tw0Var.a;
                n32.b(obj);
                A2 = ma1.a(jsonObject8, jsonObject9);
                if (A2 == 0) {
                }
                break;
            case 10:
                qb0Var2 = (qb0) tw0Var.g;
                k30 k30Var4 = (k30) tw0Var.f;
                JsonObject jsonObject16 = (JsonObject) tw0Var.e;
                xs3 xs3Var5 = (xs3) tw0Var.d;
                Closeable closeable5 = (Closeable) tw0Var.c;
                rr3 rr3Var13 = (rr3) tw0Var.b;
                uw0 uw0Var9 = (uw0) tw0Var.a;
                n32.b(obj);
                A2 = k30Var4;
                xs3Var2 = xs3Var5;
                jsonObject10 = jsonObject16;
                closeable2 = closeable5;
                D2 = rr3Var13;
                r102 = uw0Var9;
                xb0Var2 = r102.e;
                tw0Var.a = r102;
                tw0Var.b = D2;
                tw0Var.c = closeable2;
                tw0Var.d = xs3Var2;
                tw0Var.e = jsonObject10;
                tw0Var.f = A2;
                tw0Var.g = qb0Var2;
                tw0Var.j = 11;
                xb0Var2.getClass();
                if (xb0.a(xb0Var2, qb0Var2, tw0Var) != objF) {
                }
                return objF;
            case 11:
                qb0Var2 = (qb0) tw0Var.g;
                k30Var2 = (k30) tw0Var.f;
                jsonObject11 = (JsonObject) tw0Var.e;
                xs3 xs3Var6 = (xs3) tw0Var.d;
                Closeable closeable6 = (Closeable) tw0Var.c;
                rr3 rr3Var14 = (rr3) tw0Var.b;
                uw0 uw0Var10 = (uw0) tw0Var.a;
                n32.b(obj);
                r6 = xs3Var6;
                r7 = closeable6;
                D2 = rr3Var14;
                r102 = uw0Var10;
                A2 = (hr) r102.b;
                A2.getClass();
                jsonObject11.getClass();
                k30Var2.getClass();
                jsonObject11.getClass();
                A2.j = jsonObject11;
                k30Var2.getClass();
                A2.k.set(k30Var2);
                A2.a();
                md4 md4Var22 = r102.b;
                tw0Var.a = D2;
                tw0Var.b = r7;
                tw0Var.c = r6;
                tw0Var.d = null;
                tw0Var.e = null;
                tw0Var.f = null;
                tw0Var.g = null;
                tw0Var.j = 12;
                objA4 = ((hr) md4Var22).a(qb0Var2, (r10) tw0Var);
                if (objA4 == xz0.f()) {
                }
                if (objA4 != objF) {
                }
                return objF;
            case 12:
                xs3Var2 = (xs3) tw0Var.c;
                closeable2 = (Closeable) tw0Var.b;
                rr3Var2 = (rr3) tw0Var.a;
                try {
                    try {
                        n32.b(obj);
                    } catch (Exception e10) {
                        e = e10;
                        xs3.a(xs3Var2, e);
                        j03 j03Var522222 = j03.a;
                        fu.a(closeable2, (Throwable) null);
                        return j03.a;
                    }
                    j03 j03Var5222222 = j03.a;
                    fu.a(closeable2, (Throwable) null);
                    return j03.a;
                } catch (Throwable th14) {
                    th = th14;
                    r7 = closeable2;
                    D2 = rr3Var2;
                    D2.b(th);
                    if (!(th instanceof la4)) {
                    }
                }
                break;
            default:
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
