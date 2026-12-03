package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.os.Build;
import android.os.Looper;
import android.view.WindowManager;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig;
import defpackage.bt3;
import defpackage.d94;
import defpackage.hn3;
import defpackage.vg4;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ni {
    public final Context a;
    public final d94 b;
    public final g30 c;
    public final uv d;
    public final ex0 e;
    public final ao0 f;
    public final vg4 g;
    public final qn h;
    public final cn0 i;
    public final e11 j;

    public ni(Context context, ja1 ja1Var, String str, String str2, d94 d94Var, g30 g30Var, uv uvVar, ex0 ex0Var, ao0 ao0Var, vg4 vg4Var, qn qnVar, cn0 cn0Var) {
        String strC;
        PackageInfo packageInfo;
        context.getClass();
        ja1Var.getClass();
        str.getClass();
        str2.getClass();
        d94Var.getClass();
        g30Var.getClass();
        uvVar.getClass();
        ex0Var.getClass();
        ao0Var.getClass();
        vg4Var.getClass();
        qnVar.getClass();
        cn0Var.getClass();
        this.a = context;
        this.b = d94Var;
        this.c = g30Var;
        this.d = uvVar;
        this.e = ex0Var;
        this.f = ao0Var;
        this.g = vg4Var;
        this.h = qnVar;
        this.i = cn0Var;
        Rect rectA = a();
        PackageManager packageManager = context.getPackageManager();
        String str3 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        String str4 = (packageManager == null || (packageInfo = packageManager.getPackageInfo(context.getPackageName(), 128)) == null || (str4 = packageInfo.versionName) == null) ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : str4;
        k1 k1VarW = e11.w();
        k1VarW.getClass();
        g11 g11VarA = hn3.a(k1VarW);
        g11VarA.b();
        g11VarA.c();
        String str5 = Build.VERSION.RELEASE;
        str5.getClass();
        g11VarA.g(str5);
        String str6 = Build.MODEL;
        str6.getClass();
        g11VarA.f(str6);
        g11VarA.c(Build.VERSION.SDK_INT);
        g11VarA.h(str2);
        g11VarA.a(str);
        String packageName = context.getPackageName();
        packageName.getClass();
        g11VarA.c(packageName);
        g11VarA.d(str4);
        InitializationConfig initializationConfigA = ja1Var.a();
        if (initializationConfigA != null && (strC = initializationConfigA.c()) != null) {
            str3 = strC;
        }
        g11VarA.b(str3);
        String country = Locale.getDefault().getCountry();
        country.getClass();
        g11VarA.e(country);
        g11VarA.b(rectA.width());
        g11VarA.a(rectA.height());
        this.j = g11VarA.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x028c A[LOOP:1: B:69:0x0286->B:71:0x028c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02e7 A[LOOP:3: B:79:0x02e1->B:81:0x02e7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0353 A[LOOP:4: B:83:0x034d->B:85:0x0353, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x03ae A[LOOP:6: B:93:0x03a8->B:95:0x03ae, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r10 r10Var) throws ok1, NoSuchAlgorithmException {
        mi miVar;
        String str;
        ActivityManager.MemoryInfo memoryInfo;
        lv lvVar;
        rr3 rr3Var;
        g11 g11Var;
        rr3 rr3Var2;
        ks3 ks3Var;
        g11 g11Var2;
        g11 g11Var3;
        ni niVar;
        g11 g11Var4;
        g11 g11Var5;
        ks3 ks3Var2;
        rr3 rr3Var3;
        String str2;
        Iterator it;
        uj2 uj2VarE;
        s11 s11Var;
        ni niVar2 = this;
        if (r10Var instanceof mi) {
            miVar = (mi) r10Var;
            int i = miVar.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                miVar.k = i - Integer.MIN_VALUE;
            } else {
                miVar = new mi(niVar2, r10Var);
            }
        }
        Object objI = miVar.i;
        Object objF = xz0.f();
        int i2 = miVar.k;
        mt1 mt1VarA = null;
        if (i2 == 0) {
            n32.b(objI);
            Thread thread = Looper.getMainLooper().getThread();
            thread.getClass();
            StackTraceElement[] stackTrace = thread.getStackTrace();
            stackTrace.getClass();
            String strZ = oj.Z(stackTrace, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (nm0) null, 62, (Object) null);
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                byte[] bytes = strZ.getBytes(defpackage.zs.b);
                bytes.getClass();
                messageDigest.update(bytes);
                jr2 jr2Var = jr2.a;
                str = String.format(Locale.US, "%032X", Arrays.copyOf(new Object[]{new BigInteger(1, messageDigest.digest())}, 1));
            } catch (Exception unused) {
                str = null;
            }
            if (str == null) {
                str = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            }
            Object systemService = niVar2.a.getSystemService("activity");
            systemService.getClass();
            memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
            uv uvVar = niVar2.d;
            mv mvVar = uvVar.j;
            if (mvVar == null) {
                zn.d(uvVar.c, (a20) null, (s20) null, new sv(uvVar, null), 3, (Object) null);
            }
            lvVar = mvVar != null ? mvVar.b : null;
            Thread thread2 = Looper.getMainLooper().getThread();
            thread2.getClass();
            WeakHashMap weakHashMap = hs3.a;
            thread2.getClass();
            WeakHashMap weakHashMap2 = hs3.a;
            synchronized (weakHashMap2) {
                gs3 gs3Var = (gs3) weakHashMap2.get(thread2);
                rr3Var = gs3Var != null ? gs3Var.a : null;
            }
            ks3 ks3Var3 = rr3Var != null ? rr3Var.a : null;
            vz0.a aVarU = niVar2.j.u();
            aVarU.getClass();
            k1 k1Var = (k1) aVarU;
            k1Var.getClass();
            g11Var = new g11(k1Var);
            niVar2.b.getClass();
            k1Var.I(System.currentTimeMillis());
            strZ.getClass();
            k1Var.k0(strZ);
            k1Var.j0(str);
            ex0 ex0Var = niVar2.e;
            ex0Var.getClass();
            double dDoubleValue = ((Number) ex0Var.a("gads:system_health:anr_watchdog:sample_rate", Double.valueOf(0.05d), yr.c)).doubleValue();
            k1Var.C(dDoubleValue > 0.0d ? (long) (1.0d / dDoubleValue) : 0L);
            g30 g30Var = niVar2.c;
            miVar.a = niVar2;
            miVar.b = memoryInfo;
            miVar.c = lvVar;
            miVar.d = rr3Var;
            miVar.e = ks3Var3;
            miVar.f = g11Var;
            miVar.g = g11Var;
            miVar.h = g11Var;
            miVar.k = 1;
            g30Var.getClass();
            objI = g30.i(g30Var, miVar);
            if (objI != objF) {
                ks3 ks3Var4 = ks3Var3;
                rr3Var2 = rr3Var;
                ks3Var = ks3Var4;
                g11Var2 = g11Var;
                g11Var3 = g11Var2;
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            g11Var4 = (g11) miVar.e;
            g11Var5 = (g11) miVar.d;
            ks3Var2 = (ks3) miVar.c;
            rr3Var3 = (rr3) miVar.b;
            niVar = miVar.a;
            n32.b(objI);
            str2 = (String) objI;
            if (str2 != null) {
                g11Var4.getClass();
                g11Var4.a.n0(str2);
            }
            List listT = g11Var4.a.T();
            listT.getClass();
            new lo0(listT);
            List listF0 = es2.F0(niVar.e.s.c(), new String[]{","}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList();
            it = listF0.iterator();
            while (it.hasNext()) {
                Long lS = zr2.s((String) it.next());
                if (lS != null) {
                    arrayList.add(lS);
                }
            }
            g11Var4.a.z(arrayList);
            g11Var4.a.B(((rs1) niVar.h.a).c);
            ConcurrentHashMap concurrentHashMap = niVar.h.d;
            LinkedHashMap linkedHashMap = new LinkedHashMap(cc1.e(concurrentHashMap.size()));
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                linkedHashMap.put(entry.getKey(), Integer.valueOf(((AtomicInteger) entry.getValue()).get()));
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                if (((Number) entry2.getValue()).intValue() > 0) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
            for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                j53 j53Var = (j53) entry3.getKey();
                int iIntValue = ((Number) entry3.getValue()).intValue();
                List listV = g11Var4.a.V();
                listV.getClass();
                new lo0(listV);
                cv cvVarV = a11.v();
                cvVarV.getClass();
                cvVarV.getClass();
                nt1 nt1VarA = defpackage.jv3.a(j53Var);
                nt1VarA.getClass();
                cvVarV.i(nt1VarA);
                cvVarV.h(iIntValue);
                vz0 vz0VarB = cvVarV.b();
                vz0VarB.getClass();
                a11 a11Var = (a11) vz0VarB;
                a11Var.getClass();
                g11Var4.a.j(a11Var);
            }
            ConcurrentHashMap concurrentHashMap2 = niVar.h.e;
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(cc1.e(concurrentHashMap2.size()));
            for (Map.Entry entry4 : concurrentHashMap2.entrySet()) {
                linkedHashMap3.put(entry4.getKey(), Integer.valueOf(((AtomicInteger) entry4.getValue()).get()));
            }
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            for (Map.Entry entry5 : linkedHashMap3.entrySet()) {
                if (((Number) entry5.getValue()).intValue() > 0) {
                    linkedHashMap4.put(entry5.getKey(), entry5.getValue());
                }
            }
            for (Map.Entry entry6 : linkedHashMap4.entrySet()) {
                j53 j53Var2 = (j53) entry6.getKey();
                int iIntValue2 = ((Number) entry6.getValue()).intValue();
                List listX = g11Var4.a.X();
                listX.getClass();
                new lo0(listX);
                cv cvVarV2 = a11.v();
                cvVarV2.getClass();
                cvVarV2.getClass();
                nt1 nt1VarA2 = defpackage.jv3.a(j53Var2);
                nt1VarA2.getClass();
                cvVarV2.i(nt1VarA2);
                cvVarV2.h(iIntValue2);
                vz0 vz0VarB2 = cvVarV2.b();
                vz0VarB2.getClass();
                a11 a11Var2 = (a11) vz0VarB2;
                a11Var2.getClass();
                g11Var4.a.x(a11Var2);
            }
            Object obj = niVar.i.b.get();
            obj.getClass();
            mm0 mm0Var = (mm0) obj;
            mm0Var.getClass();
            g11Var4.a.m(mm0Var);
            g11Var4.a.w(niVar.i.d.get());
            Object obj2 = niVar.i.c.get();
            obj2.getClass();
            om0 om0Var = (om0) obj2;
            om0Var.getClass();
            g11Var4.a.r(om0Var);
            nm0 nm0VarA = niVar.i.a();
            nm0VarA.getClass();
            g11Var4.a.p(nm0VarA);
            if (rr3Var3 != null && (uj2VarE = rr3Var3.e()) != null && (s11Var = uj2VarE.c) != null && (mt1VarA = mt1.a(s11Var.getNumber())) == null) {
                mt1VarA = mt1.CUI_NAME_UNKNOWN;
            }
            if (mt1VarA != null) {
                g11Var4.a.n(mt1VarA);
            }
            List listR = g11Var4.a.R();
            listR.getClass();
            new lo0(listR);
            g11Var4.a.P();
            List listR2 = g11Var4.a.R();
            listR2.getClass();
            new lo0(listR2);
            ArrayList arrayList2 = new ArrayList();
            while (rr3Var3 != null) {
                mt1 mt1VarA2 = mt1.a(rr3Var3.e().c.getNumber());
                if (mt1VarA2 == null) {
                    mt1VarA2 = mt1.CUI_NAME_UNKNOWN;
                }
                arrayList2.add(mt1VarA2);
                rr3Var3 = rr3Var3.b;
            }
            g11Var4.a.t(arrayList2);
            if (ks3Var2 != null) {
                bt3.a(g11Var4, ks3Var2);
            }
            return g11Var5.a();
        }
        g11 g11Var6 = miVar.h;
        g11Var2 = miVar.g;
        g11Var3 = miVar.f;
        ks3Var = (ks3) miVar.e;
        rr3Var2 = (rr3) miVar.d;
        lvVar = (lv) miVar.c;
        memoryInfo = (ActivityManager.MemoryInfo) miVar.b;
        ni niVar3 = miVar.a;
        n32.b(objI);
        g11Var = g11Var6;
        niVar2 = niVar3;
        String str3 = (String) objI;
        if (str3 == null) {
            str3 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        g11Var.getClass();
        g11Var.a.i0(str3);
        g11Var2.a.K(Runtime.getRuntime().availableProcessors());
        g11Var2.a.M(memoryInfo.totalMem);
        g11Var2.a.i(memoryInfo.availMem);
        g11Var2.a.F(memoryInfo.threshold);
        g11Var2.a.u(memoryInfo.lowMemory);
        if (lvVar == null) {
            gc gcVarV = lv.v();
            gcVarV.getClass();
            gcVarV.getClass();
            vz0 vz0VarB3 = gcVarV.b();
            vz0VarB3.getClass();
            lvVar = (lv) vz0VarB3;
        }
        lvVar.getClass();
        g11Var2.a.l(lvVar);
        vg4 vg4Var = niVar2.g;
        miVar.a = niVar2;
        miVar.b = rr3Var2;
        miVar.c = ks3Var;
        miVar.d = g11Var3;
        miVar.e = g11Var2;
        miVar.f = null;
        miVar.g = null;
        miVar.h = null;
        miVar.k = 2;
        vg4Var.getClass();
        objI = vg4.a(vg4Var, miVar);
        if (objI != objF) {
            niVar = niVar2;
            g11Var4 = g11Var2;
            g11Var5 = g11Var3;
            ks3Var2 = ks3Var;
            rr3Var3 = rr3Var2;
            str2 = (String) objI;
            if (str2 != null) {
            }
            List listT2 = g11Var4.a.T();
            listT2.getClass();
            new lo0(listT2);
            List listF02 = es2.F0(niVar.e.s.c(), new String[]{","}, false, 0, 6, (Object) null);
            ArrayList arrayList3 = new ArrayList();
            it = listF02.iterator();
            while (it.hasNext()) {
            }
            g11Var4.a.z(arrayList3);
            g11Var4.a.B(((rs1) niVar.h.a).c);
            ConcurrentHashMap concurrentHashMap3 = niVar.h.d;
            LinkedHashMap linkedHashMap5 = new LinkedHashMap(cc1.e(concurrentHashMap3.size()));
            while (r1.hasNext()) {
            }
            LinkedHashMap linkedHashMap22 = new LinkedHashMap();
            while (r6.hasNext()) {
            }
            while (r1.hasNext()) {
            }
            ConcurrentHashMap concurrentHashMap22 = niVar.h.e;
            LinkedHashMap linkedHashMap32 = new LinkedHashMap(cc1.e(concurrentHashMap22.size()));
            while (r1.hasNext()) {
            }
            LinkedHashMap linkedHashMap42 = new LinkedHashMap();
            while (r6.hasNext()) {
            }
            while (r1.hasNext()) {
            }
            Object obj3 = niVar.i.b.get();
            obj3.getClass();
            mm0 mm0Var2 = (mm0) obj3;
            mm0Var2.getClass();
            g11Var4.a.m(mm0Var2);
            g11Var4.a.w(niVar.i.d.get());
            Object obj22 = niVar.i.c.get();
            obj22.getClass();
            om0 om0Var2 = (om0) obj22;
            om0Var2.getClass();
            g11Var4.a.r(om0Var2);
            nm0 nm0VarA2 = niVar.i.a();
            nm0VarA2.getClass();
            g11Var4.a.p(nm0VarA2);
            if (rr3Var3 != null) {
                mt1VarA = mt1.CUI_NAME_UNKNOWN;
            }
            if (mt1VarA != null) {
            }
            List listR3 = g11Var4.a.R();
            listR3.getClass();
            new lo0(listR3);
            g11Var4.a.P();
            List listR22 = g11Var4.a.R();
            listR22.getClass();
            new lo0(listR22);
            ArrayList arrayList22 = new ArrayList();
            while (rr3Var3 != null) {
            }
            g11Var4.a.t(arrayList22);
            if (ks3Var2 != null) {
            }
            return g11Var5.a();
        }
        return objF;
    }

    public final Rect a() {
        Rect bounds;
        WindowManager windowManagerB = this.f.b(this.a);
        if (Build.VERSION.SDK_INT >= 30) {
            bounds = windowManagerB.getMaximumWindowMetrics().getBounds();
        } else {
            Rect rect = new Rect();
            windowManagerB.getDefaultDisplay().getRectSize(rect);
            bounds = rect;
        }
        bounds.getClass();
        return bounds;
    }
}
