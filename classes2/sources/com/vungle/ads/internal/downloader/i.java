package com.vungle.ads.internal.downloader;

import com.unity3d.services.core.di.ServiceProvider;
import com.vungle.ads.AssetWriteError;
import com.vungle.ads.InvalidAssetUrlError;
import com.vungle.ads.NoSpaceError;
import com.vungle.ads.OutOfMemory;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.downloader.i;
import com.vungle.ads.internal.i2;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.PathProvider;
import com.vungle.ads.internal.util.u;
import defpackage.as2;
import defpackage.gp;
import defpackage.i81;
import java.io.Closeable;
import java.io.File;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class i implements n {
    public final com.vungle.ads.internal.executor.j a;
    public final PathProvider b;
    public final g81 c;
    public final CopyOnWriteArrayList d;

    public i(com.vungle.ads.internal.executor.j jVar, PathProvider pathProvider) {
        jVar.getClass();
        pathProvider.getClass();
        this.a = jVar;
        this.b = pathProvider;
        this.c = i81.a(new h(this));
        this.d = new CopyOnWriteArrayList();
    }

    public static i32 a(h32 h32Var) {
        i32 i32VarA = h32Var.a();
        if (!as2.z("gzip", h32.k(h32Var, "Content-Encoding", (String) null, 2, (Object) null), true) || i32VarA == null) {
            return i32VarA;
        }
        return new x02(h32.k(h32Var, "Content-Type", (String) null, 2, (Object) null), -1L, bm1.d(new vq0(i32VarA.source())));
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x0236, code lost:
    
        r10.flush();
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x023d, code lost:
    
        if (r6.a() != 1) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x023f, code lost:
    
        r6.a(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0247, code lost:
    
        if (r15.a() == null) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0249, code lost:
    
        r0 = r15.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x024d, code lost:
    
        if (r0 == null) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x024f, code lost:
    
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0252, code lost:
    
        r14.cancel();
        com.vungle.ads.internal.util.n.a((java.io.Closeable) r10);
        com.vungle.ads.internal.util.n.a(r8);
        r0 = com.vungle.ads.internal.util.u.a;
        r0 = com.iab.omid.library.vungle.internal.l.a("download status: ");
        r0.append(r6.a());
        com.vungle.ads.internal.util.t.a("AssetDownloader", r0.toString());
        r4 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0306 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0187 A[Catch: all -> 0x019e, Exception -> 0x01a3, TryCatch #12 {Exception -> 0x01a3, blocks: (B:39:0x017d, B:41:0x0187, B:43:0x018d, B:51:0x01aa, B:53:0x01b0), top: B:150:0x017d }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x027a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final c b(l lVar, e eVar) {
        wn wnVarC;
        gp gpVarA;
        com.vungle.ads.internal.model.b bVar;
        h32 h32VarK;
        i32 i32VarA;
        i32 i32VarA2;
        int iA;
        long j;
        com.vungle.ads.internal.model.b bVarA = lVar.a();
        boolean z = u.a;
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("launch request in thread: ");
        sbA.append(Thread.currentThread().getId());
        sbA.append(" request: ");
        sbA.append(bVarA.c());
        com.vungle.ads.internal.util.t.a("AssetDownloader", sbA.toString());
        Closeable closeableSource = null;
        if (lVar.e()) {
            StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("Request ");
            sbA2.append(bVarA.c());
            sbA2.append(" is cancelled before starting");
            com.vungle.ads.internal.util.t.a("AssetDownloader", sbA2.toString());
            return null;
        }
        d dVar = new d();
        String strC = bVarA.c();
        String strB = bVarA.b();
        int iE = -1;
        if (strC.length() == 0 || !com.vungle.ads.internal.util.n.a(strC)) {
            return new c(-1, new InvalidAssetUrlError(com.iab.omid.library.vungle.d.a("invalid url: ", strC)).setLogEntry$vungle_ads_release(lVar.c()).logError$vungle_ads_release(), 4);
        }
        if (strB.length() == 0) {
            return new c(-1, new AssetWriteError(com.iab.omid.library.vungle.d.a("invalid path: ", strB)).setLogEntry$vungle_ads_release(lVar.c()).logError$vungle_ads_release(), 3);
        }
        String absolutePath = this.b.c().getAbsolutePath();
        absolutePath.getClass();
        long jA = PathProvider.a(absolutePath);
        if (jA < ServiceProvider.HTTP_CACHE_DISK_SIZE) {
            new NoSpaceError("Insufficient space " + jA).setLogEntry$vungle_ads_release(lVar.c()).logErrorNoReturnValue$vungle_ads_release();
            return new c(-1, new NoSpaceError(null, 1, null).setLogEntry$vungle_ads_release(lVar.c()).logError$vungle_ads_release(), 2);
        }
        File file = new File(strB);
        if (file.exists()) {
            StringBuilder sbA3 = com.iab.omid.library.vungle.internal.l.a("Deleting existing file before download: ");
            sbA3.append(file.getAbsolutePath());
            com.vungle.ads.internal.util.t.a("AssetDownloader", sbA3.toString());
            if (!file.delete()) {
                return new c(-1, new AssetWriteError("Cannot delete partial file for restart").setLogEntry$vungle_ads_release(lVar.c()).logError$vungle_ads_release(), 2);
            }
        }
        try {
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                try {
                    if (!parentFile.exists()) {
                        parentFile.mkdirs();
                    }
                    gpVarA = ((am1) this.c.getValue()).a(new a().p(strC).b());
                    try {
                        h32VarK = gpVarA.k();
                        try {
                            try {
                                iE = h32VarK.e();
                                if (h32VarK.m()) {
                                    bVar = bVarA;
                                    try {
                                        throw new m(h32VarK.n());
                                    } catch (Exception e) {
                                        e = e;
                                        closeableSource = null;
                                        wnVarC = null;
                                        boolean z2 = u.a;
                                        com.vungle.ads.internal.util.t.b("AssetDownloader", "Download exception for " + bVar.c() + ": " + e);
                                        dVar.a(7);
                                        c cVar = new c(iE, e, 1);
                                        if ((h32VarK != null ? h32VarK.a() : null) != null) {
                                            i32VarA2.close();
                                        }
                                        if (gpVarA != null) {
                                        }
                                        com.vungle.ads.internal.util.n.a((Closeable) wnVarC);
                                        com.vungle.ads.internal.util.n.a(closeableSource);
                                        com.vungle.ads.internal.util.t.a("AssetDownloader", "download status: " + dVar.a());
                                        iA = dVar.a();
                                        if (iA == 7) {
                                        }
                                        return cVar;
                                    }
                                }
                                if (h32VarK.c() != null) {
                                    AnalyticsClient.INSTANCE.a(new i2(Sdk.SDKMetric.SDKMetricType.CACHED_ASSETS_USED), lVar.c(), strC);
                                }
                                i32 i32VarA3 = a(h32VarK);
                                closeableSource = i32VarA3 != null ? i32VarA3.source() : null;
                                try {
                                    com.vungle.ads.internal.util.t.a("AssetDownloader", "Start download from url: ".concat(strC));
                                    wnVarC = bm1.c(bm1.i(file, false, 1, (Object) null));
                                    try {
                                        try {
                                            dVar.a(0);
                                            while (true) {
                                                if (closeableSource != null) {
                                                    bVar = bVarA;
                                                    try {
                                                        j = closeableSource.read(wnVarC.i(), 8192L);
                                                    } catch (Exception e2) {
                                                        e = e2;
                                                        boolean z22 = u.a;
                                                        com.vungle.ads.internal.util.t.b("AssetDownloader", "Download exception for " + bVar.c() + ": " + e);
                                                        dVar.a(7);
                                                        c cVar2 = new c(iE, e, 1);
                                                        if ((h32VarK != null ? h32VarK.a() : null) != null && (i32VarA2 = h32VarK.a()) != null) {
                                                            i32VarA2.close();
                                                        }
                                                        if (gpVarA != null) {
                                                            gpVarA.cancel();
                                                        }
                                                        com.vungle.ads.internal.util.n.a((Closeable) wnVarC);
                                                        com.vungle.ads.internal.util.n.a(closeableSource);
                                                        com.vungle.ads.internal.util.t.a("AssetDownloader", "download status: " + dVar.a());
                                                        iA = dVar.a();
                                                        if (iA == 7) {
                                                            if (iA != 3) {
                                                            }
                                                            return null;
                                                        }
                                                        return cVar2;
                                                    }
                                                } else {
                                                    bVar = bVarA;
                                                    j = -1;
                                                }
                                                if (j <= 0) {
                                                    break;
                                                }
                                                if (lVar.e()) {
                                                    dVar.a(3);
                                                    break;
                                                }
                                                if (!file.exists()) {
                                                    new AssetWriteError("Asset save error " + strC).setLogEntry$vungle_ads_release(lVar.c()).logErrorNoReturnValue$vungle_ads_release();
                                                    throw new m("File is not existing");
                                                }
                                                dVar.a(1);
                                                wnVarC.B();
                                                wnVarC.flush();
                                                bVarA = bVar;
                                            }
                                        } catch (Exception e3) {
                                            e = e3;
                                            bVar = bVarA;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        if ((h32VarK == null ? h32VarK.a() : null) != null && (i32VarA = h32VarK.a()) != null) {
                                            i32VarA.close();
                                        }
                                        if (gpVarA != null) {
                                            gpVarA.cancel();
                                        }
                                        com.vungle.ads.internal.util.n.a((Closeable) wnVarC);
                                        com.vungle.ads.internal.util.n.a(closeableSource);
                                        boolean z3 = u.a;
                                        StringBuilder sbA4 = com.iab.omid.library.vungle.internal.l.a("download status: ");
                                        sbA4.append(dVar.a());
                                        com.vungle.ads.internal.util.t.a("AssetDownloader", sbA4.toString());
                                        throw th;
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                    bVar = bVarA;
                                    wnVarC = null;
                                    boolean z222 = u.a;
                                    com.vungle.ads.internal.util.t.b("AssetDownloader", "Download exception for " + bVar.c() + ": " + e);
                                    dVar.a(7);
                                    c cVar22 = new c(iE, e, 1);
                                    if ((h32VarK != null ? h32VarK.a() : null) != null) {
                                    }
                                    if (gpVarA != null) {
                                    }
                                    com.vungle.ads.internal.util.n.a((Closeable) wnVarC);
                                    com.vungle.ads.internal.util.n.a(closeableSource);
                                    com.vungle.ads.internal.util.t.a("AssetDownloader", "download status: " + dVar.a());
                                    iA = dVar.a();
                                    if (iA == 7) {
                                    }
                                    return cVar22;
                                } catch (Throwable th2) {
                                    th = th2;
                                    wnVarC = null;
                                    if ((h32VarK == null ? h32VarK.a() : null) != null) {
                                    }
                                    if (gpVarA != null) {
                                    }
                                    com.vungle.ads.internal.util.n.a((Closeable) wnVarC);
                                    com.vungle.ads.internal.util.n.a(closeableSource);
                                    boolean z32 = u.a;
                                    StringBuilder sbA42 = com.iab.omid.library.vungle.internal.l.a("download status: ");
                                    sbA42.append(dVar.a());
                                    com.vungle.ads.internal.util.t.a("AssetDownloader", sbA42.toString());
                                    throw th;
                                }
                            } catch (Exception e5) {
                                e = e5;
                                bVar = bVarA;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            closeableSource = null;
                        }
                    } catch (Exception e6) {
                        e = e6;
                        bVar = bVarA;
                        closeableSource = null;
                        wnVarC = null;
                        h32VarK = null;
                        boolean z2222 = u.a;
                        com.vungle.ads.internal.util.t.b("AssetDownloader", "Download exception for " + bVar.c() + ": " + e);
                        dVar.a(7);
                        c cVar222 = new c(iE, e, 1);
                        if ((h32VarK != null ? h32VarK.a() : null) != null) {
                        }
                        if (gpVarA != null) {
                        }
                        com.vungle.ads.internal.util.n.a((Closeable) wnVarC);
                        com.vungle.ads.internal.util.n.a(closeableSource);
                        com.vungle.ads.internal.util.t.a("AssetDownloader", "download status: " + dVar.a());
                        iA = dVar.a();
                        if (iA == 7) {
                        }
                        return cVar222;
                    } catch (Throwable th4) {
                        th = th4;
                        closeableSource = null;
                        wnVarC = null;
                        h32VarK = null;
                        if ((h32VarK == null ? h32VarK.a() : null) != null) {
                            i32VarA.close();
                        }
                        if (gpVarA != null) {
                        }
                        com.vungle.ads.internal.util.n.a((Closeable) wnVarC);
                        com.vungle.ads.internal.util.n.a(closeableSource);
                        boolean z322 = u.a;
                        StringBuilder sbA422 = com.iab.omid.library.vungle.internal.l.a("download status: ");
                        sbA422.append(dVar.a());
                        com.vungle.ads.internal.util.t.a("AssetDownloader", sbA422.toString());
                        throw th;
                    }
                } catch (Exception e7) {
                    e = e7;
                    bVar = bVarA;
                    wnVarC = null;
                    gpVarA = null;
                    h32VarK = null;
                    boolean z22222 = u.a;
                    com.vungle.ads.internal.util.t.b("AssetDownloader", "Download exception for " + bVar.c() + ": " + e);
                    dVar.a(7);
                    c cVar2222 = new c(iE, e, 1);
                    if ((h32VarK != null ? h32VarK.a() : null) != null) {
                    }
                    if (gpVarA != null) {
                    }
                    com.vungle.ads.internal.util.n.a((Closeable) wnVarC);
                    com.vungle.ads.internal.util.n.a(closeableSource);
                    com.vungle.ads.internal.util.t.a("AssetDownloader", "download status: " + dVar.a());
                    iA = dVar.a();
                    if (iA == 7) {
                    }
                    return cVar2222;
                } catch (Throwable th5) {
                    th = th5;
                    wnVarC = null;
                    gpVarA = null;
                    h32VarK = null;
                    if ((h32VarK == null ? h32VarK.a() : null) != null) {
                    }
                    if (gpVarA != null) {
                    }
                    com.vungle.ads.internal.util.n.a((Closeable) wnVarC);
                    com.vungle.ads.internal.util.n.a(closeableSource);
                    boolean z3222 = u.a;
                    StringBuilder sbA4222 = com.iab.omid.library.vungle.internal.l.a("download status: ");
                    sbA4222.append(dVar.a());
                    com.vungle.ads.internal.util.t.a("AssetDownloader", sbA4222.toString());
                    throw th;
                }
            } else {
                gpVarA = ((am1) this.c.getValue()).a(new a().p(strC).b());
                h32VarK = gpVarA.k();
                iE = h32VarK.e();
                if (h32VarK.m()) {
                }
            }
        } catch (Exception e8) {
            e = e8;
            bVar = bVarA;
            closeableSource = null;
            wnVarC = null;
            gpVarA = null;
        } catch (Throwable th6) {
            th = th6;
            closeableSource = null;
            wnVarC = null;
            gpVarA = null;
        }
        iA = dVar.a();
        if (iA == 7 || iA == 0) {
            return cVar2222;
        }
        if (iA != 3) {
            com.vungle.ads.internal.util.t.a("AssetDownloader", "On cancel " + lVar);
        } else {
            com.vungle.ads.internal.util.t.a("AssetDownloader", "On success " + lVar);
            if (eVar != null) {
                eVar.a(file, lVar);
            }
            int iB = lVar.b();
            if (iB > 0) {
                AnalyticsClient.INSTANCE.c(Sdk.SDKMetric.SDKMetricType.ASSET_DOWNLOAD_RETRY_STATUS, 1L, lVar.c(), "retryCount=" + iB + " url=" + lVar.a().c());
            }
        }
        return null;
    }

    public static final void a(i iVar, l lVar, e eVar) {
        iVar.getClass();
        iVar.d.remove(lVar);
        c cVar = new c(-1, new OutOfMemory("Failed to execute download request: " + lVar.a().c()), 4);
        if (eVar != null) {
            eVar.a(cVar, lVar);
        }
    }

    public final void a() {
        for (l lVar : this.d) {
            if (lVar != null && !lVar.e.get()) {
                lVar.e.set(true);
            }
        }
        this.d.clear();
    }

    public final void a(final l lVar, final e eVar) {
        this.d.add(lVar);
        this.a.a(new g(this, lVar, eVar), new Runnable() { // from class: qr3
            @Override // java.lang.Runnable
            public final void run() {
                i.a(this.a, lVar, eVar);
            }
        });
    }
}
