package com.vungle.ads.internal.downloader;

import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.PathProvider;
import com.vungle.ads.internal.util.u;
import defpackage.as2;
import defpackage.bw;
import defpackage.es2;
import defpackage.j03;
import defpackage.l32;
import defpackage.lm0;
import defpackage.n32;
import defpackage.nm0;
import defpackage.tv;
import defpackage.uv;
import defpackage.xx2;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class t {
    public final com.vungle.ads.internal.executor.a a;
    public final PathProvider b;
    public final ReentrantLock c;
    public final AtomicBoolean d;
    public volatile boolean e;
    public final LinkedHashSet f;
    public volatile i g;
    public volatile i h;
    public final HashMap i;

    public t(com.vungle.ads.internal.executor.a aVar, PathProvider pathProvider) {
        aVar.getClass();
        pathProvider.getClass();
        this.a = aVar;
        this.b = pathProvider;
        this.c = new ReentrantLock();
        this.d = new AtomicBoolean(false);
        this.f = new LinkedHashSet();
        this.i = new HashMap();
    }

    public final void a(String str, String str2, k kVar, lm0 lm0Var, nm0 nm0Var) {
        boolean z;
        boolean z2;
        boolean z3 = u.a;
        com.vungle.ads.internal.util.t.a("TemplateDownloadManager", "Requesting template: " + str);
        if (this.e) {
            l32.a aVar = l32.b;
            nm0Var.invoke(l32.a(l32.b(n32.a(new Exception("TemplateDownloadManager is stopped")))));
            return;
        }
        File file = new File(str2);
        String name = file.getName();
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            boolean z4 = false;
            if (this.e) {
                z2 = false;
                z = false;
                z4 = true;
            } else {
                LinkedHashSet linkedHashSet = this.f;
                name.getClass();
                linkedHashSet.add(name);
                if (file.exists()) {
                    z2 = true;
                    z = false;
                } else {
                    List list = (List) this.i.get(str);
                    if (list != null) {
                        list.add(nm0Var);
                        z2 = false;
                        z = false;
                    } else {
                        this.i.put(str, tv.r(nm0Var));
                        z = true;
                        z2 = false;
                    }
                }
            }
            if (z4) {
                l32.a aVar2 = l32.b;
                nm0Var.invoke(l32.a(l32.b(n32.a(new Exception("TemplateDownloadManager is stopped")))));
                return;
            }
            if (z2) {
                AnalyticsClient.a(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.VM_TEMPLATE_CACHE_HIT, 1L, null, str, 4);
                com.vungle.ads.internal.util.t.a("TemplateDownloadManager", "Template cache hit: " + str);
                nm0Var.invoke(l32.a(l32.b(file)));
                return;
            }
            if (z) {
                com.vungle.ads.internal.util.t.a("TemplateDownloadManager", "Starting template download: " + str);
                i iVar = (i) lm0Var.invoke();
                if (iVar == null) {
                    reentrantLock = this.c;
                    reentrantLock.lock();
                    try {
                        List listL = (List) this.i.remove(str);
                        if (listL == null) {
                            listL = tv.l();
                        }
                        lo1 lo1VarA = xx2.a(listL, Boolean.valueOf(this.e));
                        reentrantLock.unlock();
                        List list2 = (List) lo1VarA.a();
                        l32.a aVar3 = l32.b;
                        Object objB = l32.b(n32.a(new Exception("TemplateDownloadManager is stopped")));
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            ((nm0) it.next()).invoke(l32.a(objB));
                        }
                        return;
                    } finally {
                        reentrantLock.unlock();
                    }
                }
                File file2 = new File(com.iab.omid.library.vungle.d.a(str2, ".tmp"));
                try {
                    String absolutePath = file2.getAbsolutePath();
                    absolutePath.getClass();
                    iVar.a(new l(kVar, new com.vungle.ads.internal.model.b("vmURL", str, absolutePath, true)), new s(this, file2, str2, str));
                } catch (Exception e) {
                    ReentrantLock reentrantLock2 = this.c;
                    reentrantLock2.lock();
                    try {
                        List listL2 = (List) this.i.remove(str);
                        if (listL2 == null) {
                            listL2 = tv.l();
                        }
                        lo1 lo1VarA2 = xx2.a(listL2, Boolean.valueOf(this.e));
                        reentrantLock2.unlock();
                        List list3 = (List) lo1VarA2.a();
                        boolean zBooleanValue = ((Boolean) lo1VarA2.b()).booleanValue();
                        boolean z5 = u.a;
                        com.vungle.ads.internal.util.t.b("TemplateDownloadManager", "Failed to start template download: " + str + ", error: " + e.getMessage());
                        if (zBooleanValue) {
                            return;
                        }
                        l32.a aVar4 = l32.b;
                        Object objB2 = l32.b(n32.a(e));
                        Iterator it2 = list3.iterator();
                        while (it2.hasNext()) {
                            ((nm0) it2.next()).invoke(l32.a(objB2));
                        }
                    } finally {
                        reentrantLock2.unlock();
                    }
                }
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void b(Map map) {
        String canonicalPath;
        File file;
        String canonicalPath2;
        map.getClass();
        if (map.isEmpty() || this.e) {
            return;
        }
        File vmDir = this.b.getVmDir();
        try {
            canonicalPath = vmDir.getCanonicalPath();
        } catch (IOException unused) {
            canonicalPath = null;
        }
        Iterator it = bw.q0(bw.p0(map.entrySet(), new q()), 10).iterator();
        while (it.hasNext()) {
            String str = (String) ((Map.Entry) it.next()).getKey();
            if (this.e) {
                return;
            }
            str.getClass();
            vmDir.getClass();
            String strA = a(str);
            if (strA == null) {
                file = null;
            } else {
                file = new File(vmDir, strA);
                if (canonicalPath == null) {
                    try {
                        canonicalPath2 = vmDir.getCanonicalPath();
                    } catch (IOException e) {
                        boolean z = u.a;
                        com.vungle.ads.internal.util.t.b("TemplateDownloadManager", "Failed to resolve canonical path for template: " + strA + ", error: " + e.getMessage());
                    }
                } else {
                    canonicalPath2 = canonicalPath;
                }
                String canonicalPath3 = file.getCanonicalPath();
                canonicalPath3.getClass();
                canonicalPath2.getClass();
                if (!as2.L(canonicalPath3, canonicalPath2, false, 2, null)) {
                    boolean z2 = u.a;
                    com.vungle.ads.internal.util.t.b("TemplateDownloadManager", "Template file path escapes vmDir: " + strA);
                    file = null;
                }
            }
            if (file != null) {
                boolean z3 = u.a;
                com.vungle.ads.internal.util.t.a("TemplateDownloadManager", "Pre-downloading template: " + str);
                String absolutePath = file.getAbsolutePath();
                absolutePath.getClass();
                a(str, absolutePath, k.LOWEST, new o(this), new r(str));
            }
        }
    }

    public static String a(String str) {
        Object objB;
        str.getClass();
        try {
            l32.a aVar = l32.b;
            String path = new URI(str).getPath();
            path.getClass();
            List listE0 = es2.E0(es2.b1(path, '/'), new char[]{'/'}, false, 0, 6, null);
            objB = l32.b(listE0.size() >= 2 ? bw.c0(bw.r0(listE0, 2), "_", null, null, 0, null, null, 62, null) : null);
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        return (String) (l32.g(objB) ? null : objB);
    }

    public final void a(Set set) {
        set.getClass();
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            this.f.addAll(set);
        } finally {
            reentrantLock.unlock();
        }
    }

    public static void a(t tVar, String str, String str2, com.vungle.ads.internal.load.d dVar) {
        k kVar = k.CRITICAL;
        tVar.getClass();
        str.getClass();
        str2.getClass();
        kVar.getClass();
        dVar.getClass();
        tVar.a(str, str2, kVar, new p(tVar), dVar);
    }

    public final void a(Map map) {
        if (map == null || map.isEmpty() || this.e) {
            return;
        }
        if (!this.d.compareAndSet(false, true)) {
            boolean z = u.a;
            com.vungle.ads.internal.util.t.a("TemplateDownloadManager", "Initial template cleanup already performed this session, skipping");
            return;
        }
        File[] fileArrListFiles = this.b.getVmDir().listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (this.e) {
                return;
            }
            String name = file.getName();
            name.getClass();
            if (as2.y(name, ".html", false, 2, null) && es2.Q(name, '_', false, 2, null) && file.isFile()) {
                ReentrantLock reentrantLock = this.c;
                reentrantLock.lock();
                try {
                    if (!this.f.contains(file.getName())) {
                        try {
                            if (file.delete()) {
                                boolean z2 = u.a;
                                com.vungle.ads.internal.util.t.a("TemplateDownloadManager", "Removed expired template: " + file.getName());
                            } else {
                                boolean z3 = u.a;
                                com.vungle.ads.internal.util.t.b("TemplateDownloadManager", "Failed to delete expired template: " + file.getName());
                            }
                        } catch (Exception e) {
                            boolean z4 = u.a;
                            com.vungle.ads.internal.util.t.b("TemplateDownloadManager", "Error deleting expired template: " + file.getName() + ", error: " + e.getMessage());
                        }
                    }
                    j03 j03Var = j03.a;
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
        }
    }

    public final void a() {
        ReentrantLock reentrantLock = this.c;
        reentrantLock.lock();
        try {
            i iVar = this.g;
            if (iVar != null) {
                iVar.a();
            }
            i iVar2 = this.h;
            if (iVar2 != null) {
                iVar2.a();
            }
            this.g = null;
            this.h = null;
            Collection collectionValues = this.i.values();
            collectionValues.getClass();
            List listY = uv.y(collectionValues);
            this.i.clear();
            this.f.clear();
            this.e = true;
            j03 j03Var = j03.a;
            reentrantLock.unlock();
            l32.a aVar = l32.b;
            Object objB = l32.b(n32.a(new Exception("TemplateDownloadManager is stopped")));
            Iterator it = listY.iterator();
            while (it.hasNext()) {
                ((nm0) it.next()).invoke(l32.a(objB));
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
