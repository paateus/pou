package ads_mobile_sdk;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.mediation.MediationConfiguration;
import com.google.android.gms.ads.mediation.rtb.RtbAdapter;
import com.google.android.gms.ads.mediation.rtb.RtbSignalData;
import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import defpackage.l64;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class z83 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ b93 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Bundle e;
    public final /* synthetic */ Bundle f;
    public final /* synthetic */ AdSize g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z83(Bundle bundle, Bundle bundle2, AdSize adSize, b93 b93Var, String str, String str2, r10 r10Var) {
        super(2, r10Var);
        this.b = b93Var;
        this.c = str;
        this.d = str2;
        this.e = bundle;
        this.f = bundle2;
        this.g = adSize;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new z83(this.e, this.f, this.g, this.b, this.c, this.d, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        zp zpVar;
        AdFormat adFormat;
        Object objF = xz0.f();
        int i = this.a;
        com.google.android.gms.ads.AdSize adSize = null;
        if (i != 0) {
            if (i == 1) {
                n32.b(obj);
                return obj;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        n32.b(obj);
        b93 b93Var = this.b;
        String str = this.c;
        String str2 = this.d;
        Bundle bundle = this.e;
        Bundle bundle2 = this.f;
        AdSize adSize2 = this.g;
        this.a = 1;
        defpackage.du3 du3VarA = l64.a(b93Var.e, str, true, false, null, 12);
        zp zpVar2 = new zp(wz0.c(this), 1);
        zpVar2.G();
        a aVar = s80.b;
        b93Var.b.getClass();
        long jT = u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d);
        if (du3VarA == null || !(du3VarA instanceof u83)) {
            a aVar2 = l32.b;
            zpVar = zpVar2;
            zpVar.resumeWith(l32.b(new m83(str, null, null, "Adapter failed to instantiate.", fn.c(1), 78)));
        } else {
            u83 u83Var = (u83) du3VarA;
            hs3.a().a.c.e = u83Var.a.getVersionInfo().toString();
            g93 g93Var = new g93(str, u83Var, jT, b93Var.b, zpVar2);
            Context contextG = b93Var.d.g();
            if (contextG == null) {
                contextG = b93Var.a;
            }
            contextG.getClass();
            str2.getClass();
            bundle.getClass();
            bundle2.getClass();
            RtbAdapter rtbAdapter = u83Var.b;
            switch (str2.hashCode()) {
                case -1396342996:
                    if (!str2.equals("banner")) {
                        adFormat = AdFormat.UNKNOWN;
                        break;
                    } else {
                        adFormat = AdFormat.BANNER;
                        break;
                    }
                case -1052618729:
                    if (str2.equals("native")) {
                        adFormat = AdFormat.NATIVE;
                        break;
                    }
                    break;
                case -239580146:
                    if (str2.equals("rewarded")) {
                        adFormat = AdFormat.REWARDED;
                        break;
                    }
                    break;
                case 604727084:
                    if (str2.equals("interstitial")) {
                        adFormat = AdFormat.INTERSTITIAL;
                        break;
                    }
                    break;
                case 1167692200:
                    if (str2.equals("app_open")) {
                        adFormat = AdFormat.APP_OPEN_AD;
                        break;
                    }
                    break;
                case 1778294298:
                    if (str2.equals("app_open_ad")) {
                        adFormat = AdFormat.APP_OPEN_AD;
                        break;
                    }
                    break;
                case 1911491517:
                    if (str2.equals("rewarded_interstitial")) {
                        adFormat = AdFormat.REWARDED_INTERSTITIAL;
                        break;
                    }
                    break;
            }
            MediationConfiguration mediationConfiguration = new MediationConfiguration(adFormat, bundle2);
            if (adSize2 != null) {
                int iG = adSize2.g();
                int iD = adSize2.d();
                String strC = adSize2.c();
                boolean zI = adSize2.i();
                boolean zK = adSize2.k();
                int iD2 = adSize2.d();
                strC.getClass();
                adSize = new com.google.android.gms.ads.AdSize(iG, iD, strC, zI, zK, iD2);
            }
            rtbAdapter.collectSignals(new RtbSignalData(contextG, sv.e(mediationConfiguration), bundle, adSize), g93Var);
            zpVar = zpVar2;
        }
        Object objA = zpVar.A();
        if (objA == xz0.f()) {
            t40.c(this);
        }
        return objA == objF ? objF : objA;
    }
}
