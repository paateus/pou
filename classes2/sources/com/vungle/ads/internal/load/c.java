package com.vungle.ads.internal.load;

import com.vungle.ads.AssetRequestError;
import com.vungle.ads.NativeAssetError;
import com.vungle.ads.PrivacyIconFallbackError;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.load.c;
import com.vungle.ads.internal.model.i0;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import java.io.File;
import java.io.IOException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class c implements com.vungle.ads.internal.downloader.e {
    public final /* synthetic */ i a;

    public c(i iVar) {
        this.a = iVar;
    }

    public static final void a(com.vungle.ads.internal.downloader.l lVar, i iVar, c cVar, com.vungle.ads.internal.downloader.c cVar2) {
        lVar.getClass();
        iVar.getClass();
        cVar.getClass();
        com.vungle.ads.internal.model.b bVarA = lVar.a();
        if (bVarA.i()) {
            File fileB = com.vungle.ads.internal.downloader.j.b(iVar.f().getVmDir());
            if (fileB != null && fileB.exists()) {
                cVar.a(fileB, lVar);
                return;
            }
            new PrivacyIconFallbackError("Failed to inject default privacy icon").setLogEntry$vungle_ads_release(iVar.e()).logErrorNoReturnValue$vungle_ads_release();
        } else if (bVarA.d()) {
            File fileA = com.vungle.ads.internal.downloader.j.a(iVar.f().getVmDir());
            if (fileA != null && fileA.exists()) {
                cVar.a(fileA, lVar);
                return;
            }
            new NativeAssetError("Failed to inject default AI label").setLogEntry$vungle_ads_release(iVar.e()).logErrorNoReturnValue$vungle_ads_release();
        }
        bVarA.a(com.vungle.ads.internal.model.a.DOWNLOAD_FAILED);
        iVar.q.set(false);
        if (bVarA.j()) {
            iVar.r.set(false);
        }
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Failed to download assets ");
        sbA.append(bVarA.c());
        sbA.append(". error: ");
        sbA.append(cVar2);
        sbA.append(" errorType=");
        sbA.append(com.vungle.ads.internal.platform.e.a(cVar2 != null ? cVar2.a() : null));
        sbA.append(" proxyEnabled=");
        sbA.append(com.vungle.ads.internal.platform.e.e(iVar.d()));
        sbA.append(" privateDns=");
        sbA.append(com.vungle.ads.internal.platform.e.b(iVar.d()));
        sbA.append(" network=");
        sbA.append(com.vungle.ads.internal.platform.e.a(iVar.d()));
        new AssetRequestError(sbA.toString()).setLogEntry$vungle_ads_release(iVar.e()).logErrorNoReturnValue$vungle_ads_release();
        if (bVarA.j() && iVar.j.decrementAndGet() <= 0) {
            iVar.a();
            iVar.a(new AssetRequestError("Error: Failed to download required assets."));
        } else if (iVar.i.decrementAndGet() <= 0) {
            iVar.a(new AssetRequestError("Error: Failed to download assets."));
        }
    }

    @Override // com.vungle.ads.internal.downloader.e
    public final void a(final com.vungle.ads.internal.downloader.c cVar, final com.vungle.ads.internal.downloader.l lVar) {
        lVar.getClass();
        boolean z = u.a;
        t.b("BaseAdLoader", "onError called: " + cVar);
        com.vungle.ads.internal.executor.j jVarB = ((com.vungle.ads.internal.executor.d) this.a.g()).b();
        final i iVar = this.a;
        jVarB.execute(new Runnable() { // from class: th3
            @Override // java.lang.Runnable
            public final void run() {
                c.a(lVar, iVar, this, cVar);
            }
        });
    }

    @Override // com.vungle.ads.internal.downloader.e
    public final void a(final File file, final com.vungle.ads.internal.downloader.l lVar) {
        file.getClass();
        lVar.getClass();
        com.vungle.ads.internal.executor.j jVarB = ((com.vungle.ads.internal.executor.d) this.a.g()).b();
        final i iVar = this.a;
        jVarB.execute(new Runnable() { // from class: rh3
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                c.a(file, this, lVar, iVar);
            }
        });
    }

    public static final void a(File file, c cVar, com.vungle.ads.internal.downloader.l lVar, i iVar) throws Throwable {
        file.getClass();
        cVar.getClass();
        lVar.getClass();
        iVar.getClass();
        if (!file.exists()) {
            cVar.a(new com.vungle.ads.internal.downloader.c(-1, new IOException("Downloaded file not found!"), 3), lVar);
            return;
        }
        com.vungle.ads.internal.model.b bVarA = lVar.a();
        bVarA.a(file.length());
        bVarA.a(com.vungle.ads.internal.model.a.DOWNLOAD_SUCCESS);
        if (bVarA.f()) {
            lVar.g();
            iVar.u.a(Long.valueOf(file.length()));
            AnalyticsClient.INSTANCE.a(iVar.u, iVar.e(), bVarA.c());
        } else if (bVarA.h()) {
            iVar.t.a(Long.valueOf(file.length()));
            AnalyticsClient.INSTANCE.a(iVar.t, iVar.e(), bVarA.c());
        }
        i0 i0VarC = iVar.c();
        if (i0VarC != null) {
            i0VarC.a(file, bVarA.a());
        }
        if (bVarA.f() && !i.a(iVar, bVarA, iVar.c())) {
            iVar.q.set(false);
            if (bVarA.j()) {
                iVar.r.set(false);
            }
        }
        if (bVarA.j() && iVar.j.decrementAndGet() <= 0) {
            if (iVar.r.get()) {
                i.h(iVar);
            } else {
                iVar.a();
                iVar.a(new AssetRequestError("Failed to download required assets."));
                return;
            }
        }
        if (iVar.i.decrementAndGet() <= 0) {
            if (iVar.q.get()) {
                i.a(iVar, iVar.b());
            } else {
                iVar.a(new AssetRequestError("Failed to download assets."));
            }
        }
    }
}
