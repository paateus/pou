package ads_mobile_sdk;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.VersionInfo;
import com.google.android.gms.ads.mediation.Adapter;
import com.google.android.gms.ads.mediation.MediationConfiguration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class tc1 {
    public final Adapter a;

    public tc1(Adapter adapter) {
        adapter.getClass();
        this.a = adapter;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final ArrayList a(tc1 tc1Var, be beVar) {
        AdFormat adFormat;
        tc1Var.getClass();
        List<ee> listW = beVar.w();
        listW.getClass();
        ArrayList arrayList = new ArrayList(uv.w(listW, 10));
        for (ee eeVar : listW) {
            String strW = eeVar.w();
            strW.getClass();
            switch (strW.hashCode()) {
                case -1396342996:
                    if (strW.equals("banner")) {
                        adFormat = AdFormat.BANNER;
                        break;
                    } else {
                        adFormat = AdFormat.UNKNOWN;
                        break;
                    }
                case -1052618729:
                    if (strW.equals("native")) {
                        adFormat = AdFormat.NATIVE;
                        break;
                    }
                    break;
                case -239580146:
                    if (strW.equals("rewarded")) {
                        adFormat = AdFormat.REWARDED;
                        break;
                    }
                    break;
                case 604727084:
                    if (strW.equals("interstitial")) {
                        adFormat = AdFormat.INTERSTITIAL;
                        break;
                    }
                    break;
                case 1167692200:
                    if (strW.equals("app_open")) {
                        adFormat = AdFormat.APP_OPEN_AD;
                        break;
                    }
                    break;
                case 1778294298:
                    if (strW.equals("app_open_ad")) {
                        adFormat = AdFormat.APP_OPEN_AD;
                        break;
                    }
                    break;
                case 1911491517:
                    if (strW.equals("rewarded_interstitial")) {
                        adFormat = AdFormat.REWARDED_INTERSTITIAL;
                        break;
                    }
                    break;
            }
            Bundle bundle = new Bundle();
            Map mapV = eeVar.v();
            mapV.getClass();
            for (Map.Entry entry : mapV.entrySet()) {
                bundle.putString((String) entry.getKey(), (String) entry.getValue());
            }
            arrayList.add(new MediationConfiguration(adFormat, bundle));
        }
        return arrayList;
    }

    public final Object b(Context context, be beVar, r10 r10Var) {
        if (!vz0.a(Looper.getMainLooper(), Looper.myLooper())) {
            t72.a("Check failed.");
            return null;
        }
        zp zpVar = new zp(wz0.c(r10Var), 1);
        zpVar.G();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        try {
            this.a.initialize(context, new sc1(atomicBoolean, zpVar), a(this, beVar));
        } catch (Throwable th) {
            if (!atomicBoolean.getAndSet(true)) {
                a aVar = l32.b;
                zpVar.resumeWith(l32.b(new j01(th, kk1.m, "Exception caught initializing adapter: ".concat(th.getClass().getName()))));
            }
        }
        Object objA = zpVar.A();
        if (objA == xz0.f()) {
            t40.c(r10Var);
        }
        return objA;
    }

    public final VersionInfo b() {
        return this.a.getVersionInfo();
    }

    public final VersionInfo a() {
        return this.a.getSDKVersionInfo();
    }

    public Object a(Context context, be beVar, r10 r10Var) {
        return b(context, beVar, r10Var);
    }
}
