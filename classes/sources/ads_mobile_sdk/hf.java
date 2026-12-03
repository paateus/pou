package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import android.content.Context;
import android.os.SystemClock;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.common.AdFormat;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.initialization.AdapterInitializationConfig;
import com.google.android.libraries.ads.mobile.sdk.initialization.AdapterStatus;
import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig;
import com.google.android.libraries.ads.mobile.sdk.initialization.OnAdapterInitializationCompleteListener;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.AdapterVersionData;
import com.google.common.collect.Comparators;
import defpackage.d94;
import defpackage.ja4;
import defpackage.l64;
import defpackage.la4;
import defpackage.ng1;
import defpackage.pv3;
import java.io.Closeable;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class hf {
    public static final List A = tv.o(new String[]{"com.google.ads.mediation.admob.AdMobAdapter", "com.google.ads.mediation.admob.AdMobCustomTabsAdapter"});
    public final o20 a;
    public final a20 b;
    public final Context c;
    public final l64 d;
    public final pv3 e;
    public final f0 f;
    public final pn g;
    public final d94 h;
    public final ex0 i;
    public final g83 j;
    public final ja1 k;
    public final ng1 l;
    public final LinkedHashMap m;
    public final LinkedHashMap n;
    public long o;
    public AdapterStatus p;
    public long q;
    public long r;
    public int s;
    public long t;
    public final ng1 u;
    public final LinkedHashSet v;
    public final LinkedHashSet w;
    public Set x;
    public final AtomicBoolean y;
    public final defpackage.dx z;

    public hf(o20 o20Var, a20 a20Var, Context context, l64 l64Var, pv3 pv3Var, f0 f0Var, pn pnVar, d94 d94Var, ex0 ex0Var, g83 g83Var, ja1 ja1Var) {
        o20Var.getClass();
        a20Var.getClass();
        context.getClass();
        l64Var.getClass();
        pv3Var.getClass();
        f0Var.getClass();
        pnVar.getClass();
        d94Var.getClass();
        ex0Var.getClass();
        g83Var.getClass();
        ja1Var.getClass();
        this.a = o20Var;
        this.b = a20Var;
        this.c = context;
        this.d = l64Var;
        this.e = pv3Var;
        this.f = f0Var;
        this.g = pnVar;
        this.h = d94Var;
        this.i = ex0Var;
        this.j = g83Var;
        this.k = ja1Var;
        this.l = tg1.b(false, 1, (Object) null);
        this.m = new LinkedHashMap();
        this.n = new LinkedHashMap();
        a aVar = s80.b;
        this.o = aVar.c();
        this.p = defpackage.vw3.b(null, null, 7);
        this.q = aVar.c();
        this.r = aVar.c();
        this.t = aVar.c();
        this.u = tg1.b(false, 1, (Object) null);
        this.v = new LinkedHashSet();
        this.w = new LinkedHashSet();
        this.y = new AtomicBoolean(false);
        this.z = j21.b((b21) null, 1, (Object) null);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x036c A[Catch: all -> 0x0126, TryCatch #3 {all -> 0x0126, blocks: (B:34:0x011e, B:162:0x04c7, B:164:0x04f9, B:39:0x0141, B:138:0x0429, B:134:0x03f9, B:80:0x0289, B:82:0x028e, B:88:0x029c, B:90:0x02a8, B:91:0x02e4, B:93:0x02ea, B:94:0x02fb, B:95:0x02fe, B:96:0x0303, B:97:0x0304, B:105:0x031b, B:98:0x0307, B:99:0x030a, B:100:0x030d, B:101:0x0310, B:102:0x0313, B:103:0x0316, B:104:0x0319, B:106:0x031f, B:107:0x0350, B:109:0x036c, B:111:0x0374, B:114:0x037d, B:116:0x0384, B:118:0x038f, B:120:0x03a1, B:122:0x03ab, B:117:0x0389, B:85:0x0294, B:86:0x0298, B:79:0x0283), top: B:372:0x002e, inners: #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0384 A[Catch: all -> 0x0126, TryCatch #3 {all -> 0x0126, blocks: (B:34:0x011e, B:162:0x04c7, B:164:0x04f9, B:39:0x0141, B:138:0x0429, B:134:0x03f9, B:80:0x0289, B:82:0x028e, B:88:0x029c, B:90:0x02a8, B:91:0x02e4, B:93:0x02ea, B:94:0x02fb, B:95:0x02fe, B:96:0x0303, B:97:0x0304, B:105:0x031b, B:98:0x0307, B:99:0x030a, B:100:0x030d, B:101:0x0310, B:102:0x0313, B:103:0x0316, B:104:0x0319, B:106:0x031f, B:107:0x0350, B:109:0x036c, B:111:0x0374, B:114:0x037d, B:116:0x0384, B:118:0x038f, B:120:0x03a1, B:122:0x03ab, B:117:0x0389, B:85:0x0294, B:86:0x0298, B:79:0x0283), top: B:372:0x002e, inners: #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0389 A[Catch: all -> 0x0126, TryCatch #3 {all -> 0x0126, blocks: (B:34:0x011e, B:162:0x04c7, B:164:0x04f9, B:39:0x0141, B:138:0x0429, B:134:0x03f9, B:80:0x0289, B:82:0x028e, B:88:0x029c, B:90:0x02a8, B:91:0x02e4, B:93:0x02ea, B:94:0x02fb, B:95:0x02fe, B:96:0x0303, B:97:0x0304, B:105:0x031b, B:98:0x0307, B:99:0x030a, B:100:0x030d, B:101:0x0310, B:102:0x0313, B:103:0x0316, B:104:0x0319, B:106:0x031f, B:107:0x0350, B:109:0x036c, B:111:0x0374, B:114:0x037d, B:116:0x0384, B:118:0x038f, B:120:0x03a1, B:122:0x03ab, B:117:0x0389, B:85:0x0294, B:86:0x0298, B:79:0x0283), top: B:372:0x002e, inners: #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03a1 A[Catch: all -> 0x0126, TryCatch #3 {all -> 0x0126, blocks: (B:34:0x011e, B:162:0x04c7, B:164:0x04f9, B:39:0x0141, B:138:0x0429, B:134:0x03f9, B:80:0x0289, B:82:0x028e, B:88:0x029c, B:90:0x02a8, B:91:0x02e4, B:93:0x02ea, B:94:0x02fb, B:95:0x02fe, B:96:0x0303, B:97:0x0304, B:105:0x031b, B:98:0x0307, B:99:0x030a, B:100:0x030d, B:101:0x0310, B:102:0x0313, B:103:0x0316, B:104:0x0319, B:106:0x031f, B:107:0x0350, B:109:0x036c, B:111:0x0374, B:114:0x037d, B:116:0x0384, B:118:0x038f, B:120:0x03a1, B:122:0x03ab, B:117:0x0389, B:85:0x0294, B:86:0x0298, B:79:0x0283), top: B:372:0x002e, inners: #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x03ab A[Catch: all -> 0x0126, TRY_LEAVE, TryCatch #3 {all -> 0x0126, blocks: (B:34:0x011e, B:162:0x04c7, B:164:0x04f9, B:39:0x0141, B:138:0x0429, B:134:0x03f9, B:80:0x0289, B:82:0x028e, B:88:0x029c, B:90:0x02a8, B:91:0x02e4, B:93:0x02ea, B:94:0x02fb, B:95:0x02fe, B:96:0x0303, B:97:0x0304, B:105:0x031b, B:98:0x0307, B:99:0x030a, B:100:0x030d, B:101:0x0310, B:102:0x0313, B:103:0x0316, B:104:0x0319, B:106:0x031f, B:107:0x0350, B:109:0x036c, B:111:0x0374, B:114:0x037d, B:116:0x0384, B:118:0x038f, B:120:0x03a1, B:122:0x03ab, B:117:0x0389, B:85:0x0294, B:86:0x0298, B:79:0x0283), top: B:372:0x002e, inners: #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0421  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0452 A[Catch: all -> 0x04af, TryCatch #7 {all -> 0x04af, blocks: (B:142:0x0448, B:143:0x044c, B:145:0x0452, B:148:0x0463, B:150:0x047b), top: B:379:0x0448 }] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x04f9 A[Catch: all -> 0x0126, TRY_LEAVE, TryCatch #3 {all -> 0x0126, blocks: (B:34:0x011e, B:162:0x04c7, B:164:0x04f9, B:39:0x0141, B:138:0x0429, B:134:0x03f9, B:80:0x0289, B:82:0x028e, B:88:0x029c, B:90:0x02a8, B:91:0x02e4, B:93:0x02ea, B:94:0x02fb, B:95:0x02fe, B:96:0x0303, B:97:0x0304, B:105:0x031b, B:98:0x0307, B:99:0x030a, B:100:0x030d, B:101:0x0310, B:102:0x0313, B:103:0x0316, B:104:0x0319, B:106:0x031f, B:107:0x0350, B:109:0x036c, B:111:0x0374, B:114:0x037d, B:116:0x0384, B:118:0x038f, B:120:0x03a1, B:122:0x03ab, B:117:0x0389, B:85:0x0294, B:86:0x0298, B:79:0x0283), top: B:372:0x002e, inners: #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0532  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0550 A[Catch: all -> 0x055c, TryCatch #25 {all -> 0x055c, blocks: (B:179:0x0549, B:181:0x0550, B:183:0x0554, B:185:0x0558, B:188:0x055f, B:190:0x0563, B:192:0x0567, B:194:0x056b, B:195:0x056c, B:196:0x0571, B:197:0x0572, B:198:0x0579, B:199:0x057a, B:200:0x0581, B:201:0x0582), top: B:405:0x0549 }] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0582 A[Catch: all -> 0x055c, TRY_LEAVE, TryCatch #25 {all -> 0x055c, blocks: (B:179:0x0549, B:181:0x0550, B:183:0x0554, B:185:0x0558, B:188:0x055f, B:190:0x0563, B:192:0x0567, B:194:0x056b, B:195:0x056c, B:196:0x0571, B:197:0x0572, B:198:0x0579, B:199:0x057a, B:200:0x0581, B:201:0x0582), top: B:405:0x0549 }] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x05cc A[Catch: all -> 0x05e1, TryCatch #0 {all -> 0x05e1, blocks: (B:213:0x05c2, B:215:0x05cc, B:218:0x05e5), top: B:368:0x05c2 }] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0629 A[Catch: all -> 0x00dc, TryCatch #26 {all -> 0x00dc, blocks: (B:26:0x00ce, B:235:0x0624, B:237:0x0629, B:241:0x0632, B:242:0x0636, B:31:0x00f9, B:234:0x061e), top: B:372:0x002e, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x064e A[Catch: all -> 0x00b1, TryCatch #10 {all -> 0x00b1, blocks: (B:21:0x00a5, B:288:0x078a, B:291:0x0796, B:292:0x079a, B:248:0x0642, B:250:0x064e, B:251:0x068a, B:253:0x0690, B:254:0x06a1, B:255:0x06a4, B:256:0x06a9, B:257:0x06aa, B:265:0x06c1, B:258:0x06ad, B:259:0x06b0, B:260:0x06b3, B:261:0x06b6, B:262:0x06b9, B:263:0x06bc, B:264:0x06bf, B:266:0x06c5, B:267:0x06f6, B:269:0x0713, B:271:0x071b, B:274:0x0726, B:276:0x072d, B:279:0x073d, B:281:0x074d, B:283:0x0757, B:278:0x0736, B:287:0x0784), top: B:372:0x002e, inners: #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0713 A[Catch: all -> 0x00b1, TryCatch #10 {all -> 0x00b1, blocks: (B:21:0x00a5, B:288:0x078a, B:291:0x0796, B:292:0x079a, B:248:0x0642, B:250:0x064e, B:251:0x068a, B:253:0x0690, B:254:0x06a1, B:255:0x06a4, B:256:0x06a9, B:257:0x06aa, B:265:0x06c1, B:258:0x06ad, B:259:0x06b0, B:260:0x06b3, B:261:0x06b6, B:262:0x06b9, B:263:0x06bc, B:264:0x06bf, B:266:0x06c5, B:267:0x06f6, B:269:0x0713, B:271:0x071b, B:274:0x0726, B:276:0x072d, B:279:0x073d, B:281:0x074d, B:283:0x0757, B:278:0x0736, B:287:0x0784), top: B:372:0x002e, inners: #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:276:0x072d A[Catch: all -> 0x00b1, TryCatch #10 {all -> 0x00b1, blocks: (B:21:0x00a5, B:288:0x078a, B:291:0x0796, B:292:0x079a, B:248:0x0642, B:250:0x064e, B:251:0x068a, B:253:0x0690, B:254:0x06a1, B:255:0x06a4, B:256:0x06a9, B:257:0x06aa, B:265:0x06c1, B:258:0x06ad, B:259:0x06b0, B:260:0x06b3, B:261:0x06b6, B:262:0x06b9, B:263:0x06bc, B:264:0x06bf, B:266:0x06c5, B:267:0x06f6, B:269:0x0713, B:271:0x071b, B:274:0x0726, B:276:0x072d, B:279:0x073d, B:281:0x074d, B:283:0x0757, B:278:0x0736, B:287:0x0784), top: B:372:0x002e, inners: #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0736 A[Catch: all -> 0x00b1, TryCatch #10 {all -> 0x00b1, blocks: (B:21:0x00a5, B:288:0x078a, B:291:0x0796, B:292:0x079a, B:248:0x0642, B:250:0x064e, B:251:0x068a, B:253:0x0690, B:254:0x06a1, B:255:0x06a4, B:256:0x06a9, B:257:0x06aa, B:265:0x06c1, B:258:0x06ad, B:259:0x06b0, B:260:0x06b3, B:261:0x06b6, B:262:0x06b9, B:263:0x06bc, B:264:0x06bf, B:266:0x06c5, B:267:0x06f6, B:269:0x0713, B:271:0x071b, B:274:0x0726, B:276:0x072d, B:279:0x073d, B:281:0x074d, B:283:0x0757, B:278:0x0736, B:287:0x0784), top: B:372:0x002e, inners: #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:281:0x074d A[Catch: all -> 0x00b1, TryCatch #10 {all -> 0x00b1, blocks: (B:21:0x00a5, B:288:0x078a, B:291:0x0796, B:292:0x079a, B:248:0x0642, B:250:0x064e, B:251:0x068a, B:253:0x0690, B:254:0x06a1, B:255:0x06a4, B:256:0x06a9, B:257:0x06aa, B:265:0x06c1, B:258:0x06ad, B:259:0x06b0, B:260:0x06b3, B:261:0x06b6, B:262:0x06b9, B:263:0x06bc, B:264:0x06bf, B:266:0x06c5, B:267:0x06f6, B:269:0x0713, B:271:0x071b, B:274:0x0726, B:276:0x072d, B:279:0x073d, B:281:0x074d, B:283:0x0757, B:278:0x0736, B:287:0x0784), top: B:372:0x002e, inners: #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0757 A[Catch: all -> 0x00b1, TRY_LEAVE, TryCatch #10 {all -> 0x00b1, blocks: (B:21:0x00a5, B:288:0x078a, B:291:0x0796, B:292:0x079a, B:248:0x0642, B:250:0x064e, B:251:0x068a, B:253:0x0690, B:254:0x06a1, B:255:0x06a4, B:256:0x06a9, B:257:0x06aa, B:265:0x06c1, B:258:0x06ad, B:259:0x06b0, B:260:0x06b3, B:261:0x06b6, B:262:0x06b9, B:263:0x06bc, B:264:0x06bf, B:266:0x06c5, B:267:0x06f6, B:269:0x0713, B:271:0x071b, B:274:0x0726, B:276:0x072d, B:279:0x073d, B:281:0x074d, B:283:0x0757, B:278:0x0736, B:287:0x0784), top: B:372:0x002e, inners: #22 }] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x079e  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x07cf  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x07f2  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x07fd A[Catch: all -> 0x0854, TryCatch #21 {all -> 0x0854, blocks: (B:303:0x07f3, B:304:0x07f7, B:306:0x07fd, B:309:0x080e, B:311:0x0826, B:315:0x085b), top: B:399:0x07f3, outer: #24 }] */
    /* JADX WARN: Removed duplicated region for block: B:321:0x089c A[Catch: all -> 0x08d5, TRY_LEAVE, TryCatch #23 {all -> 0x08d5, blocks: (B:319:0x086a, B:321:0x089c), top: B:403:0x086a }] */
    /* JADX WARN: Removed duplicated region for block: B:326:0x08d8  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x08fb A[Catch: all -> 0x0907, TryCatch #19 {all -> 0x0907, blocks: (B:341:0x08f4, B:343:0x08fb, B:345:0x08ff, B:347:0x0903, B:350:0x090a, B:352:0x090e, B:354:0x0912, B:356:0x0916, B:357:0x0917, B:358:0x091c, B:359:0x091d, B:360:0x0924, B:361:0x0925, B:362:0x092c, B:363:0x092d), top: B:396:0x08f4 }] */
    /* JADX WARN: Removed duplicated region for block: B:363:0x092d A[Catch: all -> 0x0907, TRY_LEAVE, TryCatch #19 {all -> 0x0907, blocks: (B:341:0x08f4, B:343:0x08fb, B:345:0x08ff, B:347:0x0903, B:350:0x090a, B:352:0x090e, B:354:0x0912, B:356:0x0916, B:357:0x0917, B:358:0x091c, B:359:0x091d, B:360:0x0924, B:361:0x0925, B:362:0x092c, B:363:0x092d), top: B:396:0x08f4 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0230 A[Catch: all -> 0x0245, TryCatch #17 {all -> 0x0245, blocks: (B:62:0x021e, B:64:0x0230, B:67:0x0249), top: B:392:0x021e, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x028e A[Catch: all -> 0x0126, TryCatch #3 {all -> 0x0126, blocks: (B:34:0x011e, B:162:0x04c7, B:164:0x04f9, B:39:0x0141, B:138:0x0429, B:134:0x03f9, B:80:0x0289, B:82:0x028e, B:88:0x029c, B:90:0x02a8, B:91:0x02e4, B:93:0x02ea, B:94:0x02fb, B:95:0x02fe, B:96:0x0303, B:97:0x0304, B:105:0x031b, B:98:0x0307, B:99:0x030a, B:100:0x030d, B:101:0x0310, B:102:0x0313, B:103:0x0316, B:104:0x0319, B:106:0x031f, B:107:0x0350, B:109:0x036c, B:111:0x0374, B:114:0x037d, B:116:0x0384, B:118:0x038f, B:120:0x03a1, B:122:0x03ab, B:117:0x0389, B:85:0x0294, B:86:0x0298, B:79:0x0283), top: B:372:0x002e, inners: #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02a8 A[Catch: all -> 0x0126, TryCatch #3 {all -> 0x0126, blocks: (B:34:0x011e, B:162:0x04c7, B:164:0x04f9, B:39:0x0141, B:138:0x0429, B:134:0x03f9, B:80:0x0289, B:82:0x028e, B:88:0x029c, B:90:0x02a8, B:91:0x02e4, B:93:0x02ea, B:94:0x02fb, B:95:0x02fe, B:96:0x0303, B:97:0x0304, B:105:0x031b, B:98:0x0307, B:99:0x030a, B:100:0x030d, B:101:0x0310, B:102:0x0313, B:103:0x0316, B:104:0x0319, B:106:0x031f, B:107:0x0350, B:109:0x036c, B:111:0x0374, B:114:0x037d, B:116:0x0384, B:118:0x038f, B:120:0x03a1, B:122:0x03ab, B:117:0x0389, B:85:0x0294, B:86:0x0298, B:79:0x0283), top: B:372:0x002e, inners: #20 }] */
    /* JADX WARN: Type inference failed for: r0v124, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v34 */
    /* JADX WARN: Type inference failed for: r10v35 */
    /* JADX WARN: Type inference failed for: r12v27, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v34, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r1v87, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v49 */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v61 */
    /* JADX WARN: Type inference failed for: r2v63 */
    /* JADX WARN: Type inference failed for: r2v65 */
    /* JADX WARN: Type inference failed for: r2v68, types: [java.lang.Object, java.util.Set] */
    /* JADX WARN: Type inference failed for: r2v70 */
    /* JADX WARN: Type inference failed for: r2v72, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r2v82 */
    /* JADX WARN: Type inference failed for: r2v85 */
    /* JADX WARN: Type inference failed for: r2v86 */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.util.LinkedHashSet] */
    /* JADX WARN: Type inference failed for: r3v2, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25, types: [java.lang.Object, java.util.Set] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v6, types: [ads_mobile_sdk.tu2, java.io.Closeable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v0, types: [int] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v43, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v48 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v55 */
    /* JADX WARN: Type inference failed for: r6v59 */
    /* JADX WARN: Type inference failed for: r6v66, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v67 */
    /* JADX WARN: Type inference failed for: r6v69 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v70 */
    /* JADX WARN: Type inference failed for: r6v71 */
    /* JADX WARN: Type inference failed for: r6v72 */
    /* JADX WARN: Type inference failed for: r6v73 */
    /* JADX WARN: Type inference failed for: r6v74 */
    /* JADX WARN: Type inference failed for: r6v76 */
    /* JADX WARN: Type inference failed for: r6v77 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v80 */
    /* JADX WARN: Type inference failed for: r6v81 */
    /* JADX WARN: Type inference failed for: r6v89 */
    /* JADX WARN: Type inference failed for: r6v9, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r6v90 */
    /* JADX WARN: Type inference failed for: r6v94 */
    /* JADX WARN: Type inference failed for: r8v51 */
    /* JADX WARN: Type inference failed for: r8v52 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.io.Closeable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(hf hfVar, AdapterInitializationConfig adapterInitializationConfig, OnAdapterInitializationCompleteListener onAdapterInitializationCompleteListener, r10 r10Var) {
        te teVar;
        ?? r6;
        Closeable closeable;
        ?? A2;
        Closeable closeable2;
        String str;
        String str2;
        ng1 ng1Var;
        hf hfVar2;
        AdapterInitializationConfig adapterInitializationConfig2;
        OnAdapterInitializationCompleteListener onAdapterInitializationCompleteListener2;
        Closeable closeable3;
        a12 a12Var;
        ng1 ng1Var2;
        hf hfVar3;
        AdapterInitializationConfig adapterInitializationConfig3;
        OnAdapterInitializationCompleteListener onAdapterInitializationCompleteListener3;
        a12 a12Var2;
        String str3;
        String str4;
        a12 a12Var3;
        ?? r8;
        InitializationConfig initializationConfigA;
        ng1 ng1Var3;
        Closeable closeable4;
        AdapterInitializationConfig adapterInitializationConfig4;
        ie ieVar;
        ?? linkedHashSet;
        d12 d12Var;
        long jA;
        Object obj;
        ie ieVar2;
        ng1 ng1Var4;
        AdapterInitializationConfig adapterInitializationConfig5;
        Closeable closeable5;
        Object obj2;
        d12 d12Var2;
        ie ieVar3;
        InitializationConfig initializationConfigA2;
        t11 t11Var;
        Object obj3;
        boolean zIsEmpty;
        Object obj4;
        Closeable closeable6;
        defpackage.wx3 wx3Var;
        long j;
        ve veVar;
        d12 d12Var3;
        ie ieVar4;
        Set<String> set;
        OnAdapterInitializationCompleteListener onAdapterInitializationCompleteListener4;
        hf hfVar4;
        Object obj5;
        Closeable closeable7;
        ng1 ng1Var5;
        ie ieVar5;
        Closeable closeable8;
        Set set2;
        j03 j03Var;
        Closeable closeable9;
        Closeable closeable10;
        String str5;
        a12 a12Var4;
        Closeable closeable11;
        InitializationConfig initializationConfigA3;
        ng1 ng1Var6;
        Object obj6;
        AdapterInitializationConfig adapterInitializationConfig6;
        OnAdapterInitializationCompleteListener onAdapterInitializationCompleteListener5;
        ?? r12;
        ie ieVar6;
        LinkedHashSet linkedHashSet2;
        d12 d12Var4;
        long jA2;
        ie ieVar7;
        ?? r2;
        ie ieVar8;
        hf hfVar5;
        AdapterInitializationConfig adapterInitializationConfig7;
        ng1 ng1Var7;
        AdapterInitializationConfig adapterInitializationConfig8;
        InitializationConfig initializationConfigA4;
        te teVar2;
        t11 t11Var2;
        boolean zIsEmpty2;
        Closeable closeable12;
        defpackage.wx3 wx3Var2;
        long j2;
        ve veVar2;
        LinkedHashSet linkedHashSet3;
        d12 d12Var5;
        Closeable closeable13;
        OnAdapterInitializationCompleteListener onAdapterInitializationCompleteListener6;
        hf hfVar6;
        Object obj7;
        ng1 ng1Var8;
        ie ieVar9;
        j03 j03Var2;
        LinkedHashSet<String> linkedHashSet4;
        ?? r22 = onAdapterInitializationCompleteListener;
        if (r10Var instanceof te) {
            teVar = (te) r10Var;
            int i = teVar.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                teVar.m = i - Integer.MIN_VALUE;
            } else {
                teVar = new te(hfVar, r10Var);
            }
        }
        Object obj8 = teVar.k;
        Object objF = xz0.f();
        ?? r62 = teVar.m;
        a12 a12Var5 = "Timeout.";
        Object obj9 = "No AdapterInitializationConfig was provided when calling MobileAds.initialize, so all adapters were already initialized. Future calls to MobileAds.initializeAdapters will have no effect.";
        ?? r10 = 1;
        Object obj10 = null;
        try {
            try {
                try {
                    try {
                        try {
                            switch (r62) {
                                case 0:
                                    n32.b(obj8);
                                    g83 g83Var = hfVar.j;
                                    s11 s11Var = s11.CUI_NAME_SDKINIT_OVERALL_ADAPTER_INIT;
                                    List listL = tv.l();
                                    ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
                                    if (hs3.c() == null) {
                                        A2 = g83.a(g83Var, s11Var, listL, ks3Var);
                                        try {
                                            a12 a12Var6 = new a12();
                                            ng1Var2 = hfVar.l;
                                            teVar.a = hfVar;
                                            teVar.b = adapterInitializationConfig;
                                            teVar.c = r22;
                                            teVar.d = A2;
                                            teVar.e = A2;
                                            teVar.f = a12Var6;
                                            teVar.g = ng1Var2;
                                            teVar.m = 1;
                                            if (ng1Var2.c(null, teVar) != objF) {
                                                hfVar3 = hfVar;
                                                adapterInitializationConfig3 = adapterInitializationConfig;
                                                onAdapterInitializationCompleteListener3 = r22;
                                                Object obj11 = A2;
                                                a12Var2 = a12Var6;
                                                r62 = obj11;
                                                r22 = obj11;
                                                try {
                                                    str3 = "Timeout.";
                                                    str4 = "No AdapterInitializationConfig was provided when calling MobileAds.initialize, so all adapters were already initialized. Future calls to MobileAds.initializeAdapters will have no effect.";
                                                    if (s80.s(hfVar3.o, s80.b.c())) {
                                                        a12Var2.a = true;
                                                        hfVar3.h.getClass();
                                                        hfVar3.o = u80.t(d94.b(), defpackage.w80.d);
                                                    }
                                                    j03 j03Var3 = j03.a;
                                                    ng1Var2.b(null);
                                                    if (a12Var2.a && (initializationConfigA = hfVar3.k.a()) != null && initializationConfigA.e()) {
                                                        ng1 ng1Var9 = hfVar3.u;
                                                        teVar.a = hfVar3;
                                                        teVar.b = adapterInitializationConfig3;
                                                        teVar.c = onAdapterInitializationCompleteListener3;
                                                        teVar.d = r22;
                                                        teVar.e = r62;
                                                        teVar.f = a12Var2;
                                                        teVar.g = ng1Var9;
                                                        teVar.m = 2;
                                                        obj10 = null;
                                                        if (ng1Var9.c(null, teVar) != objF) {
                                                            a12 a12Var7 = a12Var2;
                                                            ng1Var3 = ng1Var9;
                                                            a12Var3 = a12Var7;
                                                            obj3 = r22;
                                                            r62 = r62;
                                                            obj9 = obj3;
                                                            try {
                                                                zIsEmpty = hfVar3.v.isEmpty();
                                                                ng1Var3.b(obj10);
                                                                closeable4 = r62;
                                                                r8 = obj9;
                                                                if (zIsEmpty) {
                                                                    f01.c(str4, null);
                                                                    closeable4 = r62;
                                                                    r8 = obj9;
                                                                }
                                                                adapterInitializationConfig4 = adapterInitializationConfig3;
                                                                q8 q8VarV = ie.v();
                                                                q8VarV.getClass();
                                                                q8VarV.getClass();
                                                                if (adapterInitializationConfig4 != null) {
                                                                }
                                                                vz0 vz0VarB = q8VarV.b();
                                                                vz0VarB.getClass();
                                                                ieVar = (ie) vz0VarB;
                                                                hs3.a().e().K = ieVar;
                                                                linkedHashSet = new LinkedHashSet();
                                                                if (!a12Var3.a) {
                                                                }
                                                                d12Var = new d12();
                                                                if (adapterInitializationConfig4 == null) {
                                                                }
                                                                d12Var.a = jA;
                                                                adapterInitializationConfig = linkedHashSet;
                                                                if (s80.o(jA, s80.b.c()) <= 0) {
                                                                }
                                                                if (adapterInitializationConfig4 == null) {
                                                                }
                                                            } finally {
                                                            }
                                                        }
                                                    } else {
                                                        a12Var3 = a12Var2;
                                                        r8 = r22;
                                                        closeable4 = r62;
                                                        adapterInitializationConfig4 = adapterInitializationConfig3;
                                                        q8 q8VarV2 = ie.v();
                                                        q8VarV2.getClass();
                                                        q8VarV2.getClass();
                                                        if (adapterInitializationConfig4 != null) {
                                                            q8VarV2.h(adapterInitializationConfig4.f());
                                                            List listP = q8VarV2.p();
                                                            listP.getClass();
                                                            new lo0(listP);
                                                            Set setC = adapterInitializationConfig4.c();
                                                            setC.getClass();
                                                            q8VarV2.j(setC);
                                                            List listR = q8VarV2.r();
                                                            listR.getClass();
                                                            new lo0(listR);
                                                            Set<AdFormat> setB = adapterInitializationConfig4.b();
                                                            ArrayList arrayList = new ArrayList(uv.w(setB, 10));
                                                            for (AdFormat adFormat : setB) {
                                                                adFormat.getClass();
                                                                switch (defpackage.cu3.a[adFormat.ordinal()]) {
                                                                    case 1:
                                                                        t11Var = t11.FORMAT_APP_OPEN;
                                                                        break;
                                                                    case 2:
                                                                        t11Var = t11.FORMAT_BANNER;
                                                                        break;
                                                                    case 3:
                                                                        t11Var = t11.FORMAT_ICON;
                                                                        break;
                                                                    case 4:
                                                                        t11Var = t11.FORMAT_INTERSTITIAL;
                                                                        break;
                                                                    case 5:
                                                                        t11Var = t11.FORMAT_NATIVE;
                                                                        break;
                                                                    case 6:
                                                                        t11Var = t11.FORMAT_REWARDED;
                                                                        break;
                                                                    case 7:
                                                                        t11Var = t11.FORMAT_REWARDED_INTERSTITIAL;
                                                                        break;
                                                                    case 8:
                                                                        t11Var = t11.FORMAT_SWIPEABLE_INTERSTITIAL;
                                                                        break;
                                                                    default:
                                                                        throw new ok1();
                                                                }
                                                                arrayList.add(t11Var);
                                                            }
                                                            q8VarV2.i(arrayList);
                                                            List listQ = q8VarV2.q();
                                                            listQ.getClass();
                                                            new lo0(listQ);
                                                            Set setD = adapterInitializationConfig4.d();
                                                            setD.getClass();
                                                            q8VarV2.l(setD);
                                                            List listS = q8VarV2.s();
                                                            listS.getClass();
                                                            new lo0(listS);
                                                            Set setE = adapterInitializationConfig4.e();
                                                            setE.getClass();
                                                            q8VarV2.m(setE);
                                                            j03 j03Var4 = j03.a;
                                                        }
                                                        vz0 vz0VarB2 = q8VarV2.b();
                                                        vz0VarB2.getClass();
                                                        ieVar = (ie) vz0VarB2;
                                                        hs3.a().e().K = ieVar;
                                                        linkedHashSet = new LinkedHashSet();
                                                        if (!a12Var3.a && (initializationConfigA2 = hfVar3.k.a()) != null && initializationConfigA2.e()) {
                                                            set2 = linkedHashSet;
                                                            closeable8 = closeable4;
                                                            uj2 uj2VarE = hs3.a().e();
                                                            vz0.a aVarU = ieVar.u();
                                                            aVarU.getClass();
                                                            q8 q8Var = (q8) aVarU;
                                                            q8Var.getClass();
                                                            List listT = q8Var.t();
                                                            listT.getClass();
                                                            new lo0(listT);
                                                            q8Var.n(set2);
                                                            j03 j03Var5 = j03.a;
                                                            vz0 vz0VarB3 = q8Var.b();
                                                            vz0VarB3.getClass();
                                                            uj2VarE.K = (ie) vz0VarB3;
                                                            if (onAdapterInitializationCompleteListener3 != null) {
                                                            }
                                                            fu.a(closeable8, (Throwable) null);
                                                            return j03Var;
                                                        }
                                                        d12Var = new d12();
                                                        jA = adapterInitializationConfig4 == null ? adapterInitializationConfig4.a() : hfVar3.i.p();
                                                        d12Var.a = jA;
                                                        adapterInitializationConfig = linkedHashSet;
                                                        if (s80.o(jA, s80.b.c()) <= 0) {
                                                            d12Var.a = hfVar3.i.p();
                                                        }
                                                        if (adapterInitializationConfig4 == null) {
                                                            ng1Var4 = hfVar3.u;
                                                            teVar.a = hfVar3;
                                                            teVar.b = adapterInitializationConfig4;
                                                            teVar.c = onAdapterInitializationCompleteListener3;
                                                            teVar.d = r8;
                                                            teVar.e = closeable4;
                                                            teVar.f = ieVar;
                                                            teVar.g = d12Var;
                                                            obj = adapterInitializationConfig;
                                                            teVar.h = obj;
                                                            teVar.i = adapterInitializationConfig4;
                                                            teVar.j = ng1Var4;
                                                            teVar.m = 3;
                                                            obj10 = null;
                                                            if (ng1Var4.c(null, teVar) != objF) {
                                                                adapterInitializationConfig5 = adapterInitializationConfig4;
                                                                closeable5 = closeable4;
                                                                obj2 = r8;
                                                                d12Var2 = d12Var;
                                                                ieVar3 = ieVar;
                                                                try {
                                                                    boolean zAdd = hfVar3.v.add(adapterInitializationConfig4);
                                                                    ng1Var4.b(obj10);
                                                                    fn.a(zAdd);
                                                                    d12Var = d12Var2;
                                                                    ieVar2 = ieVar3;
                                                                    closeable6 = closeable5;
                                                                    obj4 = obj2;
                                                                    adapterInitializationConfig4 = adapterInitializationConfig5;
                                                                    ?? r3 = obj;
                                                                    wx3Var = o21.f;
                                                                    j = d12Var.a;
                                                                    veVar = new ve(hfVar3, adapterInitializationConfig4, r3, null);
                                                                    teVar.a = hfVar3;
                                                                    teVar.b = onAdapterInitializationCompleteListener3;
                                                                    teVar.c = obj4;
                                                                    teVar.d = closeable6;
                                                                    teVar.e = ieVar2;
                                                                    teVar.f = d12Var;
                                                                    teVar.g = r3;
                                                                    teVar.h = null;
                                                                    teVar.i = null;
                                                                    teVar.j = null;
                                                                    teVar.m = 4;
                                                                    if (wx3Var.c(j, veVar, teVar) != objF) {
                                                                        ie ieVar10 = ieVar2;
                                                                        d12Var3 = d12Var;
                                                                        ieVar4 = ieVar10;
                                                                        set = r3;
                                                                        onAdapterInitializationCompleteListener4 = onAdapterInitializationCompleteListener3;
                                                                        hfVar4 = hfVar3;
                                                                        closeable7 = closeable6;
                                                                        obj5 = obj4;
                                                                        ng1Var5 = hfVar4.l;
                                                                        teVar.a = hfVar4;
                                                                        teVar.b = onAdapterInitializationCompleteListener4;
                                                                        teVar.c = obj5;
                                                                        teVar.d = closeable7;
                                                                        teVar.e = ieVar4;
                                                                        teVar.f = d12Var3;
                                                                        teVar.g = set;
                                                                        teVar.h = ng1Var5;
                                                                        teVar.m = 5;
                                                                        if (ng1Var5.c(null, teVar) != objF) {
                                                                            ieVar5 = ieVar4;
                                                                            closeable9 = closeable7;
                                                                            obj9 = obj5;
                                                                            try {
                                                                                try {
                                                                                    for (String str6 : set) {
                                                                                        yd ydVar = (yd) hfVar4.m.get(str6);
                                                                                        if (ydVar != null && tv.o(new AdapterStatus.InitializationState[]{AdapterStatus.InitializationState.b, AdapterStatus.InitializationState.c}).contains(ydVar.a.getInitializationState())) {
                                                                                            pv3 pv3Var = hfVar4.e;
                                                                                            LinkedHashMap linkedHashMap = hfVar4.m;
                                                                                            AdapterVersionData adapterVersionData = ydVar.b;
                                                                                            ie ieVar11 = ieVar5;
                                                                                            Closeable closeable14 = closeable9;
                                                                                            try {
                                                                                                String str7 = str3;
                                                                                                ke keVarA = defpackage.vw3.a(AdapterStatus.InitializationState.e, str7, (int) s80.y(d12Var3.a));
                                                                                                long jA3 = hfVar4.a();
                                                                                                pv3Var.getClass();
                                                                                                pv3.a(linkedHashMap, str6, adapterVersionData, keVarA, jA3);
                                                                                                ieVar5 = ieVar11;
                                                                                                str3 = str7;
                                                                                                closeable9 = closeable14;
                                                                                            } catch (Throwable th) {
                                                                                                th = th;
                                                                                                throw th;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    ie ieVar12 = ieVar5;
                                                                                    Closeable closeable15 = closeable9;
                                                                                    j03 j03Var6 = j03.a;
                                                                                    ng1Var5.b(null);
                                                                                    ieVar = ieVar12;
                                                                                    closeable8 = closeable15;
                                                                                    set2 = set;
                                                                                    onAdapterInitializationCompleteListener3 = onAdapterInitializationCompleteListener4;
                                                                                    hfVar3 = hfVar4;
                                                                                    uj2 uj2VarE2 = hs3.a().e();
                                                                                    vz0.a aVarU2 = ieVar.u();
                                                                                    aVarU2.getClass();
                                                                                    q8 q8Var2 = (q8) aVarU2;
                                                                                    q8Var2.getClass();
                                                                                    List listT2 = q8Var2.t();
                                                                                    listT2.getClass();
                                                                                    new lo0(listT2);
                                                                                    q8Var2.n(set2);
                                                                                    j03 j03Var52 = j03.a;
                                                                                    vz0 vz0VarB32 = q8Var2.b();
                                                                                    vz0VarB32.getClass();
                                                                                    uj2VarE2.K = (ie) vz0VarB32;
                                                                                    if (onAdapterInitializationCompleteListener3 != null) {
                                                                                        defpackage.wx3 wx3Var3 = o21.f;
                                                                                        zn.d(p20.a(rk1.b.plus(teVar.getContext()).minusKey(rs3.b).minusKey(i20.Ro).minusKey(b21.So)), (a20) null, (s20) null, new we(null, onAdapterInitializationCompleteListener3, hfVar3, set2), 3, (Object) null);
                                                                                        j03Var = j03Var52;
                                                                                    } else {
                                                                                        j03Var = null;
                                                                                    }
                                                                                    fu.a(closeable8, (Throwable) null);
                                                                                    return j03Var;
                                                                                } catch (Throwable th2) {
                                                                                    th = th2;
                                                                                }
                                                                            } catch (Throwable th3) {
                                                                                th = th3;
                                                                                r62 = adapterInitializationConfig;
                                                                                A2 = obj9;
                                                                                closeable = r62;
                                                                                try {
                                                                                    A2.b(th);
                                                                                    if (th instanceof la4) {
                                                                                    }
                                                                                } catch (Throwable th4) {
                                                                                    try {
                                                                                        throw th4;
                                                                                    } catch (Throwable th5) {
                                                                                        fu.a(closeable, th4);
                                                                                        throw th5;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                } finally {
                                                                }
                                                            }
                                                        } else {
                                                            obj = adapterInitializationConfig;
                                                            ieVar2 = ieVar;
                                                            closeable6 = closeable4;
                                                            obj4 = r8;
                                                            ?? r32 = obj;
                                                            wx3Var = o21.f;
                                                            j = d12Var.a;
                                                            veVar = new ve(hfVar3, adapterInitializationConfig4, r32, null);
                                                            teVar.a = hfVar3;
                                                            teVar.b = onAdapterInitializationCompleteListener3;
                                                            teVar.c = obj4;
                                                            teVar.d = closeable6;
                                                            teVar.e = ieVar2;
                                                            teVar.f = d12Var;
                                                            teVar.g = r32;
                                                            teVar.h = null;
                                                            teVar.i = null;
                                                            teVar.j = null;
                                                            teVar.m = 4;
                                                            if (wx3Var.c(j, veVar, teVar) != objF) {
                                                            }
                                                        }
                                                    }
                                                } finally {
                                                    ng1Var2.b(null);
                                                }
                                            }
                                        } catch (Throwable th6) {
                                            th = th6;
                                            closeable = A2;
                                            A2.b(th);
                                            if (th instanceof la4) {
                                            }
                                        }
                                    } else {
                                        str = "Timeout.";
                                        str2 = "No AdapterInitializationConfig was provided when calling MobileAds.initialize, so all adapters were already initialized. Future calls to MobileAds.initializeAdapters will have no effect.";
                                        rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
                                        try {
                                            a12Var5 = new a12();
                                            ng1Var = hfVar.l;
                                            teVar.a = hfVar;
                                            teVar.b = adapterInitializationConfig;
                                            teVar.c = r22;
                                            teVar.d = rr3VarA;
                                            teVar.e = rr3VarA;
                                            teVar.f = a12Var5;
                                            teVar.g = ng1Var;
                                            teVar.m = 6;
                                            if (ng1Var.c(null, teVar) != objF) {
                                                hfVar2 = hfVar;
                                                adapterInitializationConfig2 = adapterInitializationConfig;
                                                onAdapterInitializationCompleteListener2 = r22;
                                                closeable3 = rr3VarA;
                                                a12Var = a12Var5;
                                                r62 = rr3VarA;
                                                try {
                                                    try {
                                                        closeable10 = closeable3;
                                                        str5 = str;
                                                        try {
                                                            if (s80.s(hfVar2.o, s80.b.c())) {
                                                                a12Var.a = true;
                                                                hfVar2.h.getClass();
                                                                hfVar2.o = u80.t(d94.b(), defpackage.w80.d);
                                                            }
                                                            j03 j03Var7 = j03.a;
                                                            ng1Var.b(null);
                                                            if (a12Var.a && (initializationConfigA3 = hfVar2.k.a()) != null && initializationConfigA3.e()) {
                                                                ng1 ng1Var10 = hfVar2.u;
                                                                try {
                                                                    teVar.a = hfVar2;
                                                                    teVar.b = adapterInitializationConfig2;
                                                                    teVar.c = onAdapterInitializationCompleteListener2;
                                                                    teVar.d = r62;
                                                                    teVar.e = closeable10;
                                                                    teVar.f = a12Var;
                                                                    teVar.g = ng1Var10;
                                                                    teVar.m = 7;
                                                                    obj10 = null;
                                                                    if (ng1Var10.c(null, teVar) != objF) {
                                                                        a12 a12Var8 = a12Var;
                                                                        ng1Var6 = ng1Var10;
                                                                        a12Var4 = a12Var8;
                                                                        r22 = closeable10;
                                                                        r62 = r62;
                                                                        try {
                                                                            zIsEmpty2 = hfVar2.v.isEmpty();
                                                                            ng1Var6.b(obj10);
                                                                            if (zIsEmpty2) {
                                                                                f01.c(str2, null);
                                                                            }
                                                                            closeable11 = r22;
                                                                            obj6 = r62;
                                                                            adapterInitializationConfig6 = adapterInitializationConfig2;
                                                                            onAdapterInitializationCompleteListener5 = onAdapterInitializationCompleteListener2;
                                                                            r12 = obj6;
                                                                            q8 q8VarV3 = ie.v();
                                                                            q8VarV3.getClass();
                                                                            q8VarV3.getClass();
                                                                            if (adapterInitializationConfig6 != null) {
                                                                            }
                                                                            vz0 vz0VarB4 = q8VarV3.b();
                                                                            vz0VarB4.getClass();
                                                                            ieVar6 = (ie) vz0VarB4;
                                                                            hs3.a().e().K = ieVar6;
                                                                            linkedHashSet2 = new LinkedHashSet();
                                                                            if (!a12Var4.a) {
                                                                            }
                                                                            d12Var4 = new d12();
                                                                            jA2 = adapterInitializationConfig6 == null ? adapterInitializationConfig6.a() : hfVar2.i.p();
                                                                            d12Var4.a = jA2;
                                                                            if (s80.o(jA2, s80.b.c()) <= 0) {
                                                                            }
                                                                            if (adapterInitializationConfig6 == null) {
                                                                            }
                                                                        } finally {
                                                                        }
                                                                    }
                                                                } catch (Throwable th7) {
                                                                    th = th7;
                                                                    closeable2 = closeable10;
                                                                    r6 = r62;
                                                                    r6.b(th);
                                                                    if (th instanceof la4) {
                                                                    }
                                                                }
                                                            } else {
                                                                a12Var4 = a12Var;
                                                                closeable11 = closeable10;
                                                                obj6 = r62;
                                                                adapterInitializationConfig6 = adapterInitializationConfig2;
                                                                onAdapterInitializationCompleteListener5 = onAdapterInitializationCompleteListener2;
                                                                r12 = obj6;
                                                                q8 q8VarV32 = ie.v();
                                                                q8VarV32.getClass();
                                                                q8VarV32.getClass();
                                                                if (adapterInitializationConfig6 != null) {
                                                                    q8VarV32.h(adapterInitializationConfig6.f());
                                                                    List listP2 = q8VarV32.p();
                                                                    listP2.getClass();
                                                                    new lo0(listP2);
                                                                    Set setC2 = adapterInitializationConfig6.c();
                                                                    setC2.getClass();
                                                                    q8VarV32.j(setC2);
                                                                    List listR2 = q8VarV32.r();
                                                                    listR2.getClass();
                                                                    new lo0(listR2);
                                                                    Set<AdFormat> setB2 = adapterInitializationConfig6.b();
                                                                    ArrayList arrayList2 = new ArrayList(uv.w(setB2, 10));
                                                                    for (AdFormat adFormat2 : setB2) {
                                                                        adFormat2.getClass();
                                                                        switch (defpackage.cu3.a[adFormat2.ordinal()]) {
                                                                            case 1:
                                                                                t11Var2 = t11.FORMAT_APP_OPEN;
                                                                                break;
                                                                            case 2:
                                                                                t11Var2 = t11.FORMAT_BANNER;
                                                                                break;
                                                                            case 3:
                                                                                t11Var2 = t11.FORMAT_ICON;
                                                                                break;
                                                                            case 4:
                                                                                t11Var2 = t11.FORMAT_INTERSTITIAL;
                                                                                break;
                                                                            case 5:
                                                                                t11Var2 = t11.FORMAT_NATIVE;
                                                                                break;
                                                                            case 6:
                                                                                t11Var2 = t11.FORMAT_REWARDED;
                                                                                break;
                                                                            case 7:
                                                                                t11Var2 = t11.FORMAT_REWARDED_INTERSTITIAL;
                                                                                break;
                                                                            case 8:
                                                                                t11Var2 = t11.FORMAT_SWIPEABLE_INTERSTITIAL;
                                                                                break;
                                                                            default:
                                                                                throw new ok1();
                                                                        }
                                                                        arrayList2.add(t11Var2);
                                                                    }
                                                                    q8VarV32.i(arrayList2);
                                                                    List listQ2 = q8VarV32.q();
                                                                    listQ2.getClass();
                                                                    new lo0(listQ2);
                                                                    Set setD2 = adapterInitializationConfig6.d();
                                                                    setD2.getClass();
                                                                    q8VarV32.l(setD2);
                                                                    List listS2 = q8VarV32.s();
                                                                    listS2.getClass();
                                                                    new lo0(listS2);
                                                                    Set setE2 = adapterInitializationConfig6.e();
                                                                    setE2.getClass();
                                                                    q8VarV32.m(setE2);
                                                                    j03 j03Var8 = j03.a;
                                                                }
                                                                vz0 vz0VarB42 = q8VarV32.b();
                                                                vz0VarB42.getClass();
                                                                ieVar6 = (ie) vz0VarB42;
                                                                hs3.a().e().K = ieVar6;
                                                                linkedHashSet2 = new LinkedHashSet();
                                                                if (!a12Var4.a && (initializationConfigA4 = hfVar2.k.a()) != null && initializationConfigA4.e()) {
                                                                    teVar2 = teVar;
                                                                    r62 = closeable11;
                                                                    uj2 uj2VarE3 = hs3.a().e();
                                                                    vz0.a aVarU3 = ieVar6.u();
                                                                    aVarU3.getClass();
                                                                    q8 q8Var3 = (q8) aVarU3;
                                                                    q8Var3.getClass();
                                                                    List listT3 = q8Var3.t();
                                                                    listT3.getClass();
                                                                    new lo0(listT3);
                                                                    q8Var3.n(linkedHashSet2);
                                                                    j03 j03Var9 = j03.a;
                                                                    vz0 vz0VarB5 = q8Var3.b();
                                                                    vz0VarB5.getClass();
                                                                    uj2VarE3.K = (ie) vz0VarB5;
                                                                    if (onAdapterInitializationCompleteListener5 != null) {
                                                                    }
                                                                    fu.a((Closeable) r62, (Throwable) null);
                                                                    return j03Var2;
                                                                }
                                                                d12Var4 = new d12();
                                                                jA2 = adapterInitializationConfig6 == null ? adapterInitializationConfig6.a() : hfVar2.i.p();
                                                                d12Var4.a = jA2;
                                                                if (s80.o(jA2, s80.b.c()) <= 0) {
                                                                    d12Var4.a = hfVar2.i.p();
                                                                }
                                                                if (adapterInitializationConfig6 == null) {
                                                                    ng1 ng1Var11 = hfVar2.u;
                                                                    teVar.a = hfVar2;
                                                                    teVar.b = adapterInitializationConfig6;
                                                                    teVar.c = onAdapterInitializationCompleteListener5;
                                                                    teVar.d = r12;
                                                                    teVar.e = closeable11;
                                                                    teVar.f = ieVar6;
                                                                    teVar.g = d12Var4;
                                                                    teVar.h = linkedHashSet2;
                                                                    teVar.i = adapterInitializationConfig6;
                                                                    teVar.j = ng1Var11;
                                                                    teVar.m = 8;
                                                                    obj10 = null;
                                                                    if (ng1Var11.c(null, teVar) != objF) {
                                                                        ieVar8 = ieVar6;
                                                                        r2 = linkedHashSet2;
                                                                        hfVar5 = hfVar2;
                                                                        adapterInitializationConfig7 = adapterInitializationConfig6;
                                                                        ng1Var7 = ng1Var11;
                                                                        adapterInitializationConfig8 = adapterInitializationConfig7;
                                                                        r10 = closeable11;
                                                                        try {
                                                                            boolean zAdd2 = hfVar5.v.add(adapterInitializationConfig8);
                                                                            ng1Var7.b(obj10);
                                                                            fn.a(zAdd2);
                                                                            ieVar7 = ieVar8;
                                                                            adapterInitializationConfig6 = adapterInitializationConfig7;
                                                                            hfVar2 = hfVar5;
                                                                            closeable12 = r10;
                                                                            obj9 = r12;
                                                                            try {
                                                                                wx3Var2 = o21.f;
                                                                                j2 = d12Var4.a;
                                                                                veVar2 = new ve(hfVar2, adapterInitializationConfig6, r2, null);
                                                                                teVar.a = hfVar2;
                                                                                teVar.b = onAdapterInitializationCompleteListener5;
                                                                                teVar.c = obj9;
                                                                                teVar.d = closeable12;
                                                                                teVar.e = ieVar7;
                                                                                teVar.f = d12Var4;
                                                                                teVar.g = r2;
                                                                                teVar.h = null;
                                                                                teVar.i = null;
                                                                                teVar.j = null;
                                                                                teVar.m = 9;
                                                                                if (wx3Var2.c(j2, veVar2, teVar) != objF) {
                                                                                    linkedHashSet3 = r2;
                                                                                    d12Var5 = d12Var4;
                                                                                    closeable13 = closeable12;
                                                                                    onAdapterInitializationCompleteListener6 = onAdapterInitializationCompleteListener5;
                                                                                    hfVar6 = hfVar2;
                                                                                    obj7 = obj9;
                                                                                    ng1Var8 = hfVar6.l;
                                                                                    teVar.a = hfVar6;
                                                                                    teVar.b = onAdapterInitializationCompleteListener6;
                                                                                    teVar.c = obj7;
                                                                                    teVar.d = closeable13;
                                                                                    teVar.e = ieVar7;
                                                                                    teVar.f = d12Var5;
                                                                                    teVar.g = linkedHashSet3;
                                                                                    teVar.h = ng1Var8;
                                                                                    teVar.m = 10;
                                                                                    if (ng1Var8.c(null, teVar) != objF) {
                                                                                        ieVar9 = ieVar7;
                                                                                        linkedHashSet4 = linkedHashSet3;
                                                                                        r62 = closeable13;
                                                                                        obj9 = obj7;
                                                                                        try {
                                                                                            for (String str8 : linkedHashSet4) {
                                                                                                yd ydVar2 = (yd) hfVar6.m.get(str8);
                                                                                                if (ydVar2 != null && tv.o(new AdapterStatus.InitializationState[]{AdapterStatus.InitializationState.b, AdapterStatus.InitializationState.c}).contains(ydVar2.a.getInitializationState())) {
                                                                                                    pv3 pv3Var2 = hfVar6.e;
                                                                                                    LinkedHashMap linkedHashMap2 = hfVar6.m;
                                                                                                    AdapterVersionData adapterVersionData2 = ydVar2.b;
                                                                                                    ie ieVar13 = ieVar9;
                                                                                                    String str9 = str5;
                                                                                                    ke keVarA2 = defpackage.vw3.a(AdapterStatus.InitializationState.e, str9, (int) s80.y(d12Var5.a));
                                                                                                    long jA4 = hfVar6.a();
                                                                                                    pv3Var2.getClass();
                                                                                                    pv3.a(linkedHashMap2, str8, adapterVersionData2, keVarA2, jA4);
                                                                                                    str5 = str9;
                                                                                                    teVar = teVar;
                                                                                                    ieVar9 = ieVar13;
                                                                                                }
                                                                                            }
                                                                                            teVar2 = teVar;
                                                                                            ie ieVar14 = ieVar9;
                                                                                            j03 j03Var10 = j03.a;
                                                                                            ng1Var8.b(null);
                                                                                            linkedHashSet2 = linkedHashSet4;
                                                                                            r12 = obj9;
                                                                                            onAdapterInitializationCompleteListener5 = onAdapterInitializationCompleteListener6;
                                                                                            hfVar2 = hfVar6;
                                                                                            ieVar6 = ieVar14;
                                                                                            r62 = r62;
                                                                                            try {
                                                                                                uj2 uj2VarE32 = hs3.a().e();
                                                                                                vz0.a aVarU32 = ieVar6.u();
                                                                                                aVarU32.getClass();
                                                                                                q8 q8Var32 = (q8) aVarU32;
                                                                                                q8Var32.getClass();
                                                                                                List listT32 = q8Var32.t();
                                                                                                listT32.getClass();
                                                                                                new lo0(listT32);
                                                                                                q8Var32.n(linkedHashSet2);
                                                                                                j03 j03Var92 = j03.a;
                                                                                                vz0 vz0VarB52 = q8Var32.b();
                                                                                                vz0VarB52.getClass();
                                                                                                uj2VarE32.K = (ie) vz0VarB52;
                                                                                                if (onAdapterInitializationCompleteListener5 != null) {
                                                                                                    defpackage.wx3 wx3Var4 = o21.f;
                                                                                                    zn.d(p20.a(rk1.b.plus(teVar2.getContext()).minusKey(rs3.b).minusKey(i20.Ro).minusKey(b21.So)), (a20) null, (s20) null, new we(null, onAdapterInitializationCompleteListener5, hfVar2, linkedHashSet2), 3, (Object) null);
                                                                                                    j03Var2 = j03Var92;
                                                                                                } else {
                                                                                                    j03Var2 = null;
                                                                                                }
                                                                                                fu.a((Closeable) r62, (Throwable) null);
                                                                                                return j03Var2;
                                                                                            } catch (Throwable th8) {
                                                                                                th = th8;
                                                                                                obj9 = r12;
                                                                                                closeable2 = r62;
                                                                                                r6 = obj9;
                                                                                                try {
                                                                                                    r6.b(th);
                                                                                                    if (th instanceof la4) {
                                                                                                    }
                                                                                                } catch (Throwable th9) {
                                                                                                    try {
                                                                                                        throw th9;
                                                                                                    } catch (Throwable th10) {
                                                                                                        fu.a(closeable2, th9);
                                                                                                        throw th10;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        } finally {
                                                                                            ng1Var8.b(null);
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } catch (Throwable th11) {
                                                                                th = th11;
                                                                                r62 = closeable12;
                                                                                closeable2 = r62;
                                                                                r6 = obj9;
                                                                                r6.b(th);
                                                                                if (th instanceof la4) {
                                                                                    throw th;
                                                                                }
                                                                                if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                                                                    r6.a(th);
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
                                                                        } finally {
                                                                        }
                                                                    }
                                                                } else {
                                                                    ieVar7 = ieVar6;
                                                                    r2 = linkedHashSet2;
                                                                    closeable12 = closeable11;
                                                                    obj9 = r12;
                                                                    wx3Var2 = o21.f;
                                                                    j2 = d12Var4.a;
                                                                    veVar2 = new ve(hfVar2, adapterInitializationConfig6, r2, null);
                                                                    teVar.a = hfVar2;
                                                                    teVar.b = onAdapterInitializationCompleteListener5;
                                                                    teVar.c = obj9;
                                                                    teVar.d = closeable12;
                                                                    teVar.e = ieVar7;
                                                                    teVar.f = d12Var4;
                                                                    teVar.g = r2;
                                                                    teVar.h = null;
                                                                    teVar.i = null;
                                                                    teVar.j = null;
                                                                    teVar.m = 9;
                                                                    if (wx3Var2.c(j2, veVar2, teVar) != objF) {
                                                                    }
                                                                }
                                                            }
                                                        } catch (Throwable th12) {
                                                            th = th12;
                                                            ng1Var.b(null);
                                                            throw th;
                                                        }
                                                    } catch (Throwable th13) {
                                                        th = th13;
                                                    }
                                                } catch (Throwable th14) {
                                                    th = th14;
                                                    r22 = a12Var5;
                                                    closeable2 = r22;
                                                    r6 = r62;
                                                    r6.b(th);
                                                    if (th instanceof la4) {
                                                    }
                                                }
                                            }
                                        } catch (Throwable th15) {
                                            th = th15;
                                            closeable2 = rr3VarA;
                                            r6 = rr3VarA;
                                            r6.b(th);
                                            if (th instanceof la4) {
                                            }
                                        }
                                    }
                                    return objF;
                                case 1:
                                    ng1 ng1Var12 = (ng1) teVar.g;
                                    a12Var2 = (a12) teVar.f;
                                    Closeable closeable16 = (Closeable) teVar.e;
                                    rr3 rr3Var = (rr3) teVar.d;
                                    onAdapterInitializationCompleteListener3 = (OnAdapterInitializationCompleteListener) teVar.c;
                                    adapterInitializationConfig3 = (AdapterInitializationConfig) teVar.b;
                                    hfVar3 = teVar.a;
                                    n32.b(obj8);
                                    ng1Var2 = ng1Var12;
                                    r22 = rr3Var;
                                    r62 = closeable16;
                                    str3 = "Timeout.";
                                    str4 = "No AdapterInitializationConfig was provided when calling MobileAds.initialize, so all adapters were already initialized. Future calls to MobileAds.initializeAdapters will have no effect.";
                                    if (s80.s(hfVar3.o, s80.b.c())) {
                                    }
                                    j03 j03Var32 = j03.a;
                                    ng1Var2.b(null);
                                    if (a12Var2.a) {
                                        break;
                                    }
                                    a12Var3 = a12Var2;
                                    r8 = r22;
                                    closeable4 = r62;
                                    adapterInitializationConfig4 = adapterInitializationConfig3;
                                    q8 q8VarV22 = ie.v();
                                    q8VarV22.getClass();
                                    q8VarV22.getClass();
                                    if (adapterInitializationConfig4 != null) {
                                    }
                                    vz0 vz0VarB22 = q8VarV22.b();
                                    vz0VarB22.getClass();
                                    ieVar = (ie) vz0VarB22;
                                    hs3.a().e().K = ieVar;
                                    linkedHashSet = new LinkedHashSet();
                                    if (!a12Var3.a) {
                                    }
                                    d12Var = new d12();
                                    if (adapterInitializationConfig4 == null) {
                                    }
                                    d12Var.a = jA;
                                    adapterInitializationConfig = linkedHashSet;
                                    if (s80.o(jA, s80.b.c()) <= 0) {
                                    }
                                    if (adapterInitializationConfig4 == null) {
                                    }
                                    break;
                                case 2:
                                    ng1 ng1Var13 = (ng1) teVar.g;
                                    a12 a12Var9 = (a12) teVar.f;
                                    Closeable closeable17 = (Closeable) teVar.e;
                                    Object obj12 = (rr3) teVar.d;
                                    onAdapterInitializationCompleteListener3 = (OnAdapterInitializationCompleteListener) teVar.c;
                                    adapterInitializationConfig3 = (AdapterInitializationConfig) teVar.b;
                                    hfVar3 = teVar.a;
                                    n32.b(obj8);
                                    ng1Var3 = ng1Var13;
                                    a12Var3 = a12Var9;
                                    str3 = "Timeout.";
                                    str4 = "No AdapterInitializationConfig was provided when calling MobileAds.initialize, so all adapters were already initialized. Future calls to MobileAds.initializeAdapters will have no effect.";
                                    obj3 = obj12;
                                    r62 = closeable17;
                                    obj9 = obj3;
                                    zIsEmpty = hfVar3.v.isEmpty();
                                    ng1Var3.b(obj10);
                                    closeable4 = r62;
                                    r8 = obj9;
                                    if (zIsEmpty) {
                                    }
                                    adapterInitializationConfig4 = adapterInitializationConfig3;
                                    q8 q8VarV222 = ie.v();
                                    q8VarV222.getClass();
                                    q8VarV222.getClass();
                                    if (adapterInitializationConfig4 != null) {
                                    }
                                    vz0 vz0VarB222 = q8VarV222.b();
                                    vz0VarB222.getClass();
                                    ieVar = (ie) vz0VarB222;
                                    hs3.a().e().K = ieVar;
                                    linkedHashSet = new LinkedHashSet();
                                    if (!a12Var3.a) {
                                    }
                                    d12Var = new d12();
                                    if (adapterInitializationConfig4 == null) {
                                    }
                                    d12Var.a = jA;
                                    adapterInitializationConfig = linkedHashSet;
                                    if (s80.o(jA, s80.b.c()) <= 0) {
                                    }
                                    if (adapterInitializationConfig4 == null) {
                                    }
                                    break;
                                case 3:
                                    ng1 ng1Var14 = teVar.j;
                                    adapterInitializationConfig4 = teVar.i;
                                    Object obj13 = (Set) teVar.h;
                                    d12Var2 = (d12) teVar.g;
                                    ieVar3 = (ie) teVar.f;
                                    closeable5 = (Closeable) teVar.e;
                                    obj2 = (rr3) teVar.d;
                                    onAdapterInitializationCompleteListener3 = (OnAdapterInitializationCompleteListener) teVar.c;
                                    adapterInitializationConfig5 = (AdapterInitializationConfig) teVar.b;
                                    hfVar3 = teVar.a;
                                    try {
                                        n32.b(obj8);
                                        str3 = "Timeout.";
                                        obj = obj13;
                                        ng1Var4 = ng1Var14;
                                        boolean zAdd3 = hfVar3.v.add(adapterInitializationConfig4);
                                        ng1Var4.b(obj10);
                                        fn.a(zAdd3);
                                        d12Var = d12Var2;
                                        ieVar2 = ieVar3;
                                        closeable6 = closeable5;
                                        obj4 = obj2;
                                        adapterInitializationConfig4 = adapterInitializationConfig5;
                                        ?? r322 = obj;
                                        wx3Var = o21.f;
                                        j = d12Var.a;
                                        veVar = new ve(hfVar3, adapterInitializationConfig4, r322, null);
                                        teVar.a = hfVar3;
                                        teVar.b = onAdapterInitializationCompleteListener3;
                                        teVar.c = obj4;
                                        teVar.d = closeable6;
                                        teVar.e = ieVar2;
                                        teVar.f = d12Var;
                                        teVar.g = r322;
                                        teVar.h = null;
                                        teVar.i = null;
                                        teVar.j = null;
                                        teVar.m = 4;
                                        if (wx3Var.c(j, veVar, teVar) != objF) {
                                        }
                                    } catch (Throwable th16) {
                                        th = th16;
                                        closeable = closeable5;
                                        A2 = obj2;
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
                                    }
                                    break;
                                case 4:
                                    Set set3 = (Set) teVar.g;
                                    d12 d12Var6 = (d12) teVar.f;
                                    ie ieVar15 = (ie) teVar.e;
                                    Closeable closeable18 = teVar.d;
                                    Object obj14 = (rr3) teVar.c;
                                    onAdapterInitializationCompleteListener4 = (OnAdapterInitializationCompleteListener) teVar.b;
                                    hfVar4 = teVar.a;
                                    n32.b(obj8);
                                    set = set3;
                                    ieVar4 = ieVar15;
                                    d12Var3 = d12Var6;
                                    str3 = "Timeout.";
                                    closeable7 = closeable18;
                                    obj5 = obj14;
                                    ng1Var5 = hfVar4.l;
                                    teVar.a = hfVar4;
                                    teVar.b = onAdapterInitializationCompleteListener4;
                                    teVar.c = obj5;
                                    teVar.d = closeable7;
                                    teVar.e = ieVar4;
                                    teVar.f = d12Var3;
                                    teVar.g = set;
                                    teVar.h = ng1Var5;
                                    teVar.m = 5;
                                    if (ng1Var5.c(null, teVar) != objF) {
                                    }
                                    return objF;
                                case 5:
                                    ng1 ng1Var15 = (ng1) teVar.h;
                                    set = (Set) teVar.g;
                                    d12Var3 = (d12) teVar.f;
                                    ieVar5 = (ie) teVar.e;
                                    Closeable closeable19 = teVar.d;
                                    Object obj15 = (rr3) teVar.c;
                                    onAdapterInitializationCompleteListener4 = (OnAdapterInitializationCompleteListener) teVar.b;
                                    hfVar4 = teVar.a;
                                    n32.b(obj8);
                                    ng1Var5 = ng1Var15;
                                    str3 = "Timeout.";
                                    closeable9 = closeable19;
                                    obj9 = obj15;
                                    while (r0.hasNext()) {
                                    }
                                    ie ieVar122 = ieVar5;
                                    Closeable closeable152 = closeable9;
                                    j03 j03Var62 = j03.a;
                                    ng1Var5.b(null);
                                    ieVar = ieVar122;
                                    closeable8 = closeable152;
                                    set2 = set;
                                    onAdapterInitializationCompleteListener3 = onAdapterInitializationCompleteListener4;
                                    hfVar3 = hfVar4;
                                    uj2 uj2VarE22 = hs3.a().e();
                                    vz0.a aVarU22 = ieVar.u();
                                    aVarU22.getClass();
                                    q8 q8Var22 = (q8) aVarU22;
                                    q8Var22.getClass();
                                    List listT22 = q8Var22.t();
                                    listT22.getClass();
                                    new lo0(listT22);
                                    q8Var22.n(set2);
                                    j03 j03Var522 = j03.a;
                                    vz0 vz0VarB322 = q8Var22.b();
                                    vz0VarB322.getClass();
                                    uj2VarE22.K = (ie) vz0VarB322;
                                    if (onAdapterInitializationCompleteListener3 != null) {
                                    }
                                    fu.a(closeable8, (Throwable) null);
                                    return j03Var;
                                case 6:
                                    ng1 ng1Var16 = (ng1) teVar.g;
                                    a12Var = (a12) teVar.f;
                                    closeable3 = (Closeable) teVar.e;
                                    rr3 rr3Var2 = (rr3) teVar.d;
                                    onAdapterInitializationCompleteListener2 = (OnAdapterInitializationCompleteListener) teVar.c;
                                    adapterInitializationConfig2 = (AdapterInitializationConfig) teVar.b;
                                    hfVar2 = teVar.a;
                                    n32.b(obj8);
                                    str = "Timeout.";
                                    str2 = "No AdapterInitializationConfig was provided when calling MobileAds.initialize, so all adapters were already initialized. Future calls to MobileAds.initializeAdapters will have no effect.";
                                    ng1Var = ng1Var16;
                                    r62 = rr3Var2;
                                    closeable10 = closeable3;
                                    str5 = str;
                                    if (s80.s(hfVar2.o, s80.b.c())) {
                                    }
                                    j03 j03Var72 = j03.a;
                                    ng1Var.b(null);
                                    if (a12Var.a) {
                                        break;
                                    }
                                    a12Var4 = a12Var;
                                    closeable11 = closeable10;
                                    obj6 = r62;
                                    adapterInitializationConfig6 = adapterInitializationConfig2;
                                    onAdapterInitializationCompleteListener5 = onAdapterInitializationCompleteListener2;
                                    r12 = obj6;
                                    q8 q8VarV322 = ie.v();
                                    q8VarV322.getClass();
                                    q8VarV322.getClass();
                                    if (adapterInitializationConfig6 != null) {
                                    }
                                    vz0 vz0VarB422 = q8VarV322.b();
                                    vz0VarB422.getClass();
                                    ieVar6 = (ie) vz0VarB422;
                                    hs3.a().e().K = ieVar6;
                                    linkedHashSet2 = new LinkedHashSet();
                                    if (!a12Var4.a) {
                                    }
                                    d12Var4 = new d12();
                                    jA2 = adapterInitializationConfig6 == null ? adapterInitializationConfig6.a() : hfVar2.i.p();
                                    d12Var4.a = jA2;
                                    if (s80.o(jA2, s80.b.c()) <= 0) {
                                    }
                                    if (adapterInitializationConfig6 == null) {
                                    }
                                    break;
                                case 7:
                                    ng1 ng1Var17 = (ng1) teVar.g;
                                    a12 a12Var10 = (a12) teVar.f;
                                    Closeable closeable20 = (Closeable) teVar.e;
                                    rr3 rr3Var3 = (rr3) teVar.d;
                                    onAdapterInitializationCompleteListener2 = (OnAdapterInitializationCompleteListener) teVar.c;
                                    adapterInitializationConfig2 = (AdapterInitializationConfig) teVar.b;
                                    hfVar2 = teVar.a;
                                    n32.b(obj8);
                                    ng1Var6 = ng1Var17;
                                    a12Var4 = a12Var10;
                                    str5 = "Timeout.";
                                    str2 = "No AdapterInitializationConfig was provided when calling MobileAds.initialize, so all adapters were already initialized. Future calls to MobileAds.initializeAdapters will have no effect.";
                                    r22 = closeable20;
                                    r62 = rr3Var3;
                                    zIsEmpty2 = hfVar2.v.isEmpty();
                                    ng1Var6.b(obj10);
                                    if (zIsEmpty2) {
                                    }
                                    closeable11 = r22;
                                    obj6 = r62;
                                    adapterInitializationConfig6 = adapterInitializationConfig2;
                                    onAdapterInitializationCompleteListener5 = onAdapterInitializationCompleteListener2;
                                    r12 = obj6;
                                    q8 q8VarV3222 = ie.v();
                                    q8VarV3222.getClass();
                                    q8VarV3222.getClass();
                                    if (adapterInitializationConfig6 != null) {
                                    }
                                    vz0 vz0VarB4222 = q8VarV3222.b();
                                    vz0VarB4222.getClass();
                                    ieVar6 = (ie) vz0VarB4222;
                                    hs3.a().e().K = ieVar6;
                                    linkedHashSet2 = new LinkedHashSet();
                                    if (!a12Var4.a) {
                                    }
                                    d12Var4 = new d12();
                                    jA2 = adapterInitializationConfig6 == null ? adapterInitializationConfig6.a() : hfVar2.i.p();
                                    d12Var4.a = jA2;
                                    if (s80.o(jA2, s80.b.c()) <= 0) {
                                    }
                                    if (adapterInitializationConfig6 == null) {
                                    }
                                    break;
                                case 8:
                                    ng1 ng1Var18 = teVar.j;
                                    AdapterInitializationConfig adapterInitializationConfig9 = teVar.i;
                                    r2 = (Set) teVar.h;
                                    d12Var4 = (d12) teVar.g;
                                    ieVar8 = (ie) teVar.f;
                                    Closeable closeable21 = (Closeable) teVar.e;
                                    r12 = (rr3) teVar.d;
                                    onAdapterInitializationCompleteListener5 = (OnAdapterInitializationCompleteListener) teVar.c;
                                    adapterInitializationConfig7 = (AdapterInitializationConfig) teVar.b;
                                    hfVar5 = teVar.a;
                                    n32.b(obj8);
                                    ng1Var7 = ng1Var18;
                                    adapterInitializationConfig8 = adapterInitializationConfig9;
                                    str5 = "Timeout.";
                                    r10 = closeable21;
                                    boolean zAdd22 = hfVar5.v.add(adapterInitializationConfig8);
                                    ng1Var7.b(obj10);
                                    fn.a(zAdd22);
                                    ieVar7 = ieVar8;
                                    adapterInitializationConfig6 = adapterInitializationConfig7;
                                    hfVar2 = hfVar5;
                                    closeable12 = r10;
                                    obj9 = r12;
                                    wx3Var2 = o21.f;
                                    j2 = d12Var4.a;
                                    veVar2 = new ve(hfVar2, adapterInitializationConfig6, r2, null);
                                    teVar.a = hfVar2;
                                    teVar.b = onAdapterInitializationCompleteListener5;
                                    teVar.c = obj9;
                                    teVar.d = closeable12;
                                    teVar.e = ieVar7;
                                    teVar.f = d12Var4;
                                    teVar.g = r2;
                                    teVar.h = null;
                                    teVar.i = null;
                                    teVar.j = null;
                                    teVar.m = 9;
                                    if (wx3Var2.c(j2, veVar2, teVar) != objF) {
                                    }
                                    return objF;
                                case 9:
                                    ?? r0 = (Set) teVar.g;
                                    d12 d12Var7 = (d12) teVar.f;
                                    ie ieVar16 = (ie) teVar.e;
                                    Closeable closeable22 = teVar.d;
                                    Object obj16 = (rr3) teVar.c;
                                    OnAdapterInitializationCompleteListener onAdapterInitializationCompleteListener7 = (OnAdapterInitializationCompleteListener) teVar.b;
                                    hf hfVar7 = teVar.a;
                                    n32.b(obj8);
                                    linkedHashSet3 = r0;
                                    ieVar7 = ieVar16;
                                    d12Var5 = d12Var7;
                                    str5 = "Timeout.";
                                    onAdapterInitializationCompleteListener6 = onAdapterInitializationCompleteListener7;
                                    hfVar6 = hfVar7;
                                    closeable13 = closeable22;
                                    obj7 = obj16;
                                    ng1Var8 = hfVar6.l;
                                    teVar.a = hfVar6;
                                    teVar.b = onAdapterInitializationCompleteListener6;
                                    teVar.c = obj7;
                                    teVar.d = closeable13;
                                    teVar.e = ieVar7;
                                    teVar.f = d12Var5;
                                    teVar.g = linkedHashSet3;
                                    teVar.h = ng1Var8;
                                    teVar.m = 10;
                                    if (ng1Var8.c(null, teVar) != objF) {
                                    }
                                    return objF;
                                case 10:
                                    ng1 ng1Var19 = (ng1) teVar.h;
                                    ?? r1 = (Set) teVar.g;
                                    d12Var5 = (d12) teVar.f;
                                    ieVar9 = (ie) teVar.e;
                                    Closeable closeable23 = teVar.d;
                                    Object obj17 = (rr3) teVar.c;
                                    onAdapterInitializationCompleteListener6 = (OnAdapterInitializationCompleteListener) teVar.b;
                                    hfVar6 = teVar.a;
                                    n32.b(obj8);
                                    ng1Var8 = ng1Var19;
                                    str5 = "Timeout.";
                                    linkedHashSet4 = r1;
                                    r62 = closeable23;
                                    obj9 = obj17;
                                    while (r0.hasNext()) {
                                    }
                                    teVar2 = teVar;
                                    ie ieVar142 = ieVar9;
                                    j03 j03Var102 = j03.a;
                                    ng1Var8.b(null);
                                    linkedHashSet2 = linkedHashSet4;
                                    r12 = obj9;
                                    onAdapterInitializationCompleteListener5 = onAdapterInitializationCompleteListener6;
                                    hfVar2 = hfVar6;
                                    ieVar6 = ieVar142;
                                    r62 = r62;
                                    uj2 uj2VarE322 = hs3.a().e();
                                    vz0.a aVarU322 = ieVar6.u();
                                    aVarU322.getClass();
                                    q8 q8Var322 = (q8) aVarU322;
                                    q8Var322.getClass();
                                    List listT322 = q8Var322.t();
                                    listT322.getClass();
                                    new lo0(listT322);
                                    q8Var322.n(linkedHashSet2);
                                    j03 j03Var922 = j03.a;
                                    vz0 vz0VarB522 = q8Var322.b();
                                    vz0VarB522.getClass();
                                    uj2VarE322.K = (ie) vz0VarB522;
                                    if (onAdapterInitializationCompleteListener5 != null) {
                                    }
                                    fu.a((Closeable) r62, (Throwable) null);
                                    return j03Var2;
                                default:
                                    t72.a("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                            }
                        } catch (Throwable th17) {
                            th = th17;
                            obj9 = r22;
                        }
                    } catch (Throwable th18) {
                        th = th18;
                    }
                } catch (Throwable th19) {
                    th = th19;
                    r6 = r12;
                    closeable2 = r10;
                }
            } catch (Throwable th20) {
                th = th20;
                closeable2 = r62;
                r6 = obj9;
                r6.b(th);
                if (th instanceof la4) {
                }
            }
        } catch (Throwable th21) {
            th = th21;
            closeable2 = r22;
            r6 = r62;
            r6.b(th);
            if (th instanceof la4) {
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0079 A[Catch: all -> 0x007f, TryCatch #1 {all -> 0x007f, blocks: (B:25:0x0075, B:27:0x0079, B:30:0x0082), top: B:53:0x0075 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b7 A[Catch: all -> 0x00d8, LOOP:0: B:39:0x00b1->B:41:0x00b7, LOOP_END, TryCatch #0 {all -> 0x00d8, blocks: (B:38:0x00ab, B:39:0x00b1, B:41:0x00b7, B:44:0x00db), top: B:51:0x00ab }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object b(hf hfVar, r10 r10Var) throws ok1 {
        cf cfVar;
        Set set;
        hf hfVar2;
        ng1 ng1Var;
        ng1 ng1Var2;
        Set linkedHashSet;
        hf hfVar3;
        if (r10Var instanceof cf) {
            cfVar = (cf) r10Var;
            int i = cfVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfVar.f = i - Integer.MIN_VALUE;
            } else {
                cfVar = new cf(hfVar, r10Var);
            }
        }
        Object objA = cfVar.d;
        Object objF = xz0.f();
        int i2 = cfVar.f;
        if (i2 == 0) {
            n32.b(objA);
            pn pnVar = hfVar.g;
            cfVar.a = hfVar;
            cfVar.f = 1;
            objA = pnVar.a((AdapterInitializationConfig) null, (r10) cfVar);
            if (objA != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1Var2 = (ng1) cfVar.b;
                hfVar3 = cfVar.a;
                n32.b(objA);
                try {
                    for (AdapterInitializationConfig adapterInitializationConfig : hfVar3.v) {
                        o20 o20Var = hfVar3.a;
                        df dfVar = new df(hfVar3, adapterInitializationConfig, null);
                        sb0 sb0Var = sb0.a;
                        o20Var.getClass();
                        sb0Var.getClass();
                        zn.d(o20Var, sb0Var, (s20) null, new ws3(dfVar, null), 2, (Object) null);
                    }
                    j03 j03Var = j03.a;
                    ng1Var2.b(null);
                    return j03Var;
                } finally {
                    ng1Var2.b(null);
                }
            }
            ng1Var = cfVar.c;
            set = (Set) cfVar.b;
            hfVar2 = cfVar.a;
            n32.b(objA);
            try {
                linkedHashSet = hfVar2.x;
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                }
                linkedHashSet.addAll(set);
                hfVar2.x = linkedHashSet;
                j03 j03Var2 = j03.a;
                ng1Var2.b(null);
                if (!hfVar2.y.getAndSet(true)) {
                    hfVar2.z.a();
                }
                ng1Var2 = hfVar2.u;
                cfVar.a = hfVar2;
                cfVar.b = ng1Var2;
                cfVar.c = null;
                cfVar.f = 3;
                if (ng1Var2.c(null, cfVar) != objF) {
                    hfVar3 = hfVar2;
                    while (r14.hasNext()) {
                    }
                    j03 j03Var3 = j03.a;
                    ng1Var2.b(null);
                    return j03Var3;
                }
                return objF;
            } catch (Throwable th) {
                throw th;
            }
        }
        hfVar = cfVar.a;
        n32.b(objA);
        set = (Set) objA;
        ng1 ng1Var3 = hfVar.u;
        cfVar.a = hfVar;
        cfVar.b = set;
        cfVar.c = ng1Var3;
        cfVar.f = 2;
        if (ng1Var3.c(null, cfVar) != objF) {
            hfVar2 = hfVar;
            ng1Var = ng1Var3;
            linkedHashSet = hfVar2.x;
            if (linkedHashSet == null) {
            }
            linkedHashSet.addAll(set);
            hfVar2.x = linkedHashSet;
            j03 j03Var22 = j03.a;
            ng1Var2.b(null);
            if (!hfVar2.y.getAndSet(true)) {
            }
            ng1Var2 = hfVar2.u;
            cfVar.a = hfVar2;
            cfVar.b = ng1Var2;
            cfVar.c = null;
            cfVar.f = 3;
            if (ng1Var2.c(null, cfVar) != objF) {
            }
        }
        return objF;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(r10 r10Var) {
        gf gfVar;
        ng1 ng1Var;
        if (r10Var instanceof gf) {
            gfVar = (gf) r10Var;
            int i = gfVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                gfVar.e = i - Integer.MIN_VALUE;
            } else {
                gfVar = new gf(this, r10Var);
            }
        }
        Object obj = gfVar.c;
        Object objF = xz0.f();
        int i2 = gfVar.e;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = this.l;
            gfVar.a = this;
            gfVar.b = ng1Var;
            gfVar.e = 1;
            if (ng1Var.c(null, gfVar) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = gfVar.b;
            hf hfVar = gfVar.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = hfVar;
        }
        try {
            if (this.s == 1) {
                long j = this.r;
                a aVar = s80.b;
                this.h.getClass();
                this.r = s80.O(j, s80.N(u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d), this.t));
            }
            this.s--;
            ng1Var.b(null);
            return j03.a;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x022e A[Catch: all -> 0x0050, TryCatch #0 {all -> 0x0050, blocks: (B:15:0x004a, B:116:0x0293, B:119:0x029c, B:121:0x02a0, B:117:0x0298, B:118:0x029b, B:22:0x0061, B:99:0x0227, B:101:0x022e, B:102:0x0235, B:104:0x0239, B:108:0x0256, B:110:0x0260, B:114:0x0267), top: B:154:0x0034, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0239 A[Catch: all -> 0x0050, TRY_LEAVE, TryCatch #0 {all -> 0x0050, blocks: (B:15:0x004a, B:116:0x0293, B:119:0x029c, B:121:0x02a0, B:117:0x0298, B:118:0x029b, B:22:0x0061, B:99:0x0227, B:101:0x022e, B:102:0x0235, B:104:0x0239, B:108:0x0256, B:110:0x0260, B:114:0x0267), top: B:154:0x0034, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0260 A[Catch: all -> 0x0263, TryCatch #3 {all -> 0x0263, blocks: (B:108:0x0256, B:110:0x0260, B:114:0x0267), top: B:158:0x0256, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02a0 A[Catch: all -> 0x0050, TRY_LEAVE, TryCatch #0 {all -> 0x0050, blocks: (B:15:0x004a, B:116:0x0293, B:119:0x029c, B:121:0x02a0, B:117:0x0298, B:118:0x029b, B:22:0x0061, B:99:0x0227, B:101:0x022e, B:102:0x0235, B:104:0x0239, B:108:0x0256, B:110:0x0260, B:114:0x0267), top: B:154:0x0034, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0114 A[Catch: all -> 0x007d, TryCatch #8 {all -> 0x007d, blocks: (B:25:0x0077, B:56:0x017a, B:59:0x0183, B:61:0x0187, B:57:0x017f, B:58:0x0182, B:30:0x0088, B:39:0x010d, B:41:0x0114, B:42:0x011b, B:44:0x011f, B:48:0x013d, B:50:0x0147, B:54:0x014e), top: B:154:0x0034, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x011f A[Catch: all -> 0x007d, TRY_LEAVE, TryCatch #8 {all -> 0x007d, blocks: (B:25:0x0077, B:56:0x017a, B:59:0x0183, B:61:0x0187, B:57:0x017f, B:58:0x0182, B:30:0x0088, B:39:0x010d, B:41:0x0114, B:42:0x011b, B:44:0x011f, B:48:0x013d, B:50:0x0147, B:54:0x014e), top: B:154:0x0034, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0147 A[Catch: all -> 0x014a, TryCatch #6 {all -> 0x014a, blocks: (B:48:0x013d, B:50:0x0147, B:54:0x014e), top: B:163:0x013d, outer: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0187 A[Catch: all -> 0x007d, TRY_LEAVE, TryCatch #8 {all -> 0x007d, blocks: (B:25:0x0077, B:56:0x017a, B:59:0x0183, B:61:0x0187, B:57:0x017f, B:58:0x0182, B:30:0x0088, B:39:0x010d, B:41:0x0114, B:42:0x011b, B:44:0x011f, B:48:0x013d, B:50:0x0147, B:54:0x014e), top: B:154:0x0034, inners: #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x019e A[Catch: all -> 0x01aa, TryCatch #5 {all -> 0x01aa, blocks: (B:67:0x0197, B:69:0x019e, B:71:0x01a2, B:73:0x01a6, B:76:0x01ad, B:78:0x01b1, B:80:0x01b5, B:82:0x01b9, B:83:0x01ba, B:84:0x01bf, B:85:0x01c0, B:86:0x01c7, B:87:0x01c8, B:88:0x01cf, B:89:0x01d0), top: B:162:0x0197 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01d0 A[Catch: all -> 0x01aa, TRY_LEAVE, TryCatch #5 {all -> 0x01aa, blocks: (B:67:0x0197, B:69:0x019e, B:71:0x01a2, B:73:0x01a6, B:76:0x01ad, B:78:0x01b1, B:80:0x01b5, B:82:0x01b9, B:83:0x01ba, B:84:0x01bf, B:85:0x01c0, B:86:0x01c7, B:87:0x01c8, B:88:0x01cf, B:89:0x01d0), top: B:162:0x0197 }] */
    /* JADX WARN: Type inference failed for: r10v4, types: [wx3] */
    /* JADX WARN: Type inference failed for: r10v6, types: [wx3] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v21, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v23, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0, types: [long] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9, types: [ads_mobile_sdk.rr3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(hf hfVar, String str, be beVar, long j, r10 r10Var) {
        qe qeVar;
        tu2 tu2VarA;
        rr3 rr3VarA;
        ?? r2;
        ?? r22;
        ?? r23;
        ?? r24;
        tu2 tu2Var;
        ja4 ja4Var;
        ng1 ng1Var;
        String str2;
        ja4 ja4Var2;
        hf hfVar2;
        ?? r25;
        rr3 rr3Var;
        ja4 ja4Var3;
        ng1 ng1Var2;
        String str3;
        ja4 ja4Var4;
        hf hfVar3;
        ?? r26;
        hf hfVar4 = hfVar;
        String str4 = str;
        be beVar2 = beVar;
        ?? r3 = j;
        hfVar4.getClass();
        if (r10Var instanceof qe) {
            qeVar = (qe) r10Var;
            int i = qeVar.i;
            if ((i & Integer.MIN_VALUE) != 0) {
                qeVar.i = i - Integer.MIN_VALUE;
            } else {
                qeVar = new qe(hfVar4, r10Var);
            }
        }
        Object obj = qeVar.g;
        Object objF = xz0.f();
        int i2 = qeVar.i;
        try {
            try {
                if (i2 == 0) {
                    n32.b(obj);
                    g83 g83Var = hfVar4.j;
                    s11 s11Var = s11.CUI_NAME_SDKINIT_ADAPTERINIT;
                    List listL = tv.l();
                    ks3 ks3Var = new ks3(new n03(), new tn1(), new m33(), new zb());
                    if (hs3.b().a == null) {
                        tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                        try {
                            hs3.a().a.c.d = str4;
                            o20 o20Var = hfVar4.a;
                            defpackage.dx dxVarB = at2.b((b21) null, 1, (Object) null);
                            se seVar = new se(hfVar4, str4, beVar2, null);
                            o20Var.getClass();
                            dxVarB.getClass();
                            o50 o50VarB = zn.b(o20Var, dxVarB, (s20) null, new vs3(seVar, null), 2, (Object) null);
                            ?? r10 = o21.f;
                            re reVar = new re(o50VarB, null);
                            qeVar.a = hfVar4;
                            qeVar.b = str4;
                            qeVar.c = tu2VarA;
                            qeVar.d = tu2VarA;
                            qeVar.i = 1;
                            Object objC = r10.c(r3, reVar, qeVar);
                            if (objC != objF) {
                                tu2 tu2Var2 = tu2VarA;
                                obj = objC;
                                r24 = tu2Var2;
                                tu2Var = tu2Var2;
                                ja4Var = (ja4) obj;
                                if (ja4Var instanceof i01) {
                                }
                                r25 = r24;
                                if (ja4Var instanceof r01) {
                                }
                                if (ja4Var instanceof i01) {
                                }
                                fu.a((Closeable) r25, (Throwable) null);
                                return ja4Var;
                            }
                        } catch (Throwable th) {
                            th = th;
                            r22 = tu2VarA;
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
                        rr3VarA = hs3.a(s11Var, tv.l(), true);
                        try {
                            hs3.a().a.c.d = str4;
                            o20 o20Var2 = hfVar4.a;
                            defpackage.dx dxVarB2 = at2.b((b21) null, 1, (Object) null);
                            se seVar2 = new se(hfVar4, str4, beVar2, null);
                            o20Var2.getClass();
                            dxVarB2.getClass();
                            o50 o50VarB2 = zn.b(o20Var2, dxVarB2, (s20) null, new vs3(seVar2, null), 2, (Object) null);
                            ?? r102 = o21.f;
                            re reVar2 = new re(o50VarB2, null);
                            qeVar.a = hfVar4;
                            qeVar.b = str4;
                            qeVar.c = rr3VarA;
                            qeVar.d = rr3VarA;
                            qeVar.i = 3;
                            Object objC2 = r102.c(r3, reVar2, qeVar);
                            if (objC2 != objF) {
                                rr3 rr3Var2 = rr3VarA;
                                obj = objC2;
                                r23 = rr3Var2;
                                rr3Var = rr3Var2;
                                ja4Var3 = (ja4) obj;
                                if (ja4Var3 instanceof i01) {
                                }
                                r26 = r23;
                                if (ja4Var3 instanceof r01) {
                                }
                                if (ja4Var3 instanceof i01) {
                                }
                                fu.a((Closeable) r26, (Throwable) null);
                                return ja4Var3;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            r2 = rr3VarA;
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
                                try {
                                    throw th;
                                } finally {
                                }
                            }
                        }
                    }
                    return objF;
                }
                if (i2 == 1) {
                    Closeable closeable = qeVar.d;
                    ?? r32 = qeVar.c;
                    String str5 = qeVar.b;
                    hf hfVar5 = qeVar.a;
                    n32.b(obj);
                    str4 = str5;
                    hfVar4 = hfVar5;
                    r24 = closeable;
                    tu2Var = r32;
                    ja4Var = (ja4) obj;
                    if (ja4Var instanceof i01) {
                        xs3.a((i01) ja4Var, false);
                    }
                    r25 = r24;
                    if (ja4Var instanceof r01) {
                        ng1Var = hfVar4.l;
                        qeVar.a = hfVar4;
                        qeVar.b = str4;
                        qeVar.c = tu2Var;
                        qeVar.d = r24;
                        qeVar.e = ja4Var;
                        qeVar.f = ng1Var;
                        qeVar.i = 2;
                        if (ng1Var.c(null, qeVar) != objF) {
                            str2 = str4;
                            ja4Var2 = ja4Var;
                            hfVar2 = hfVar4;
                            beVar2 = r24;
                            r3 = tu2Var;
                            yd ydVar = (yd) hfVar2.m.get(str2);
                            if (ydVar == null) {
                            }
                            pv3 pv3Var = hfVar2.e;
                            LinkedHashMap linkedHashMap = hfVar2.m;
                            ke keVarA = defpackage.vw3.a(AdapterStatus.InitializationState.e, "Timeout.", (int) s80.y(hfVar2.i.p()));
                            long jA = hfVar2.a();
                            pv3Var.getClass();
                            pv3.a(linkedHashMap, str2, adapterVersionData, keVarA, jA);
                            j03 j03Var = j03.a;
                            ng1Var.b(null);
                            ja4Var = ja4Var2;
                            r25 = beVar2;
                        }
                        return objF;
                    }
                    if (ja4Var instanceof i01) {
                    }
                    fu.a((Closeable) r25, (Throwable) null);
                    return ja4Var;
                }
                if (i2 == 2) {
                    ng1 ng1Var3 = qeVar.f;
                    ja4Var2 = qeVar.e;
                    ?? r27 = qeVar.d;
                    rr3 rr3Var3 = qeVar.c;
                    str2 = qeVar.b;
                    hfVar2 = qeVar.a;
                    n32.b(obj);
                    ng1Var = ng1Var3;
                    beVar2 = r27;
                    r3 = rr3Var3;
                    try {
                        yd ydVar2 = (yd) hfVar2.m.get(str2);
                        AdapterVersionData adapterVersionData = ydVar2 == null ? ydVar2.b : null;
                        pv3 pv3Var2 = hfVar2.e;
                        LinkedHashMap linkedHashMap2 = hfVar2.m;
                        ke keVarA2 = defpackage.vw3.a(AdapterStatus.InitializationState.e, "Timeout.", (int) s80.y(hfVar2.i.p()));
                        long jA2 = hfVar2.a();
                        pv3Var2.getClass();
                        pv3.a(linkedHashMap2, str2, adapterVersionData, keVarA2, jA2);
                        j03 j03Var2 = j03.a;
                        ng1Var.b(null);
                        ja4Var = ja4Var2;
                        r25 = beVar2;
                        if (ja4Var instanceof i01) {
                            xs3.a((i01) ja4Var, false);
                        }
                        fu.a((Closeable) r25, (Throwable) null);
                        return ja4Var;
                    } finally {
                    }
                }
                if (i2 != 3) {
                    if (i2 != 4) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ng1 ng1Var4 = qeVar.f;
                    ja4Var4 = qeVar.e;
                    ?? r28 = qeVar.d;
                    rr3 rr3Var4 = qeVar.c;
                    str3 = qeVar.b;
                    hfVar3 = qeVar.a;
                    n32.b(obj);
                    ng1Var2 = ng1Var4;
                    beVar2 = r28;
                    r3 = rr3Var4;
                    try {
                        yd ydVar3 = (yd) hfVar3.m.get(str3);
                        AdapterVersionData adapterVersionData2 = ydVar3 == null ? ydVar3.b : null;
                        pv3 pv3Var3 = hfVar3.e;
                        LinkedHashMap linkedHashMap3 = hfVar3.m;
                        ke keVarA3 = defpackage.vw3.a(AdapterStatus.InitializationState.e, "Timeout.", (int) s80.y(hfVar3.i.p()));
                        long jA3 = hfVar3.a();
                        pv3Var3.getClass();
                        pv3.a(linkedHashMap3, str3, adapterVersionData2, keVarA3, jA3);
                        j03 j03Var3 = j03.a;
                        ng1Var2.b(null);
                        ja4Var3 = ja4Var4;
                        r26 = beVar2;
                        if (ja4Var3 instanceof i01) {
                            xs3.a((i01) ja4Var3, false);
                        }
                        fu.a((Closeable) r26, (Throwable) null);
                        return ja4Var3;
                    } finally {
                    }
                }
                Closeable closeable2 = qeVar.d;
                rr3 rr3Var5 = qeVar.c;
                String str6 = qeVar.b;
                hf hfVar6 = qeVar.a;
                n32.b(obj);
                str4 = str6;
                hfVar4 = hfVar6;
                r23 = closeable2;
                rr3Var = rr3Var5;
                ja4Var3 = (ja4) obj;
                if (ja4Var3 instanceof i01) {
                    xs3.a((i01) ja4Var3, false);
                }
                r26 = r23;
                if (ja4Var3 instanceof r01) {
                    ng1Var2 = hfVar4.l;
                    qeVar.a = hfVar4;
                    qeVar.b = str4;
                    qeVar.c = rr3Var;
                    qeVar.d = r23;
                    qeVar.e = ja4Var3;
                    qeVar.f = ng1Var2;
                    qeVar.i = 4;
                    if (ng1Var2.c(null, qeVar) != objF) {
                        str3 = str4;
                        ja4Var4 = ja4Var3;
                        hfVar3 = hfVar4;
                        beVar2 = r23;
                        r3 = rr3Var;
                        yd ydVar32 = (yd) hfVar3.m.get(str3);
                        if (ydVar32 == null) {
                        }
                        pv3 pv3Var32 = hfVar3.e;
                        LinkedHashMap linkedHashMap32 = hfVar3.m;
                        ke keVarA32 = defpackage.vw3.a(AdapterStatus.InitializationState.e, "Timeout.", (int) s80.y(hfVar3.i.p()));
                        long jA32 = hfVar3.a();
                        pv3Var32.getClass();
                        pv3.a(linkedHashMap32, str3, adapterVersionData2, keVarA32, jA32);
                        j03 j03Var32 = j03.a;
                        ng1Var2.b(null);
                        ja4Var3 = ja4Var4;
                        r26 = beVar2;
                    }
                    return objF;
                }
                if (ja4Var3 instanceof i01) {
                }
                fu.a((Closeable) r26, (Throwable) null);
                return ja4Var3;
            } catch (Throwable th3) {
                th = th3;
                rr3VarA = r3;
                r2 = beVar2;
            }
        } catch (Throwable th4) {
            th = th4;
            tu2VarA = r3;
            r22 = beVar2;
            tu2VarA.b(th);
            if (th instanceof la4) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x01cb, code lost:
    
        if (xj.c((java.util.List) r0, r2) == r3) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x017b A[Catch: all -> 0x01a7, TRY_LEAVE, TryCatch #0 {all -> 0x01a7, blocks: (B:53:0x016d, B:55:0x017b), top: B:67:0x016d }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x016c -> B:67:0x016d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(hf hfVar, AdapterInitializationConfig adapterInitializationConfig, Set set, r10 r10Var) throws ok1 {
        xe xeVar;
        AdapterInitializationConfig adapterInitializationConfig2;
        Set set2;
        hf hfVar2;
        Set set3;
        Object objA;
        Set set4;
        hf hfVar3;
        long jA;
        d12 d12Var;
        Collection arrayList;
        Iterator it;
        hf hfVar4;
        hf hfVar5 = hfVar;
        hfVar5.getClass();
        if (r10Var instanceof xe) {
            xeVar = (xe) r10Var;
            int i = xeVar.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                xeVar.j = i - Integer.MIN_VALUE;
            } else {
                xeVar = new xe(hfVar5, r10Var);
            }
        }
        Object objA2 = xeVar.h;
        Object objF = xz0.f();
        int i2 = xeVar.j;
        if (i2 == 0) {
            n32.b(objA2);
            defpackage.dx dxVar = hfVar5.z;
            xeVar.a = hfVar5;
            adapterInitializationConfig2 = adapterInitializationConfig;
            xeVar.b = adapterInitializationConfig2;
            set2 = set;
            xeVar.c = set2;
            xeVar.j = 1;
            if (dxVar.h0(xeVar) != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                set3 = (Set) xeVar.c;
                adapterInitializationConfig2 = (AdapterInitializationConfig) xeVar.b;
                hfVar2 = xeVar.a;
                n32.b(objA2);
                Set set5 = (Set) objA2;
                set3.addAll(set5);
                pn pnVar = hfVar2.g;
                xeVar.a = hfVar2;
                xeVar.b = adapterInitializationConfig2;
                xeVar.c = set5;
                xeVar.j = 3;
                pnVar.getClass();
                objA = pn.a(pnVar, (r10) xeVar);
                if (objA != objF) {
                    objA2 = objA;
                    set4 = set5;
                    hfVar3 = hfVar2;
                    Map mapZ = ((jm) objA2).z();
                    mapZ.getClass();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    while (r1.hasNext()) {
                    }
                    d12 d12Var2 = new d12();
                    if (adapterInitializationConfig2 == null) {
                    }
                    d12Var2.a = jA;
                    if (s80.o(jA, s80.b.c()) <= 0) {
                    }
                    d12Var = d12Var2;
                    arrayList = new ArrayList(linkedHashMap.size());
                    it = linkedHashMap.entrySet().iterator();
                    hfVar4 = hfVar3;
                    if (!it.hasNext()) {
                    }
                }
                return objF;
            }
            if (i2 == 3) {
                set4 = (Set) xeVar.c;
                adapterInitializationConfig2 = (AdapterInitializationConfig) xeVar.b;
                hfVar3 = xeVar.a;
                n32.b(objA2);
                Map mapZ2 = ((jm) objA2).z();
                mapZ2.getClass();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry : mapZ2.entrySet()) {
                    if (set4.contains(entry.getKey())) {
                        linkedHashMap2.put(entry.getKey(), entry.getValue());
                    }
                }
                d12 d12Var22 = new d12();
                jA = adapterInitializationConfig2 == null ? adapterInitializationConfig2.a() : hfVar3.i.p();
                d12Var22.a = jA;
                if (s80.o(jA, s80.b.c()) <= 0) {
                    d12Var22.a = hfVar3.i.p();
                }
                d12Var = d12Var22;
                arrayList = new ArrayList(linkedHashMap2.size());
                it = linkedHashMap2.entrySet().iterator();
                hfVar4 = hfVar3;
                if (!it.hasNext()) {
                }
                return objF;
            }
            if (i2 != 4) {
                if (i2 == 5) {
                    n32.b(objA2);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            arrayList = xeVar.g;
            ng1 ng1Var = xeVar.f;
            Map.Entry entry2 = xeVar.e;
            it = xeVar.d;
            Collection collection = xeVar.c;
            d12Var = (d12) xeVar.b;
            hfVar4 = xeVar.a;
            n32.b(objA2);
            try {
                b21 b21VarD = (b21) hfVar4.n.get(entry2.getKey());
                if (b21VarD == null) {
                    o20 o20Var = hfVar4.a;
                    ye yeVar = new ye(hfVar4, entry2, d12Var, null);
                    sb0 sb0Var = sb0.a;
                    o20Var.getClass();
                    sb0Var.getClass();
                    b21VarD = zn.d(o20Var, sb0Var, (s20) null, new ws3(yeVar, null), 2, (Object) null);
                    LinkedHashMap linkedHashMap3 = hfVar4.n;
                    Object key = entry2.getKey();
                    key.getClass();
                    linkedHashMap3.put(key, b21VarD);
                }
                ng1Var.b(null);
                arrayList.add(b21VarD);
                arrayList = collection;
                if (!it.hasNext()) {
                    entry2 = (Map.Entry) it.next();
                    ng1Var = hfVar4.l;
                    xeVar.a = hfVar4;
                    xeVar.b = d12Var;
                    xeVar.c = arrayList;
                    xeVar.d = it;
                    xeVar.e = entry2;
                    xeVar.f = ng1Var;
                    xeVar.g = arrayList;
                    xeVar.j = 4;
                    if (ng1Var.c(null, xeVar) != objF) {
                        collection = arrayList;
                        b21 b21VarD2 = (b21) hfVar4.n.get(entry2.getKey());
                        if (b21VarD2 == null) {
                        }
                        ng1Var.b(null);
                        arrayList.add(b21VarD2);
                        arrayList = collection;
                        if (!it.hasNext()) {
                            xeVar.a = null;
                            xeVar.b = null;
                            xeVar.c = null;
                            xeVar.d = null;
                            xeVar.e = null;
                            xeVar.f = null;
                            xeVar.g = null;
                            xeVar.j = 5;
                        }
                    }
                }
                return objF;
            } catch (Throwable th) {
                ng1Var.b(null);
                throw th;
            }
        }
        Set set6 = (Set) xeVar.c;
        adapterInitializationConfig2 = (AdapterInitializationConfig) xeVar.b;
        hf hfVar6 = xeVar.a;
        n32.b(objA2);
        set2 = set6;
        hfVar5 = hfVar6;
        pn pnVar2 = hfVar5.g;
        xeVar.a = hfVar5;
        xeVar.b = adapterInitializationConfig2;
        xeVar.c = set2;
        xeVar.j = 2;
        objA2 = pnVar2.a(adapterInitializationConfig2, (r10) xeVar);
        if (objA2 != objF) {
            hfVar2 = hfVar5;
            set3 = set2;
            Set set52 = (Set) objA2;
            set3.addAll(set52);
            pn pnVar3 = hfVar2.g;
            xeVar.a = hfVar2;
            xeVar.b = adapterInitializationConfig2;
            xeVar.c = set52;
            xeVar.j = 3;
            pnVar3.getClass();
            objA = pn.a(pnVar3, (r10) xeVar);
            if (objA != objF) {
            }
        }
        return objF;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(hf hfVar, r10 r10Var) {
        ne neVar;
        ng1 ng1Var;
        if (r10Var instanceof ne) {
            neVar = (ne) r10Var;
            int i = neVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                neVar.e = i - Integer.MIN_VALUE;
            } else {
                neVar = new ne(hfVar, r10Var);
            }
        }
        Object obj = neVar.c;
        Object objF = xz0.f();
        int i2 = neVar.e;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = hfVar.l;
            neVar.a = hfVar;
            neVar.b = ng1Var;
            neVar.e = 1;
            if (ng1Var.c(null, neVar) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = neVar.b;
            hf hfVar2 = neVar.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            hfVar = hfVar2;
        }
        try {
            return dc1.v(hfVar.m);
        } finally {
            ng1Var.b(null);
        }
    }

    public final long a() {
        int i = this.s;
        long jO = this.r;
        if (i != 0) {
            a aVar = s80.b;
            this.h.getClass();
            jO = s80.O(jO, s80.N(u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d), this.t));
        }
        return s80.y(jO);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(hf hfVar, Set set, r10 r10Var) {
        oe oeVar;
        ng1 ng1Var;
        long jC;
        AdapterStatus adapterStatus;
        if (r10Var instanceof oe) {
            oeVar = (oe) r10Var;
            int i = oeVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                oeVar.f = i - Integer.MIN_VALUE;
            } else {
                oeVar = new oe(hfVar, r10Var);
            }
        }
        Object obj = oeVar.d;
        Object objF = xz0.f();
        int i2 = oeVar.f;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = hfVar.l;
            oeVar.a = hfVar;
            oeVar.b = set;
            oeVar.c = ng1Var;
            oeVar.f = 1;
            if (ng1Var.c(null, oeVar) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = oeVar.c;
            set = oeVar.b;
            hf hfVar2 = oeVar.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            hfVar = hfVar2;
        }
        try {
            d12 d12Var = new d12();
            d12Var.a = hfVar.q;
            if (set.isEmpty()) {
                set = hfVar.m.keySet();
            }
            for (String str : wj2.j(set, uj2.d("com.google.android.libraries.ads.mobile.sdk.MobileAds"))) {
                s80 s80VarK = s80.k(d12Var.a);
                yd ydVar = (yd) hfVar.m.get(str);
                if (ydVar != null) {
                    jC = ydVar.c;
                } else {
                    jC = s80.b.c();
                }
                s80 s80VarB = Comparators.b(s80VarK, s80.k(jC));
                s80VarB.getClass();
                d12Var.a = s80VarB.W();
                yd ydVar2 = (yd) hfVar.m.get(str);
                if (((ydVar2 == null || (adapterStatus = ydVar2.a) == null) ? null : adapterStatus.getInitializationState()) == AdapterStatus.InitializationState.e) {
                    s80 s80VarB2 = Comparators.b(s80.k(d12Var.a), s80.k(u80.t(hfVar.a(), defpackage.w80.d)));
                    s80VarB2.getClass();
                    d12Var.a = s80VarB2.W();
                }
            }
            Set setEntrySet = hfVar.m.entrySet();
            LinkedHashMap linkedHashMap = new LinkedHashMap(h02.c(cc1.e(uv.w(setEntrySet, 10)), 16));
            for (Object obj2 : setEntrySet) {
                linkedHashMap.put((String) ((Map.Entry) obj2).getKey(), ((yd) ((Map.Entry) obj2).getValue()).a);
            }
            Map mapX = dc1.x(linkedHashMap);
            mapX.put("com.google.android.libraries.ads.mobile.sdk.MobileAds", hfVar.p);
            pe peVar = new pe(d12Var, mapX);
            ng1Var.b(null);
            return peVar;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d0, code lost:
    
        if (r5.b(r3) != r4) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(hf hfVar, String str, be beVar, r10 r10Var) throws IllegalAccessException, ok1, InstantiationException, IllegalArgumentException, InvocationTargetException {
        me meVar;
        be beVar2;
        String str2;
        ng1 ng1Var;
        hf hfVar2;
        hf hfVar3 = hfVar;
        String str3 = str;
        hfVar3.getClass();
        if (r10Var instanceof me) {
            meVar = (me) r10Var;
            int i = meVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                meVar.f = i - Integer.MIN_VALUE;
            } else {
                meVar = new me(hfVar3, r10Var);
            }
        }
        Object obj = meVar.d;
        Object objF = xz0.f();
        int i2 = meVar.f;
        if (i2 == 0) {
            n32.b(obj);
            if (A.contains(str3)) {
                return new q01(j03.a);
            }
            meVar.a = hfVar3;
            meVar.b = str3;
            beVar2 = beVar;
            meVar.c = beVar2;
            meVar.f = 1;
            if (hfVar3.a(meVar) != objF) {
            }
            return objF;
        }
        if (i2 == 1) {
            be beVar3 = (be) meVar.c;
            str3 = meVar.b;
            hf hfVar4 = meVar.a;
            n32.b(obj);
            beVar2 = beVar3;
            hfVar3 = hfVar4;
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    n32.b(obj);
                    return new m01("The adapter was unable to be instantiated via reflection.", kk1.a);
                }
                if (i2 == 4) {
                    n32.b(obj);
                    return obj;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = (ng1) meVar.c;
            String str4 = meVar.b;
            hfVar2 = meVar.a;
            n32.b(obj);
            str2 = str4;
            ng1Var = ng1Var2;
            try {
                pv3 pv3Var = hfVar2.e;
                LinkedHashMap linkedHashMap = hfVar2.m;
                ke keVarB = defpackage.vw3.b(AdapterStatus.InitializationState.f, "The adapter was unable to be instantiated via reflection.", 4);
                long jA = hfVar2.a();
                pv3Var.getClass();
                pv3.a(linkedHashMap, str2, null, keVarB, jA);
                j03 j03Var = j03.a;
                ng1Var.b(null);
                meVar.a = null;
                meVar.b = null;
                meVar.c = null;
                meVar.f = 3;
            } catch (Throwable th) {
                ng1Var.b(null);
                throw th;
            }
        }
        str2 = str3;
        defpackage.du3 du3VarA = l64.a(hfVar3.d, str2, false, true, null, 10);
        if (du3VarA == null) {
            ng1Var = hfVar3.l;
            meVar.a = hfVar3;
            meVar.b = str2;
            meVar.c = ng1Var;
            meVar.f = 2;
            if (ng1Var.c(null, meVar) != objF) {
                hfVar2 = hfVar3;
                pv3 pv3Var2 = hfVar2.e;
                LinkedHashMap linkedHashMap2 = hfVar2.m;
                ke keVarB2 = defpackage.vw3.b(AdapterStatus.InitializationState.f, "The adapter was unable to be instantiated via reflection.", 4);
                long jA2 = hfVar2.a();
                pv3Var2.getClass();
                pv3.a(linkedHashMap2, str2, null, keVarB2, jA2);
                j03 j03Var2 = j03.a;
                ng1Var.b(null);
                meVar.a = null;
                meVar.b = null;
                meVar.c = null;
                meVar.f = 3;
            }
        } else {
            meVar.a = null;
            meVar.b = null;
            meVar.c = null;
            meVar.f = 4;
            Object objA = hfVar3.a(du3VarA, str2, beVar2, (r10) meVar);
            if (objA != objF) {
                return objA;
            }
        }
        return objF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x023e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(defpackage.du3 du3Var, String str, be beVar, r10 r10Var) throws ok1 {
        ze zeVar;
        AdapterVersionData adapterVersionData;
        ng1 ng1Var;
        String str2;
        AdapterVersionData adapterVersionData2;
        be beVar2;
        hf hfVar;
        defpackage.du3 du3Var2;
        AdapterVersionData adapterVersionData3;
        d94 d94Var;
        hf hfVar2;
        String str3;
        long j;
        ja4 ja4Var;
        defpackage.lo1 lo1Var;
        String str4;
        ng1 ng1Var2;
        ng1 ng1Var3;
        long j2;
        AdapterStatus.InitializationState initializationState;
        hf hfVar3;
        ja4 ja4Var2;
        ng1 ng1Var4;
        ja4 ja4Var3;
        hf hfVar4;
        String str5;
        if (r10Var instanceof ze) {
            zeVar = (ze) r10Var;
            int i = zeVar.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                zeVar.k = i - Integer.MIN_VALUE;
            } else {
                zeVar = new ze(this, r10Var);
            }
        }
        Object obj = zeVar.i;
        Object objF = xz0.f();
        int i2 = zeVar.k;
        try {
            if (i2 == 0) {
                n32.b(obj);
                if (du3Var instanceof tc1) {
                    tc1 tc1Var = (tc1) du3Var;
                    adapterVersionData = new AdapterVersionData(tc1Var.a.getVersionInfo().toString(), tc1Var.a.getSDKVersionInfo().toString());
                } else {
                    adapterVersionData = null;
                }
                ng1Var = this.l;
                zeVar.a = this;
                zeVar.b = du3Var;
                zeVar.c = str;
                zeVar.d = beVar;
                zeVar.e = adapterVersionData;
                zeVar.f = ng1Var;
                zeVar.k = 1;
                if (ng1Var.c(null, zeVar) != objF) {
                    str2 = str;
                    adapterVersionData2 = adapterVersionData;
                    beVar2 = beVar;
                    hfVar = this;
                    du3Var2 = du3Var;
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    j = zeVar.h;
                    d94Var = (d94) zeVar.d;
                    AdapterVersionData adapterVersionData4 = (AdapterVersionData) zeVar.c;
                    String str6 = (String) zeVar.b;
                    hf hfVar5 = zeVar.a;
                    n32.b(obj);
                    str3 = str6;
                    hfVar2 = hfVar5;
                    adapterVersionData3 = adapterVersionData4;
                    a aVar = s80.b;
                    d94Var.getClass();
                    defpackage.lo1 lo1Var2 = new defpackage.lo1((ja4) obj, s80.k(u80.t(SystemClock.elapsedRealtime() - j, defpackage.w80.d)));
                    ja4Var = (ja4) lo1Var2.a();
                    long jW = ((s80) lo1Var2.b()).W();
                    hfVar2.getClass();
                    if (!(ja4Var instanceof q01)) {
                        lo1Var = new defpackage.lo1(AdapterStatus.InitializationState.d, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                    } else {
                        if (!(ja4Var instanceof i01)) {
                            defpackage.iq3.a();
                            return null;
                        }
                        lo1Var = new defpackage.lo1(AdapterStatus.InitializationState.f, defpackage.sp3.a((i01) ja4Var));
                    }
                    AdapterStatus.InitializationState initializationState2 = (AdapterStatus.InitializationState) lo1Var.a();
                    str4 = (String) lo1Var.b();
                    ng1Var2 = hfVar2.l;
                    zeVar.a = hfVar2;
                    zeVar.b = str3;
                    zeVar.c = adapterVersionData3;
                    zeVar.d = ja4Var;
                    zeVar.e = initializationState2;
                    zeVar.f = str4;
                    zeVar.g = ng1Var2;
                    zeVar.h = jW;
                    zeVar.k = 3;
                    if (ng1Var2.c(null, zeVar) != objF) {
                        ng1Var3 = ng1Var2;
                        j2 = jW;
                        initializationState = initializationState2;
                        hfVar3 = hfVar2;
                        AdapterVersionData adapterVersionData5 = adapterVersionData3;
                        pv3 pv3Var = hfVar3.e;
                        LinkedHashMap linkedHashMap = hfVar3.m;
                        ke keVarA = defpackage.vw3.a(initializationState, str4, (int) s80.y(j2));
                        long jA = hfVar3.a();
                        pv3Var.getClass();
                        pv3.a(linkedHashMap, str3, adapterVersionData5, keVarA, jA);
                        j03 j03Var = j03.a;
                        ng1Var.b(null);
                        zeVar.a = hfVar3;
                        zeVar.b = str3;
                        zeVar.c = ja4Var;
                        zeVar.d = initializationState;
                        zeVar.e = null;
                        zeVar.f = null;
                        zeVar.g = null;
                        zeVar.k = 4;
                        if (hfVar3.b(zeVar) != objF) {
                        }
                    }
                    return objF;
                }
                if (i2 == 3) {
                    long j3 = zeVar.h;
                    ng1Var3 = zeVar.g;
                    str4 = (String) zeVar.f;
                    AdapterStatus.InitializationState initializationState3 = (AdapterStatus.InitializationState) zeVar.e;
                    ja4Var = (ja4) zeVar.d;
                    adapterVersionData3 = (AdapterVersionData) zeVar.c;
                    str3 = (String) zeVar.b;
                    hfVar2 = zeVar.a;
                    n32.b(obj);
                    j2 = j3;
                    initializationState = initializationState3;
                    hfVar3 = hfVar2;
                    AdapterVersionData adapterVersionData52 = adapterVersionData3;
                    try {
                        pv3 pv3Var2 = hfVar3.e;
                        LinkedHashMap linkedHashMap2 = hfVar3.m;
                        ke keVarA2 = defpackage.vw3.a(initializationState, str4, (int) s80.y(j2));
                        long jA2 = hfVar3.a();
                        pv3Var2.getClass();
                        pv3.a(linkedHashMap2, str3, adapterVersionData52, keVarA2, jA2);
                        j03 j03Var2 = j03.a;
                        ng1Var.b(null);
                        zeVar.a = hfVar3;
                        zeVar.b = str3;
                        zeVar.c = ja4Var;
                        zeVar.d = initializationState;
                        zeVar.e = null;
                        zeVar.f = null;
                        zeVar.g = null;
                        zeVar.k = 4;
                        if (hfVar3.b(zeVar) != objF) {
                            ja4Var2 = ja4Var;
                            if (initializationState == AdapterStatus.InitializationState.d) {
                            }
                        }
                        return objF;
                    } finally {
                    }
                }
                if (i2 != 4) {
                    if (i2 != 5) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ng1 ng1Var5 = (ng1) zeVar.d;
                    ja4 ja4Var4 = (ja4) zeVar.c;
                    str5 = (String) zeVar.b;
                    hfVar4 = zeVar.a;
                    n32.b(obj);
                    ng1Var4 = ng1Var5;
                    ja4Var3 = ja4Var4;
                    try {
                        hfVar4.w.add(str5);
                        return ja4Var3;
                    } finally {
                    }
                }
                initializationState = (AdapterStatus.InitializationState) zeVar.d;
                ja4Var2 = (ja4) zeVar.c;
                String str7 = (String) zeVar.b;
                hf hfVar6 = zeVar.a;
                n32.b(obj);
                str3 = str7;
                hfVar3 = hfVar6;
                if (initializationState == AdapterStatus.InitializationState.d) {
                    return ja4Var2;
                }
                ng1 ng1Var6 = hfVar3.u;
                zeVar.a = hfVar3;
                zeVar.b = str3;
                zeVar.c = ja4Var2;
                zeVar.d = ng1Var6;
                zeVar.k = 5;
                if (ng1Var6.c(null, zeVar) != objF) {
                    ja4 ja4Var5 = ja4Var2;
                    ng1Var4 = ng1Var6;
                    ja4Var3 = ja4Var5;
                    hfVar4 = hfVar3;
                    str5 = str3;
                    hfVar4.w.add(str5);
                    return ja4Var3;
                }
                return objF;
            }
            ng1 ng1Var7 = (ng1) zeVar.f;
            AdapterVersionData adapterVersionData6 = (AdapterVersionData) zeVar.e;
            beVar2 = (be) zeVar.d;
            String str8 = (String) zeVar.c;
            du3Var2 = (defpackage.du3) zeVar.b;
            hfVar = zeVar.a;
            n32.b(obj);
            ng1Var = ng1Var7;
            adapterVersionData2 = adapterVersionData6;
            str2 = str8;
            pv3 pv3Var3 = hfVar.e;
            LinkedHashMap linkedHashMap3 = hfVar.m;
            ke keVarB = defpackage.vw3.b(AdapterStatus.InitializationState.c, "The adapter is still initializing.", 4);
            pv3Var3.getClass();
            pv3.a(linkedHashMap3, str2, adapterVersionData2, keVarB, 0L);
            AdapterVersionData adapterVersionData7 = adapterVersionData2;
            j03 j03Var3 = j03.a;
            ng1Var.b(null);
            Context contextG = hfVar.f.g();
            if (contextG == null) {
                contextG = hfVar.c;
            }
            defpackage.wx3 wx3Var = o21.f;
            d94 d94Var2 = hfVar.h;
            d94Var2.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            a20 a20Var = hfVar.b;
            af afVar = new af(du3Var2, contextG, beVar2, null);
            zeVar.a = hfVar;
            zeVar.b = str2;
            zeVar.c = adapterVersionData7;
            zeVar.d = d94Var2;
            zeVar.e = null;
            zeVar.f = null;
            zeVar.h = jElapsedRealtime;
            zeVar.k = 2;
            Object objG = zn.g(a20Var, afVar, zeVar);
            if (objG != objF) {
                adapterVersionData3 = adapterVersionData7;
                d94Var = d94Var2;
                hfVar2 = hfVar;
                str3 = str2;
                obj = objG;
                j = jElapsedRealtime;
                a aVar2 = s80.b;
                d94Var.getClass();
                defpackage.lo1 lo1Var22 = new defpackage.lo1((ja4) obj, s80.k(u80.t(SystemClock.elapsedRealtime() - j, defpackage.w80.d)));
                ja4Var = (ja4) lo1Var22.a();
                long jW2 = ((s80) lo1Var22.b()).W();
                hfVar2.getClass();
                if (!(ja4Var instanceof q01)) {
                }
                AdapterStatus.InitializationState initializationState22 = (AdapterStatus.InitializationState) lo1Var.a();
                str4 = (String) lo1Var.b();
                ng1Var2 = hfVar2.l;
                zeVar.a = hfVar2;
                zeVar.b = str3;
                zeVar.c = adapterVersionData3;
                zeVar.d = ja4Var;
                zeVar.e = initializationState22;
                zeVar.f = str4;
                zeVar.g = ng1Var2;
                zeVar.h = jW2;
                zeVar.k = 3;
                if (ng1Var2.c(null, zeVar) != objF) {
                }
            }
            return objF;
        } finally {
        }
    }

    public final Object a(BaseRequest baseRequest, String str, s10 s10Var) {
        return a(this, baseRequest, str, (r10) s10Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(hf hfVar, BaseRequest baseRequest, String str, r10 r10Var) {
        bf bfVar;
        ng1 ng1Var;
        if (r10Var instanceof bf) {
            bfVar = (bf) r10Var;
            int i = bfVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                bfVar.g = i - Integer.MIN_VALUE;
            } else {
                bfVar = new bf(hfVar, r10Var);
            }
        }
        Object obj = bfVar.e;
        Object objF = xz0.f();
        int i2 = bfVar.g;
        boolean z = true;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = hfVar.u;
            bfVar.a = hfVar;
            bfVar.b = baseRequest;
            bfVar.c = str;
            bfVar.d = ng1Var;
            bfVar.g = 1;
            if (ng1Var.c(null, bfVar) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = bfVar.d;
            str = bfVar.c;
            baseRequest = bfVar.b;
            hf hfVar2 = bfVar.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            hfVar = hfVar2;
        }
        try {
            if (!baseRequest.C()) {
                return fn.a(true);
            }
            Set set = hfVar.x;
            if (set == null) {
                return fn.a(false);
            }
            pn pnVar = hfVar.g;
            List listE = sv.e(str);
            ex0 ex0Var = hfVar.i;
            pnVar.getClass();
            List listA = pn.a(listE, ex0Var);
            if (!(listA instanceof Collection) || !listA.isEmpty()) {
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    if (set.contains((String) it.next())) {
                        if (!listA.isEmpty()) {
                            Iterator it2 = listA.iterator();
                            while (it2.hasNext()) {
                                if (hfVar.w.contains((String) it2.next())) {
                                    break;
                                }
                            }
                        }
                        z = false;
                        return fn.a(z);
                    }
                }
            }
            return fn.a(true);
        } finally {
            ng1Var.b(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v5, types: [com.google.android.libraries.ads.mobile.sdk.initialization.AdapterStatus] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(hf hfVar, ke keVar, r10 r10Var) {
        ef efVar;
        ng1 ng1Var;
        ke keVar2;
        if (r10Var instanceof ef) {
            efVar = (ef) r10Var;
            int i = efVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                efVar.f = i - Integer.MIN_VALUE;
            } else {
                efVar = new ef(hfVar, r10Var);
            }
        }
        Object obj = efVar.d;
        Object objF = xz0.f();
        int i2 = efVar.f;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = hfVar.l;
            efVar.a = hfVar;
            efVar.b = keVar;
            efVar.c = ng1Var;
            efVar.f = 1;
            keVar2 = keVar;
            if (ng1Var.c(null, efVar) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = efVar.c;
            ?? r6 = efVar.b;
            hf hfVar2 = efVar.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            hfVar = hfVar2;
            keVar2 = r6;
        }
        try {
            hfVar.p = keVar2;
            a aVar = s80.b;
            hfVar.h.getClass();
            hfVar.q = s80.N(u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d), hfVar.o);
            return j03.a;
        } finally {
            ng1Var.b(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r10 r10Var) {
        ff ffVar;
        ng1 ng1Var;
        if (r10Var instanceof ff) {
            ffVar = (ff) r10Var;
            int i = ffVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ffVar.e = i - Integer.MIN_VALUE;
            } else {
                ffVar = new ff(this, r10Var);
            }
        }
        Object obj = ffVar.c;
        Object objF = xz0.f();
        int i2 = ffVar.e;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = this.l;
            ffVar.a = this;
            ffVar.b = ng1Var;
            ffVar.e = 1;
            if (ng1Var.c(null, ffVar) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = ffVar.b;
            hf hfVar = ffVar.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = hfVar;
        }
        try {
            if (this.s == 0) {
                if (s80.s(this.t, s80.b.c())) {
                    this.t = this.o;
                } else {
                    this.h.getClass();
                    this.t = u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d);
                }
            }
            this.s++;
            ng1Var.b(null);
            return j03.a;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }
}
