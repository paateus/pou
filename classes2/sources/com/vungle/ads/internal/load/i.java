package com.vungle.ads.internal.load;

import android.content.Context;
import android.webkit.URLUtil;
import com.vungle.ads.AdExpiredError;
import com.vungle.ads.AdPayloadError;
import com.vungle.ads.AdResponseEmptyError;
import com.vungle.ads.AssetWriteError;
import com.vungle.ads.InvalidAssetUrlError;
import com.vungle.ads.InvalidEventIdError;
import com.vungle.ads.InvalidTemplateURLError;
import com.vungle.ads.NativeAssetError;
import com.vungle.ads.OmSdkJsError;
import com.vungle.ads.PlacementMismatchError;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.i2;
import com.vungle.ads.internal.j2;
import com.vungle.ads.internal.load.i;
import com.vungle.ads.internal.model.i0;
import com.vungle.ads.internal.model.v;
import com.vungle.ads.internal.model.w2;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.network.r;
import com.vungle.ads.internal.p0;
import com.vungle.ads.internal.presenter.f0;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.PathProvider;
import com.vungle.ads.internal.util.s;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import defpackage.h02;
import defpackage.i81;
import defpackage.k81;
import defpackage.vz0;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class i {
    public long A;
    public final Context a;
    public final VungleApiClient b;
    public final com.vungle.ads.internal.executor.a c;
    public final com.vungle.ads.internal.omsdk.c d;
    public final com.vungle.ads.internal.downloader.n e;
    public final PathProvider f;
    public final b g;
    public final g81 h;
    public final AtomicLong i;
    public final AtomicLong j;
    public a k;
    public final AtomicBoolean l;
    public AtomicBoolean m;
    public AtomicBoolean n;
    public final ArrayList o;
    public i0 p;
    public AtomicBoolean q;
    public AtomicBoolean r;
    public final j2 s;
    public i2 t;
    public i2 u;
    public j2 v;
    public j2 w;
    public j2 x;
    public j2 y;
    public s z;

    public i(Context context, VungleApiClient vungleApiClient, com.vungle.ads.internal.executor.d dVar, com.vungle.ads.internal.omsdk.c cVar, com.vungle.ads.internal.downloader.n nVar, PathProvider pathProvider, b bVar) {
        context.getClass();
        vungleApiClient.getClass();
        dVar.getClass();
        cVar.getClass();
        nVar.getClass();
        pathProvider.getClass();
        bVar.getClass();
        this.a = context;
        this.b = vungleApiClient;
        this.c = dVar;
        this.d = cVar;
        this.e = nVar;
        this.f = pathProvider;
        this.g = bVar;
        this.h = i81.b(k81.a, new h(context));
        this.i = new AtomicLong(0L);
        this.j = new AtomicLong(0L);
        this.l = new AtomicBoolean(false);
        this.m = new AtomicBoolean(false);
        this.n = new AtomicBoolean(false);
        this.o = new ArrayList();
        this.q = new AtomicBoolean(true);
        this.r = new AtomicBoolean(true);
        this.s = new j2(Sdk.SDKMetric.SDKMetricType.AD_REQUEST_TO_RESPONSE_DURATION_MS);
        this.t = new i2(Sdk.SDKMetric.SDKMetricType.ASSET_FILE_SIZE);
        this.u = new i2(Sdk.SDKMetric.SDKMetricType.TEMPLATE_HTML_SIZE);
        this.v = new j2(Sdk.SDKMetric.SDKMetricType.ASSET_DOWNLOAD_DURATION_MS);
        this.w = new j2(Sdk.SDKMetric.SDKMetricType.AD_REQUIRED_DOWNLOAD_DURATION_MS);
        this.x = new j2(Sdk.SDKMetric.SDKMetricType.AD_OPTIONAL_DOWNLOAD_DURATION_MS);
        this.y = new j2(Sdk.SDKMetric.SDKMetricType.AD_PRELOAD_TO_READY_DURATION_MS);
    }

    public static final void h(i iVar) throws Throwable {
        iVar.w.d();
        AnalyticsClient.a(AnalyticsClient.INSTANCE, iVar.w, iVar.z, 4);
        iVar.j();
    }

    public static final void i(i iVar) {
        iVar.getClass();
        iVar.s.e();
        iVar.k();
    }

    public final void a(i0 i0Var, i2 i2Var) throws Throwable {
        com.vungle.ads.internal.model.i iVarC;
        Integer numF;
        List listE;
        i0Var.getClass();
        this.p = i0Var;
        if (i0Var != null) {
            i0Var.B();
        }
        i0Var.a(this.z);
        s sVar = this.z;
        if (sVar != null) {
            sVar.d(i0Var.h());
        }
        s sVar2 = this.z;
        if (sVar2 != null) {
            sVar2.c(i0Var.n());
        }
        s sVar3 = this.z;
        if (sVar3 != null) {
            sVar3.b(i0Var.l());
        }
        s sVar4 = this.z;
        if (sVar4 != null) {
            sVar4.f(i0Var.s());
        }
        s sVar5 = this.z;
        if (sVar5 != null) {
            sVar5.h(i0Var.t());
        }
        s sVar6 = this.z;
        if (sVar6 != null) {
            sVar6.b(Boolean.valueOf(i0Var.b()));
        }
        s sVar7 = this.z;
        if (sVar7 != null) {
            sVar7.a(Boolean.valueOf(i0Var.w()));
        }
        s sVar8 = this.z;
        if (sVar8 != null) {
            sVar8.e(i0Var.o());
        }
        this.s.d();
        AnalyticsClient.a(AnalyticsClient.INSTANCE, this.s, this.z, 4);
        w2 w2VarF = i0Var.f();
        if (w2VarF != null) {
            ConfigManager.INSTANCE.a(this.a, w2VarF, p0.AD_RESPONSE, i2Var);
        }
        VungleError vungleErrorA = a(i0Var);
        if (vungleErrorA != null) {
            a(vungleErrorA.setLogEntry$vungle_ads_release(this.z).logError$vungle_ads_release());
            return;
        }
        File fileB = this.f.b(i0Var.h());
        if (fileB == null || !fileB.isDirectory() || !fileB.exists()) {
            a(new AssetWriteError("Invalid directory. " + fileB).setLogEntry$vungle_ads_release(this.z).logError$vungle_ads_release());
            return;
        }
        i0 i0Var2 = this.p;
        if (i0Var2 != null && i0Var2.z()) {
            try {
                this.d.b();
                this.d.a(this.f.getVmDir());
            } catch (Exception e) {
                boolean z = u.a;
                StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Failed to inject OMSDK: ");
                sbA.append(e.getMessage());
                t.b("BaseAdLoader", sbA.toString());
                Sdk.SDKError.Reason reason = Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED;
                StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("Failed to inject OMSDK: ");
                sbA2.append(e.getMessage());
                new OmSdkJsError(reason, sbA2.toString()).setLogEntry$vungle_ads_release(this.z).logErrorNoReturnValue$vungle_ads_release();
            }
        }
        g81 g81VarB = i81.b(k81.a, new e(this.a));
        com.vungle.ads.internal.model.i iVarC2 = i0Var.c();
        if (iVarC2 != null && (listE = iVarC2.e()) != null) {
            Iterator it = listE.iterator();
            while (it.hasNext()) {
                ((r) g81VarB.getValue()).a(new com.vungle.ads.internal.network.p((String) it.next()).b("load_ad").a(this.z).a(), false);
            }
        }
        if (!this.o.isEmpty()) {
            this.o.clear();
        }
        this.o.addAll(i0Var.a(fileB));
        if (this.o.isEmpty()) {
            i0Var.C();
            this.v.e();
            this.v.d();
            AnalyticsClient.a(AnalyticsClient.INSTANCE, this.v, this.z, 4);
            j();
            return;
        }
        this.v.e();
        this.w.e();
        this.x.e();
        this.i.set(this.o.size());
        AtomicLong atomicLong = this.j;
        ArrayList arrayList = this.o;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((com.vungle.ads.internal.model.b) obj).j()) {
                arrayList2.add(obj);
            }
        }
        atomicLong.set(arrayList2.size());
        i0 i0Var3 = this.p;
        int iE = h02.e((i0Var3 == null || (iVarC = i0Var3.c()) == null || (numF = iVarC.f()) == null) ? 0 : numF.intValue(), 5);
        ArrayList arrayList3 = this.o;
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            com.vungle.ads.internal.model.b bVar = (com.vungle.ads.internal.model.b) obj2;
            com.vungle.ads.internal.downloader.l lVar = new com.vungle.ads.internal.downloader.l(bVar.d ? com.vungle.ads.internal.downloader.k.CRITICAL : com.vungle.ads.internal.downloader.k.HIGHEST, bVar, this.z, iE);
            if (bVar.f()) {
                lVar.f();
                c cVar = new c(this);
                String strC = bVar.c();
                com.vungle.ads.internal.downloader.t.a((com.vungle.ads.internal.downloader.t) this.h.getValue(), strC, bVar.b(), new d(this, strC, cVar, lVar));
            } else {
                ((com.vungle.ads.internal.downloader.i) this.e).a(lVar, new c(this));
            }
        }
    }

    public abstract void i();

    public final void j() {
        i0 i0Var = this.p;
        if (i0Var == null || this.n.get() || !this.m.compareAndSet(false, true)) {
            return;
        }
        if (i0Var.E()) {
            this.y.e();
            String strValueOf = String.valueOf(i0Var.p());
            boolean z = u.a;
            t.c("BaseAdLoader", "start preloading");
            long jCurrentTimeMillis = System.currentTimeMillis() - this.A;
            ReentrantLock reentrantLock = f0.a;
            f0.a(this.a, i0Var, this.g.c(), strValueOf, i0Var.u(), new f(this, i0Var), Long.valueOf(jCurrentTimeMillis));
        } else {
            i();
            a aVar = this.k;
            if (aVar != null) {
                aVar.onSuccess(i0Var);
            }
        }
        ((com.vungle.ads.internal.task.r) ((com.vungle.ads.internal.task.g) i81.b(k81.a, new g(this.a)).getValue())).a(com.vungle.ads.internal.task.j.a());
    }

    public abstract void k();

    public final b b() {
        return this.g;
    }

    public final i0 c() {
        return this.p;
    }

    public final Context d() {
        return this.a;
    }

    public final s e() {
        return this.z;
    }

    public final PathProvider f() {
        return this.f;
    }

    public final com.vungle.ads.internal.executor.a g() {
        return this.c;
    }

    public final VungleApiClient h() {
        return this.b;
    }

    public static final void a(i iVar, b bVar) throws Throwable {
        iVar.getClass();
        boolean z = u.a;
        t.a("BaseAdLoader", "All download completed " + bVar);
        i0 i0Var = iVar.p;
        if (i0Var != null) {
            i0Var.f = true;
        }
        iVar.j();
        iVar.v.d();
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        AnalyticsClient.a(analyticsClient, iVar.v, iVar.z, 4);
        iVar.x.d();
        AnalyticsClient.a(analyticsClient, iVar.x, iVar.z, 4);
    }

    public static final boolean a(i iVar, com.vungle.ads.internal.model.b bVar, i0 i0Var) {
        iVar.getClass();
        if (i0Var != null && bVar.e() && bVar.c.length() != 0) {
            File file = new File(bVar.c);
            if (file.exists() && file.length() == bVar.f) {
                File fileB = iVar.f.b(i0Var.h());
                if (fileB != null && fileB.isDirectory()) {
                    com.vungle.ads.internal.util.m mVar = com.vungle.ads.internal.util.n.a;
                    return true;
                }
                boolean z = u.a;
                t.b("BaseAdLoader", "Unable to access Destination Directory");
            }
        }
        return false;
    }

    public final void a(s sVar) {
        this.z = sVar;
    }

    public final void a(com.vungle.ads.internal.r rVar) {
        rVar.getClass();
        this.k = rVar;
        this.A = System.currentTimeMillis();
        ((com.vungle.ads.internal.executor.d) this.c).b().execute(new Runnable() { // from class: or3
            @Override // java.lang.Runnable
            public final void run() {
                i.i(this.a);
            }
        });
    }

    public final void a() {
        this.l.set(true);
        ((com.vungle.ads.internal.downloader.i) this.e).a();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a0 A[EDGE_INSN: B:53:0x00a0->B:39:0x00a0 BREAK  A[LOOP:1: B:34:0x008d->B:55:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(VungleError vungleError) {
        boolean z;
        Iterator it;
        vungleError.getClass();
        if (this.m.get()) {
            return;
        }
        boolean z2 = true;
        if (this.n.compareAndSet(false, true)) {
            i0 i0Var = this.p;
            if (i0Var != null && i0Var.y()) {
                ArrayList arrayList = this.o;
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    if (((com.vungle.ads.internal.model.b) obj).g()) {
                        arrayList2.add(obj);
                    } else {
                        arrayList3.add(obj);
                    }
                }
                lo1 lo1Var = new lo1(arrayList2, arrayList3);
                List list = (List) lo1Var.a();
                List list2 = (List) lo1Var.b();
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (((com.vungle.ads.internal.model.b) it2.next()).e()) {
                            z = true;
                            break;
                        }
                    }
                    z = false;
                    if ((list2 instanceof Collection) || !list2.isEmpty()) {
                        it = list2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            } else if (!((com.vungle.ads.internal.model.b) it.next()).e()) {
                                z2 = false;
                                break;
                            }
                        }
                    }
                    if (z && z2) {
                        this.n.set(false);
                        j();
                        return;
                    }
                } else {
                    z = false;
                    if (list2 instanceof Collection) {
                        it = list2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                            }
                        }
                        if (z) {
                            this.n.set(false);
                            j();
                            return;
                        }
                    }
                }
            }
            a aVar = this.k;
            if (aVar != null) {
                aVar.onFailure(vungleError);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public VungleError a(i0 i0Var) {
        VungleError invalidTemplateURLError;
        com.vungle.ads.internal.model.o oVar;
        com.vungle.ads.internal.model.o oVar2;
        i0Var.getClass();
        com.vungle.ads.internal.model.i iVarC = i0Var.c();
        if (iVarC != null && iVarC.i() != null) {
            com.vungle.ads.internal.model.i iVarC2 = i0Var.c();
            Integer numB = iVarC2 != null ? iVarC2.b() : null;
            com.vungle.ads.internal.model.i iVarC3 = i0Var.c();
            Integer numI = iVarC3 != null ? iVarC3.i() : null;
            com.vungle.ads.internal.model.i iVarC4 = i0Var.c();
            String str = "Response error: " + numI + ", Request failed with error: " + numB + ", " + (iVarC4 != null ? iVarC4.d() : null);
            if ((numB != null && numB.intValue() == 10001) || ((numB != null && numB.intValue() == 10002) || ((numB != null && numB.intValue() == 20001) || ((numB != null && numB.intValue() == 30001) || (numB != null && numB.intValue() == 30002))))) {
                Sdk.SDKError.Reason reasonForNumber = Sdk.SDKError.Reason.forNumber(numB.intValue());
                reasonForNumber.getClass();
                return new AdPayloadError(reasonForNumber, str);
            }
            return new AdPayloadError(Sdk.SDKError.Reason.PLACEMENT_SLEEP, str);
        }
        String strB = this.g.c().b();
        i0 i0Var2 = this.p;
        if (!vz0.a(strB, i0Var2 != null ? i0Var2.A() : null)) {
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Waterfall request and responses placement don't match ");
            i0 i0Var3 = this.p;
            sbA.append(i0Var3 != null ? i0Var3.A() : null);
            sbA.append('.');
            return new PlacementMismatchError(sbA.toString());
        }
        com.vungle.ads.internal.model.i iVarK = i0Var.k();
        v vVar = iVarK != null ? iVarK.u : null;
        if (vVar == null) {
            invalidTemplateURLError = new AdResponseEmptyError("Missing template settings");
        } else {
            Map map = vVar.b;
            if (i0Var.y()) {
                if (((map == null || (oVar2 = (com.vungle.ads.internal.model.o) map.get("MAIN_IMAGE")) == null) ? null : oVar2.a) == null) {
                    if (((map == null || (oVar = (com.vungle.ads.internal.model.o) map.get("MAIN_VIDEO")) == null) ? null : oVar.a) == null) {
                        invalidTemplateURLError = new NativeAssetError("Unable to load null main asset.");
                    }
                } else {
                    com.vungle.ads.internal.model.o oVar3 = (com.vungle.ads.internal.model.o) map.get("VUNGLE_PRIVACY_ICON_URL");
                    if ((oVar3 != null ? oVar3.a : null) == null) {
                        invalidTemplateURLError = new NativeAssetError("Unable to load null privacy image.");
                    } else if (map != null) {
                        for (Map.Entry entry : map.entrySet()) {
                            String str2 = ((com.vungle.ads.internal.model.o) entry.getValue()).a;
                            if (str2 != null && str2.length() != 0) {
                                if (str2 == null || str2.length() == 0 || (!URLUtil.isHttpsUrl(str2) && !URLUtil.isHttpUrl(str2))) {
                                    invalidTemplateURLError = new InvalidAssetUrlError(com.iab.omid.library.vungle.d.a("Invalid asset URL ", str2));
                                    break;
                                }
                            } else {
                                StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("None asset URL for ");
                                sbA2.append((String) entry.getKey());
                                invalidTemplateURLError = new InvalidAssetUrlError(sbA2.toString());
                                break;
                            }
                        }
                        invalidTemplateURLError = null;
                    } else {
                        invalidTemplateURLError = null;
                    }
                }
            } else {
                com.vungle.ads.internal.model.i iVarK2 = i0Var.k();
                String str3 = iVarK2 != null ? iVarK2.n : null;
                if (str3 != null && str3.length() != 0) {
                    if (str3 == null || str3.length() == 0 || (!URLUtil.isHttpsUrl(str3) && !URLUtil.isHttpUrl(str3))) {
                        invalidTemplateURLError = new InvalidTemplateURLError(com.iab.omid.library.vungle.d.a("Failed to load vm url: ", str3));
                    }
                } else {
                    invalidTemplateURLError = new InvalidTemplateURLError("Failed to prepare null vmURL for downloading.");
                }
            }
        }
        if (invalidTemplateURLError != null) {
            return invalidTemplateURLError;
        }
        if (i0Var.v()) {
            StringBuilder sbA3 = com.iab.omid.library.vungle.internal.l.a("The ad markup has expired for playback. Ad expiry: ");
            com.vungle.ads.internal.model.i iVarC5 = i0Var.c();
            sbA3.append(iVarC5 != null ? iVarC5.c() : null);
            sbA3.append(", device: ");
            sbA3.append(System.currentTimeMillis());
            return new AdExpiredError(sbA3.toString());
        }
        String strH = i0Var.h();
        if (strH == null || strH.length() == 0) {
            return new InvalidEventIdError("Event id is invalid.");
        }
        return null;
    }
}
