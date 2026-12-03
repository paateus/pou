package ads_mobile_sdk;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.common.AdInspectorError;
import com.google.android.libraries.ads.mobile.sdk.common.OnAdInspectorClosedListener;
import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig;
import com.google.android.libraries.ads.mobile.sdk.internal.inspector.InspectorData;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import defpackage.ab4;
import defpackage.bd3;
import defpackage.d94;
import defpackage.de4;
import defpackage.ja4;
import defpackage.la4;
import defpackage.ng1;
import defpackage.op3;
import defpackage.u04;
import java.io.Closeable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class if1 extends nc1 implements ab4, defpackage.yi3, op3 {
    public static final AdInspectorError N = new AdInspectorError(AdInspectorError.ErrorCode.e, "Ad inspector cannot be opened because it is already open.");
    public static final AdInspectorError O = new AdInspectorError(AdInspectorError.ErrorCode.c, "Ad inspector failed to load.");
    public static final AdInspectorError P = new AdInspectorError(AdInspectorError.ErrorCode.b, "Ad inspector had an internal error.");
    public static final AdInspectorError Q = new AdInspectorError(AdInspectorError.ErrorCode.d, "Ad inspector cannot be opened because the device is not in test mode. See https://developers.google.com/admob/android/test-ads#enable_test_devices for more information.");
    public static final AdInspectorError R = new AdInspectorError(AdInspectorError.ErrorCode.f, "Ad inspector cannot be opened because it is disabled in the AndroidManifest.xml.");
    public JsonObject A;
    public JsonObject B;
    public ae1 C;
    public final ng1 D;
    public long E;
    public final LinkedHashMap F;
    public final LinkedHashMap G;
    public final ng1 H;
    public WeakReference I;
    public final AtomicBoolean J;
    public final AtomicBoolean K;
    public final AtomicBoolean L;
    public Boolean M;
    public final Context c;
    public final o20 d;
    public final String e;
    public final defpackage.kj3 f;
    public final defpackage.kj3 g;
    public final Gson h;
    public final ex0 i;
    public final d94 j;
    public final defpackage.dm3 k;
    public final qg1 l;
    public final ek m;
    public final pn n;
    public final defpackage.wn3 o;
    public final iz3 p;
    public final g83 q;
    public final l43 r;
    public final defpackage.kj3 s;
    public final rd1 t;
    public final g30 u;
    public final km v;
    public final ja1 w;
    public final ng1 x;
    public og1 y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public if1(Context context, o20 o20Var, String str, defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2, Gson gson, ex0 ex0Var, d94 d94Var, defpackage.dm3 dm3Var, qg1 qg1Var, ek ekVar, pn pnVar, defpackage.wn3 wn3Var, iz3 iz3Var, g83 g83Var, l43 l43Var, defpackage.vl3 vl3Var3, rd1 rd1Var, g30 g30Var, km kmVar, ja1 ja1Var) {
        super(s11.CUI_NAME_SDKINIT_INIT_AD_INSPECTOR, false);
        context.getClass();
        o20Var.getClass();
        str.getClass();
        vl3Var.getClass();
        vl3Var2.getClass();
        gson.getClass();
        ex0Var.getClass();
        d94Var.getClass();
        dm3Var.getClass();
        qg1Var.getClass();
        ekVar.getClass();
        pnVar.getClass();
        wn3Var.getClass();
        iz3Var.getClass();
        g83Var.getClass();
        l43Var.getClass();
        vl3Var3.getClass();
        rd1Var.getClass();
        g30Var.getClass();
        kmVar.getClass();
        ja1Var.getClass();
        this.c = context;
        this.d = o20Var;
        this.e = str;
        this.f = vl3Var;
        this.g = vl3Var2;
        this.h = gson;
        this.i = ex0Var;
        this.j = d94Var;
        this.k = dm3Var;
        this.l = qg1Var;
        this.m = ekVar;
        this.n = pnVar;
        this.o = wn3Var;
        this.p = iz3Var;
        this.q = g83Var;
        this.r = l43Var;
        this.s = vl3Var3;
        this.t = rd1Var;
        this.u = g30Var;
        this.v = kmVar;
        this.w = ja1Var;
        this.x = tg1.a(false);
        this.A = new JsonObject();
        this.B = new JsonObject();
        this.C = ae1.a;
        this.D = tg1.a(false);
        this.F = new LinkedHashMap();
        this.G = new LinkedHashMap();
        this.H = tg1.a(false);
        this.I = new WeakReference(null);
        this.J = new AtomicBoolean(false);
        this.K = new AtomicBoolean(false);
        this.L = new AtomicBoolean(false);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x034c A[Catch: all -> 0x0347, TRY_ENTER, TryCatch #19 {all -> 0x0347, blocks: (B:110:0x03af, B:181:0x0581, B:182:0x0584, B:93:0x0303, B:95:0x0308, B:100:0x034c, B:102:0x0354, B:105:0x038e, B:184:0x0586, B:185:0x058a, B:109:0x03ab, B:92:0x02ff), top: B:392:0x02ff, inners: #13, #17 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0448 A[Catch: all -> 0x0573, PHI: r0 r1 r2 r3 r6 r10 r18 r19
      0x0448: PHI (r0v81 com.google.android.libraries.ads.mobile.sdk.common.OnAdInspectorClosedListener) = 
      (r0v74 com.google.android.libraries.ads.mobile.sdk.common.OnAdInspectorClosedListener)
      (r0v89 com.google.android.libraries.ads.mobile.sdk.common.OnAdInspectorClosedListener)
     binds: [B:127:0x0444, B:58:0x01af] A[DONT_GENERATE, DONT_INLINE]
      0x0448: PHI (r1v50 ng1) = (r1v129 ng1), (r1v130 ng1) binds: [B:127:0x0444, B:58:0x01af] A[DONT_GENERATE, DONT_INLINE]
      0x0448: PHI (r2v35 java.io.Closeable) = (r2v100 java.io.Closeable), (r2v101 java.io.Closeable) binds: [B:127:0x0444, B:58:0x01af] A[DONT_GENERATE, DONT_INLINE]
      0x0448: PHI (r3v35 java.lang.Object) = (r3v108 java.lang.Object), (r3v109 java.lang.Object) binds: [B:127:0x0444, B:58:0x01af] A[DONT_GENERATE, DONT_INLINE]
      0x0448: PHI (r6v24 ads_mobile_sdk.rr3) = (r6v20 ads_mobile_sdk.rr3), (r6v26 ads_mobile_sdk.rr3) binds: [B:127:0x0444, B:58:0x01af] A[DONT_GENERATE, DONT_INLINE]
      0x0448: PHI (r10v10 ads_mobile_sdk.if1) = (r10v7 ads_mobile_sdk.if1), (r10v12 ads_mobile_sdk.if1) binds: [B:127:0x0444, B:58:0x01af] A[DONT_GENERATE, DONT_INLINE]
      0x0448: PHI (r18v11 java.lang.Object) = (r18v8 java.lang.Object), (r18v12 java.lang.Object) binds: [B:127:0x0444, B:58:0x01af] A[DONT_GENERATE, DONT_INLINE]
      0x0448: PHI (r19v10 java.lang.String) = (r19v8 java.lang.String), (r19v11 java.lang.String) binds: [B:127:0x0444, B:58:0x01af] A[DONT_GENERATE, DONT_INLINE], TryCatch #8 {all -> 0x0573, blocks: (B:148:0x04e6, B:150:0x04ec, B:156:0x052d, B:143:0x04bf, B:129:0x0448, B:131:0x044e, B:136:0x048c, B:138:0x0490, B:175:0x0575, B:176:0x057a, B:114:0x03cf, B:116:0x03d9, B:118:0x03dd, B:120:0x03e3, B:126:0x0425), top: B:380:0x03cf }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x044e A[Catch: all -> 0x0573, TRY_LEAVE, TryCatch #8 {all -> 0x0573, blocks: (B:148:0x04e6, B:150:0x04ec, B:156:0x052d, B:143:0x04bf, B:129:0x0448, B:131:0x044e, B:136:0x048c, B:138:0x0490, B:175:0x0575, B:176:0x057a, B:114:0x03cf, B:116:0x03d9, B:118:0x03dd, B:120:0x03e3, B:126:0x0425), top: B:380:0x03cf }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x048c A[Catch: all -> 0x0573, TRY_ENTER, TryCatch #8 {all -> 0x0573, blocks: (B:148:0x04e6, B:150:0x04ec, B:156:0x052d, B:143:0x04bf, B:129:0x0448, B:131:0x044e, B:136:0x048c, B:138:0x0490, B:175:0x0575, B:176:0x057a, B:114:0x03cf, B:116:0x03d9, B:118:0x03dd, B:120:0x03e3, B:126:0x0425), top: B:380:0x03cf }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x04ec A[Catch: all -> 0x0573, TRY_LEAVE, TryCatch #8 {all -> 0x0573, blocks: (B:148:0x04e6, B:150:0x04ec, B:156:0x052d, B:143:0x04bf, B:129:0x0448, B:131:0x044e, B:136:0x048c, B:138:0x0490, B:175:0x0575, B:176:0x057a, B:114:0x03cf, B:116:0x03d9, B:118:0x03dd, B:120:0x03e3, B:126:0x0425), top: B:380:0x03cf }] */
    /* JADX WARN: Removed duplicated region for block: B:156:0x052d A[Catch: all -> 0x0573, TRY_ENTER, TRY_LEAVE, TryCatch #8 {all -> 0x0573, blocks: (B:148:0x04e6, B:150:0x04ec, B:156:0x052d, B:143:0x04bf, B:129:0x0448, B:131:0x044e, B:136:0x048c, B:138:0x0490, B:175:0x0575, B:176:0x057a, B:114:0x03cf, B:116:0x03d9, B:118:0x03dd, B:120:0x03e3, B:126:0x0425), top: B:380:0x03cf }] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0558 A[Catch: all -> 0x0560, TryCatch #0 {all -> 0x0560, blocks: (B:46:0x0153, B:160:0x0550, B:162:0x0558, B:165:0x0562), top: B:371:0x0153 }] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x059e A[Catch: all -> 0x05aa, TryCatch #3 {all -> 0x05aa, blocks: (B:195:0x0597, B:197:0x059e, B:199:0x05a2, B:201:0x05a6, B:204:0x05ad, B:206:0x05b1, B:208:0x05b5, B:210:0x05b9, B:211:0x05ba, B:212:0x05bf, B:213:0x05c0, B:214:0x05c7, B:215:0x05c8, B:216:0x05cf, B:217:0x05d0), top: B:375:0x0597 }] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x05d0 A[Catch: all -> 0x05aa, TRY_LEAVE, TryCatch #3 {all -> 0x05aa, blocks: (B:195:0x0597, B:197:0x059e, B:199:0x05a2, B:201:0x05a6, B:204:0x05ad, B:206:0x05b1, B:208:0x05b5, B:210:0x05b9, B:211:0x05ba, B:212:0x05bf, B:213:0x05c0, B:214:0x05c7, B:215:0x05c8, B:216:0x05cf, B:217:0x05d0), top: B:375:0x0597 }] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x060c A[Catch: all -> 0x08fc, TRY_LEAVE, TryCatch #12 {all -> 0x08fc, blocks: (B:228:0x0607, B:230:0x060c, B:233:0x0645, B:340:0x0902, B:341:0x0905, B:227:0x0603), top: B:385:0x0603, inners: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0645 A[Catch: all -> 0x08fc, TRY_ENTER, TRY_LEAVE, TryCatch #12 {all -> 0x08fc, blocks: (B:228:0x0607, B:230:0x060c, B:233:0x0645, B:340:0x0902, B:341:0x0905, B:227:0x0603), top: B:385:0x0603, inners: #14 }] */
    /* JADX WARN: Removed duplicated region for block: B:240:0x066e A[Catch: all -> 0x06ad, TRY_LEAVE, TryCatch #6 {all -> 0x06ad, blocks: (B:265:0x077c, B:255:0x0715, B:330:0x08ef, B:331:0x08f2, B:238:0x0669, B:240:0x066e, B:245:0x06b1, B:247:0x06b9, B:250:0x06f3, B:333:0x08f4, B:334:0x08f8, B:254:0x0711, B:237:0x0665), top: B:373:0x0035, inners: #5, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:245:0x06b1 A[Catch: all -> 0x06ad, TRY_ENTER, TryCatch #6 {all -> 0x06ad, blocks: (B:265:0x077c, B:255:0x0715, B:330:0x08ef, B:331:0x08f2, B:238:0x0669, B:240:0x066e, B:245:0x06b1, B:247:0x06b9, B:250:0x06f3, B:333:0x08f4, B:334:0x08f8, B:254:0x0711, B:237:0x0665), top: B:373:0x0035, inners: #5, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:273:0x07ac  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x07b8 A[Catch: all -> 0x08e1, TRY_LEAVE, TryCatch #2 {all -> 0x08e1, blocks: (B:289:0x082d, B:274:0x07b2, B:276:0x07b8, B:283:0x07fb, B:285:0x07ff, B:324:0x08e3, B:325:0x08e8), top: B:374:0x07b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:283:0x07fb A[Catch: all -> 0x08e1, TRY_ENTER, TryCatch #2 {all -> 0x08e1, blocks: (B:289:0x082d, B:274:0x07b2, B:276:0x07b8, B:283:0x07fb, B:285:0x07ff, B:324:0x08e3, B:325:0x08e8), top: B:374:0x07b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0851  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0858 A[Catch: all -> 0x08dd, TRY_LEAVE, TryCatch #31 {all -> 0x08dd, blocks: (B:293:0x0852, B:295:0x0858, B:302:0x089a), top: B:409:0x0852 }] */
    /* JADX WARN: Removed duplicated region for block: B:302:0x089a A[Catch: all -> 0x08dd, TRY_ENTER, TRY_LEAVE, TryCatch #31 {all -> 0x08dd, blocks: (B:293:0x0852, B:295:0x0858, B:302:0x089a), top: B:409:0x0852 }] */
    /* JADX WARN: Removed duplicated region for block: B:308:0x08c4 A[Catch: all -> 0x08cc, TryCatch #20 {all -> 0x08cc, blocks: (B:306:0x08bc, B:308:0x08c4, B:311:0x08ce), top: B:396:0x08bc }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00cd A[PHI: r0 r2 r3 r6 r7 r9 r10 r13
      0x00cd: PHI (r0v155 ng1) = (r0v152 ng1), (r0v161 ng1) binds: [B:256:0x072f, B:30:0x00c8] A[DONT_GENERATE, DONT_INLINE]
      0x00cd: PHI (r2v59 java.lang.Object) = (r2v86 java.lang.Object), (r2v87 java.lang.Object) binds: [B:256:0x072f, B:30:0x00c8] A[DONT_GENERATE, DONT_INLINE]
      0x00cd: PHI (r3v68 java.io.Closeable) = (r3v100 java.io.Closeable), (r3v71 java.io.Closeable) binds: [B:256:0x072f, B:30:0x00c8] A[DONT_GENERATE, DONT_INLINE]
      0x00cd: PHI (r6v47 com.google.android.libraries.ads.mobile.sdk.common.OnAdInspectorClosedListener) = 
      (r6v44 com.google.android.libraries.ads.mobile.sdk.common.OnAdInspectorClosedListener)
      (r6v57 com.google.android.libraries.ads.mobile.sdk.common.OnAdInspectorClosedListener)
     binds: [B:256:0x072f, B:30:0x00c8] A[DONT_GENERATE, DONT_INLINE]
      0x00cd: PHI (r7v56 java.lang.String) = (r7v53 java.lang.String), (r7v58 java.lang.String) binds: [B:256:0x072f, B:30:0x00c8] A[DONT_GENERATE, DONT_INLINE]
      0x00cd: PHI (r9v24 java.lang.Object) = (r9v22 java.lang.Object), (r9v26 java.lang.Object) binds: [B:256:0x072f, B:30:0x00c8] A[DONT_GENERATE, DONT_INLINE]
      0x00cd: PHI (r10v22 ads_mobile_sdk.if1) = (r10v18 ads_mobile_sdk.if1), (r10v24 ads_mobile_sdk.if1) binds: [B:256:0x072f, B:30:0x00c8] A[DONT_GENERATE, DONT_INLINE]
      0x00cd: PHI (r13v22 java.lang.String) = (r13v20 java.lang.String), (r13v24 java.lang.String) binds: [B:256:0x072f, B:30:0x00c8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:346:0x090f A[Catch: all -> 0x091b, TryCatch #30 {all -> 0x091b, blocks: (B:344:0x0908, B:346:0x090f, B:348:0x0913, B:350:0x0917, B:353:0x091e, B:355:0x0922, B:357:0x0926, B:359:0x092a, B:360:0x092b, B:361:0x0930, B:362:0x0931, B:363:0x0938, B:364:0x0939, B:365:0x0940, B:366:0x0941), top: B:408:0x0908 }] */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0941 A[Catch: all -> 0x091b, TRY_LEAVE, TryCatch #30 {all -> 0x091b, blocks: (B:344:0x0908, B:346:0x090f, B:348:0x0913, B:350:0x0917, B:353:0x091e, B:355:0x0922, B:357:0x0926, B:359:0x092a, B:360:0x092b, B:361:0x0930, B:362:0x0931, B:363:0x0938, B:364:0x0939, B:365:0x0940, B:366:0x0941), top: B:408:0x0908 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02a7 A[Catch: all -> 0x058d, TRY_LEAVE, TryCatch #21 {all -> 0x058d, blocks: (B:83:0x02a2, B:85:0x02a7, B:88:0x02e0, B:191:0x0591, B:192:0x0594, B:82:0x029e), top: B:398:0x029e, inners: #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02e0 A[Catch: all -> 0x058d, TRY_ENTER, TRY_LEAVE, TryCatch #21 {all -> 0x058d, blocks: (B:83:0x02a2, B:85:0x02a7, B:88:0x02e0, B:191:0x0591, B:192:0x0594, B:82:0x029e), top: B:398:0x029e, inners: #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0308 A[Catch: all -> 0x0347, TRY_LEAVE, TryCatch #19 {all -> 0x0347, blocks: (B:110:0x03af, B:181:0x0581, B:182:0x0584, B:93:0x0303, B:95:0x0308, B:100:0x034c, B:102:0x0354, B:105:0x038e, B:184:0x0586, B:185:0x058a, B:109:0x03ab, B:92:0x02ff), top: B:392:0x02ff, inners: #13, #17 }] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v106, types: [ng1] */
    /* JADX WARN: Type inference failed for: r1v133 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22, types: [java.io.Closeable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v93 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v44, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v48 */
    /* JADX WARN: Type inference failed for: r2v51, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r2v55, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r2v58, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r2v81 */
    /* JADX WARN: Type inference failed for: r2v82 */
    /* JADX WARN: Type inference failed for: r2v92 */
    /* JADX WARN: Type inference failed for: r2v93 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v101 */
    /* JADX WARN: Type inference failed for: r3v102 */
    /* JADX WARN: Type inference failed for: r3v12, types: [ads_mobile_sdk.rr3, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13, types: [ads_mobile_sdk.tu2, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v55 */
    /* JADX WARN: Type inference failed for: r3v58 */
    /* JADX WARN: Type inference failed for: r3v6, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r3v61, types: [java.io.Closeable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v64 */
    /* JADX WARN: Type inference failed for: r3v65, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v67 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v89 */
    /* JADX WARN: Type inference failed for: r3v9, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r3v98 */
    /* JADX WARN: Type inference failed for: r6v0, types: [int] */
    /* JADX WARN: Type inference failed for: r6v53 */
    /* JADX WARN: Type inference failed for: r6v58, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v60, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r6v61, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v63, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r6v64 */
    /* JADX WARN: Type inference failed for: r6v65, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v67, types: [ads_mobile_sdk.rr3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(if1 if1Var, ae1 ae1Var, OnAdInspectorClosedListener onAdInspectorClosedListener, r10 r10Var) {
        qe1 qe1Var;
        ?? r3;
        rr3 rr3Var;
        ?? A;
        ng1 ng1Var;
        OnAdInspectorClosedListener onAdInspectorClosedListener2;
        ?? r2;
        Object obj;
        ng1 ng1Var2;
        Object obj2;
        String str;
        String str2;
        Object obj3;
        String str3;
        String str4;
        ng1 ng1Var3;
        Object obj4;
        if1 if1Var2;
        OnAdInspectorClosedListener onAdInspectorClosedListener3;
        ng1 ng1Var4;
        Object obj5;
        if1 if1Var3;
        ae1 ae1Var2;
        OnAdInspectorClosedListener onAdInspectorClosedListener4;
        boolean zK;
        ng1 ng1Var5;
        Object obj6;
        OnAdInspectorClosedListener onAdInspectorClosedListener5;
        ae1 ae1Var3;
        if1 if1Var4;
        Closeable closeable;
        Closeable closeable2;
        boolean zL;
        ng1 ng1Var6;
        Object obj7;
        if1 if1Var5;
        ng1 ng1Var7;
        ng1 ng1Var8;
        OnAdInspectorClosedListener onAdInspectorClosedListener6;
        rr3 rr3Var2;
        Closeable closeable3;
        eg1 eg1Var;
        Object objA;
        AtomicBoolean atomicBoolean;
        Object obj8;
        Closeable closeable4;
        ng1 ng1Var9;
        ja4 ja4Var;
        OnAdInspectorClosedListener onAdInspectorClosedListener7;
        r31 r31Var;
        Closeable closeable5;
        ng1 ng1Var10;
        Object objC;
        if1 if1Var6;
        Object obj9;
        Closeable closeable6;
        ng1 ng1Var11;
        ja4 ja4Var2;
        eg1 eg1VarA;
        rr3 rr3Var3;
        if1 if1Var7;
        ng1 ng1Var12;
        Object obj10;
        ?? r22;
        Closeable closeable7;
        OnAdInspectorClosedListener onAdInspectorClosedListener8;
        ae1 ae1Var4;
        boolean zK2;
        ng1 ng1Var13;
        Object obj11;
        ae1 ae1Var5;
        OnAdInspectorClosedListener onAdInspectorClosedListener9;
        boolean zL2;
        ng1 ng1Var14;
        Object obj12;
        if1 if1Var8;
        ng1 ng1Var15;
        ng1 ng1Var16;
        Closeable closeable8;
        Object obj13;
        ng1 ng1Var17;
        OnAdInspectorClosedListener onAdInspectorClosedListener10;
        eg1 eg1Var2;
        Object objA2;
        ?? r6;
        Closeable closeable9;
        Object obj14;
        AtomicBoolean atomicBoolean2;
        ng1 ng1Var18;
        ja4 ja4Var3;
        OnAdInspectorClosedListener onAdInspectorClosedListener11;
        r31 r31Var2;
        Closeable closeable10;
        ng1 ng1Var19;
        Object objC2;
        if1 if1Var9;
        Object obj15;
        Closeable closeable11;
        ja4 ja4Var4;
        eg1 eg1VarA2;
        if1 if1Var10;
        ng1 ng1Var20;
        Object obj16;
        Closeable closeable12;
        ng1 ng1Var21;
        ?? r1 = ae1Var;
        OnAdInspectorClosedListener onAdInspectorClosedListener12 = onAdInspectorClosedListener;
        if (r10Var instanceof qe1) {
            qe1Var = (qe1) r10Var;
            int i = qe1Var.i;
            if ((i & Integer.MIN_VALUE) != 0) {
                qe1Var.i = i - Integer.MIN_VALUE;
            } else {
                qe1Var = new qe1(if1Var, r10Var);
            }
        }
        ?? r32 = qe1Var.g;
        Object objF = xz0.f();
        ?? r62 = qe1Var.i;
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    switch (r62) {
                                        case 0:
                                            n32.b((Object) r32);
                                            g83 g83Var = if1Var.q;
                                            s11 s11Var = s11.CUI_NAME_SHOW_AD_INSPECTOR;
                                            List listL = tv.l();
                                            obj2 = "https://admob-gmats.uc.r.appspot.com/";
                                            str = "gads:inspector:ui_url";
                                            str2 = "Ad inspector cannot be opened because it is already open.";
                                            ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
                                            if (hs3.c() == null) {
                                                A = g83.a(g83Var, s11Var, listL, ks3Var);
                                                try {
                                                    ng1Var4 = if1Var.x;
                                                    qe1Var.a = if1Var;
                                                    qe1Var.b = r1;
                                                    qe1Var.c = onAdInspectorClosedListener12;
                                                    qe1Var.d = A;
                                                    qe1Var.e = A;
                                                    qe1Var.f = ng1Var4;
                                                    qe1Var.i = 1;
                                                    obj5 = null;
                                                    if (ng1Var4.c(null, qe1Var) != objF) {
                                                        if1Var3 = if1Var;
                                                        ae1Var2 = r1;
                                                        r1 = A;
                                                        onAdInspectorClosedListener4 = onAdInspectorClosedListener12;
                                                        try {
                                                            try {
                                                                zK = if1Var3.k();
                                                                ng1Var4.b(obj5);
                                                                if (!zK) {
                                                                    defpackage.wx3 wx3Var = o21.f;
                                                                    zn.d(p20.a(rk1.b.plus(qe1Var.getContext()).minusKey(rs3.b).minusKey(i20.Ro).minusKey(b21.So)), (a20) null, (s20) null, new re1(null, onAdInspectorClosedListener4), 3, (Object) null);
                                                                    xs3.a("Ad inspector cannot be opened because it is disabled in the AndroidManifest.xml.", null, 6);
                                                                    j03 j03Var = j03.a;
                                                                    fu.a((Closeable) r1, (Throwable) null);
                                                                    return j03Var;
                                                                }
                                                                ng1Var5 = if1Var3.x;
                                                                qe1Var.a = if1Var3;
                                                                qe1Var.b = ae1Var2;
                                                                qe1Var.c = onAdInspectorClosedListener4;
                                                                qe1Var.d = A;
                                                                qe1Var.e = r1;
                                                                qe1Var.f = ng1Var5;
                                                                qe1Var.i = 2;
                                                                obj6 = null;
                                                                if (ng1Var5.c(null, qe1Var) != objF) {
                                                                    onAdInspectorClosedListener5 = onAdInspectorClosedListener4;
                                                                    ae1Var3 = ae1Var2;
                                                                    if1Var4 = if1Var3;
                                                                    closeable = r1;
                                                                    closeable2 = closeable;
                                                                    ng1 ng1Var22 = ng1Var5;
                                                                    try {
                                                                        try {
                                                                            zL = if1Var4.l();
                                                                            ng1Var22.b(obj6);
                                                                            if (zL) {
                                                                                defpackage.wx3 wx3Var2 = o21.f;
                                                                                zn.d(p20.a(rk1.b.plus(qe1Var.getContext()).minusKey(rs3.b).minusKey(i20.Ro).minusKey(b21.So)), (a20) null, (s20) null, new se1(null, onAdInspectorClosedListener5), 3, (Object) null);
                                                                                xs3.a("Ad inspector cannot be opened because the device is not in test mode. See https://developers.google.com/admob/android/test-ads#enable_test_devices for more information.", null, 6);
                                                                                j03 j03Var2 = j03.a;
                                                                                fu.a(closeable2, (Throwable) null);
                                                                                return j03Var2;
                                                                            }
                                                                            if (!if1Var4.i.a0()) {
                                                                                defpackage.wx3 wx3Var3 = o21.f;
                                                                                zn.d(p20.a(rk1.b.plus(qe1Var.getContext()).minusKey(rs3.b).minusKey(i20.Ro).minusKey(b21.So)), (a20) null, (s20) null, new te1(null, onAdInspectorClosedListener5), 3, (Object) null);
                                                                                xs3.a("Ad inspector is disabled", null, 6);
                                                                                j03 j03Var3 = j03.a;
                                                                                fu.a(closeable2, (Throwable) null);
                                                                                return j03Var3;
                                                                            }
                                                                            ng1Var6 = if1Var4.x;
                                                                            qe1Var.a = if1Var4;
                                                                            qe1Var.b = ae1Var3;
                                                                            qe1Var.c = onAdInspectorClosedListener5;
                                                                            qe1Var.d = A;
                                                                            qe1Var.e = closeable2;
                                                                            qe1Var.f = ng1Var6;
                                                                            qe1Var.i = 3;
                                                                            obj7 = null;
                                                                            if (ng1Var6.c(null, qe1Var) != objF) {
                                                                                if1Var5 = if1Var4;
                                                                                closeable2 = closeable2;
                                                                                ng1Var7 = ng1Var6;
                                                                                try {
                                                                                    if1Var5.C = ae1Var3;
                                                                                    j03 j03Var4 = j03.a;
                                                                                    ng1Var7.b(obj7);
                                                                                    ng1Var8 = if1Var5.H;
                                                                                    qe1Var.a = if1Var5;
                                                                                    qe1Var.b = onAdInspectorClosedListener5;
                                                                                    qe1Var.c = A;
                                                                                    qe1Var.d = closeable2;
                                                                                    qe1Var.e = ng1Var8;
                                                                                    qe1Var.f = null;
                                                                                    qe1Var.i = 4;
                                                                                    if (ng1Var8.c(null, qe1Var) != objF) {
                                                                                        ng1Var = ng1Var8;
                                                                                        onAdInspectorClosedListener6 = onAdInspectorClosedListener5;
                                                                                        rr3Var2 = A;
                                                                                        closeable3 = closeable2;
                                                                                        try {
                                                                                            eg1Var = (eg1) if1Var5.I.get();
                                                                                            if (eg1Var == null && (atomicBoolean = eg1Var.n) != null && !atomicBoolean.get()) {
                                                                                                defpackage.wx3 wx3Var4 = o21.f;
                                                                                                zn.d(p20.a(rk1.b.plus(qe1Var.getContext()).minusKey(rs3.b).minusKey(i20.Ro).minusKey(b21.So)), (a20) null, (s20) null, new ue1(null, onAdInspectorClosedListener6), 3, (Object) null);
                                                                                                xs3.a(str2, null, 6);
                                                                                                j03 j03Var5 = j03.a;
                                                                                                ng1Var.b(null);
                                                                                                fu.a(closeable3, (Throwable) null);
                                                                                                return j03Var5;
                                                                                            }
                                                                                            iz3 iz3Var = if1Var5.p;
                                                                                            v14 v14Var = new v14(u14.d, 0, 0, 14);
                                                                                            qe1Var.a = if1Var5;
                                                                                            qe1Var.b = onAdInspectorClosedListener6;
                                                                                            qe1Var.c = rr3Var2;
                                                                                            qe1Var.d = closeable3;
                                                                                            qe1Var.e = ng1Var;
                                                                                            qe1Var.i = 5;
                                                                                            objA = iz3Var.a(v14Var, null, true, qe1Var);
                                                                                            ng1Var9 = ng1Var;
                                                                                            closeable4 = closeable3;
                                                                                            obj8 = objA;
                                                                                            if (objA == objF) {
                                                                                                ja4Var = (ja4) obj8;
                                                                                                if (!(ja4Var instanceof i01)) {
                                                                                                    defpackage.wx3 wx3Var5 = o21.f;
                                                                                                    zn.d(p20.a(rk1.b.plus(qe1Var.getContext()).minusKey(rs3.b).minusKey(i20.Ro).minusKey(b21.So)), (a20) null, (s20) null, new ve1(null, onAdInspectorClosedListener6), 3, (Object) null);
                                                                                                    xs3.a((i01) ja4Var, false);
                                                                                                    j03 j03Var6 = j03.a;
                                                                                                    ng1Var9.b(null);
                                                                                                    fu.a(closeable4, (Throwable) null);
                                                                                                    return j03Var6;
                                                                                                }
                                                                                                if (!(ja4Var instanceof q01)) {
                                                                                                    throw new ok1();
                                                                                                }
                                                                                                r31 r31Var3 = (r31) ((q01) ja4Var).a();
                                                                                                de4 de4Var = (de4) if1Var5.s.get();
                                                                                                u04 u04VarC = r31Var3.c();
                                                                                                qe1Var.a = if1Var5;
                                                                                                qe1Var.b = onAdInspectorClosedListener6;
                                                                                                qe1Var.c = rr3Var2;
                                                                                                qe1Var.d = closeable4;
                                                                                                qe1Var.e = ng1Var9;
                                                                                                qe1Var.f = r31Var3;
                                                                                                qe1Var.i = 6;
                                                                                                if (de4Var.a(u04VarC, qe1Var) != objF) {
                                                                                                    onAdInspectorClosedListener7 = onAdInspectorClosedListener6;
                                                                                                    r31Var = r31Var3;
                                                                                                    ng1Var10 = ng1Var9;
                                                                                                    closeable5 = closeable4;
                                                                                                    ex0 ex0Var = if1Var5.i;
                                                                                                    ex0Var.getClass();
                                                                                                    String str5 = (String) ex0Var.a(str, obj2, yr.o);
                                                                                                    qe1Var.a = if1Var5;
                                                                                                    qe1Var.b = onAdInspectorClosedListener7;
                                                                                                    qe1Var.c = rr3Var2;
                                                                                                    qe1Var.d = closeable5;
                                                                                                    qe1Var.e = ng1Var10;
                                                                                                    qe1Var.f = r31Var;
                                                                                                    qe1Var.i = 7;
                                                                                                    objC = r31Var.c(str5, qe1Var);
                                                                                                    if (objC != objF) {
                                                                                                        if1Var6 = if1Var5;
                                                                                                        ng1Var11 = ng1Var10;
                                                                                                        closeable6 = closeable5;
                                                                                                        obj9 = objC;
                                                                                                        ja4Var2 = (ja4) obj9;
                                                                                                        if (!(ja4Var2 instanceof i01)) {
                                                                                                            defpackage.wx3 wx3Var6 = o21.f;
                                                                                                            zn.d(p20.a(rk1.b.plus(qe1Var.getContext()).minusKey(rs3.b).minusKey(i20.Ro).minusKey(b21.So)), (a20) null, (s20) null, new we1(null, onAdInspectorClosedListener7), 3, (Object) null);
                                                                                                            xs3.a((i01) ja4Var2, false);
                                                                                                            j03 j03Var7 = j03.a;
                                                                                                            ng1Var11.b(null);
                                                                                                            fu.a(closeable6, (Throwable) null);
                                                                                                            return j03Var7;
                                                                                                        }
                                                                                                        eg1VarA = ((gg1) if1Var6.o).a(if1Var6, r31Var, onAdInspectorClosedListener7);
                                                                                                        qe1Var.a = if1Var6;
                                                                                                        qe1Var.b = rr3Var2;
                                                                                                        qe1Var.c = closeable6;
                                                                                                        qe1Var.d = ng1Var11;
                                                                                                        qe1Var.e = eg1VarA;
                                                                                                        qe1Var.f = null;
                                                                                                        qe1Var.i = 8;
                                                                                                        Object objG = eg1VarA.g(qe1Var);
                                                                                                        if (objG != objF) {
                                                                                                            rr3Var3 = rr3Var2;
                                                                                                            if1Var7 = if1Var6;
                                                                                                            ng1Var12 = ng1Var11;
                                                                                                            r22 = closeable6;
                                                                                                            obj10 = objG;
                                                                                                            if (((Boolean) obj10).booleanValue()) {
                                                                                                                if1Var7.I = new WeakReference(eg1VarA);
                                                                                                            }
                                                                                                            j03 j03Var8 = j03.a;
                                                                                                            try {
                                                                                                                ng1Var12.b(null);
                                                                                                                fu.a((Closeable) r22, (Throwable) null);
                                                                                                                return j03.a;
                                                                                                            } catch (Throwable th) {
                                                                                                                th = th;
                                                                                                                A = rr3Var3;
                                                                                                                onAdInspectorClosedListener2 = r22;
                                                                                                                r1 = onAdInspectorClosedListener2;
                                                                                                                try {
                                                                                                                    A.b(th);
                                                                                                                    if (!(th instanceof la4)) {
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
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        } catch (Throwable th2) {
                                                                                            th = th2;
                                                                                            ng1Var.b(null);
                                                                                            throw th;
                                                                                        }
                                                                                    }
                                                                                } catch (Throwable th3) {
                                                                                    ng1Var7.b(null);
                                                                                    throw th3;
                                                                                }
                                                                            }
                                                                        } finally {
                                                                        }
                                                                    } catch (Throwable th4) {
                                                                        th = th4;
                                                                        r1 = closeable2;
                                                                        onAdInspectorClosedListener12 = A;
                                                                        A = onAdInspectorClosedListener12;
                                                                        A.b(th);
                                                                        if (!(th instanceof la4)) {
                                                                        }
                                                                    }
                                                                }
                                                            } catch (Throwable th5) {
                                                                ng1Var4.b(null);
                                                                throw th5;
                                                            }
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            A.b(th);
                                                            if (!(th instanceof la4)) {
                                                            }
                                                        }
                                                    }
                                                } catch (Throwable th7) {
                                                    th = th7;
                                                    r1 = A;
                                                    A.b(th);
                                                    if (!(th instanceof la4)) {
                                                    }
                                                }
                                            } else {
                                                obj3 = obj2;
                                                str3 = str;
                                                str4 = str2;
                                                ?? A2 = hs3.a(s11Var, tv.l(), true);
                                                try {
                                                    ng1Var3 = if1Var.x;
                                                    qe1Var.a = if1Var;
                                                    qe1Var.b = r1;
                                                    qe1Var.c = onAdInspectorClosedListener12;
                                                    qe1Var.d = A2;
                                                    qe1Var.e = A2;
                                                    qe1Var.f = ng1Var3;
                                                    qe1Var.i = 9;
                                                    obj4 = null;
                                                    if (ng1Var3.c(null, qe1Var) != objF) {
                                                        if1Var2 = if1Var;
                                                        onAdInspectorClosedListener3 = A2;
                                                        ae1Var4 = r1;
                                                        onAdInspectorClosedListener8 = onAdInspectorClosedListener12;
                                                        closeable7 = A2;
                                                        try {
                                                            try {
                                                                zK2 = if1Var2.k();
                                                                ng1Var3.b(obj4);
                                                                if (!zK2) {
                                                                    defpackage.wx3 wx3Var7 = o21.f;
                                                                    zn.d(p20.a(rk1.b.plus(qe1Var.getContext()).minusKey(rs3.b).minusKey(i20.Ro).minusKey(b21.So)), (a20) null, (s20) null, new re1(null, onAdInspectorClosedListener8), 3, (Object) null);
                                                                    xs3.a("Ad inspector cannot be opened because it is disabled in the AndroidManifest.xml.", null, 6);
                                                                    j03 j03Var9 = j03.a;
                                                                    fu.a(closeable7, (Throwable) null);
                                                                    return j03Var9;
                                                                }
                                                                ng1Var13 = if1Var2.x;
                                                                qe1Var.a = if1Var2;
                                                                qe1Var.b = ae1Var4;
                                                                qe1Var.c = onAdInspectorClosedListener8;
                                                                qe1Var.d = onAdInspectorClosedListener3;
                                                                qe1Var.e = closeable7;
                                                                qe1Var.f = ng1Var13;
                                                                qe1Var.i = 10;
                                                                obj11 = null;
                                                                if (ng1Var13.c(null, qe1Var) != objF) {
                                                                    ae1Var5 = ae1Var4;
                                                                    onAdInspectorClosedListener9 = onAdInspectorClosedListener8;
                                                                    onAdInspectorClosedListener12 = onAdInspectorClosedListener3;
                                                                    r32 = closeable7;
                                                                    ng1 ng1Var23 = ng1Var13;
                                                                    try {
                                                                        zL2 = if1Var2.l();
                                                                        ng1Var23.b(obj11);
                                                                        if (zL2) {
                                                                            defpackage.wx3 wx3Var8 = o21.f;
                                                                            zn.d(p20.a(rk1.b.plus(qe1Var.getContext()).minusKey(rs3.b).minusKey(i20.Ro).minusKey(b21.So)), (a20) null, (s20) null, new se1(null, onAdInspectorClosedListener9), 3, (Object) null);
                                                                            xs3.a("Ad inspector cannot be opened because the device is not in test mode. See https://developers.google.com/admob/android/test-ads#enable_test_devices for more information.", null, 6);
                                                                            j03 j03Var10 = j03.a;
                                                                            fu.a((Closeable) r32, (Throwable) null);
                                                                            return j03Var10;
                                                                        }
                                                                        if (!if1Var2.i.a0()) {
                                                                            defpackage.wx3 wx3Var9 = o21.f;
                                                                            zn.d(p20.a(rk1.b.plus(qe1Var.getContext()).minusKey(rs3.b).minusKey(i20.Ro).minusKey(b21.So)), (a20) null, (s20) null, new te1(null, onAdInspectorClosedListener9), 3, (Object) null);
                                                                            xs3.a("Ad inspector is disabled", null, 6);
                                                                            j03 j03Var11 = j03.a;
                                                                            fu.a((Closeable) r32, (Throwable) null);
                                                                            return j03Var11;
                                                                        }
                                                                        ng1Var14 = if1Var2.x;
                                                                        qe1Var.a = if1Var2;
                                                                        qe1Var.b = ae1Var5;
                                                                        qe1Var.c = onAdInspectorClosedListener9;
                                                                        qe1Var.d = onAdInspectorClosedListener12;
                                                                        qe1Var.e = r32;
                                                                        qe1Var.f = ng1Var14;
                                                                        qe1Var.i = 11;
                                                                        obj12 = null;
                                                                        if (ng1Var14.c(null, qe1Var) != objF) {
                                                                            if1Var8 = if1Var2;
                                                                            onAdInspectorClosedListener12 = onAdInspectorClosedListener12;
                                                                            r32 = r32;
                                                                            ng1Var15 = ng1Var14;
                                                                            try {
                                                                                if1Var8.C = ae1Var5;
                                                                                j03 j03Var12 = j03.a;
                                                                                ng1Var15.b(obj12);
                                                                                ng1Var16 = if1Var8.H;
                                                                                qe1Var.a = if1Var8;
                                                                                qe1Var.b = onAdInspectorClosedListener9;
                                                                                qe1Var.c = onAdInspectorClosedListener12;
                                                                                qe1Var.d = r32;
                                                                                qe1Var.e = ng1Var16;
                                                                                qe1Var.f = null;
                                                                                qe1Var.i = 12;
                                                                                obj13 = onAdInspectorClosedListener12;
                                                                                closeable8 = r32;
                                                                                if (ng1Var16.c(null, qe1Var) != objF) {
                                                                                    ng1Var17 = ng1Var16;
                                                                                    onAdInspectorClosedListener10 = onAdInspectorClosedListener9;
                                                                                    try {
                                                                                        eg1Var2 = (eg1) if1Var8.I.get();
                                                                                        if (eg1Var2 == null && (atomicBoolean2 = eg1Var2.n) != null && !atomicBoolean2.get()) {
                                                                                            defpackage.wx3 wx3Var10 = o21.f;
                                                                                            zn.d(p20.a(rk1.b.plus(qe1Var.getContext()).minusKey(rs3.b).minusKey(i20.Ro).minusKey(b21.So)), (a20) null, (s20) null, new ue1(null, onAdInspectorClosedListener10), 3, (Object) null);
                                                                                            xs3.a(str4, null, 6);
                                                                                            j03 j03Var13 = j03.a;
                                                                                            ng1Var17.b(null);
                                                                                            fu.a(closeable8, (Throwable) null);
                                                                                            return j03Var13;
                                                                                        }
                                                                                        iz3 iz3Var2 = if1Var8.p;
                                                                                        v14 v14Var2 = new v14(u14.d, 0, 0, 14);
                                                                                        qe1Var.a = if1Var8;
                                                                                        qe1Var.b = onAdInspectorClosedListener10;
                                                                                        qe1Var.c = obj13;
                                                                                        qe1Var.d = closeable8;
                                                                                        qe1Var.e = ng1Var17;
                                                                                        qe1Var.i = 13;
                                                                                        objA2 = iz3Var2.a(v14Var2, null, true, qe1Var);
                                                                                        if (objA2 != objF) {
                                                                                            r6 = obj13;
                                                                                            closeable9 = closeable8;
                                                                                            obj14 = objA2;
                                                                                            ng1Var18 = ng1Var17;
                                                                                            try {
                                                                                                ja4Var3 = (ja4) obj14;
                                                                                                if (!(ja4Var3 instanceof i01)) {
                                                                                                    defpackage.wx3 wx3Var11 = o21.f;
                                                                                                    zn.d(p20.a(rk1.b.plus(qe1Var.getContext()).minusKey(rs3.b).minusKey(i20.Ro).minusKey(b21.So)), (a20) null, (s20) null, new ve1(null, onAdInspectorClosedListener10), 3, (Object) null);
                                                                                                    xs3.a((i01) ja4Var3, false);
                                                                                                    j03 j03Var14 = j03.a;
                                                                                                    try {
                                                                                                        ng1Var18.b(null);
                                                                                                        fu.a(closeable9, (Throwable) null);
                                                                                                        return j03Var14;
                                                                                                    } catch (Throwable th8) {
                                                                                                        th = th8;
                                                                                                        r1 = closeable9;
                                                                                                        onAdInspectorClosedListener12 = r6;
                                                                                                        r3 = onAdInspectorClosedListener12;
                                                                                                        r2 = r1;
                                                                                                        try {
                                                                                                            r3.b(th);
                                                                                                            if (th instanceof la4) {
                                                                                                            }
                                                                                                        } finally {
                                                                                                        }
                                                                                                    }
                                                                                                } else {
                                                                                                    if (!(ja4Var3 instanceof q01)) {
                                                                                                        throw new ok1();
                                                                                                    }
                                                                                                    r31 r31Var4 = (r31) ((q01) ja4Var3).a();
                                                                                                    de4 de4Var2 = (de4) if1Var8.s.get();
                                                                                                    u04 u04VarC2 = r31Var4.c();
                                                                                                    qe1Var.a = if1Var8;
                                                                                                    qe1Var.b = onAdInspectorClosedListener10;
                                                                                                    qe1Var.c = r6;
                                                                                                    qe1Var.d = closeable9;
                                                                                                    qe1Var.e = ng1Var18;
                                                                                                    qe1Var.f = r31Var4;
                                                                                                    qe1Var.i = 14;
                                                                                                    if (de4Var2.a(u04VarC2, qe1Var) != objF) {
                                                                                                        onAdInspectorClosedListener11 = onAdInspectorClosedListener10;
                                                                                                        r31Var2 = r31Var4;
                                                                                                        ng1Var19 = ng1Var18;
                                                                                                        closeable10 = closeable9;
                                                                                                        ex0 ex0Var2 = if1Var8.i;
                                                                                                        ex0Var2.getClass();
                                                                                                        String str6 = (String) ex0Var2.a(str3, obj3, yr.o);
                                                                                                        qe1Var.a = if1Var8;
                                                                                                        qe1Var.b = onAdInspectorClosedListener11;
                                                                                                        qe1Var.c = r6;
                                                                                                        qe1Var.d = closeable10;
                                                                                                        qe1Var.e = ng1Var19;
                                                                                                        qe1Var.f = r31Var2;
                                                                                                        qe1Var.i = 15;
                                                                                                        objC2 = r31Var2.c(str6, qe1Var);
                                                                                                        if (objC2 != objF) {
                                                                                                            if1Var9 = if1Var8;
                                                                                                            ng1Var18 = ng1Var19;
                                                                                                            closeable11 = closeable10;
                                                                                                            obj15 = objC2;
                                                                                                            try {
                                                                                                                ja4Var4 = (ja4) obj15;
                                                                                                                if (ja4Var4 instanceof i01) {
                                                                                                                    eg1VarA2 = ((gg1) if1Var9.o).a(if1Var9, r31Var2, onAdInspectorClosedListener11);
                                                                                                                    qe1Var.a = if1Var9;
                                                                                                                    qe1Var.b = r6;
                                                                                                                    qe1Var.c = closeable11;
                                                                                                                    qe1Var.d = ng1Var18;
                                                                                                                    qe1Var.e = eg1VarA2;
                                                                                                                    qe1Var.f = null;
                                                                                                                    qe1Var.i = 16;
                                                                                                                    Object objG2 = eg1VarA2.g(qe1Var);
                                                                                                                    if (objG2 != objF) {
                                                                                                                        if1Var10 = if1Var9;
                                                                                                                        ng1Var21 = ng1Var18;
                                                                                                                        closeable12 = closeable11;
                                                                                                                        obj16 = objG2;
                                                                                                                        try {
                                                                                                                            if (((Boolean) obj16).booleanValue()) {
                                                                                                                                if1Var10.I = new WeakReference(eg1VarA2);
                                                                                                                            }
                                                                                                                            j03 j03Var15 = j03.a;
                                                                                                                            ng1Var21.b(null);
                                                                                                                            fu.a(closeable12, (Throwable) null);
                                                                                                                            return j03.a;
                                                                                                                        } catch (Throwable th9) {
                                                                                                                            th = th9;
                                                                                                                            ng1Var20 = ng1Var21;
                                                                                                                            obj = null;
                                                                                                                            ng1Var2 = ng1Var20;
                                                                                                                            ng1Var2.b(obj);
                                                                                                                            throw th;
                                                                                                                        }
                                                                                                                    }
                                                                                                                } else {
                                                                                                                    defpackage.wx3 wx3Var12 = o21.f;
                                                                                                                    zn.d(p20.a(rk1.b.plus(qe1Var.getContext()).minusKey(rs3.b).minusKey(i20.Ro).minusKey(b21.So)), (a20) null, (s20) null, new we1(null, onAdInspectorClosedListener11), 3, (Object) null);
                                                                                                                    xs3.a((i01) ja4Var4, false);
                                                                                                                    j03 j03Var16 = j03.a;
                                                                                                                    try {
                                                                                                                        ng1Var18.b(null);
                                                                                                                        fu.a(closeable11, (Throwable) null);
                                                                                                                        return j03Var16;
                                                                                                                    } catch (Throwable th10) {
                                                                                                                        th = th10;
                                                                                                                        r3 = r6;
                                                                                                                        r2 = closeable11;
                                                                                                                        r3.b(th);
                                                                                                                        if (th instanceof la4) {
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            } catch (Throwable th11) {
                                                                                                                th = th11;
                                                                                                                ng1Var20 = ng1Var18;
                                                                                                                obj = null;
                                                                                                                ng1Var2 = ng1Var20;
                                                                                                                ng1Var2.b(obj);
                                                                                                                throw th;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            } catch (Throwable th12) {
                                                                                                th = th12;
                                                                                                ng1Var20 = ng1Var18;
                                                                                                obj = null;
                                                                                                ng1Var2 = ng1Var20;
                                                                                                ng1Var2.b(obj);
                                                                                                throw th;
                                                                                            }
                                                                                        }
                                                                                    } catch (Throwable th13) {
                                                                                        th = th13;
                                                                                        ng1Var20 = ng1Var17;
                                                                                        obj = null;
                                                                                        ng1Var2 = ng1Var20;
                                                                                        ng1Var2.b(obj);
                                                                                        throw th;
                                                                                    }
                                                                                }
                                                                            } catch (Throwable th14) {
                                                                                ng1Var15.b(null);
                                                                                throw th14;
                                                                            }
                                                                        }
                                                                    } finally {
                                                                    }
                                                                }
                                                            } catch (Throwable th15) {
                                                                th = th15;
                                                                r2 = closeable7;
                                                                r3 = onAdInspectorClosedListener3;
                                                                r3.b(th);
                                                                if (th instanceof la4) {
                                                                }
                                                            }
                                                        } catch (Throwable th16) {
                                                            ng1Var3.b(null);
                                                            throw th16;
                                                        }
                                                    }
                                                } catch (Throwable th17) {
                                                    th = th17;
                                                    r2 = A2;
                                                    r3 = A2;
                                                    r3.b(th);
                                                    if (th instanceof la4) {
                                                    }
                                                }
                                            }
                                            return objF;
                                        case 1:
                                            ng1 ng1Var24 = (ng1) qe1Var.f;
                                            Closeable closeable13 = (Closeable) qe1Var.e;
                                            rr3 rr3Var4 = (rr3) qe1Var.d;
                                            OnAdInspectorClosedListener onAdInspectorClosedListener13 = (OnAdInspectorClosedListener) qe1Var.c;
                                            ae1Var2 = (ae1) qe1Var.b;
                                            if1Var3 = qe1Var.a;
                                            n32.b((Object) r32);
                                            A = rr3Var4;
                                            onAdInspectorClosedListener4 = onAdInspectorClosedListener13;
                                            obj2 = "https://admob-gmats.uc.r.appspot.com/";
                                            str = "gads:inspector:ui_url";
                                            str2 = "Ad inspector cannot be opened because it is already open.";
                                            obj5 = null;
                                            ng1Var4 = ng1Var24;
                                            r1 = closeable13;
                                            zK = if1Var3.k();
                                            ng1Var4.b(obj5);
                                            if (!zK) {
                                            }
                                            break;
                                        case 2:
                                            ng1Var5 = (ng1) qe1Var.f;
                                            Closeable closeable14 = (Closeable) qe1Var.e;
                                            rr3 rr3Var5 = (rr3) qe1Var.d;
                                            onAdInspectorClosedListener5 = (OnAdInspectorClosedListener) qe1Var.c;
                                            ae1Var3 = (ae1) qe1Var.b;
                                            if1Var4 = qe1Var.a;
                                            n32.b((Object) r32);
                                            A = rr3Var5;
                                            obj2 = "https://admob-gmats.uc.r.appspot.com/";
                                            str = "gads:inspector:ui_url";
                                            str2 = "Ad inspector cannot be opened because it is already open.";
                                            obj6 = null;
                                            closeable = closeable14;
                                            closeable2 = closeable;
                                            ng1 ng1Var222 = ng1Var5;
                                            zL = if1Var4.l();
                                            ng1Var222.b(obj6);
                                            if (zL) {
                                            }
                                            break;
                                        case 3:
                                            ng1Var6 = (ng1) qe1Var.f;
                                            Closeable closeable15 = (Closeable) qe1Var.e;
                                            rr3 rr3Var6 = (rr3) qe1Var.d;
                                            onAdInspectorClosedListener5 = (OnAdInspectorClosedListener) qe1Var.c;
                                            ae1 ae1Var6 = (ae1) qe1Var.b;
                                            if1 if1Var11 = qe1Var.a;
                                            n32.b((Object) r32);
                                            A = rr3Var6;
                                            obj2 = "https://admob-gmats.uc.r.appspot.com/";
                                            str = "gads:inspector:ui_url";
                                            str2 = "Ad inspector cannot be opened because it is already open.";
                                            ae1Var3 = ae1Var6;
                                            if1Var5 = if1Var11;
                                            obj7 = null;
                                            closeable2 = closeable15;
                                            ng1Var7 = ng1Var6;
                                            if1Var5.C = ae1Var3;
                                            j03 j03Var42 = j03.a;
                                            ng1Var7.b(obj7);
                                            ng1Var8 = if1Var5.H;
                                            qe1Var.a = if1Var5;
                                            qe1Var.b = onAdInspectorClosedListener5;
                                            qe1Var.c = A;
                                            qe1Var.d = closeable2;
                                            qe1Var.e = ng1Var8;
                                            qe1Var.f = null;
                                            qe1Var.i = 4;
                                            if (ng1Var8.c(null, qe1Var) != objF) {
                                            }
                                            return objF;
                                        case 4:
                                            ng1 ng1Var25 = (ng1) qe1Var.e;
                                            Closeable closeable16 = (Closeable) qe1Var.d;
                                            rr3 rr3Var7 = (rr3) qe1Var.c;
                                            OnAdInspectorClosedListener onAdInspectorClosedListener14 = (OnAdInspectorClosedListener) qe1Var.b;
                                            if1Var5 = qe1Var.a;
                                            n32.b((Object) r32);
                                            ng1Var = ng1Var25;
                                            onAdInspectorClosedListener6 = onAdInspectorClosedListener14;
                                            rr3Var2 = rr3Var7;
                                            closeable3 = closeable16;
                                            obj2 = "https://admob-gmats.uc.r.appspot.com/";
                                            str = "gads:inspector:ui_url";
                                            str2 = "Ad inspector cannot be opened because it is already open.";
                                            eg1Var = (eg1) if1Var5.I.get();
                                            if (eg1Var == null) {
                                                break;
                                            }
                                            iz3 iz3Var3 = if1Var5.p;
                                            v14 v14Var3 = new v14(u14.d, 0, 0, 14);
                                            qe1Var.a = if1Var5;
                                            qe1Var.b = onAdInspectorClosedListener6;
                                            qe1Var.c = rr3Var2;
                                            qe1Var.d = closeable3;
                                            qe1Var.e = ng1Var;
                                            qe1Var.i = 5;
                                            objA = iz3Var3.a(v14Var3, null, true, qe1Var);
                                            ng1Var9 = ng1Var;
                                            closeable4 = closeable3;
                                            obj8 = objA;
                                            if (objA == objF) {
                                            }
                                            return objF;
                                        case 5:
                                            ng1 ng1Var26 = (ng1) qe1Var.e;
                                            Closeable closeable17 = (Closeable) qe1Var.d;
                                            rr3Var2 = (rr3) qe1Var.c;
                                            onAdInspectorClosedListener6 = (OnAdInspectorClosedListener) qe1Var.b;
                                            if1 if1Var12 = qe1Var.a;
                                            n32.b((Object) r32);
                                            obj2 = "https://admob-gmats.uc.r.appspot.com/";
                                            str = "gads:inspector:ui_url";
                                            if1Var5 = if1Var12;
                                            ng1Var9 = ng1Var26;
                                            closeable4 = closeable17;
                                            obj8 = r32;
                                            ja4Var = (ja4) obj8;
                                            if (!(ja4Var instanceof i01)) {
                                            }
                                            break;
                                        case 6:
                                            r31Var = (r31) qe1Var.f;
                                            ng1 ng1Var27 = (ng1) qe1Var.e;
                                            Closeable closeable18 = (Closeable) qe1Var.d;
                                            rr3Var2 = (rr3) qe1Var.c;
                                            OnAdInspectorClosedListener onAdInspectorClosedListener15 = (OnAdInspectorClosedListener) qe1Var.b;
                                            if1Var5 = qe1Var.a;
                                            n32.b((Object) r32);
                                            obj2 = "https://admob-gmats.uc.r.appspot.com/";
                                            str = "gads:inspector:ui_url";
                                            onAdInspectorClosedListener7 = onAdInspectorClosedListener15;
                                            ng1Var10 = ng1Var27;
                                            closeable5 = closeable18;
                                            ex0 ex0Var3 = if1Var5.i;
                                            ex0Var3.getClass();
                                            String str52 = (String) ex0Var3.a(str, obj2, yr.o);
                                            qe1Var.a = if1Var5;
                                            qe1Var.b = onAdInspectorClosedListener7;
                                            qe1Var.c = rr3Var2;
                                            qe1Var.d = closeable5;
                                            qe1Var.e = ng1Var10;
                                            qe1Var.f = r31Var;
                                            qe1Var.i = 7;
                                            objC = r31Var.c(str52, qe1Var);
                                            if (objC != objF) {
                                            }
                                            return objF;
                                        case 7:
                                            r31Var = (r31) qe1Var.f;
                                            ng1 ng1Var28 = (ng1) qe1Var.e;
                                            Closeable closeable19 = (Closeable) qe1Var.d;
                                            rr3Var2 = (rr3) qe1Var.c;
                                            onAdInspectorClosedListener7 = (OnAdInspectorClosedListener) qe1Var.b;
                                            if1Var6 = qe1Var.a;
                                            n32.b((Object) r32);
                                            ng1Var11 = ng1Var28;
                                            closeable6 = closeable19;
                                            obj9 = r32;
                                            ja4Var2 = (ja4) obj9;
                                            if (!(ja4Var2 instanceof i01)) {
                                            }
                                            break;
                                        case 8:
                                            eg1VarA = (eg1) qe1Var.e;
                                            ng1Var12 = (ng1) qe1Var.d;
                                            Closeable closeable20 = (Closeable) qe1Var.c;
                                            rr3Var3 = (rr3) qe1Var.b;
                                            if1Var7 = qe1Var.a;
                                            try {
                                                n32.b((Object) r32);
                                                ng1Var12 = ng1Var12;
                                                r22 = closeable20;
                                                obj10 = r32;
                                                rr3Var3 = rr3Var3;
                                                if (((Boolean) obj10).booleanValue()) {
                                                }
                                                j03 j03Var82 = j03.a;
                                                ng1Var12.b(null);
                                                fu.a((Closeable) r22, (Throwable) null);
                                                return j03.a;
                                            } catch (Throwable th18) {
                                                th = th18;
                                                ng1Var = ng1Var12;
                                                rr3Var = rr3Var3;
                                                ng1Var.b(null);
                                                throw th;
                                            }
                                        case 9:
                                            ng1 ng1Var29 = (ng1) qe1Var.f;
                                            Closeable closeable21 = (Closeable) qe1Var.e;
                                            ?? r23 = (rr3) qe1Var.d;
                                            OnAdInspectorClosedListener onAdInspectorClosedListener16 = (OnAdInspectorClosedListener) qe1Var.c;
                                            ae1 ae1Var7 = (ae1) qe1Var.b;
                                            if1Var2 = qe1Var.a;
                                            n32.b((Object) r32);
                                            obj3 = "https://admob-gmats.uc.r.appspot.com/";
                                            str4 = "Ad inspector cannot be opened because it is already open.";
                                            closeable7 = closeable21;
                                            onAdInspectorClosedListener3 = r23;
                                            onAdInspectorClosedListener8 = onAdInspectorClosedListener16;
                                            ae1Var4 = ae1Var7;
                                            ng1Var3 = ng1Var29;
                                            str3 = "gads:inspector:ui_url";
                                            obj4 = null;
                                            zK2 = if1Var2.k();
                                            ng1Var3.b(obj4);
                                            if (!zK2) {
                                            }
                                            break;
                                        case 10:
                                            ng1Var13 = (ng1) qe1Var.f;
                                            Closeable closeable22 = (Closeable) qe1Var.e;
                                            ?? r24 = (rr3) qe1Var.d;
                                            onAdInspectorClosedListener9 = (OnAdInspectorClosedListener) qe1Var.c;
                                            ae1Var5 = (ae1) qe1Var.b;
                                            if1 if1Var13 = qe1Var.a;
                                            n32.b((Object) r32);
                                            obj3 = "https://admob-gmats.uc.r.appspot.com/";
                                            str4 = "Ad inspector cannot be opened because it is already open.";
                                            str3 = "gads:inspector:ui_url";
                                            obj11 = null;
                                            if1Var2 = if1Var13;
                                            r32 = closeable22;
                                            onAdInspectorClosedListener12 = r24;
                                            ng1 ng1Var232 = ng1Var13;
                                            zL2 = if1Var2.l();
                                            ng1Var232.b(obj11);
                                            if (zL2) {
                                            }
                                            break;
                                        case 11:
                                            ng1Var14 = (ng1) qe1Var.f;
                                            Closeable closeable23 = (Closeable) qe1Var.e;
                                            ?? r25 = (rr3) qe1Var.d;
                                            onAdInspectorClosedListener9 = (OnAdInspectorClosedListener) qe1Var.c;
                                            ae1 ae1Var8 = (ae1) qe1Var.b;
                                            if1 if1Var14 = qe1Var.a;
                                            n32.b((Object) r32);
                                            obj3 = "https://admob-gmats.uc.r.appspot.com/";
                                            str4 = "Ad inspector cannot be opened because it is already open.";
                                            r32 = closeable23;
                                            str3 = "gads:inspector:ui_url";
                                            ae1Var5 = ae1Var8;
                                            if1Var8 = if1Var14;
                                            obj12 = null;
                                            onAdInspectorClosedListener12 = r25;
                                            ng1Var15 = ng1Var14;
                                            if1Var8.C = ae1Var5;
                                            j03 j03Var122 = j03.a;
                                            ng1Var15.b(obj12);
                                            ng1Var16 = if1Var8.H;
                                            qe1Var.a = if1Var8;
                                            qe1Var.b = onAdInspectorClosedListener9;
                                            qe1Var.c = onAdInspectorClosedListener12;
                                            qe1Var.d = r32;
                                            qe1Var.e = ng1Var16;
                                            qe1Var.f = null;
                                            qe1Var.i = 12;
                                            obj13 = onAdInspectorClosedListener12;
                                            closeable8 = r32;
                                            if (ng1Var16.c(null, qe1Var) != objF) {
                                            }
                                            return objF;
                                        case 12:
                                            ng1Var16 = (ng1) qe1Var.e;
                                            Closeable closeable24 = (Closeable) qe1Var.d;
                                            Object obj17 = (rr3) qe1Var.c;
                                            onAdInspectorClosedListener9 = (OnAdInspectorClosedListener) qe1Var.b;
                                            if1Var8 = qe1Var.a;
                                            n32.b((Object) r32);
                                            obj3 = "https://admob-gmats.uc.r.appspot.com/";
                                            str4 = "Ad inspector cannot be opened because it is already open.";
                                            closeable8 = closeable24;
                                            str3 = "gads:inspector:ui_url";
                                            obj13 = obj17;
                                            ng1Var17 = ng1Var16;
                                            onAdInspectorClosedListener10 = onAdInspectorClosedListener9;
                                            eg1Var2 = (eg1) if1Var8.I.get();
                                            if (eg1Var2 == null) {
                                                break;
                                            }
                                            iz3 iz3Var22 = if1Var8.p;
                                            v14 v14Var22 = new v14(u14.d, 0, 0, 14);
                                            qe1Var.a = if1Var8;
                                            qe1Var.b = onAdInspectorClosedListener10;
                                            qe1Var.c = obj13;
                                            qe1Var.d = closeable8;
                                            qe1Var.e = ng1Var17;
                                            qe1Var.i = 13;
                                            objA2 = iz3Var22.a(v14Var22, null, true, qe1Var);
                                            if (objA2 != objF) {
                                            }
                                            return objF;
                                        case 13:
                                            ng1 ng1Var30 = (ng1) qe1Var.e;
                                            Closeable closeable25 = (Closeable) qe1Var.d;
                                            r6 = (rr3) qe1Var.c;
                                            onAdInspectorClosedListener10 = (OnAdInspectorClosedListener) qe1Var.b;
                                            if1 if1Var15 = qe1Var.a;
                                            n32.b((Object) r32);
                                            str3 = "gads:inspector:ui_url";
                                            if1Var8 = if1Var15;
                                            obj3 = "https://admob-gmats.uc.r.appspot.com/";
                                            ng1Var18 = ng1Var30;
                                            closeable9 = closeable25;
                                            obj14 = r32;
                                            ja4Var3 = (ja4) obj14;
                                            if (!(ja4Var3 instanceof i01)) {
                                            }
                                            break;
                                        case 14:
                                            r31Var2 = (r31) qe1Var.f;
                                            ng1 ng1Var31 = (ng1) qe1Var.e;
                                            Closeable closeable26 = (Closeable) qe1Var.d;
                                            r6 = (rr3) qe1Var.c;
                                            OnAdInspectorClosedListener onAdInspectorClosedListener17 = (OnAdInspectorClosedListener) qe1Var.b;
                                            if1Var8 = qe1Var.a;
                                            n32.b((Object) r32);
                                            obj3 = "https://admob-gmats.uc.r.appspot.com/";
                                            onAdInspectorClosedListener11 = onAdInspectorClosedListener17;
                                            str3 = "gads:inspector:ui_url";
                                            ng1Var19 = ng1Var31;
                                            closeable10 = closeable26;
                                            ex0 ex0Var22 = if1Var8.i;
                                            ex0Var22.getClass();
                                            String str62 = (String) ex0Var22.a(str3, obj3, yr.o);
                                            qe1Var.a = if1Var8;
                                            qe1Var.b = onAdInspectorClosedListener11;
                                            qe1Var.c = r6;
                                            qe1Var.d = closeable10;
                                            qe1Var.e = ng1Var19;
                                            qe1Var.f = r31Var2;
                                            qe1Var.i = 15;
                                            objC2 = r31Var2.c(str62, qe1Var);
                                            if (objC2 != objF) {
                                            }
                                            return objF;
                                        case 15:
                                            r31Var2 = (r31) qe1Var.f;
                                            ng1 ng1Var32 = (ng1) qe1Var.e;
                                            Closeable closeable27 = (Closeable) qe1Var.d;
                                            r6 = (rr3) qe1Var.c;
                                            onAdInspectorClosedListener11 = (OnAdInspectorClosedListener) qe1Var.b;
                                            if1Var9 = qe1Var.a;
                                            n32.b((Object) r32);
                                            ng1Var18 = ng1Var32;
                                            closeable11 = closeable27;
                                            obj15 = r32;
                                            ja4Var4 = (ja4) obj15;
                                            if (ja4Var4 instanceof i01) {
                                            }
                                            break;
                                        case 16:
                                            eg1VarA2 = (eg1) qe1Var.e;
                                            r1 = (ng1) qe1Var.d;
                                            Closeable closeable28 = (Closeable) qe1Var.c;
                                            if1Var10 = qe1Var.a;
                                            try {
                                                n32.b((Object) r32);
                                                ng1Var21 = r1;
                                                closeable12 = closeable28;
                                                obj16 = r32;
                                                if (((Boolean) obj16).booleanValue()) {
                                                }
                                                j03 j03Var152 = j03.a;
                                                ng1Var21.b(null);
                                                fu.a(closeable12, (Throwable) null);
                                                return j03.a;
                                            } catch (Throwable th19) {
                                                th = th19;
                                                obj = null;
                                                ng1Var2 = r1;
                                                ng1Var2.b(obj);
                                                throw th;
                                            }
                                        default:
                                            t72.a("call to 'resume' before 'invoke' with coroutine");
                                            return null;
                                    }
                                } catch (Throwable th20) {
                                    th = th20;
                                }
                            } catch (Throwable th21) {
                                th = th21;
                            }
                        } catch (Throwable th22) {
                            th = th22;
                            r3 = objF;
                            r2 = onAdInspectorClosedListener12;
                        }
                    } catch (Throwable th23) {
                        th = th23;
                        A = r62;
                        onAdInspectorClosedListener2 = onAdInspectorClosedListener12;
                    }
                } catch (Throwable th24) {
                    th = th24;
                    r1 = r32;
                    r3 = onAdInspectorClosedListener12;
                    r2 = r1;
                    r3.b(th);
                    if (th instanceof la4) {
                        throw th;
                    }
                    if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                        r3.a(th);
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
            } catch (Throwable th25) {
                th = th25;
            }
        } catch (Throwable th26) {
            th = th26;
            rr3Var = r62;
            ng1Var = r1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00c4 A[Catch: all -> 0x00ca, TRY_LEAVE, TryCatch #2 {all -> 0x00ca, blocks: (B:46:0x00be, B:48:0x00c4, B:53:0x00cc, B:56:0x00d2, B:58:0x00d7, B:60:0x00db, B:61:0x00df, B:63:0x00e5, B:65:0x00e9, B:66:0x00ed, B:70:0x0114, B:67:0x00f8, B:69:0x00fe), top: B:83:0x00be }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00cc A[Catch: all -> 0x00ca, TRY_ENTER, TryCatch #2 {all -> 0x00ca, blocks: (B:46:0x00be, B:48:0x00c4, B:53:0x00cc, B:56:0x00d2, B:58:0x00d7, B:60:0x00db, B:61:0x00df, B:63:0x00e5, B:65:0x00e9, B:66:0x00ed, B:70:0x0114, B:67:0x00f8, B:69:0x00fe), top: B:83:0x00be }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00f8 A[Catch: all -> 0x00ca, TryCatch #2 {all -> 0x00ca, blocks: (B:46:0x00be, B:48:0x00c4, B:53:0x00cc, B:56:0x00d2, B:58:0x00d7, B:60:0x00db, B:61:0x00df, B:63:0x00e5, B:65:0x00e9, B:66:0x00ed, B:70:0x0114, B:67:0x00f8, B:69:0x00fe), top: B:83:0x00be }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object b(if1 if1Var, boolean z, r10 r10Var) throws Throwable {
        df1 df1Var;
        ng1 ng1Var;
        if1 if1Var2;
        boolean z2;
        ng1 ng1Var2;
        og1 og1Var;
        ng1 ng1Var3;
        if (r10Var instanceof df1) {
            df1Var = (df1) r10Var;
            int i = df1Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                df1Var.f = i - Integer.MIN_VALUE;
            } else {
                df1Var = new df1(if1Var, r10Var);
            }
        }
        df1 df1Var2 = df1Var;
        Object obj = df1Var2.d;
        Object objF = xz0.f();
        int i2 = df1Var2.f;
        try {
            if (i2 == 0) {
                n32.b(obj);
                if (!if1Var.i.a0()) {
                    return j03.a;
                }
                ng1Var = if1Var.x;
                df1Var2.a = if1Var;
                df1Var2.b = ng1Var;
                df1Var2.c = z;
                df1Var2.f = 1;
                if (ng1Var.c(null, df1Var2) != objF) {
                    if1Var2 = if1Var;
                    z2 = z;
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z2 = df1Var2.c;
                ng1Var3 = df1Var2.b;
                if1Var2 = df1Var2.a;
                try {
                    n32.b(obj);
                    og1Var = null;
                    try {
                        if (!if1Var2.k()) {
                            j03 j03Var = j03.a;
                            ng1Var3.b(og1Var);
                            return j03Var;
                        }
                        if (!if1Var2.z && z2) {
                            if1Var2.i();
                        }
                        if (z2) {
                            og1 og1Var2 = if1Var2.y;
                            if (og1Var2 == null) {
                                vz0.l("storedInspectorSettings");
                                og1Var2 = og1Var;
                            }
                            if (!og1Var2.A()) {
                                og1 og1Var3 = if1Var2.y;
                                if (og1Var3 == null) {
                                    vz0.l("storedInspectorSettings");
                                    og1Var3 = og1Var;
                                }
                                vd1 vd1VarY = og1Var3.y();
                                vd1VarY.getClass();
                                if1Var2.a(vd1VarY);
                            }
                        } else if (!if1Var2.l()) {
                            ((ed3) if1Var2.f.get()).a();
                            ((ix0) if1Var2.g.get()).a();
                        }
                        j03 j03Var2 = j03.a;
                        ng1Var3.b(og1Var);
                        return j03Var2;
                    } catch (Throwable th) {
                        th = th;
                        ng1Var3.b(og1Var);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    og1Var = null;
                    ng1Var3.b(og1Var);
                    throw th;
                }
            }
            z2 = df1Var2.c;
            ng1 ng1Var4 = df1Var2.b;
            if1 if1Var3 = df1Var2.a;
            n32.b(obj);
            ng1Var = ng1Var4;
            if1Var2 = if1Var3;
            og1 og1Var4 = if1Var2.y;
            if (og1Var4 == null) {
                try {
                    vz0.l("storedInspectorSettings");
                    og1Var4 = null;
                } catch (Throwable th3) {
                    th = th3;
                    ng1Var3 = ng1Var;
                    og1Var = null;
                    ng1Var3.b(og1Var);
                    throw th;
                }
            }
            if (og1Var4.B() == z2) {
                j03 j03Var3 = j03.a;
                ng1Var.b(null);
                return j03Var3;
            }
            Boolean boolA = fn.a(z2);
            df1Var2.a = if1Var2;
            df1Var2.b = ng1Var;
            df1Var2.c = z2;
            df1Var2.f = 2;
            ng1Var2 = ng1Var;
            og1Var = null;
            try {
                if (a(if1Var2, boolA, null, null, null, null, null, null, null, null, df1Var2, 510) != objF) {
                    ng1Var3 = ng1Var2;
                    if (!if1Var2.k()) {
                    }
                }
                return objF;
            } catch (Throwable th4) {
                th = th4;
                ng1Var3 = ng1Var2;
                ng1Var3.b(og1Var);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            ng1Var2 = ng1Var;
            og1Var = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object c(if1 if1Var, r10 r10Var) {
        ke1 ke1Var;
        ng1 ng1Var;
        if (r10Var instanceof ke1) {
            ke1Var = (ke1) r10Var;
            int i = ke1Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ke1Var.e = i - Integer.MIN_VALUE;
            } else {
                ke1Var = new ke1(if1Var, r10Var);
            }
        }
        Object obj = ke1Var.c;
        Object objF = xz0.f();
        int i2 = ke1Var.e;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = if1Var.x;
            ke1Var.a = if1Var;
            ke1Var.b = ng1Var;
            ke1Var.e = 1;
            if (ng1Var.c(null, ke1Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = ke1Var.b;
            if1 if1Var2 = ke1Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            if1Var = if1Var2;
        }
        try {
            return fn.a(if1Var.k());
        } finally {
            ng1Var.b(null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x006b, code lost:
    
        if (r7.f(r0) == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object d(if1 if1Var, r10 r10Var) throws Throwable {
        ne1 ne1Var;
        ng1 ng1Var;
        ng1 ng1Var2;
        if (r10Var instanceof ne1) {
            ne1Var = (ne1) r10Var;
            int i = ne1Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ne1Var.e = i - Integer.MIN_VALUE;
            } else {
                ne1Var = new ne1(if1Var, r10Var);
            }
        }
        Object obj = ne1Var.c;
        Object objF = xz0.f();
        int i2 = ne1Var.e;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = if1Var.H;
                ne1Var.a = if1Var;
                ne1Var.b = ng1Var;
                ne1Var.e = 1;
                if (ng1Var.c(null, ne1Var) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1Var2 = (ng1) ne1Var.a;
                try {
                    n32.b(obj);
                    j03 j03Var = j03.a;
                    ng1Var2.b(null);
                    return j03Var;
                } catch (Throwable th) {
                    ng1Var = ng1Var2;
                    th = th;
                    ng1Var.b(null);
                    throw th;
                }
            }
            ng1 ng1Var3 = ne1Var.b;
            if1 if1Var2 = (if1) ne1Var.a;
            n32.b(obj);
            ng1Var = ng1Var3;
            if1Var = if1Var2;
            eg1 eg1Var = (eg1) if1Var.I.get();
            if (eg1Var != null) {
                ne1Var.a = ng1Var;
                ne1Var.b = null;
                ne1Var.e = 2;
            }
            ng1Var2 = ng1Var;
            j03 j03Var2 = j03.a;
            ng1Var2.b(null);
            return j03Var2;
        } catch (Throwable th2) {
            th = th2;
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object e(if1 if1Var, r10 r10Var) {
        xe1 xe1Var;
        if (r10Var instanceof xe1) {
            xe1Var = (xe1) r10Var;
            int i = xe1Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                xe1Var.d = i - Integer.MIN_VALUE;
            } else {
                xe1Var = new xe1(if1Var, r10Var);
            }
        }
        Object obj = xe1Var.b;
        Object objF = xz0.f();
        int i2 = xe1Var.d;
        if (i2 == 0) {
            n32.b(obj);
            xe1Var.a = if1Var;
            xe1Var.d = 1;
            if (if1Var.A(xe1Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            if1Var = xe1Var.a;
            n32.b(obj);
        }
        o20 o20Var = if1Var.d;
        ye1 ye1Var = new ye1(if1Var, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(ye1Var, null), 2, (Object) null);
        return new q01(j03.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0074 A[Catch: all -> 0x007d, TRY_LEAVE, TryCatch #0 {all -> 0x007d, blocks: (B:27:0x0070, B:29:0x0074), top: B:56:0x0070 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009b A[Catch: all -> 0x009f, TryCatch #1 {all -> 0x009f, blocks: (B:42:0x0095, B:44:0x009b, B:47:0x00a1), top: B:58:0x0095 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A(r10 r10Var) {
        me1 me1Var;
        if1 if1Var;
        ng1 ng1Var;
        ng1 ng1Var2;
        if1 if1Var2;
        if (r10Var instanceof me1) {
            me1Var = (me1) r10Var;
            int i = me1Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                me1Var.e = i - Integer.MIN_VALUE;
            } else {
                me1Var = new me1(this, r10Var);
            }
        }
        Object obj = me1Var.c;
        Object objF = xz0.f();
        int i2 = me1Var.e;
        boolean z = true;
        if (i2 == 0) {
            n32.b(obj);
            me1Var.a = this;
            me1Var.e = 1;
            if (z(me1Var) != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1Var2 = me1Var.b;
                if1Var2 = me1Var.a;
                n32.b(obj);
                try {
                    if (if1Var2.l()) {
                        if1Var2.i();
                    }
                    return j03.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            ng1Var = me1Var.b;
            if1Var = me1Var.a;
            n32.b(obj);
            try {
                if (!if1Var.z) {
                    if (!if1Var.k()) {
                        z = false;
                    }
                }
                if (!z) {
                    ng1Var2 = if1Var.x;
                    me1Var.a = if1Var;
                    me1Var.b = ng1Var2;
                    me1Var.e = 3;
                    if (ng1Var2.c(null, me1Var) != objF) {
                        if1Var2 = if1Var;
                        if (if1Var2.l()) {
                        }
                        return j03.a;
                    }
                    return objF;
                }
                return j03.a;
            } finally {
                ng1Var.b(null);
            }
        }
        this = me1Var.a;
        n32.b(obj);
        if (this.i.a0()) {
            ng1 ng1Var3 = this.x;
            me1Var.a = this;
            me1Var.b = ng1Var3;
            me1Var.e = 2;
            if (ng1Var3.c(null, me1Var) != objF) {
                if1Var = this;
                ng1Var = ng1Var3;
                if (!if1Var.z) {
                }
                if (!z) {
                }
            }
            return objF;
        }
        return j03.a;
    }

    public final String g() {
        if (!l()) {
            return "{}";
        }
        og1 og1Var = this.y;
        og1 og1Var2 = null;
        if (og1Var == null) {
            vz0.l("storedInspectorSettings");
            og1Var = null;
        }
        if (og1Var.D() > 0) {
            og1 og1Var3 = this.y;
            if (og1Var3 == null) {
                vz0.l("storedInspectorSettings");
                og1Var3 = null;
            }
            long jD = og1Var3.D();
            this.j.getClass();
            if (jD < System.currentTimeMillis() / 1000) {
                zn.d(this.d, (a20) null, (s20) null, new fe1(this, null), 3, (Object) null);
                return "{}";
            }
        }
        og1 og1Var4 = this.y;
        if (og1Var4 == null) {
            vz0.l("storedInspectorSettings");
        } else {
            og1Var2 = og1Var4;
        }
        String strC = og1Var2.C();
        strC.getClass();
        return strC;
    }

    public final void i() {
        if (this.z) {
            return;
        }
        ((ed3) this.f.get()).i = this;
        ix0 ix0Var = (ix0) this.g.get();
        ix0Var.getClass();
        ix0Var.m = this;
        this.z = true;
        og1 og1Var = this.y;
        if (og1Var == null) {
            vz0.l("storedInspectorSettings");
            og1Var = null;
        }
        vd1 vd1VarY = og1Var.y();
        vd1VarY.getClass();
        a(vd1VarY);
        ja4 ja4VarA = this.m.a();
        if (ja4VarA instanceof q01) {
            this.B = (JsonObject) ((q01) ja4VarA).b;
        }
        f01.a("Ad inspector enabled. Ad inspector can increase memory usage on test devices.", null, null, 6);
    }

    public final boolean k() {
        boolean zBooleanValue;
        PackageManager packageManager;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        rr3 rr3VarA;
        tu2 tu2VarA;
        ex0 ex0Var = this.i;
        ex0Var.getClass();
        if (((Boolean) ex0Var.a("gads:inspector:disable_ad_inspector_from_manifest_enabled", Boolean.TRUE, yr.b)).booleanValue()) {
            Boolean bool = this.M;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                try {
                    packageManager = this.c.getPackageManager();
                } catch (PackageManager.NameNotFoundException unused) {
                }
                zBooleanValue = (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(this.c.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null) ? false : bundle.getBoolean("com.google.android.libraries.ads.mobile.sdk.flag.DISABLE_AD_INSPECTOR", false);
                this.M = Boolean.valueOf(zBooleanValue);
            }
        } else {
            zBooleanValue = false;
        }
        og1 og1Var = this.y;
        if (og1Var == null) {
            vz0.l("storedInspectorSettings");
            og1Var = null;
        }
        boolean z = og1Var.z();
        boolean z2 = zBooleanValue && !z;
        if (zBooleanValue) {
            if (z) {
                if (this.L.compareAndSet(false, true)) {
                    g83 g83Var = this.q;
                    s11 s11Var = s11.CUI_NAME_AD_INSPECTOR_GLOBAL_ALLOWLIST_OVERRIDE;
                    List listL = tv.l();
                    ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
                    if (hs3.b().a == null) {
                        tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                        try {
                            j03 j03Var = j03.a;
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
                        rr3VarA = hs3.a(s11Var, tv.l(), true);
                        try {
                            j03 j03Var2 = j03.a;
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
                }
            } else if (this.K.compareAndSet(false, true)) {
                g83 g83Var2 = this.q;
                s11 s11Var2 = s11.CUI_NAME_AD_INSPECTOR_DISABLED;
                List listL2 = tv.l();
                ks3 ks3Var2 = new ks3(new n03(), new tn1(), new m33(), new zb());
                if (hs3.b().a == null) {
                    tu2VarA = g83.a(g83Var2, s11Var2, listL2, ks3Var2);
                    try {
                        j03 j03Var3 = j03.a;
                        fu.a(tu2VarA, (Throwable) null);
                    } catch (Throwable th3) {
                        try {
                            tu2VarA.b(th3);
                            if (th3 instanceof la4) {
                                throw th3;
                            }
                            if (!(th3 instanceof dw2) && !(th3 instanceof CancellationException)) {
                                tu2VarA.a(th3);
                            }
                            if (th3 instanceof dw2) {
                                throw new i21((dw2) th3);
                            }
                            if (th3 instanceof CancellationException) {
                                throw new wz0(th3);
                            }
                            if (th3 instanceof w01) {
                                throw th3;
                            }
                            throw new b01(th3);
                        } finally {
                            try {
                                throw th;
                            } finally {
                            }
                        }
                    }
                } else {
                    rr3VarA = hs3.a(s11Var2, tv.l(), true);
                    try {
                        j03 j03Var4 = j03.a;
                        fu.a(rr3VarA, (Throwable) null);
                    } catch (Throwable th4) {
                        try {
                            rr3VarA.b(th4);
                            if (th4 instanceof la4) {
                                throw th4;
                            }
                            if (!(th4 instanceof dw2) && !(th4 instanceof CancellationException)) {
                                rr3VarA.a(th4);
                            }
                            if (th4 instanceof dw2) {
                                throw new i21((dw2) th4);
                            }
                            if (th4 instanceof CancellationException) {
                                throw new wz0(th4);
                            }
                            if (th4 instanceof w01) {
                                throw th4;
                            }
                            throw new b01(th4);
                        } finally {
                            try {
                                throw th;
                            } finally {
                            }
                        }
                    }
                }
            }
        }
        if (z2 && this.J.compareAndSet(false, true)) {
            f01.a("Ad inspector is disabled in the AndroidManifest.xml.", null, null, 6);
        }
        return z2;
    }

    public final boolean l() {
        if (k()) {
            return false;
        }
        og1 og1Var = this.y;
        og1 og1Var2 = null;
        if (og1Var == null) {
            vz0.l("storedInspectorSettings");
            og1Var = null;
        }
        if (og1Var.B()) {
            return true;
        }
        og1 og1Var3 = this.y;
        if (og1Var3 == null) {
            vz0.l("storedInspectorSettings");
        } else {
            og1Var2 = og1Var3;
        }
        if (og1Var2.A()) {
            ex0 ex0Var = this.i;
            ex0Var.getClass();
            if (((Boolean) ex0Var.a("gads:inspector:linked_device_enable_inspector", Boolean.TRUE, yr.b)).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // ads_mobile_sdk.nc1
    public final Object u(r10 r10Var) {
        return e(this, r10Var);
    }

    public final Object v(r10 r10Var) {
        return a(this, r10Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object w(r10 r10Var) {
        ge1 ge1Var;
        if (r10Var instanceof ge1) {
            ge1Var = (ge1) r10Var;
            int i = ge1Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ge1Var.c = i - Integer.MIN_VALUE;
            } else {
                ge1Var = new ge1(this, r10Var);
            }
        }
        Object objG = ge1Var.a;
        Object objF = xz0.f();
        int i2 = ge1Var.c;
        if (i2 == 0) {
            n32.b(objG);
            ge1Var.c = 1;
            objG = g();
            if (objG == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(objG);
        }
        String str = (String) objG;
        return vz0.a(str, "{}") ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0099 A[Catch: all -> 0x005d, TRY_ENTER, TryCatch #1 {all -> 0x005d, blocks: (B:21:0x0059, B:33:0x0091, B:36:0x0099, B:37:0x009d, B:39:0x00a5, B:40:0x00a9, B:30:0x0084), top: B:56:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a5 A[Catch: all -> 0x005d, TryCatch #1 {all -> 0x005d, blocks: (B:21:0x0059, B:33:0x0091, B:36:0x0099, B:37:0x009d, B:39:0x00a5, B:40:0x00a9, B:30:0x0084), top: B:56:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object x(r10 r10Var) throws Throwable {
        he1 he1Var;
        ng1 ng1Var;
        ng1 ng1Var2;
        og1 og1Var;
        og1 og1Var2;
        Object objA;
        String str;
        boolean z;
        boolean z2;
        int i;
        if1 if1Var = this;
        if (r10Var instanceof he1) {
            he1Var = (he1) r10Var;
            int i2 = he1Var.h;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                he1Var.h = i2 - Integer.MIN_VALUE;
            } else {
                he1Var = new he1(if1Var, r10Var);
            }
        }
        Object objW = he1Var.f;
        Object objF = xz0.f();
        ?? r4 = he1Var.h;
        try {
            if (r4 == 0) {
                n32.b(objW);
                ng1 ng1Var3 = if1Var.x;
                he1Var.a = if1Var;
                he1Var.b = ng1Var3;
                he1Var.h = 1;
                if (ng1Var3.c(null, he1Var) != objF) {
                    ng1Var2 = ng1Var3;
                }
                return objF;
            }
            if (r4 != 1) {
                if (r4 != 2) {
                    if (r4 != 3) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    boolean z3 = he1Var.e;
                    boolean z4 = he1Var.d;
                    i = he1Var.c;
                    String str2 = (String) he1Var.b;
                    ng1Var = (ng1) he1Var.a;
                    try {
                        n32.b(objW);
                        z = z3;
                        z2 = z4;
                        str = str2;
                        vg1 vg1Var = new vg1(str, z, z2, i == 0, ((Boolean) objW).booleanValue());
                        ng1Var.b(null);
                        return vg1Var;
                    } catch (Throwable th) {
                        th = th;
                        ng1Var.b(null);
                        throw th;
                    }
                }
                ng1 ng1Var4 = (ng1) he1Var.b;
                if1Var = (if1) he1Var.a;
                n32.b(objW);
                r4 = ng1Var4;
                String str3 = (String) objW;
                og1Var = if1Var.y;
                if (og1Var == null) {
                    vz0.l("storedInspectorSettings");
                    og1Var = null;
                }
                boolean zB = og1Var.B();
                og1Var2 = if1Var.y;
                if (og1Var2 == null) {
                    vz0.l("storedInspectorSettings");
                    og1Var2 = null;
                }
                boolean zA = og1Var2.A();
                int i3 = !if1Var.A.isEmpty() ? 1 : 0;
                he1Var.a = r4;
                he1Var.b = str3;
                he1Var.c = i3;
                he1Var.d = zA;
                he1Var.e = zB;
                he1Var.h = 3;
                objA = if1Var.a(0, (r10) he1Var);
                if (objA != objF) {
                    str = str3;
                    ng1Var = r4;
                    z = zB;
                    z2 = zA;
                    i = i3;
                    objW = objA;
                    vg1 vg1Var2 = new vg1(str, z, z2, i == 0, ((Boolean) objW).booleanValue());
                    ng1Var.b(null);
                    return vg1Var2;
                }
                return objF;
            }
            ng1 ng1Var5 = (ng1) he1Var.b;
            if1 if1Var2 = (if1) he1Var.a;
            n32.b(objW);
            ng1Var2 = ng1Var5;
            if1Var = if1Var2;
            he1Var.a = if1Var;
            he1Var.b = ng1Var2;
            he1Var.h = 2;
            objW = if1Var.w(he1Var);
            r4 = ng1Var2;
            if (objW != objF) {
                String str32 = (String) objW;
                og1Var = if1Var.y;
                if (og1Var == null) {
                }
                boolean zB2 = og1Var.B();
                og1Var2 = if1Var.y;
                if (og1Var2 == null) {
                }
                boolean zA2 = og1Var2.A();
                int i32 = !if1Var.A.isEmpty() ? 1 : 0;
                he1Var.a = r4;
                he1Var.b = str32;
                he1Var.c = i32;
                he1Var.d = zA2;
                he1Var.e = zB2;
                he1Var.h = 3;
                objA = if1Var.a(0, (r10) he1Var);
                if (objA != objF) {
                }
            }
            return objF;
        } catch (Throwable th2) {
            th = th2;
            ng1Var = r4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:174:0x023f, code lost:
    
        r1 = r2;
        r2 = r4;
        r4 = r8;
        r8 = r9;
        r9 = r10;
        r10 = r11;
        r11 = r12;
        r12 = r13;
        r13 = r14;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0480 A[Catch: all -> 0x007a, TryCatch #8 {all -> 0x007a, blocks: (B:13:0x0064, B:123:0x04a1, B:124:0x04a6, B:125:0x04aa, B:127:0x04b3, B:130:0x04ba, B:134:0x04c8, B:141:0x04f3, B:142:0x04f8, B:144:0x052a, B:149:0x0537, B:136:0x04d2, B:138:0x04e5, B:139:0x04ed, B:118:0x046d, B:120:0x0480, B:121:0x0488, B:21:0x00ae, B:25:0x00e9, B:90:0x038b, B:80:0x0333, B:82:0x033b, B:83:0x033f, B:85:0x034b, B:86:0x034f), top: B:171:0x002b, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x04a1 A[Catch: all -> 0x007a, TryCatch #8 {all -> 0x007a, blocks: (B:13:0x0064, B:123:0x04a1, B:124:0x04a6, B:125:0x04aa, B:127:0x04b3, B:130:0x04ba, B:134:0x04c8, B:141:0x04f3, B:142:0x04f8, B:144:0x052a, B:149:0x0537, B:136:0x04d2, B:138:0x04e5, B:139:0x04ed, B:118:0x046d, B:120:0x0480, B:121:0x0488, B:21:0x00ae, B:25:0x00e9, B:90:0x038b, B:80:0x0333, B:82:0x033b, B:83:0x033f, B:85:0x034b, B:86:0x034f), top: B:171:0x002b, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x04b3 A[Catch: all -> 0x007a, Exception -> 0x04b8, TryCatch #6 {Exception -> 0x04b8, blocks: (B:125:0x04aa, B:127:0x04b3, B:130:0x04ba, B:134:0x04c8), top: B:167:0x04aa, outer: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x04f3 A[Catch: all -> 0x007a, TryCatch #8 {all -> 0x007a, blocks: (B:13:0x0064, B:123:0x04a1, B:124:0x04a6, B:125:0x04aa, B:127:0x04b3, B:130:0x04ba, B:134:0x04c8, B:141:0x04f3, B:142:0x04f8, B:144:0x052a, B:149:0x0537, B:136:0x04d2, B:138:0x04e5, B:139:0x04ed, B:118:0x046d, B:120:0x0480, B:121:0x0488, B:21:0x00ae, B:25:0x00e9, B:90:0x038b, B:80:0x0333, B:82:0x033b, B:83:0x033f, B:85:0x034b, B:86:0x034f), top: B:171:0x002b, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x052a A[Catch: all -> 0x007a, TryCatch #8 {all -> 0x007a, blocks: (B:13:0x0064, B:123:0x04a1, B:124:0x04a6, B:125:0x04aa, B:127:0x04b3, B:130:0x04ba, B:134:0x04c8, B:141:0x04f3, B:142:0x04f8, B:144:0x052a, B:149:0x0537, B:136:0x04d2, B:138:0x04e5, B:139:0x04ed, B:118:0x046d, B:120:0x0480, B:121:0x0488, B:21:0x00ae, B:25:0x00e9, B:90:0x038b, B:80:0x0333, B:82:0x033b, B:83:0x033f, B:85:0x034b, B:86:0x034f), top: B:171:0x002b, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0534  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x033b A[Catch: all -> 0x007a, TryCatch #8 {all -> 0x007a, blocks: (B:13:0x0064, B:123:0x04a1, B:124:0x04a6, B:125:0x04aa, B:127:0x04b3, B:130:0x04ba, B:134:0x04c8, B:141:0x04f3, B:142:0x04f8, B:144:0x052a, B:149:0x0537, B:136:0x04d2, B:138:0x04e5, B:139:0x04ed, B:118:0x046d, B:120:0x0480, B:121:0x0488, B:21:0x00ae, B:25:0x00e9, B:90:0x038b, B:80:0x0333, B:82:0x033b, B:83:0x033f, B:85:0x034b, B:86:0x034f), top: B:171:0x002b, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x034b A[Catch: all -> 0x007a, TryCatch #8 {all -> 0x007a, blocks: (B:13:0x0064, B:123:0x04a1, B:124:0x04a6, B:125:0x04aa, B:127:0x04b3, B:130:0x04ba, B:134:0x04c8, B:141:0x04f3, B:142:0x04f8, B:144:0x052a, B:149:0x0537, B:136:0x04d2, B:138:0x04e5, B:139:0x04ed, B:118:0x046d, B:120:0x0480, B:121:0x0488, B:21:0x00ae, B:25:0x00e9, B:90:0x038b, B:80:0x0333, B:82:0x033b, B:83:0x033f, B:85:0x034b, B:86:0x034f), top: B:171:0x002b, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x03af  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0408  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x028b -> B:68:0x0294). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x02bf -> B:74:0x02c7). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object y(r10 r10Var) throws Throwable {
        ie1 ie1Var;
        ng1 ng1Var;
        Object obj;
        if1 if1Var;
        JsonObject jsonObject;
        ng1 ng1Var2;
        Object obj2;
        JsonObject jsonObject2;
        if1 if1Var2;
        JsonObject jsonObject3;
        Iterator it;
        Object next;
        if1 if1Var3;
        JsonObject jsonObject4;
        JsonObject jsonObject5;
        Iterator it2;
        String str;
        JsonArray jsonArray;
        Collection collection;
        ie1 ie1Var2;
        Iterator it3;
        Object obj3;
        Iterator it4;
        String str2;
        Iterator it5;
        JsonObject jsonObject6;
        if1 if1Var4;
        Iterator it6;
        JsonArray jsonArray2;
        if1 if1Var5;
        JsonObject jsonObject7;
        JsonObject jsonObject8;
        ng1 ng1Var3;
        Iterator it7;
        Object obj4;
        ie1 ie1Var3;
        Iterator it8;
        JsonObject jsonObject9;
        JsonArray jsonArray3;
        og1 og1Var;
        og1 og1Var2;
        Object objA;
        if1 if1Var6;
        JsonObject jsonObject10;
        JsonObject jsonObject11;
        JsonObject jsonObject12;
        String str3;
        String str4;
        JsonObject jsonObject13;
        ie1 ie1Var4;
        boolean z;
        Object obj5;
        boolean z2;
        Object objG;
        JsonArray jsonArray4;
        ng1 ng1Var4;
        String str5;
        boolean z3;
        if1 if1Var7;
        String str6;
        String str7;
        JsonObject jsonObject14;
        JsonObject jsonObject15;
        boolean z4;
        Object obj6;
        String str8;
        String str9;
        Class<JsonObject> cls;
        JsonObject jsonObject16;
        Class<JsonObject> cls2;
        String str10;
        Gson gson;
        Object objA2;
        boolean z5;
        boolean z6;
        JsonObject jsonObject17;
        JsonObject jsonObject18;
        JsonArray jsonArray5;
        String str11;
        JsonObject jsonObject19;
        ng1 ng1Var5;
        Object obj7;
        String message;
        String str12;
        JsonObject jsonObject20;
        String str13;
        JsonObject jsonObject21;
        boolean z7;
        boolean z8;
        JsonArray jsonArray6;
        JsonObject jsonObject22;
        JsonObject jsonObject23;
        String str14;
        String str15;
        JsonObject jsonObject24;
        JsonObject jsonObject25;
        InitializationConfig initializationConfigA;
        String strA;
        og1 og1Var3;
        String strB;
        if1 if1Var8 = this;
        if (r10Var instanceof ie1) {
            ie1Var = (ie1) r10Var;
            int i = ie1Var.q;
            if ((i & Integer.MIN_VALUE) != 0) {
                ie1Var.q = i - Integer.MIN_VALUE;
            } else {
                ie1Var = new ie1(if1Var8, r10Var);
            }
        }
        Object obj8 = ie1Var.o;
        Object objF = xz0.f();
        Class<JsonObject> cls3 = JsonObject.class;
        try {
            switch (ie1Var.q) {
                case 0:
                    n32.b(obj8);
                    g30 g30Var = if1Var8.u;
                    ie1Var.a = if1Var8;
                    ie1Var.q = 1;
                    g30Var.getClass();
                    Object objD = g30.d(g30Var, ie1Var);
                    if (objD != objF) {
                        obj = objD;
                        if1Var = if1Var8;
                        Bundle bundle = (Bundle) obj;
                        ds1 ds1Var = ds1.a;
                        try {
                            Gson gson2 = if1Var.h;
                            jsonObject = (JsonObject) gson2.fromJson(gson2.toJson(bundle), cls3);
                        } catch (Exception e) {
                            List list = bd3.a(e, "t", e).s;
                            String message2 = e.getMessage();
                            if (message2 == null) {
                                message2 = e.getClass().getName();
                            }
                            list.add(message2);
                            jsonObject = null;
                        }
                        if (jsonObject == null) {
                            jsonObject = new JsonObject();
                        }
                        ng1Var2 = if1Var.D;
                        ie1Var.a = if1Var;
                        ie1Var.b = jsonObject;
                        ie1Var.c = ng1Var2;
                        ie1Var.q = 2;
                        obj2 = null;
                        if (ng1Var2.c(null, ie1Var) != objF) {
                            jsonObject2 = jsonObject;
                            if1Var2 = if1Var;
                            try {
                                Map mapUnmodifiableMap = Collections.unmodifiableMap(if1Var2.G);
                                ng1Var2.b(obj2);
                                jsonObject3 = new JsonObject();
                                mapUnmodifiableMap.getClass();
                                it = mapUnmodifiableMap.entrySet().iterator();
                                if (it.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it.next();
                                    String str16 = (String) entry.getKey();
                                    List list2 = (List) entry.getValue();
                                    JsonArray jsonArray7 = new JsonArray();
                                    list2.getClass();
                                    ArrayList arrayList = new ArrayList();
                                    jsonObject6 = jsonObject2;
                                    it4 = list2.iterator();
                                    str2 = str16;
                                    it5 = it;
                                    JsonArray jsonArray8 = jsonArray7;
                                    JsonObject jsonObject26 = jsonObject3;
                                    Collection collection2 = arrayList;
                                    if1Var4 = if1Var2;
                                    if (it4.hasNext()) {
                                        next = it4.next();
                                        ie1Var.a = if1Var4;
                                        ie1Var.b = jsonObject6;
                                        ie1Var.c = jsonObject26;
                                        ie1Var.d = it5;
                                        ie1Var.e = str2;
                                        ie1Var.f = jsonArray8;
                                        ie1Var.g = collection2;
                                        ie1Var.h = it4;
                                        ie1Var.i = next;
                                        ie1Var.q = 3;
                                        Object objB = ((md1) next).b(ie1Var);
                                        if (objB != objF) {
                                            ie1 ie1Var5 = ie1Var;
                                            it3 = it4;
                                            obj3 = objB;
                                            if1Var3 = if1Var4;
                                            jsonObject4 = jsonObject6;
                                            jsonObject5 = jsonObject26;
                                            it2 = it5;
                                            str = str2;
                                            jsonArray = jsonArray8;
                                            collection = collection2;
                                            ie1Var2 = ie1Var5;
                                            if (((Boolean) obj3).booleanValue()) {
                                                it4 = it3;
                                                ie1Var = ie1Var2;
                                                collection2 = collection;
                                                jsonArray8 = jsonArray;
                                                str2 = str;
                                                it5 = it2;
                                                jsonObject26 = jsonObject5;
                                                jsonObject6 = jsonObject4;
                                                if1Var4 = if1Var3;
                                            } else {
                                                collection.add(next);
                                                it4 = it3;
                                                ie1Var = ie1Var2;
                                                collection2 = collection;
                                                jsonArray8 = jsonArray;
                                                str2 = str;
                                                it5 = it2;
                                                jsonObject26 = jsonObject5;
                                                jsonObject6 = jsonObject4;
                                                if1Var4 = if1Var3;
                                            }
                                            if (it4.hasNext()) {
                                                it6 = ((List) collection2).iterator();
                                                jsonArray2 = jsonArray8;
                                                jsonObject3 = jsonObject26;
                                                String str17 = str2;
                                                if (it6.hasNext()) {
                                                    md1 md1Var = (md1) it6.next();
                                                    ie1Var.a = if1Var4;
                                                    ie1Var.b = jsonObject6;
                                                    ie1Var.c = jsonObject3;
                                                    ie1Var.d = it5;
                                                    ie1Var.e = str17;
                                                    ie1Var.f = jsonArray2;
                                                    ie1Var.g = it6;
                                                    ie1Var.h = jsonArray2;
                                                    ie1Var.i = null;
                                                    ie1Var.q = 4;
                                                    Object objS = md1Var.s(ie1Var);
                                                    if (objS != objF) {
                                                        ie1 ie1Var6 = ie1Var;
                                                        it7 = it6;
                                                        obj4 = objS;
                                                        str2 = str17;
                                                        ie1Var3 = ie1Var6;
                                                        it8 = it5;
                                                        jsonObject9 = jsonObject3;
                                                        jsonArray3 = jsonArray2;
                                                        jsonArray2.x((JsonElement) obj4);
                                                        it6 = it7;
                                                        jsonArray2 = jsonArray3;
                                                        ie1Var = ie1Var3;
                                                        jsonObject3 = jsonObject9;
                                                        it5 = it8;
                                                        String str172 = str2;
                                                        if (it6.hasNext()) {
                                                            jsonObject3.x(str172, jsonArray2);
                                                            it = it5;
                                                            jsonObject2 = jsonObject6;
                                                            if1Var2 = if1Var4;
                                                            if (it.hasNext()) {
                                                                JsonObject jsonObject27 = new JsonObject();
                                                                jsonObject27.z("tfcd", fn.c(if1Var2.r.a().g().d()));
                                                                jsonObject27.z("tfua", fn.c(if1Var2.r.a().h().d()));
                                                                ng1 ng1Var6 = if1Var2.x;
                                                                ie1Var.a = if1Var2;
                                                                ie1Var.b = jsonObject2;
                                                                ie1Var.c = jsonObject3;
                                                                ie1Var.d = jsonObject27;
                                                                ie1Var.e = ng1Var6;
                                                                ie1Var.f = null;
                                                                ie1Var.g = null;
                                                                ie1Var.h = null;
                                                                ie1Var.i = null;
                                                                ie1Var.q = 5;
                                                                if (ng1Var6.c(null, ie1Var) != objF) {
                                                                    if1Var5 = if1Var2;
                                                                    jsonObject7 = jsonObject2;
                                                                    jsonObject8 = jsonObject27;
                                                                    ng1Var3 = ng1Var6;
                                                                    JsonObject jsonObject28 = jsonObject3;
                                                                    JsonObject jsonObject29 = if1Var5.B;
                                                                    String str18 = if1Var5.e;
                                                                    og1Var = if1Var5.y;
                                                                    if (og1Var == null) {
                                                                        vz0.l("storedInspectorSettings");
                                                                        og1Var = null;
                                                                    }
                                                                    String strName = og1Var.y().name();
                                                                    og1Var2 = if1Var5.y;
                                                                    if (og1Var2 == null) {
                                                                        vz0.l("storedInspectorSettings");
                                                                        og1Var2 = null;
                                                                    }
                                                                    boolean zA = og1Var2.A();
                                                                    defpackage.wx3 wx3Var = o21.f;
                                                                    boolean zA2 = defpackage.mu3.a();
                                                                    rd1 rd1Var = if1Var5.t;
                                                                    ie1Var.a = if1Var5;
                                                                    ie1Var.b = jsonObject7;
                                                                    ie1Var.c = jsonObject28;
                                                                    ie1Var.d = jsonObject8;
                                                                    ie1Var.e = ng1Var3;
                                                                    ie1Var.f = strName;
                                                                    ie1Var.g = str18;
                                                                    ie1Var.h = jsonObject29;
                                                                    ie1Var.m = zA2;
                                                                    ie1Var.n = zA;
                                                                    ie1Var.q = 6;
                                                                    rd1Var.getClass();
                                                                    objA = rd1.a(rd1Var, ie1Var);
                                                                    if (objA == objF) {
                                                                        if1Var6 = if1Var5;
                                                                        jsonObject10 = jsonObject7;
                                                                        jsonObject11 = jsonObject28;
                                                                        jsonObject12 = jsonObject8;
                                                                        str3 = strName;
                                                                        str4 = str18;
                                                                        jsonObject13 = jsonObject29;
                                                                        ie1Var4 = ie1Var;
                                                                        z = zA2;
                                                                        obj5 = objA;
                                                                        z2 = zA;
                                                                        JsonArray jsonArray9 = (JsonArray) obj5;
                                                                        ie1Var4.a = if1Var6;
                                                                        ie1Var4.b = jsonObject10;
                                                                        ie1Var4.c = jsonObject11;
                                                                        ie1Var4.d = jsonObject12;
                                                                        ie1Var4.e = ng1Var3;
                                                                        ie1Var4.f = str3;
                                                                        ie1Var4.g = str4;
                                                                        ie1Var4.h = jsonObject13;
                                                                        ie1Var4.i = jsonArray9;
                                                                        ie1Var4.m = z;
                                                                        ie1Var4.n = z2;
                                                                        boolean z9 = z2;
                                                                        ie1Var4.q = 7;
                                                                        objG = if1Var6.g();
                                                                        if (objG != objF) {
                                                                            String str19 = str3;
                                                                            jsonArray4 = jsonArray9;
                                                                            ng1Var4 = ng1Var3;
                                                                            str5 = str19;
                                                                            String str20 = str4;
                                                                            z3 = z;
                                                                            if1Var7 = if1Var6;
                                                                            str6 = str20;
                                                                            str7 = "{}";
                                                                            jsonObject14 = jsonObject11;
                                                                            jsonObject15 = jsonObject13;
                                                                            z4 = z9;
                                                                            obj6 = objG;
                                                                            str8 = "storedInspectorSettings";
                                                                            try {
                                                                                str9 = (String) obj6;
                                                                                cls = cls3;
                                                                                jsonObject16 = if1Var7.A;
                                                                                ds1 ds1Var2 = ds1.a;
                                                                                try {
                                                                                    Gson gson3 = new Gson();
                                                                                    pn pnVar = if1Var7.n;
                                                                                    ie1Var4.a = if1Var7;
                                                                                    ie1Var4.b = jsonObject10;
                                                                                    ie1Var4.c = jsonObject14;
                                                                                    ie1Var4.d = jsonObject12;
                                                                                    ie1Var4.e = ng1Var4;
                                                                                    ie1Var4.f = str5;
                                                                                    ie1Var4.g = str6;
                                                                                    ie1Var4.h = jsonObject15;
                                                                                    ie1Var4.i = jsonArray4;
                                                                                    ie1Var4.j = str9;
                                                                                    ie1Var4.k = jsonObject16;
                                                                                    ie1Var4.l = gson3;
                                                                                    ie1Var4.m = z3;
                                                                                    ie1Var4.n = z4;
                                                                                    gson = gson3;
                                                                                    ie1Var4.q = 8;
                                                                                    pnVar.getClass();
                                                                                    objA2 = pn.a(pnVar, (r10) ie1Var4);
                                                                                    objF = objF;
                                                                                } catch (Exception e2) {
                                                                                    e = e2;
                                                                                    cls2 = cls;
                                                                                    String str21 = str5;
                                                                                    ng1Var = ng1Var4;
                                                                                    str10 = str21;
                                                                                    rr3 rr3VarA = hs3.a();
                                                                                    rr3VarA.a(e);
                                                                                    List list3 = rr3VarA.e().s;
                                                                                    message = e.getMessage();
                                                                                    if (message == null) {
                                                                                    }
                                                                                    list3.add(message);
                                                                                    str12 = str10;
                                                                                    jsonObject20 = jsonObject14;
                                                                                    str13 = str9;
                                                                                    jsonObject21 = jsonObject16;
                                                                                    z7 = z4;
                                                                                    z8 = z3;
                                                                                    jsonArray6 = jsonArray4;
                                                                                    jsonObject22 = jsonObject12;
                                                                                    jsonObject23 = null;
                                                                                    JsonObject jsonObject30 = jsonObject15;
                                                                                    JsonObject jsonObject31 = jsonObject10;
                                                                                    String str22 = str6;
                                                                                    if (jsonObject23 == null) {
                                                                                    }
                                                                                    JsonObject jsonObject32 = jsonObject23;
                                                                                    ds1 ds1Var3 = ds1.a;
                                                                                    try {
                                                                                        Gson gson4 = new Gson();
                                                                                        og1Var3 = if1Var7.y;
                                                                                        if (og1Var3 == null) {
                                                                                        }
                                                                                        String strE = og1Var3.E();
                                                                                        Object objFromJson = gson4.fromJson(es2.f0(strE) ? str7 : strE, cls2);
                                                                                        objFromJson.getClass();
                                                                                        jsonObject25 = (JsonObject) objFromJson;
                                                                                    } catch (Exception e3) {
                                                                                        rr3 rr3VarA2 = hs3.a();
                                                                                        rr3VarA2.a(e3);
                                                                                        List list4 = rr3VarA2.e().s;
                                                                                        String message3 = e3.getMessage();
                                                                                        if (message3 == null) {
                                                                                            message3 = e3.getClass().getName();
                                                                                        }
                                                                                        list4.add(message3);
                                                                                        jsonObject25 = null;
                                                                                    }
                                                                                    if (jsonObject25 == null) {
                                                                                    }
                                                                                    JsonObject jsonObject33 = jsonObject25;
                                                                                    String strName2 = if1Var7.C.name();
                                                                                    km kmVar = if1Var7.v;
                                                                                    float f = kmVar.c;
                                                                                    boolean z10 = kmVar.d;
                                                                                    String strE2 = if1Var7.r.a().e().e();
                                                                                    int iE = if1Var7.r.a().f().e();
                                                                                    initializationConfigA = if1Var7.w.a();
                                                                                    if (initializationConfigA == null) {
                                                                                    }
                                                                                    InspectorData inspectorData = new InspectorData(jsonObject30, str22, str12, z7, z8, jsonArray6, str13, jsonObject21, jsonObject32, jsonObject33, jsonObject31, strName2, jsonObject20, f, z10, strE2, iE, jsonObject22, strA);
                                                                                    ng1Var.b(null);
                                                                                    return inspectorData;
                                                                                }
                                                                                if (objA2 != objF) {
                                                                                    z5 = z4;
                                                                                    z6 = z3;
                                                                                    jsonObject17 = jsonObject12;
                                                                                    jsonObject18 = jsonObject16;
                                                                                    jsonArray5 = jsonArray4;
                                                                                    str11 = str9;
                                                                                    jsonObject19 = jsonObject14;
                                                                                    ng1Var5 = ng1Var4;
                                                                                    obj7 = objA2;
                                                                                    Gson gson5 = gson;
                                                                                    try {
                                                                                        try {
                                                                                            strB = ((jm) obj7).B();
                                                                                            if (es2.f0(strB)) {
                                                                                                strB = str7;
                                                                                            }
                                                                                            cls3 = cls;
                                                                                        } catch (Exception e4) {
                                                                                            e = e4;
                                                                                            cls3 = cls;
                                                                                        }
                                                                                        try {
                                                                                            Object objFromJson2 = gson5.fromJson(strB, cls3);
                                                                                            objFromJson2.getClass();
                                                                                            jsonObject23 = (JsonObject) objFromJson2;
                                                                                            z7 = z5;
                                                                                            z8 = z6;
                                                                                            jsonObject20 = jsonObject19;
                                                                                            cls2 = cls3;
                                                                                            jsonObject22 = jsonObject17;
                                                                                            jsonObject21 = jsonObject18;
                                                                                            str13 = str11;
                                                                                            jsonArray6 = jsonArray5;
                                                                                            str12 = str5;
                                                                                            ng1Var = ng1Var5;
                                                                                        } catch (Exception e5) {
                                                                                            e = e5;
                                                                                            jsonObject24 = jsonObject10;
                                                                                            str15 = str6;
                                                                                            str14 = str5;
                                                                                            ng1Var = ng1Var5;
                                                                                            String str23 = str15;
                                                                                            jsonObject10 = jsonObject24;
                                                                                            str10 = str14;
                                                                                            str6 = str23;
                                                                                            jsonObject14 = jsonObject19;
                                                                                            str9 = str11;
                                                                                            jsonArray4 = jsonArray5;
                                                                                            jsonObject12 = jsonObject17;
                                                                                            z4 = z5;
                                                                                            cls2 = cls3;
                                                                                            jsonObject16 = jsonObject18;
                                                                                            z3 = z6;
                                                                                            rr3 rr3VarA3 = hs3.a();
                                                                                            rr3VarA3.a(e);
                                                                                            List list32 = rr3VarA3.e().s;
                                                                                            message = e.getMessage();
                                                                                            if (message == null) {
                                                                                            }
                                                                                            list32.add(message);
                                                                                            str12 = str10;
                                                                                            jsonObject20 = jsonObject14;
                                                                                            str13 = str9;
                                                                                            jsonObject21 = jsonObject16;
                                                                                            z7 = z4;
                                                                                            z8 = z3;
                                                                                            jsonArray6 = jsonArray4;
                                                                                            jsonObject22 = jsonObject12;
                                                                                            jsonObject23 = null;
                                                                                            JsonObject jsonObject302 = jsonObject15;
                                                                                            JsonObject jsonObject312 = jsonObject10;
                                                                                            String str222 = str6;
                                                                                            if (jsonObject23 == null) {
                                                                                            }
                                                                                            JsonObject jsonObject322 = jsonObject23;
                                                                                            ds1 ds1Var32 = ds1.a;
                                                                                            Gson gson42 = new Gson();
                                                                                            og1Var3 = if1Var7.y;
                                                                                            if (og1Var3 == null) {
                                                                                            }
                                                                                            String strE3 = og1Var3.E();
                                                                                            Object objFromJson3 = gson42.fromJson(es2.f0(strE3) ? str7 : strE3, cls2);
                                                                                            objFromJson3.getClass();
                                                                                            jsonObject25 = (JsonObject) objFromJson3;
                                                                                            if (jsonObject25 == null) {
                                                                                            }
                                                                                            JsonObject jsonObject332 = jsonObject25;
                                                                                            String strName22 = if1Var7.C.name();
                                                                                            km kmVar2 = if1Var7.v;
                                                                                            float f2 = kmVar2.c;
                                                                                            boolean z102 = kmVar2.d;
                                                                                            String strE22 = if1Var7.r.a().e().e();
                                                                                            int iE2 = if1Var7.r.a().f().e();
                                                                                            initializationConfigA = if1Var7.w.a();
                                                                                            if (initializationConfigA == null) {
                                                                                            }
                                                                                            InspectorData inspectorData2 = new InspectorData(jsonObject302, str222, str12, z7, z8, jsonArray6, str13, jsonObject21, jsonObject322, jsonObject332, jsonObject312, strName22, jsonObject20, f2, z102, strE22, iE2, jsonObject22, strA);
                                                                                            ng1Var.b(null);
                                                                                            return inspectorData2;
                                                                                        }
                                                                                        JsonObject jsonObject3022 = jsonObject15;
                                                                                        JsonObject jsonObject3122 = jsonObject10;
                                                                                        String str2222 = str6;
                                                                                        if (jsonObject23 == null) {
                                                                                            jsonObject23 = new JsonObject();
                                                                                        }
                                                                                        JsonObject jsonObject3222 = jsonObject23;
                                                                                        ds1 ds1Var322 = ds1.a;
                                                                                        Gson gson422 = new Gson();
                                                                                        og1Var3 = if1Var7.y;
                                                                                        if (og1Var3 == null) {
                                                                                            vz0.l(str8);
                                                                                            og1Var3 = null;
                                                                                        }
                                                                                        String strE32 = og1Var3.E();
                                                                                        Object objFromJson32 = gson422.fromJson(es2.f0(strE32) ? str7 : strE32, cls2);
                                                                                        objFromJson32.getClass();
                                                                                        jsonObject25 = (JsonObject) objFromJson32;
                                                                                        if (jsonObject25 == null) {
                                                                                            jsonObject25 = new JsonObject();
                                                                                        }
                                                                                        JsonObject jsonObject3322 = jsonObject25;
                                                                                        String strName222 = if1Var7.C.name();
                                                                                        km kmVar22 = if1Var7.v;
                                                                                        float f22 = kmVar22.c;
                                                                                        boolean z1022 = kmVar22.d;
                                                                                        String strE222 = if1Var7.r.a().e().e();
                                                                                        int iE22 = if1Var7.r.a().f().e();
                                                                                        initializationConfigA = if1Var7.w.a();
                                                                                        if (initializationConfigA == null || (strA = initializationConfigA.a()) == null) {
                                                                                            strA = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                                                                                        }
                                                                                        InspectorData inspectorData22 = new InspectorData(jsonObject3022, str2222, str12, z7, z8, jsonArray6, str13, jsonObject21, jsonObject3222, jsonObject3322, jsonObject3122, strName222, jsonObject20, f22, z1022, strE222, iE22, jsonObject22, strA);
                                                                                        ng1Var.b(null);
                                                                                        return inspectorData22;
                                                                                    } catch (Throwable th) {
                                                                                        th = th;
                                                                                        ng1Var = ng1Var5;
                                                                                        ng1Var.b(null);
                                                                                        throw th;
                                                                                    }
                                                                                }
                                                                            } catch (Throwable th2) {
                                                                                th = th2;
                                                                                ng1Var = ng1Var4;
                                                                                ng1Var.b(null);
                                                                                throw th;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (Throwable th3) {
                                ng1Var2.b(obj2);
                                throw th3;
                            }
                        }
                    }
                    return objF;
                case 1:
                    obj = obj8;
                    if1Var8 = ie1Var.a;
                    n32.b(obj);
                    if1Var = if1Var8;
                    Bundle bundle2 = (Bundle) obj;
                    ds1 ds1Var4 = ds1.a;
                    Gson gson22 = if1Var.h;
                    jsonObject = (JsonObject) gson22.fromJson(gson22.toJson(bundle2), cls3);
                    if (jsonObject == null) {
                    }
                    ng1Var2 = if1Var.D;
                    ie1Var.a = if1Var;
                    ie1Var.b = jsonObject;
                    ie1Var.c = ng1Var2;
                    ie1Var.q = 2;
                    obj2 = null;
                    if (ng1Var2.c(null, ie1Var) != objF) {
                    }
                    return objF;
                case 2:
                    ng1 ng1Var7 = (ng1) ie1Var.c;
                    jsonObject2 = ie1Var.b;
                    if1 if1Var9 = ie1Var.a;
                    n32.b(obj8);
                    ng1Var2 = ng1Var7;
                    if1Var2 = if1Var9;
                    obj2 = null;
                    Map mapUnmodifiableMap2 = Collections.unmodifiableMap(if1Var2.G);
                    ng1Var2.b(obj2);
                    jsonObject3 = new JsonObject();
                    mapUnmodifiableMap2.getClass();
                    it = mapUnmodifiableMap2.entrySet().iterator();
                    if (it.hasNext()) {
                    }
                    break;
                case 3:
                    next = ie1Var.i;
                    Iterator it9 = (Iterator) ie1Var.h;
                    Collection collection3 = (Collection) ie1Var.g;
                    JsonArray jsonArray10 = (JsonArray) ie1Var.f;
                    String str24 = (String) ie1Var.e;
                    Iterator it10 = (Iterator) ie1Var.d;
                    JsonObject jsonObject34 = (JsonObject) ie1Var.c;
                    JsonObject jsonObject35 = ie1Var.b;
                    if1 if1Var10 = ie1Var.a;
                    n32.b(obj8);
                    if1Var3 = if1Var10;
                    jsonObject4 = jsonObject35;
                    jsonObject5 = jsonObject34;
                    it2 = it10;
                    str = str24;
                    jsonArray = jsonArray10;
                    collection = collection3;
                    ie1Var2 = ie1Var;
                    it3 = it9;
                    obj3 = obj8;
                    if (((Boolean) obj3).booleanValue()) {
                    }
                    if (it4.hasNext()) {
                    }
                    break;
                case 4:
                    jsonArray2 = (JsonArray) ie1Var.h;
                    Iterator it11 = (Iterator) ie1Var.g;
                    jsonArray3 = (JsonArray) ie1Var.f;
                    String str25 = (String) ie1Var.e;
                    Iterator it12 = (Iterator) ie1Var.d;
                    jsonObject9 = (JsonObject) ie1Var.c;
                    JsonObject jsonObject36 = ie1Var.b;
                    if1 if1Var11 = ie1Var.a;
                    n32.b(obj8);
                    if1Var4 = if1Var11;
                    jsonObject6 = jsonObject36;
                    it8 = it12;
                    str2 = str25;
                    ie1Var3 = ie1Var;
                    it7 = it11;
                    obj4 = obj8;
                    jsonArray2.x((JsonElement) obj4);
                    it6 = it7;
                    jsonArray2 = jsonArray3;
                    ie1Var = ie1Var3;
                    jsonObject3 = jsonObject9;
                    it5 = it8;
                    String str1722 = str2;
                    if (it6.hasNext()) {
                    }
                    break;
                case 5:
                    ng1 ng1Var8 = (ng1) ie1Var.e;
                    JsonObject jsonObject37 = (JsonObject) ie1Var.d;
                    jsonObject3 = (JsonObject) ie1Var.c;
                    JsonObject jsonObject38 = ie1Var.b;
                    if1 if1Var12 = ie1Var.a;
                    n32.b(obj8);
                    ng1Var3 = ng1Var8;
                    jsonObject8 = jsonObject37;
                    jsonObject7 = jsonObject38;
                    if1Var5 = if1Var12;
                    JsonObject jsonObject282 = jsonObject3;
                    JsonObject jsonObject292 = if1Var5.B;
                    String str182 = if1Var5.e;
                    og1Var = if1Var5.y;
                    if (og1Var == null) {
                    }
                    String strName3 = og1Var.y().name();
                    og1Var2 = if1Var5.y;
                    if (og1Var2 == null) {
                    }
                    boolean zA3 = og1Var2.A();
                    defpackage.wx3 wx3Var2 = o21.f;
                    boolean zA22 = defpackage.mu3.a();
                    rd1 rd1Var2 = if1Var5.t;
                    ie1Var.a = if1Var5;
                    ie1Var.b = jsonObject7;
                    ie1Var.c = jsonObject282;
                    ie1Var.d = jsonObject8;
                    ie1Var.e = ng1Var3;
                    ie1Var.f = strName3;
                    ie1Var.g = str182;
                    ie1Var.h = jsonObject292;
                    ie1Var.m = zA22;
                    ie1Var.n = zA3;
                    ie1Var.q = 6;
                    rd1Var2.getClass();
                    objA = rd1.a(rd1Var2, ie1Var);
                    if (objA == objF) {
                    }
                    break;
                case 6:
                    z2 = ie1Var.n;
                    boolean z11 = ie1Var.m;
                    JsonObject jsonObject39 = (JsonObject) ie1Var.h;
                    String str26 = (String) ie1Var.g;
                    String str27 = (String) ie1Var.f;
                    ng1Var3 = (ng1) ie1Var.e;
                    JsonObject jsonObject40 = (JsonObject) ie1Var.d;
                    JsonObject jsonObject41 = (JsonObject) ie1Var.c;
                    JsonObject jsonObject42 = ie1Var.b;
                    if1 if1Var13 = ie1Var.a;
                    n32.b(obj8);
                    if1Var6 = if1Var13;
                    jsonObject10 = jsonObject42;
                    jsonObject11 = jsonObject41;
                    jsonObject12 = jsonObject40;
                    str3 = str27;
                    str4 = str26;
                    jsonObject13 = jsonObject39;
                    ie1Var4 = ie1Var;
                    z = z11;
                    obj5 = obj8;
                    JsonArray jsonArray92 = (JsonArray) obj5;
                    ie1Var4.a = if1Var6;
                    ie1Var4.b = jsonObject10;
                    ie1Var4.c = jsonObject11;
                    ie1Var4.d = jsonObject12;
                    ie1Var4.e = ng1Var3;
                    ie1Var4.f = str3;
                    ie1Var4.g = str4;
                    ie1Var4.h = jsonObject13;
                    ie1Var4.i = jsonArray92;
                    ie1Var4.m = z;
                    ie1Var4.n = z2;
                    boolean z92 = z2;
                    ie1Var4.q = 7;
                    objG = if1Var6.g();
                    if (objG != objF) {
                    }
                    return objF;
                case 7:
                    boolean z12 = ie1Var.n;
                    boolean z13 = ie1Var.m;
                    JsonArray jsonArray11 = (JsonArray) ie1Var.i;
                    JsonObject jsonObject43 = (JsonObject) ie1Var.h;
                    String str28 = (String) ie1Var.g;
                    String str29 = (String) ie1Var.f;
                    ng1 ng1Var9 = (ng1) ie1Var.e;
                    jsonObject12 = (JsonObject) ie1Var.d;
                    JsonObject jsonObject44 = (JsonObject) ie1Var.c;
                    jsonObject10 = ie1Var.b;
                    if1 if1Var14 = ie1Var.a;
                    n32.b(obj8);
                    z3 = z13;
                    ng1Var4 = ng1Var9;
                    str5 = str29;
                    jsonArray4 = jsonArray11;
                    ie1Var4 = ie1Var;
                    if1Var7 = if1Var14;
                    str6 = str28;
                    str7 = "{}";
                    jsonObject14 = jsonObject44;
                    obj6 = obj8;
                    jsonObject15 = jsonObject43;
                    z4 = z12;
                    str8 = "storedInspectorSettings";
                    str9 = (String) obj6;
                    cls = cls3;
                    jsonObject16 = if1Var7.A;
                    ds1 ds1Var22 = ds1.a;
                    Gson gson32 = new Gson();
                    pn pnVar2 = if1Var7.n;
                    ie1Var4.a = if1Var7;
                    ie1Var4.b = jsonObject10;
                    ie1Var4.c = jsonObject14;
                    ie1Var4.d = jsonObject12;
                    ie1Var4.e = ng1Var4;
                    ie1Var4.f = str5;
                    ie1Var4.g = str6;
                    ie1Var4.h = jsonObject15;
                    ie1Var4.i = jsonArray4;
                    ie1Var4.j = str9;
                    ie1Var4.k = jsonObject16;
                    ie1Var4.l = gson32;
                    ie1Var4.m = z3;
                    ie1Var4.n = z4;
                    gson = gson32;
                    ie1Var4.q = 8;
                    pnVar2.getClass();
                    objA2 = pn.a(pnVar2, (r10) ie1Var4);
                    objF = objF;
                    if (objA2 != objF) {
                    }
                    return objF;
                case 8:
                    z5 = ie1Var.n;
                    z6 = ie1Var.m;
                    Gson gson6 = ie1Var.l;
                    jsonObject18 = ie1Var.k;
                    str11 = ie1Var.j;
                    jsonArray5 = (JsonArray) ie1Var.i;
                    jsonObject15 = (JsonObject) ie1Var.h;
                    str15 = (String) ie1Var.g;
                    str14 = (String) ie1Var.f;
                    ng1Var = (ng1) ie1Var.e;
                    jsonObject17 = (JsonObject) ie1Var.d;
                    gson = gson6;
                    JsonObject jsonObject45 = (JsonObject) ie1Var.c;
                    jsonObject24 = ie1Var.b;
                    if1Var7 = ie1Var.a;
                    try {
                        n32.b(obj8);
                        jsonObject10 = jsonObject24;
                        obj7 = obj8;
                        str8 = "storedInspectorSettings";
                        jsonObject19 = jsonObject45;
                        str7 = "{}";
                        ng1Var5 = ng1Var;
                        str5 = str14;
                        str6 = str15;
                        cls = cls3;
                        Gson gson52 = gson;
                        strB = ((jm) obj7).B();
                        if (es2.f0(strB)) {
                        }
                        cls3 = cls;
                        Object objFromJson22 = gson52.fromJson(strB, cls3);
                        objFromJson22.getClass();
                        jsonObject23 = (JsonObject) objFromJson22;
                        z7 = z5;
                        z8 = z6;
                        jsonObject20 = jsonObject19;
                        cls2 = cls3;
                        jsonObject22 = jsonObject17;
                        jsonObject21 = jsonObject18;
                        str13 = str11;
                        jsonArray6 = jsonArray5;
                        str12 = str5;
                        ng1Var = ng1Var5;
                    } catch (Exception e6) {
                        e = e6;
                        str8 = "storedInspectorSettings";
                        jsonObject19 = jsonObject45;
                        str7 = "{}";
                        String str232 = str15;
                        jsonObject10 = jsonObject24;
                        str10 = str14;
                        str6 = str232;
                        jsonObject14 = jsonObject19;
                        str9 = str11;
                        jsonArray4 = jsonArray5;
                        jsonObject12 = jsonObject17;
                        z4 = z5;
                        cls2 = cls3;
                        jsonObject16 = jsonObject18;
                        z3 = z6;
                        rr3 rr3VarA32 = hs3.a();
                        rr3VarA32.a(e);
                        List list322 = rr3VarA32.e().s;
                        message = e.getMessage();
                        if (message == null) {
                            message = e.getClass().getName();
                        }
                        list322.add(message);
                        str12 = str10;
                        jsonObject20 = jsonObject14;
                        str13 = str9;
                        jsonObject21 = jsonObject16;
                        z7 = z4;
                        z8 = z3;
                        jsonArray6 = jsonArray4;
                        jsonObject22 = jsonObject12;
                        jsonObject23 = null;
                        JsonObject jsonObject30222 = jsonObject15;
                        JsonObject jsonObject31222 = jsonObject10;
                        String str22222 = str6;
                        if (jsonObject23 == null) {
                        }
                        JsonObject jsonObject32222 = jsonObject23;
                        ds1 ds1Var3222 = ds1.a;
                        Gson gson4222 = new Gson();
                        og1Var3 = if1Var7.y;
                        if (og1Var3 == null) {
                        }
                        String strE322 = og1Var3.E();
                        Object objFromJson322 = gson4222.fromJson(es2.f0(strE322) ? str7 : strE322, cls2);
                        objFromJson322.getClass();
                        jsonObject25 = (JsonObject) objFromJson322;
                        if (jsonObject25 == null) {
                        }
                        JsonObject jsonObject33222 = jsonObject25;
                        String strName2222 = if1Var7.C.name();
                        km kmVar222 = if1Var7.v;
                        float f222 = kmVar222.c;
                        boolean z10222 = kmVar222.d;
                        String strE2222 = if1Var7.r.a().e().e();
                        int iE222 = if1Var7.r.a().f().e();
                        initializationConfigA = if1Var7.w.a();
                        if (initializationConfigA == null) {
                        }
                        InspectorData inspectorData222 = new InspectorData(jsonObject30222, str22222, str12, z7, z8, jsonArray6, str13, jsonObject21, jsonObject32222, jsonObject33222, jsonObject31222, strName2222, jsonObject20, f222, z10222, strE2222, iE222, jsonObject22, strA);
                        ng1Var.b(null);
                        return inspectorData222;
                    }
                    JsonObject jsonObject302222 = jsonObject15;
                    JsonObject jsonObject312222 = jsonObject10;
                    String str222222 = str6;
                    if (jsonObject23 == null) {
                    }
                    JsonObject jsonObject322222 = jsonObject23;
                    ds1 ds1Var32222 = ds1.a;
                    Gson gson42222 = new Gson();
                    og1Var3 = if1Var7.y;
                    if (og1Var3 == null) {
                    }
                    String strE3222 = og1Var3.E();
                    Object objFromJson3222 = gson42222.fromJson(es2.f0(strE3222) ? str7 : strE3222, cls2);
                    objFromJson3222.getClass();
                    jsonObject25 = (JsonObject) objFromJson3222;
                    if (jsonObject25 == null) {
                    }
                    JsonObject jsonObject332222 = jsonObject25;
                    String strName22222 = if1Var7.C.name();
                    km kmVar2222 = if1Var7.v;
                    float f2222 = kmVar2222.c;
                    boolean z102222 = kmVar2222.d;
                    String strE22222 = if1Var7.r.a().e().e();
                    int iE2222 = if1Var7.r.a().f().e();
                    initializationConfigA = if1Var7.w.a();
                    if (initializationConfigA == null) {
                        strA = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                        break;
                    }
                    InspectorData inspectorData2222 = new InspectorData(jsonObject302222, str222222, str12, z7, z8, jsonArray6, str13, jsonObject21, jsonObject322222, jsonObject332222, jsonObject312222, strName22222, jsonObject20, f2222, z102222, strE22222, iE2222, jsonObject22, strA);
                    ng1Var.b(null);
                    return inspectorData2222;
                default:
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (Throwable th4) {
            th = th4;
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0106, code lost:
    
        if (a(r3, r0, null, null, null, null, null, null, null, null, r13, 510) == r2) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0152, code lost:
    
        if (a(r3, null, null, null, null, null, r9, null, null, null, r13, 479) == r2) goto L73;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b5 A[Catch: all -> 0x006b, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x006b, blocks: (B:28:0x0067, B:43:0x00b5, B:46:0x00ce, B:37:0x0092), top: B:99:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ce A[Catch: all -> 0x006b, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x006b, blocks: (B:28:0x0067, B:43:0x00b5, B:46:0x00ce, B:37:0x0092), top: B:99:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d8 A[Catch: all -> 0x010d, TRY_LEAVE, TryCatch #8 {all -> 0x010d, blocks: (B:41:0x00b1, B:44:0x00bc, B:48:0x00d2, B:50:0x00d8), top: B:103:0x00b1 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0132 A[Catch: all -> 0x0159, TRY_LEAVE, TryCatch #5 {all -> 0x0159, blocks: (B:61:0x0119, B:67:0x0125, B:69:0x0132), top: B:97:0x0119 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x011d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Type inference failed for: r1v24, types: [ads_mobile_sdk.if1, ng1] */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v12, types: [ng1] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [ng1] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v7, types: [ng1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object z(r10 r10Var) throws Throwable {
        le1 le1Var;
        Object obj;
        ng1 ng1Var;
        ng1 ng1Var2;
        if1 if1Var;
        og1 og1VarW;
        boolean zJ;
        og1 og1Var;
        ng1 ng1Var3;
        int i;
        if1 if1Var2;
        Object obj2;
        ng1 ng1Var4;
        ?? r1;
        ng1 ng1Var5;
        ?? r2;
        og1 og1Var2;
        String strX;
        if1 if1Var3 = this;
        if (r10Var instanceof le1) {
            le1Var = (le1) r10Var;
            int i2 = le1Var.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                le1Var.f = i2 - Integer.MIN_VALUE;
            } else {
                le1Var = new le1(if1Var3, r10Var);
            }
        }
        le1 le1Var2 = le1Var;
        Object objT = le1Var2.d;
        Object objF = xz0.f();
        ?? r3 = le1Var2.f;
        try {
        } catch (Throwable th) {
            th = th;
        }
        if (r3 == 0) {
            n32.b(objT);
            ng1 ng1Var6 = if1Var3.x;
            le1Var2.a = if1Var3;
            le1Var2.b = ng1Var6;
            le1Var2.f = 1;
            if (ng1Var6.c(null, le1Var2) != objF) {
                ng1Var2 = ng1Var6;
            }
            return objF;
        }
        if (r3 != 1) {
            if (r3 == 2) {
                if1Var3 = le1Var2.c;
                ng1 ng1Var7 = le1Var2.b;
                if1Var = (if1) le1Var2.a;
                n32.b(objT);
                r3 = ng1Var7;
                try {
                    og1VarW = (og1) objT;
                    if (og1VarW == null) {
                        og1VarW = og1.w();
                        og1VarW.getClass();
                    }
                    if1Var3.y = og1VarW;
                    zJ = if1Var.r.a().j(if1Var.c);
                    og1Var = if1Var.y;
                    if (og1Var == null) {
                        vz0.l("storedInspectorSettings");
                        og1Var = null;
                    }
                    if (zJ == og1Var.B()) {
                        Boolean boolA = fn.a(zJ);
                        le1Var2.a = if1Var;
                        le1Var2.b = r3;
                        le1Var2.c = null;
                        le1Var2.f = 3;
                        ng1 ng1Var8 = r3;
                        if1Var2 = if1Var;
                        i = 4;
                        ng1Var3 = ng1Var8;
                        Object obj3 = null;
                        try {
                            obj2 = obj3;
                        } catch (Throwable th2) {
                            th = th2;
                            ng1Var = ng1Var3;
                            obj = obj3;
                        }
                    } else {
                        ng1Var3 = r3;
                        i = 4;
                        if1Var2 = if1Var;
                        obj2 = null;
                    }
                    ng1Var4 = ng1Var3;
                    r1 = obj2;
                    og1Var2 = if1Var2.y;
                    if (og1Var2 == null) {
                    }
                    strX = og1Var2.x();
                    strX.getClass();
                    if (strX.length() == 0) {
                    }
                    r2 = ng1Var5;
                    r1 = r1;
                    j03 j03Var = j03.a;
                    r2.b(r1);
                    return j03Var;
                } catch (Throwable th3) {
                    th = th3;
                    obj = null;
                    ng1Var = r3;
                    ng1Var.b(obj);
                    throw th;
                }
            }
            if (r3 == 3) {
                ng1 ng1Var9 = le1Var2.b;
                if1 if1Var4 = (if1) le1Var2.a;
                try {
                    n32.b(objT);
                    if1Var2 = if1Var4;
                    i = 4;
                    ng1Var4 = ng1Var9;
                    r1 = 0;
                    try {
                        og1Var2 = if1Var2.y;
                        if (og1Var2 == null) {
                            try {
                                vz0.l("storedInspectorSettings");
                                og1Var2 = r1;
                            } catch (Throwable th4) {
                                th = th4;
                                r2 = ng1Var4;
                            }
                        }
                        strX = og1Var2.x();
                        strX.getClass();
                        if (strX.length() == 0) {
                            String string = UUID.randomUUID().toString();
                            le1Var2.a = ng1Var4;
                            le1Var2.b = r1;
                            le1Var2.c = r1;
                            le1Var2.f = i;
                            ng1Var5 = ng1Var4;
                            try {
                            } catch (Throwable th5) {
                                th = th5;
                                r2 = ng1Var5;
                                ng1Var = r2;
                                obj = r1;
                                ng1Var.b(obj);
                                throw th;
                            }
                        } else {
                            ng1Var5 = ng1Var4;
                        }
                        r2 = ng1Var5;
                        r1 = r1;
                        j03 j03Var2 = j03.a;
                        r2.b(r1);
                        return j03Var2;
                    } catch (Throwable th6) {
                        th = th6;
                        ng1Var5 = ng1Var4;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    r2 = ng1Var9;
                }
            } else {
                if (r3 != 4) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                r2 = (ng1) le1Var2.a;
                try {
                    n32.b(objT);
                    r1 = 0;
                    r2 = r2;
                    try {
                        j03 j03Var22 = j03.a;
                        r2.b(r1);
                        return j03Var22;
                    } catch (Throwable th8) {
                        th = th8;
                    }
                } catch (Throwable th9) {
                    th = th9;
                }
            }
            r1 = 0;
            ng1Var = r2;
            obj = r1;
            ng1Var.b(obj);
            throw th;
        }
        ng1 ng1Var10 = le1Var2.b;
        if1 if1Var5 = (if1) le1Var2.a;
        n32.b(objT);
        ng1Var2 = ng1Var10;
        if1Var3 = if1Var5;
        mh0 data = ((defpackage.n40) if1Var3.l.a.get()).getData();
        le1Var2.a = if1Var3;
        le1Var2.b = ng1Var2;
        le1Var2.c = if1Var3;
        le1Var2.f = 2;
        objT = rh0.t(data, le1Var2);
        if (objT != objF) {
            if1Var = if1Var3;
            r3 = ng1Var2;
            og1VarW = (og1) objT;
            if (og1VarW == null) {
            }
            if1Var3.y = og1VarW;
            zJ = if1Var.r.a().j(if1Var.c);
            og1Var = if1Var.y;
            if (og1Var == null) {
            }
            if (zJ == og1Var.B()) {
            }
            ng1Var4 = ng1Var3;
            r1 = obj2;
            og1Var2 = if1Var2.y;
            if (og1Var2 == null) {
            }
            strX = og1Var2.x();
            strX.getClass();
            if (strX.length() == 0) {
            }
            r2 = ng1Var5;
            r1 = r1;
            j03 j03Var222 = j03.a;
            r2.b(r1);
            return j03Var222;
        }
        return objF;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object b(if1 if1Var, r10 r10Var) {
        je1 je1Var;
        ng1 ng1Var;
        if (r10Var instanceof je1) {
            je1Var = (je1) r10Var;
            int i = je1Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                je1Var.e = i - Integer.MIN_VALUE;
            } else {
                je1Var = new je1(if1Var, r10Var);
            }
        }
        Object obj = je1Var.c;
        Object objF = xz0.f();
        int i2 = je1Var.e;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = if1Var.x;
            je1Var.a = if1Var;
            je1Var.b = ng1Var;
            je1Var.e = 1;
            if (ng1Var.c(null, je1Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = je1Var.b;
            if1 if1Var2 = je1Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            if1Var = if1Var2;
        }
        try {
            og1 og1Var = if1Var.y;
            if (og1Var == null) {
                vz0.l("storedInspectorSettings");
                og1Var = null;
            }
            return og1Var;
        } finally {
            ng1Var.b(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object b(if1 if1Var, String str, r10 r10Var) throws Throwable {
        ef1 ef1Var;
        ng1 ng1Var;
        String str2;
        if1 if1Var2;
        ng1 ng1Var2;
        if (r10Var instanceof ef1) {
            ef1Var = (ef1) r10Var;
            int i = ef1Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                ef1Var.f = i - Integer.MIN_VALUE;
            } else {
                ef1Var = new ef1(if1Var, r10Var);
            }
        }
        ef1 ef1Var2 = ef1Var;
        Object obj = ef1Var2.d;
        Object objF = xz0.f();
        int i2 = ef1Var2.f;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = if1Var.x;
                ef1Var2.a = if1Var;
                ef1Var2.b = str;
                ef1Var2.c = ng1Var;
                ef1Var2.f = 1;
                if (ng1Var.c(null, ef1Var2) != objF) {
                    str2 = str;
                    if1Var2 = if1Var;
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1Var2 = (ng1) ef1Var2.a;
                try {
                    n32.b(obj);
                    j03 j03Var = j03.a;
                    ng1Var2.b(null);
                    return j03Var;
                } catch (Throwable th) {
                    th = th;
                    ng1Var = ng1Var2;
                    ng1Var.b(null);
                    throw th;
                }
            }
            ng1 ng1Var3 = ef1Var2.c;
            String str3 = ef1Var2.b;
            if1 if1Var3 = (if1) ef1Var2.a;
            n32.b(obj);
            ng1Var = ng1Var3;
            str2 = str3;
            if1Var2 = if1Var3;
            ef1Var2.a = ng1Var;
            ef1Var2.b = null;
            ef1Var2.c = null;
            ef1Var2.f = 2;
            if (a(if1Var2, null, null, null, null, null, null, null, str2, null, ef1Var2, 383) != objF) {
                ng1Var2 = ng1Var;
                j03 j03Var2 = j03.a;
                ng1Var2.b(null);
                return j03Var2;
            }
            return objF;
        } catch (Throwable th2) {
            th = th2;
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(if1 if1Var, String str, String str2, JsonObject jsonObject, r10 r10Var) {
        ce1 ce1Var;
        JsonObject jsonObject2;
        Object obj;
        if1 if1Var2;
        Uri.Builder builder;
        Uri.Builder builder2;
        String str3;
        Uri.Builder builder3;
        if (r10Var instanceof ce1) {
            ce1Var = (ce1) r10Var;
            int i = ce1Var.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                ce1Var.j = i - Integer.MIN_VALUE;
            } else {
                ce1Var = new ce1(if1Var, r10Var);
            }
        }
        Object obj2 = ce1Var.h;
        Object objF = xz0.f();
        int i2 = ce1Var.j;
        if (i2 == 0) {
            n32.b(obj2);
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            ce1Var.a = if1Var;
            ce1Var.b = str2;
            ce1Var.c = jsonObject;
            ce1Var.d = builderBuildUpon;
            ce1Var.e = builderBuildUpon;
            ce1Var.f = "linkedDeviceId";
            ce1Var.g = builderBuildUpon;
            ce1Var.j = 1;
            if1Var.getClass();
            Object objB = b(if1Var, ce1Var);
            if (objB == objF) {
                return objF;
            }
            jsonObject2 = jsonObject;
            obj = objB;
            if1Var2 = if1Var;
            builder = builderBuildUpon;
            builder2 = builder;
            str3 = "linkedDeviceId";
            builder3 = builder2;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            builder = ce1Var.g;
            str3 = ce1Var.f;
            Uri.Builder builder4 = ce1Var.e;
            Uri.Builder builder5 = ce1Var.d;
            jsonObject2 = ce1Var.c;
            String str4 = ce1Var.b;
            if1Var2 = ce1Var.a;
            n32.b(obj2);
            builder2 = builder4;
            str2 = str4;
            obj = obj2;
            builder3 = builder5;
        }
        builder.appendQueryParameter(str3, ((og1) obj).x());
        if (str2 != null) {
            builder2.appendQueryParameter("adSlotPath", str2);
        }
        builder2.appendQueryParameter("afmaVersion", if1Var2.e);
        if (jsonObject2 != null) {
            builder2.appendQueryParameter("debugData", jsonObject2.toString());
        }
        Uri uriBuild = builder3.build();
        uriBuild.getClass();
        return uriBuild;
    }

    /* JADX WARN: Code restructure failed: missing block: B:156:0x03cd, code lost:
    
        if (a(r6, r10, (r10) r9) != r4) goto L158;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02ac A[Catch: all -> 0x0286, TRY_LEAVE, TryCatch #2 {all -> 0x0286, blocks: (B:95:0x0273, B:97:0x027a, B:99:0x027e, B:101:0x0282, B:104:0x0289, B:106:0x028d, B:108:0x0291, B:110:0x0295, B:111:0x0296, B:112:0x029b, B:113:0x029c, B:114:0x02a3, B:115:0x02a4, B:116:0x02ab, B:117:0x02ac), top: B:200:0x0273 }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0352 A[Catch: all -> 0x004f, TRY_LEAVE, TryCatch #7 {all -> 0x004f, blocks: (B:14:0x004a, B:158:0x03d0, B:19:0x0060, B:155:0x03b7, B:22:0x0073, B:131:0x034c, B:133:0x0352, B:136:0x0360, B:148:0x0395, B:161:0x03d9, B:137:0x0369, B:139:0x036d, B:144:0x0377, B:147:0x0384), top: B:207:0x0037, inners: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0360 A[Catch: all -> 0x004f, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x004f, blocks: (B:14:0x004a, B:158:0x03d0, B:19:0x0060, B:155:0x03b7, B:22:0x0073, B:131:0x034c, B:133:0x0352, B:136:0x0360, B:148:0x0395, B:161:0x03d9, B:137:0x0369, B:139:0x036d, B:144:0x0377, B:147:0x0384), top: B:207:0x0037, inners: #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03fe A[Catch: all -> 0x040a, TryCatch #4 {all -> 0x040a, blocks: (B:169:0x03f7, B:171:0x03fe, B:173:0x0402, B:175:0x0406, B:178:0x040d, B:180:0x0411, B:182:0x0415, B:184:0x0419, B:185:0x041a, B:186:0x041f, B:187:0x0420, B:188:0x0427, B:189:0x0428, B:190:0x042f, B:191:0x0430), top: B:202:0x03f7 }] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0430 A[Catch: all -> 0x040a, TRY_LEAVE, TryCatch #4 {all -> 0x040a, blocks: (B:169:0x03f7, B:171:0x03fe, B:173:0x0402, B:175:0x0406, B:178:0x040d, B:180:0x0411, B:182:0x0415, B:184:0x0419, B:185:0x041a, B:186:0x041f, B:187:0x0420, B:188:0x0427, B:189:0x0428, B:190:0x042f, B:191:0x0430), top: B:202:0x03f7 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01ca A[Catch: all -> 0x00b2, TRY_LEAVE, TryCatch #9 {all -> 0x00b2, blocks: (B:30:0x00ad, B:84:0x024b, B:35:0x00c3, B:81:0x0232, B:38:0x00d6, B:56:0x01c4, B:58:0x01ca, B:61:0x01d8, B:74:0x020f, B:87:0x0254, B:62:0x01e1, B:64:0x01e5, B:69:0x01ef, B:72:0x01fc), top: B:207:0x0037, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01d8 A[Catch: all -> 0x00b2, TRY_ENTER, TRY_LEAVE, TryCatch #9 {all -> 0x00b2, blocks: (B:30:0x00ad, B:84:0x024b, B:35:0x00c3, B:81:0x0232, B:38:0x00d6, B:56:0x01c4, B:58:0x01ca, B:61:0x01d8, B:74:0x020f, B:87:0x0254, B:62:0x01e1, B:64:0x01e5, B:69:0x01ef, B:72:0x01fc), top: B:207:0x0037, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x027a A[Catch: all -> 0x0286, TryCatch #2 {all -> 0x0286, blocks: (B:95:0x0273, B:97:0x027a, B:99:0x027e, B:101:0x0282, B:104:0x0289, B:106:0x028d, B:108:0x0291, B:110:0x0295, B:111:0x0296, B:112:0x029b, B:113:0x029c, B:114:0x02a3, B:115:0x02a4, B:116:0x02ab, B:117:0x02ac), top: B:200:0x0273 }] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v27, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v38, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r1v55 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(if1 if1Var, String str, JsonObject jsonObject, r10 r10Var) {
        de1 de1Var;
        JsonObject jsonObject2;
        JsonObject jsonObject3;
        JsonObject jsonObjectA;
        JsonObject jsonObject4;
        String str2;
        Object obj;
        String str3;
        String str4;
        boolean z;
        e81 e81Var;
        Object obj2;
        String str5;
        JsonObject jsonObject5;
        defpackage.dm3 dm3Var;
        defpackage.dm3 dm3Var2;
        e81 e81Var2;
        if1 if1Var2;
        JsonObject jsonObject6;
        String str6;
        String str7;
        boolean z2;
        Object objB;
        Object obj3;
        String str8;
        if1 if1Var3;
        ja4 ja4Var;
        String str9;
        boolean z3;
        Closeable closeable;
        Closeable closeable2;
        String str10;
        boolean z4;
        Object obj4;
        Object objB2;
        if1 if1Var4;
        String str11;
        ja4 ja4Var2;
        String str12;
        String str13;
        boolean z5;
        Closeable closeable3;
        Closeable closeable4;
        if1 if1Var5 = if1Var;
        ?? r1 = str;
        JsonObject jsonObject7 = jsonObject;
        if (r10Var instanceof de1) {
            de1Var = (de1) r10Var;
            int i = de1Var.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                de1Var.j = i - Integer.MIN_VALUE;
            } else {
                de1Var = new de1(if1Var5, r10Var);
            }
        }
        de1 de1Var2 = de1Var;
        Object objA = de1Var2.h;
        Object objF = xz0.f();
        try {
            try {
                switch (de1Var2.j) {
                    case 0:
                        n32.b(objA);
                        g83 g83Var = if1Var5.q;
                        s11 s11Var = s11.CUI_NAME_DEBUG_SIGNALS_LINKING;
                        List listL = tv.l();
                        n03 n03Var = new n03();
                        str2 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                        obj = "1";
                        str3 = "debug_mode";
                        ks3 ks3Var = new ks3(n03Var, new tn1(), new m33(), new zb());
                        if (hs3.b().a == null) {
                            JsonObject jsonObjectA2 = g83.a(g83Var, s11Var, listL, ks3Var);
                            try {
                                dm3Var2 = if1Var5.k;
                                e81Var2 = new e81();
                                ex0 ex0Var = if1Var5.i;
                                ex0Var.getClass();
                                String str14 = (String) ex0Var.a("gads:drx_debug:debug_signal_status_url", "https://www.google.com/dfp/debugSignals", yr.o);
                                de1Var2.a = if1Var5;
                                de1Var2.b = r1;
                                de1Var2.c = jsonObjectA2;
                                de1Var2.d = jsonObjectA2;
                                de1Var2.e = e81Var2;
                                de1Var2.f = dm3Var2;
                                de1Var2.j = 1;
                                Object objA2 = a(if1Var5, str14, r1, jsonObject7, de1Var2);
                                if (objA2 != objF) {
                                    if1Var2 = if1Var5;
                                    jsonObject6 = jsonObjectA2;
                                    objA = objA2;
                                    jsonObject3 = jsonObject6;
                                    str6 = r1;
                                    try {
                                        String string = ((Uri) objA).toString();
                                        string.getClass();
                                        f81 f81VarA = e81Var2.b(string).a();
                                        ex0 ex0Var2 = if1Var2.i;
                                        ex0Var2.getClass();
                                        a aVar = s80.b;
                                        s80 s80VarK = s80.k(((s80) ex0Var2.a("gads:drx_debug:timeout_ms", s80.k(u80.s(5, defpackage.w80.e)), yr.j)).W());
                                        de1Var2.a = if1Var2;
                                        de1Var2.b = str6;
                                        de1Var2.c = jsonObject6;
                                        de1Var2.d = jsonObject3;
                                        de1Var2.e = null;
                                        de1Var2.f = null;
                                        de1Var2.j = 2;
                                        str7 = str2;
                                        z2 = false;
                                        objB = defpackage.dm3.b(dm3Var2, f81VarA, s80VarK, false, de1Var2, 28);
                                        if (objB != objF) {
                                            obj3 = objB;
                                            str8 = str6;
                                            r1 = jsonObject3;
                                            jsonObject7 = jsonObject6;
                                            if1Var3 = if1Var2;
                                            ja4Var = (ja4) obj3;
                                            if (!(ja4Var instanceof i01)) {
                                                xs3.a((i01) ja4Var, z2);
                                                Boolean boolA = fn.a(z2);
                                                fu.a((Closeable) r1, (Throwable) null);
                                                return boolA;
                                            }
                                            ja4Var.getClass();
                                            try {
                                                p53 p53Var = ((h81) ((q01) ja4Var).b).d;
                                                String strA = p53Var != null ? p53.a(p53Var) : null;
                                                if (strA == null) {
                                                    xs3.a("Null response body when fetching debug settings", null, 6);
                                                    Boolean boolA2 = fn.a(z2);
                                                    fu.a((Closeable) r1, (Throwable) null);
                                                    return boolA2;
                                                }
                                                boolean zA = vz0.a(ds1.a((JsonObject) new Gson().fromJson(strA, JsonObject.class), str3, str7), obj);
                                                de1Var2.a = if1Var3;
                                                de1Var2.b = str8;
                                                de1Var2.c = jsonObject7;
                                                de1Var2.d = r1;
                                                de1Var2.g = zA;
                                                de1Var2.j = 3;
                                                if1Var3.getClass();
                                                if (a(if1Var3, zA, (r10) de1Var2) != objF) {
                                                    str9 = str8;
                                                    z3 = zA;
                                                    closeable = r1;
                                                    if (z3 || str9 == null) {
                                                        str9 = str7;
                                                    }
                                                    de1Var2.a = jsonObject7;
                                                    de1Var2.b = closeable;
                                                    de1Var2.c = null;
                                                    de1Var2.d = null;
                                                    de1Var2.g = z3;
                                                    de1Var2.j = 4;
                                                    if1Var3.getClass();
                                                    closeable2 = closeable;
                                                    if (a(if1Var3, str9, (r10) de1Var2) == objF) {
                                                    }
                                                    Boolean boolA3 = fn.a(z3);
                                                    fu.a(closeable2, (Throwable) null);
                                                    return boolA3;
                                                }
                                            } catch (Throwable th) {
                                                rr3 rr3VarA = hs3.a();
                                                rr3VarA.e().m = z2;
                                                rr3VarA.a(th);
                                                Boolean boolA4 = fn.a(z2);
                                                fu.a((Closeable) r1, (Throwable) null);
                                                return boolA4;
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        jsonObject2 = jsonObject6;
                                        try {
                                            jsonObject2.b(th);
                                            if (th instanceof la4) {
                                            }
                                        } finally {
                                        }
                                    }
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                jsonObject3 = jsonObjectA2;
                                jsonObject2 = jsonObject3;
                                jsonObject2.b(th);
                                if (th instanceof la4) {
                                }
                            }
                        } else {
                            str4 = str3;
                            z = false;
                            jsonObjectA = hs3.a(s11Var, tv.l(), true);
                            try {
                                defpackage.dm3 dm3Var3 = if1Var5.k;
                                e81Var = new e81();
                                obj2 = obj;
                                ex0 ex0Var3 = if1Var5.i;
                                ex0Var3.getClass();
                                str5 = str2;
                                String str15 = (String) ex0Var3.a("gads:drx_debug:debug_signal_status_url", "https://www.google.com/dfp/debugSignals", yr.o);
                                de1Var2.a = if1Var5;
                                de1Var2.b = r1;
                                de1Var2.c = jsonObjectA;
                                de1Var2.d = jsonObjectA;
                                de1Var2.e = e81Var;
                                de1Var2.f = dm3Var3;
                                de1Var2.j = 5;
                                objA = a(if1Var5, str15, r1, jsonObject7, de1Var2);
                                if (objA != objF) {
                                    jsonObject4 = jsonObjectA;
                                    jsonObject5 = jsonObject4;
                                    dm3Var = dm3Var3;
                                    str10 = r1;
                                    try {
                                        String string2 = ((Uri) objA).toString();
                                        string2.getClass();
                                        f81 f81VarA2 = e81Var.b(string2).a();
                                        ex0 ex0Var4 = if1Var5.i;
                                        ex0Var4.getClass();
                                        a aVar2 = s80.b;
                                        s80 s80VarK2 = s80.k(((s80) ex0Var4.a("gads:drx_debug:timeout_ms", s80.k(u80.s(5, defpackage.w80.e)), yr.j)).W());
                                        de1Var2.a = if1Var5;
                                        de1Var2.b = str10;
                                        de1Var2.c = jsonObject5;
                                        de1Var2.d = jsonObject4;
                                        de1Var2.e = null;
                                        de1Var2.f = null;
                                        de1Var2.j = 6;
                                        z4 = z;
                                        obj4 = obj2;
                                        objB2 = defpackage.dm3.b(dm3Var, f81VarA2, s80VarK2, false, de1Var2, 28);
                                        if (objB2 != objF) {
                                            if1Var4 = if1Var5;
                                            str11 = str10;
                                            r1 = jsonObject4;
                                            jsonObject7 = jsonObject5;
                                            ja4Var2 = (ja4) objB2;
                                            if (!(ja4Var2 instanceof i01)) {
                                                xs3.a((i01) ja4Var2, z4);
                                                Boolean boolA5 = fn.a(z4);
                                                fu.a((Closeable) r1, (Throwable) null);
                                                return boolA5;
                                            }
                                            ja4Var2.getClass();
                                            try {
                                                p53 p53Var2 = ((h81) ((q01) ja4Var2).b).d;
                                                String strA2 = p53Var2 != null ? p53.a(p53Var2) : null;
                                                if (strA2 == null) {
                                                    xs3.a("Null response body when fetching debug settings", null, 6);
                                                    Boolean boolA6 = fn.a(z4);
                                                    fu.a((Closeable) r1, (Throwable) null);
                                                    return boolA6;
                                                }
                                                str12 = str5;
                                                boolean zA2 = vz0.a(ds1.a((JsonObject) new Gson().fromJson(strA2, JsonObject.class), str4, str12), obj4);
                                                de1Var2.a = if1Var4;
                                                de1Var2.b = str11;
                                                de1Var2.c = jsonObject7;
                                                de1Var2.d = r1;
                                                de1Var2.g = zA2;
                                                de1Var2.j = 7;
                                                if1Var4.getClass();
                                                if (a(if1Var4, zA2, (r10) de1Var2) != objF) {
                                                    str13 = str11;
                                                    z5 = zA2;
                                                    closeable3 = r1;
                                                    if (z5 || str13 == null) {
                                                        str13 = str12;
                                                    }
                                                    de1Var2.a = jsonObject7;
                                                    de1Var2.b = closeable3;
                                                    de1Var2.c = null;
                                                    de1Var2.d = null;
                                                    de1Var2.g = z5;
                                                    de1Var2.j = 8;
                                                    if1Var4.getClass();
                                                    closeable4 = closeable3;
                                                    break;
                                                }
                                            } catch (Throwable th4) {
                                                rr3 rr3VarA2 = hs3.a();
                                                rr3VarA2.e().m = z4;
                                                rr3VarA2.a(th4);
                                                Boolean boolA7 = fn.a(z4);
                                                fu.a((Closeable) r1, (Throwable) null);
                                                return boolA7;
                                            }
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        jsonObjectA = jsonObject5;
                                        try {
                                            jsonObjectA.b(th);
                                            if (!(th instanceof la4)) {
                                            }
                                        } finally {
                                            try {
                                                throw th;
                                            } finally {
                                            }
                                        }
                                    }
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                jsonObject4 = jsonObjectA;
                                jsonObjectA.b(th);
                                if (!(th instanceof la4)) {
                                }
                            }
                        }
                        return objF;
                    case 1:
                        defpackage.dm3 dm3Var4 = de1Var2.f;
                        e81 e81Var3 = de1Var2.e;
                        jsonObject3 = de1Var2.d;
                        jsonObject2 = de1Var2.c;
                        String str16 = (String) de1Var2.b;
                        if1Var2 = (if1) de1Var2.a;
                        try {
                            n32.b(objA);
                            e81Var2 = e81Var3;
                            str6 = str16;
                            str2 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                            obj = "1";
                            str3 = "debug_mode";
                            jsonObject6 = jsonObject2;
                            dm3Var2 = dm3Var4;
                            String string3 = ((Uri) objA).toString();
                            string3.getClass();
                            f81 f81VarA3 = e81Var2.b(string3).a();
                            ex0 ex0Var22 = if1Var2.i;
                            ex0Var22.getClass();
                            a aVar3 = s80.b;
                            s80 s80VarK3 = s80.k(((s80) ex0Var22.a("gads:drx_debug:timeout_ms", s80.k(u80.s(5, defpackage.w80.e)), yr.j)).W());
                            de1Var2.a = if1Var2;
                            de1Var2.b = str6;
                            de1Var2.c = jsonObject6;
                            de1Var2.d = jsonObject3;
                            de1Var2.e = null;
                            de1Var2.f = null;
                            de1Var2.j = 2;
                            str7 = str2;
                            z2 = false;
                            objB = defpackage.dm3.b(dm3Var2, f81VarA3, s80VarK3, false, de1Var2, 28);
                            if (objB != objF) {
                            }
                            return objF;
                        } catch (Throwable th7) {
                            th = th7;
                            jsonObject2.b(th);
                            if (th instanceof la4) {
                                if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                    jsonObject2.a(th);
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
                        }
                    case 2:
                        Closeable closeable5 = de1Var2.d;
                        jsonObject7 = de1Var2.c;
                        str8 = (String) de1Var2.b;
                        if1 if1Var6 = (if1) de1Var2.a;
                        n32.b(objA);
                        if1Var3 = if1Var6;
                        obj = "1";
                        str3 = "debug_mode";
                        z2 = false;
                        obj3 = objA;
                        str7 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                        r1 = closeable5;
                        ja4Var = (ja4) obj3;
                        if (!(ja4Var instanceof i01)) {
                        }
                        break;
                    case 3:
                        z3 = de1Var2.g;
                        Closeable closeable6 = de1Var2.d;
                        jsonObject7 = de1Var2.c;
                        String str17 = (String) de1Var2.b;
                        if1Var3 = (if1) de1Var2.a;
                        n32.b(objA);
                        str7 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                        str9 = str17;
                        closeable = closeable6;
                        if (z3) {
                        }
                        str9 = str7;
                        de1Var2.a = jsonObject7;
                        de1Var2.b = closeable;
                        de1Var2.c = null;
                        de1Var2.d = null;
                        de1Var2.g = z3;
                        de1Var2.j = 4;
                        if1Var3.getClass();
                        closeable2 = closeable;
                        if (a(if1Var3, str9, (r10) de1Var2) == objF) {
                        }
                        Boolean boolA32 = fn.a(z3);
                        fu.a(closeable2, (Throwable) null);
                        return boolA32;
                    case 4:
                        z3 = de1Var2.g;
                        Closeable closeable7 = (Closeable) de1Var2.b;
                        n32.b(objA);
                        closeable2 = closeable7;
                        Boolean boolA322 = fn.a(z3);
                        fu.a(closeable2, (Throwable) null);
                        return boolA322;
                    case 5:
                        defpackage.dm3 dm3Var5 = de1Var2.f;
                        e81 e81Var4 = de1Var2.e;
                        jsonObject4 = de1Var2.d;
                        jsonObjectA = de1Var2.c;
                        String str18 = (String) de1Var2.b;
                        if1 if1Var7 = (if1) de1Var2.a;
                        try {
                            n32.b(objA);
                            str5 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                            obj2 = "1";
                            z = false;
                            e81Var = e81Var4;
                            jsonObject5 = jsonObjectA;
                            str10 = str18;
                            dm3Var = dm3Var5;
                            if1Var5 = if1Var7;
                            str4 = "debug_mode";
                            String string22 = ((Uri) objA).toString();
                            string22.getClass();
                            f81 f81VarA22 = e81Var.b(string22).a();
                            ex0 ex0Var42 = if1Var5.i;
                            ex0Var42.getClass();
                            a aVar22 = s80.b;
                            s80 s80VarK22 = s80.k(((s80) ex0Var42.a("gads:drx_debug:timeout_ms", s80.k(u80.s(5, defpackage.w80.e)), yr.j)).W());
                            de1Var2.a = if1Var5;
                            de1Var2.b = str10;
                            de1Var2.c = jsonObject5;
                            de1Var2.d = jsonObject4;
                            de1Var2.e = null;
                            de1Var2.f = null;
                            de1Var2.j = 6;
                            z4 = z;
                            obj4 = obj2;
                            objB2 = defpackage.dm3.b(dm3Var, f81VarA22, s80VarK22, false, de1Var2, 28);
                            if (objB2 != objF) {
                            }
                            return objF;
                        } catch (Throwable th8) {
                            th = th8;
                            jsonObjectA.b(th);
                            if (!(th instanceof la4)) {
                                if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                    jsonObjectA.a(th);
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
                        }
                    case 6:
                        Closeable closeable8 = de1Var2.d;
                        jsonObject7 = de1Var2.c;
                        str11 = (String) de1Var2.b;
                        if1 if1Var8 = (if1) de1Var2.a;
                        n32.b(objA);
                        if1Var4 = if1Var8;
                        str5 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                        str4 = "debug_mode";
                        z4 = false;
                        objB2 = objA;
                        obj4 = "1";
                        r1 = closeable8;
                        ja4Var2 = (ja4) objB2;
                        if (!(ja4Var2 instanceof i01)) {
                        }
                        break;
                    case 7:
                        z5 = de1Var2.g;
                        Closeable closeable9 = de1Var2.d;
                        jsonObject7 = de1Var2.c;
                        String str19 = (String) de1Var2.b;
                        if1Var4 = (if1) de1Var2.a;
                        n32.b(objA);
                        str12 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                        str13 = str19;
                        closeable3 = closeable9;
                        if (z5) {
                        }
                        str13 = str12;
                        de1Var2.a = jsonObject7;
                        de1Var2.b = closeable3;
                        de1Var2.c = null;
                        de1Var2.d = null;
                        de1Var2.g = z5;
                        de1Var2.j = 8;
                        if1Var4.getClass();
                        closeable4 = closeable3;
                        break;
                    case 8:
                        z5 = de1Var2.g;
                        Closeable closeable10 = (Closeable) de1Var2.b;
                        n32.b(objA);
                        closeable4 = closeable10;
                        Boolean boolA8 = fn.a(z5);
                        fu.a(closeable4, (Throwable) null);
                        return boolA8;
                    default:
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            } catch (Throwable th9) {
                th = th9;
                jsonObjectA = jsonObject7;
                jsonObject4 = r1;
            }
        } catch (Throwable th10) {
            th = th10;
            jsonObject2 = jsonObject7;
            jsonObject3 = r1;
            jsonObject2.b(th);
            if (th instanceof la4) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(if1 if1Var, r10 r10Var) {
        ee1 ee1Var;
        ng1 ng1Var;
        if (r10Var instanceof ee1) {
            ee1Var = (ee1) r10Var;
            int i = ee1Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ee1Var.e = i - Integer.MIN_VALUE;
            } else {
                ee1Var = new ee1(if1Var, r10Var);
            }
        }
        Object obj = ee1Var.c;
        Object objF = xz0.f();
        int i2 = ee1Var.e;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = if1Var.x;
            ee1Var.a = if1Var;
            ee1Var.b = ng1Var;
            ee1Var.e = 1;
            if (ng1Var.c(null, ee1Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = ee1Var.b;
            if1 if1Var2 = ee1Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            if1Var = if1Var2;
        }
        try {
            return fn.a(if1Var.l());
        } finally {
            ng1Var.b(null);
        }
    }

    public final Object a(oh2 oh2Var) {
        return d(this, oh2Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, md1 md1Var, r10 r10Var) {
        be1 be1Var;
        ng1 ng1Var;
        if (r10Var instanceof be1) {
            be1Var = (be1) r10Var;
            int i = be1Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                be1Var.g = i - Integer.MIN_VALUE;
            } else {
                be1Var = new be1(this, r10Var);
            }
        }
        Object obj = be1Var.e;
        Object objF = xz0.f();
        int i2 = be1Var.g;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = this.D;
            be1Var.a = this;
            be1Var.b = str;
            be1Var.c = md1Var;
            be1Var.d = ng1Var;
            be1Var.g = 1;
            if (ng1Var.c(null, be1Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = be1Var.d;
            md1Var = be1Var.c;
            str = be1Var.b;
            if1 if1Var = be1Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = if1Var;
        }
        try {
            int size = this.F.size();
            ex0 ex0Var = this.i;
            ex0Var.getClass();
            if (size >= ((Number) ex0Var.a("gads:inspector:max_ad_life_cycles", 1000, yr.f)).intValue()) {
                f01.c("Maximum number of stored ad requests reached. Dropping the current request.", null);
                return j03.a;
            }
            List arrayList = (List) this.G.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.G.put(str, arrayList);
            }
            arrayList.add(md1Var);
            this.F.put(md1Var.d, md1Var);
            return j03.a;
        } finally {
            ng1Var.b(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(if1 if1Var, String str, r10 r10Var) throws Throwable {
        ze1 ze1Var;
        ng1 ng1Var;
        String str2;
        if1 if1Var2;
        ng1 ng1Var2;
        if (r10Var instanceof ze1) {
            ze1Var = (ze1) r10Var;
            int i = ze1Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                ze1Var.f = i - Integer.MIN_VALUE;
            } else {
                ze1Var = new ze1(if1Var, r10Var);
            }
        }
        ze1 ze1Var2 = ze1Var;
        Object obj = ze1Var2.d;
        Object objF = xz0.f();
        int i2 = ze1Var2.f;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = if1Var.x;
                ze1Var2.a = if1Var;
                ze1Var2.b = str;
                ze1Var2.c = ng1Var;
                ze1Var2.f = 1;
                if (ng1Var.c(null, ze1Var2) != objF) {
                    str2 = str;
                    if1Var2 = if1Var;
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1Var2 = (ng1) ze1Var2.a;
                try {
                    n32.b(obj);
                    j03 j03Var = j03.a;
                    ng1Var2.b(null);
                    return j03Var;
                } catch (Throwable th) {
                    th = th;
                    ng1Var = ng1Var2;
                    ng1Var.b(null);
                    throw th;
                }
            }
            ng1 ng1Var3 = ze1Var2.c;
            String str3 = ze1Var2.b;
            if1 if1Var3 = (if1) ze1Var2.a;
            n32.b(obj);
            ng1Var = ng1Var3;
            str2 = str3;
            if1Var2 = if1Var3;
            ze1Var2.a = ng1Var;
            ze1Var2.b = null;
            ze1Var2.c = null;
            ze1Var2.f = 2;
            if (a(if1Var2, null, null, null, null, null, null, str2, null, null, ze1Var2, 447) != objF) {
                ng1Var2 = ng1Var;
                j03 j03Var2 = j03.a;
                ng1Var2.b(null);
                return j03Var2;
            }
            return objF;
        } catch (Throwable th2) {
            th = th2;
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00ae A[Catch: all -> 0x003a, TRY_LEAVE, TryCatch #0 {all -> 0x003a, blocks: (B:14:0x0035, B:43:0x00a8, B:45:0x00ae, B:48:0x00b4, B:50:0x00ba, B:51:0x00d6), top: B:56:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b4 A[Catch: all -> 0x003a, TRY_ENTER, TryCatch #0 {all -> 0x003a, blocks: (B:14:0x0035, B:43:0x00a8, B:45:0x00ae, B:48:0x00b4, B:50:0x00ba, B:51:0x00d6), top: B:56:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(if1 if1Var, vd1 vd1Var, r10 r10Var) throws Throwable {
        af1 af1Var;
        ng1 ng1Var;
        vd1 vd1Var2;
        if1 if1Var2;
        ng1 ng1Var2;
        vd1 vd1Var3;
        if (r10Var instanceof af1) {
            af1Var = (af1) r10Var;
            int i = af1Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                af1Var.f = i - Integer.MIN_VALUE;
            } else {
                af1Var = new af1(if1Var, r10Var);
            }
        }
        af1 af1Var2 = af1Var;
        Object obj = af1Var2.d;
        Object objF = xz0.f();
        int i2 = af1Var2.f;
        try {
            if (i2 == 0) {
                n32.b(obj);
                if (!if1Var.i.a0()) {
                    return j03.a;
                }
                ng1Var = if1Var.x;
                af1Var2.a = if1Var;
                af1Var2.b = vd1Var;
                af1Var2.c = ng1Var;
                af1Var2.f = 1;
                if (ng1Var.c(null, af1Var2) != objF) {
                    vd1Var2 = vd1Var;
                    if1Var2 = if1Var;
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1Var2 = af1Var2.c;
                vd1Var3 = af1Var2.b;
                if1Var2 = af1Var2.a;
                try {
                    n32.b(obj);
                    if (!if1Var2.k()) {
                        j03 j03Var = j03.a;
                        ng1Var2.b(null);
                        return j03Var;
                    }
                    if (if1Var2.l()) {
                        if1Var2.i();
                        ((ed3) if1Var2.f.get()).a();
                        ((ix0) if1Var2.g.get()).a();
                        if1Var2.a(vd1Var3);
                    }
                    j03 j03Var2 = j03.a;
                    ng1Var2.b(null);
                    return j03Var2;
                } catch (Throwable th) {
                    th = th;
                    ng1Var2.b(null);
                    throw th;
                }
            }
            ng1 ng1Var3 = af1Var2.c;
            vd1 vd1Var4 = af1Var2.b;
            if1 if1Var3 = af1Var2.a;
            n32.b(obj);
            ng1Var = ng1Var3;
            vd1Var2 = vd1Var4;
            if1Var2 = if1Var3;
            og1 og1Var = if1Var2.y;
            if (og1Var == null) {
                vz0.l("storedInspectorSettings");
                og1Var = null;
            }
            if (og1Var.y() == vd1Var2) {
                j03 j03Var3 = j03.a;
                ng1Var.b(null);
                return j03Var3;
            }
            af1Var2.a = if1Var2;
            af1Var2.b = vd1Var2;
            af1Var2.c = ng1Var;
            af1Var2.f = 2;
            if (a(if1Var2, null, null, vd1Var2, null, null, null, null, null, null, af1Var2, 507) != objF) {
                ng1Var2 = ng1Var;
                vd1Var3 = vd1Var2;
                if (!if1Var2.k()) {
                }
            }
            return objF;
        } catch (Throwable th2) {
            th = th2;
            ng1Var2 = ng1Var;
            ng1Var2.b(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00af A[Catch: all -> 0x003a, TRY_LEAVE, TryCatch #1 {all -> 0x003a, blocks: (B:14:0x0035, B:34:0x00a9, B:36:0x00af, B:39:0x00b5, B:42:0x00bb, B:44:0x00c0, B:47:0x00c6, B:48:0x00ca, B:50:0x00d0, B:52:0x00d4, B:53:0x00d8, B:57:0x00ff, B:54:0x00e3, B:56:0x00e9), top: B:68:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b5 A[Catch: all -> 0x003a, TRY_ENTER, TryCatch #1 {all -> 0x003a, blocks: (B:14:0x0035, B:34:0x00a9, B:36:0x00af, B:39:0x00b5, B:42:0x00bb, B:44:0x00c0, B:47:0x00c6, B:48:0x00ca, B:50:0x00d0, B:52:0x00d4, B:53:0x00d8, B:57:0x00ff, B:54:0x00e3, B:56:0x00e9), top: B:68:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e3 A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:14:0x0035, B:34:0x00a9, B:36:0x00af, B:39:0x00b5, B:42:0x00bb, B:44:0x00c0, B:47:0x00c6, B:48:0x00ca, B:50:0x00d0, B:52:0x00d4, B:53:0x00d8, B:57:0x00ff, B:54:0x00e3, B:56:0x00e9), top: B:68:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(if1 if1Var, boolean z, r10 r10Var) throws Throwable {
        bf1 bf1Var;
        ng1 ng1Var;
        if1 if1Var2;
        boolean z2;
        ng1 ng1Var2;
        if (r10Var instanceof bf1) {
            bf1Var = (bf1) r10Var;
            int i = bf1Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                bf1Var.f = i - Integer.MIN_VALUE;
            } else {
                bf1Var = new bf1(if1Var, r10Var);
            }
        }
        bf1 bf1Var2 = bf1Var;
        Object obj = bf1Var2.d;
        Object objF = xz0.f();
        int i2 = bf1Var2.f;
        try {
            if (i2 == 0) {
                n32.b(obj);
                if (if1Var.i.a0()) {
                    ex0 ex0Var = if1Var.i;
                    ex0Var.getClass();
                    if (((Boolean) ex0Var.a("gads:inspector:linked_device_enable_inspector", Boolean.TRUE, yr.b)).booleanValue()) {
                        ng1Var = if1Var.x;
                        bf1Var2.a = if1Var;
                        bf1Var2.b = ng1Var;
                        bf1Var2.c = z;
                        bf1Var2.f = 1;
                        if (ng1Var.c(null, bf1Var2) != objF) {
                            if1Var2 = if1Var;
                            z2 = z;
                        }
                        return objF;
                    }
                }
                return j03.a;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                z2 = bf1Var2.c;
                ng1Var2 = bf1Var2.b;
                if1Var2 = bf1Var2.a;
                try {
                    n32.b(obj);
                    if (!if1Var2.k()) {
                        j03 j03Var = j03.a;
                        ng1Var2.b(null);
                        return j03Var;
                    }
                    if (!if1Var2.z && z2) {
                        if1Var2.i();
                    }
                    if (z2) {
                        og1 og1Var = if1Var2.y;
                        if (og1Var == null) {
                            vz0.l("storedInspectorSettings");
                            og1Var = null;
                        }
                        if (!og1Var.B()) {
                            og1 og1Var2 = if1Var2.y;
                            if (og1Var2 == null) {
                                vz0.l("storedInspectorSettings");
                                og1Var2 = null;
                            }
                            vd1 vd1VarY = og1Var2.y();
                            vd1VarY.getClass();
                            if1Var2.a(vd1VarY);
                        } else if (!if1Var2.l()) {
                            ((ed3) if1Var2.f.get()).a();
                            ((ix0) if1Var2.g.get()).a();
                        }
                    }
                    j03 j03Var2 = j03.a;
                    ng1Var2.b(null);
                    return j03Var2;
                } catch (Throwable th) {
                    th = th;
                    ng1Var2.b(null);
                    throw th;
                }
            }
            z2 = bf1Var2.c;
            ng1 ng1Var3 = bf1Var2.b;
            if1 if1Var3 = bf1Var2.a;
            n32.b(obj);
            ng1Var = ng1Var3;
            if1Var2 = if1Var3;
            Boolean boolA = fn.a(z2);
            bf1Var2.a = if1Var2;
            bf1Var2.b = ng1Var;
            bf1Var2.c = z2;
            bf1Var2.f = 2;
            if (a(if1Var2, null, boolA, null, null, null, null, null, null, null, bf1Var2, 509) != objF) {
                ng1Var2 = ng1Var;
                if (!if1Var2.k()) {
                }
            }
            return objF;
        } catch (Throwable th2) {
            th = th2;
            ng1Var2 = ng1Var;
            ng1Var2.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a5, code lost:
    
        if (a(r3, null, null, null, null, null, null, null, null, r12, r13, 255) == r2) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(if1 if1Var, JsonObject jsonObject, r10 r10Var) throws Throwable {
        cf1 cf1Var;
        ng1 ng1Var;
        if1 if1Var2;
        JsonObject jsonObject2;
        ng1 ng1Var2;
        if1 if1Var3;
        if (r10Var instanceof cf1) {
            cf1Var = (cf1) r10Var;
            int i = cf1Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                cf1Var.f = i - Integer.MIN_VALUE;
            } else {
                cf1Var = new cf1(if1Var, r10Var);
            }
        }
        cf1 cf1Var2 = cf1Var;
        Object obj = cf1Var2.d;
        Object objF = xz0.f();
        int i2 = cf1Var2.f;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = if1Var.x;
                cf1Var2.a = if1Var;
                cf1Var2.b = jsonObject;
                cf1Var2.c = ng1Var;
                cf1Var2.f = 1;
                if (ng1Var.c(null, cf1Var2) != objF) {
                    if1Var2 = if1Var;
                    jsonObject2 = jsonObject;
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1Var2 = (ng1) cf1Var2.b;
                if1Var3 = cf1Var2.a;
                try {
                    n32.b(obj);
                    if (if1Var3.l() && !if1Var3.z) {
                        if1Var3.i();
                    }
                    j03 j03Var = j03.a;
                    ng1Var2.b(null);
                    return j03Var;
                } catch (Throwable th) {
                    th = th;
                    ng1Var2.b(null);
                    throw th;
                }
            }
            ng1 ng1Var3 = cf1Var2.c;
            JsonObject jsonObject3 = (JsonObject) cf1Var2.b;
            if1 if1Var4 = cf1Var2.a;
            n32.b(obj);
            ng1Var = ng1Var3;
            jsonObject2 = jsonObject3;
            if1Var2 = if1Var4;
            if1Var2.A = jsonObject2;
            boolean zA = ds1.a(jsonObject2, "is_globally_allowlisted", false);
            og1 og1Var = if1Var2.y;
            if (og1Var == null) {
                vz0.l("storedInspectorSettings");
                og1Var = null;
            }
            if (zA != og1Var.z()) {
                Boolean boolA = fn.a(zA);
                cf1Var2.a = if1Var2;
                cf1Var2.b = ng1Var;
                cf1Var2.c = null;
                cf1Var2.f = 2;
            }
            ng1Var2 = ng1Var;
            if1Var3 = if1Var2;
            if (if1Var3.l()) {
                if1Var3.i();
            }
            j03 j03Var2 = j03.a;
            ng1Var2.b(null);
            return j03Var2;
        } catch (Throwable th2) {
            th = th2;
            ng1Var2 = ng1Var;
            ng1Var2.b(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(int i, r10 r10Var) {
        ff1 ff1Var;
        ng1 ng1Var;
        if (r10Var instanceof ff1) {
            ff1Var = (ff1) r10Var;
            int i2 = ff1Var.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ff1Var.f = i2 - Integer.MIN_VALUE;
            } else {
                ff1Var = new ff1(this, r10Var);
            }
        }
        Object obj = ff1Var.d;
        Object objF = xz0.f();
        int i3 = ff1Var.f;
        if (i3 == 0) {
            n32.b(obj);
            ng1Var = this.D;
            ff1Var.a = this;
            ff1Var.b = ng1Var;
            ff1Var.c = i;
            ff1Var.f = 1;
            if (ng1Var.c(null, ff1Var) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = ff1Var.c;
            ng1 ng1Var2 = ff1Var.b;
            if1 if1Var = ff1Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = if1Var;
        }
        try {
            long j = i;
            long j2 = this.E + j;
            ex0 ex0Var = this.i;
            ex0Var.getClass();
            if (j2 >= ((Number) ex0Var.a("gads:inspector:max_ad_response_logs_bytes", 20971520L, yr.d)).longValue()) {
                return fn.a(false);
            }
            this.E += j;
            return fn.a(true);
        } finally {
            ng1Var.b(null);
        }
    }

    public final void a(vd1 vd1Var) {
        int iOrdinal = vd1Var.ordinal();
        if (iOrdinal == 1) {
            ((ed3) this.f.get()).b();
        } else {
            if (iOrdinal != 2) {
                return;
            }
            ((ix0) this.g.get()).b();
        }
    }

    public static Object a(if1 if1Var, String str, Long l, gk3 gk3Var) {
        if1Var.getClass();
        return a(if1Var, null, null, null, str, l, null, null, null, null, gk3Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(if1 if1Var, Boolean bool, Boolean bool2, vd1 vd1Var, String str, Long l, String str2, String str3, String str4, Boolean bool3, r10 r10Var) throws Throwable {
        gf1 gf1Var;
        ng1 ng1Var;
        Boolean bool4;
        vd1 vd1Var2;
        String str5;
        Long l2;
        String str6;
        String str7;
        String str8;
        Boolean bool5;
        Boolean bool6;
        if1 if1Var2;
        ng1 ng1Var2;
        if (r10Var instanceof gf1) {
            gf1Var = (gf1) r10Var;
            int i = gf1Var.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                gf1Var.n = i - Integer.MIN_VALUE;
            } else {
                gf1Var = new gf1(if1Var, r10Var);
            }
        }
        Object obj = gf1Var.l;
        Object objF = xz0.f();
        int i2 = gf1Var.n;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = if1Var.x;
                gf1Var.a = if1Var;
                gf1Var.b = bool;
                bool4 = bool2;
                gf1Var.c = bool4;
                vd1Var2 = vd1Var;
                gf1Var.d = vd1Var2;
                str5 = str;
                gf1Var.e = str5;
                l2 = l;
                gf1Var.f = l2;
                str6 = str2;
                gf1Var.g = str6;
                str7 = str3;
                gf1Var.h = str7;
                gf1Var.i = str4;
                gf1Var.j = bool3;
                gf1Var.k = ng1Var;
                gf1Var.n = 1;
                if (ng1Var.c(null, gf1Var) != objF) {
                    str8 = str4;
                    bool5 = bool;
                    bool6 = bool3;
                    if1Var2 = if1Var;
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1Var2 = (ng1) gf1Var.a;
                try {
                    n32.b(obj);
                    j03 j03Var = j03.a;
                    ng1Var2.b(null);
                    return j03Var;
                } catch (Throwable th) {
                    th = th;
                    ng1Var = ng1Var2;
                    ng1Var.b(null);
                    throw th;
                }
            }
            ng1 ng1Var3 = gf1Var.k;
            bool6 = gf1Var.j;
            str8 = gf1Var.i;
            String str9 = gf1Var.h;
            String str10 = gf1Var.g;
            Long l3 = gf1Var.f;
            String str11 = gf1Var.e;
            vd1 vd1Var3 = gf1Var.d;
            Boolean bool7 = gf1Var.c;
            bool5 = gf1Var.b;
            if1Var2 = (if1) gf1Var.a;
            n32.b(obj);
            str7 = str9;
            bool4 = bool7;
            str6 = str10;
            vd1Var2 = vd1Var3;
            l2 = l3;
            str5 = str11;
            ng1Var = ng1Var3;
            gf1Var.a = ng1Var;
            gf1Var.b = null;
            gf1Var.c = null;
            gf1Var.d = null;
            gf1Var.e = null;
            gf1Var.f = null;
            gf1Var.g = null;
            gf1Var.h = null;
            gf1Var.i = null;
            gf1Var.j = null;
            gf1Var.k = null;
            gf1Var.n = 2;
            if (if1Var2.a(bool5, bool4, vd1Var2, str5, l2, str6, str7, str8, bool6, gf1Var) != objF) {
                ng1Var2 = ng1Var;
                j03 j03Var2 = j03.a;
                ng1Var2.b(null);
                return j03Var2;
            }
            return objF;
        } catch (Throwable th2) {
            th = th2;
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Boolean bool, Boolean bool2, vd1 vd1Var, String str, Long l, String str2, String str3, String str4, Boolean bool3, r10 r10Var) {
        hf1 hf1Var;
        boolean zB;
        boolean zA;
        long jD;
        String strX;
        String strV;
        String strE;
        boolean z;
        if (r10Var instanceof hf1) {
            hf1Var = (hf1) r10Var;
            int i = hf1Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                hf1Var.d = i - Integer.MIN_VALUE;
            } else {
                hf1Var = new hf1(this, r10Var);
            }
        }
        Object objA = hf1Var.b;
        Object objF = xz0.f();
        int i2 = hf1Var.d;
        if (i2 == 0) {
            n32.b(objA);
            qg1 qg1Var = this.l;
            ag agVarF = og1.F();
            agVarF.getClass();
            agVarF.getClass();
            if (bool != null) {
                zB = bool.booleanValue();
            } else {
                og1 og1Var = this.y;
                if (og1Var == null) {
                    vz0.l("storedInspectorSettings");
                    og1Var = null;
                }
                zB = og1Var.B();
            }
            agVarF.q(zB);
            if (bool2 != null) {
                zA = bool2.booleanValue();
            } else {
                og1 og1Var2 = this.y;
                if (og1Var2 == null) {
                    vz0.l("storedInspectorSettings");
                    og1Var2 = null;
                }
                zA = og1Var2.A();
            }
            agVarF.n(zA);
            if (vd1Var == null) {
                og1 og1Var3 = this.y;
                if (og1Var3 == null) {
                    vz0.l("storedInspectorSettings");
                    og1Var3 = null;
                }
                vd1Var = og1Var3.y();
                vd1Var.getClass();
            }
            vd1Var.getClass();
            agVarF.i(vd1Var);
            if (l != null) {
                jD = l.longValue();
            } else {
                og1 og1Var4 = this.y;
                if (og1Var4 == null) {
                    vz0.l("storedInspectorSettings");
                    og1Var4 = null;
                }
                jD = og1Var4.D();
            }
            agVarF.h(jD);
            if (str == null) {
                og1 og1Var5 = this.y;
                if (og1Var5 == null) {
                    vz0.l("storedInspectorSettings");
                    og1Var5 = null;
                }
                str = og1Var5.C();
                str.getClass();
            }
            str.getClass();
            agVarF.p(str);
            if (str2 == null) {
                og1 og1Var6 = this.y;
                if (og1Var6 == null) {
                    vz0.l("storedInspectorSettings");
                    og1Var6 = null;
                }
                strX = og1Var6.x();
                strX.getClass();
            } else {
                strX = str2;
            }
            strX.getClass();
            agVarF.m(strX);
            if (str3 == null) {
                og1 og1Var7 = this.y;
                if (og1Var7 == null) {
                    vz0.l("storedInspectorSettings");
                    og1Var7 = null;
                }
                strV = og1Var7.v();
                strV.getClass();
            } else {
                strV = str3;
            }
            strV.getClass();
            agVarF.j(strV);
            if (str4 == null) {
                og1 og1Var8 = this.y;
                if (og1Var8 == null) {
                    vz0.l("storedInspectorSettings");
                    og1Var8 = null;
                }
                strE = og1Var8.E();
                strE.getClass();
            } else {
                strE = str4;
            }
            strE.getClass();
            agVarF.r(strE);
            if (bool3 != null) {
                z = bool3.booleanValue();
            } else {
                og1 og1Var9 = this.y;
                if (og1Var9 == null) {
                    vz0.l("storedInspectorSettings");
                    og1Var9 = null;
                }
                z = og1Var9.z();
            }
            agVarF.l(z);
            vz0 vz0VarB = agVarF.b();
            vz0VarB.getClass();
            hf1Var.a = this;
            hf1Var.d = 1;
            objA = ((defpackage.n40) qg1Var.a.get()).a(new pg1((og1) vz0VarB, null), hf1Var);
            if (objA == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = hf1Var.a;
            n32.b(objA);
        }
        this.y = (og1) objA;
        return j03.a;
    }

    public static /* synthetic */ Object a(if1 if1Var, Boolean bool, Boolean bool2, vd1 vd1Var, String str, Long l, String str2, String str3, String str4, Boolean bool3, r10 r10Var, int i) {
        if ((i & 1) != 0) {
            bool = null;
        }
        if ((i & 2) != 0) {
            bool2 = null;
        }
        if ((i & 4) != 0) {
            vd1Var = null;
        }
        if ((i & 8) != 0) {
            str = null;
        }
        if ((i & 16) != 0) {
            l = null;
        }
        if ((i & 32) != 0) {
            str2 = null;
        }
        if ((i & 64) != 0) {
            str3 = null;
        }
        if ((i & 128) != 0) {
            str4 = null;
        }
        if ((i & 256) != 0) {
            bool3 = null;
        }
        return if1Var.a(bool, bool2, vd1Var, str, l, str2, str3, str4, bool3, r10Var);
    }
}
