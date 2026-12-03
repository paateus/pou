package com.vungle.ads.internal.downloader;

import com.vungle.ads.internal.util.u;
import defpackage.l32;
import defpackage.n32;
import defpackage.nm0;
import defpackage.tv;
import defpackage.xx2;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class s implements e {
    public final /* synthetic */ t a;
    public final /* synthetic */ File b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public s(t tVar, File file, String str, String str2) {
        this.a = tVar;
        this.b = file;
        this.c = str;
        this.d = str2;
    }

    @Override // com.vungle.ads.internal.downloader.e
    public final void a(File file, l lVar) {
        file.getClass();
        lVar.getClass();
        ReentrantLock reentrantLock = this.a.c;
        t tVar = this.a;
        String str = this.d;
        reentrantLock.lock();
        try {
            List listL = (List) tVar.i.remove(str);
            if (listL == null) {
                listL = tv.l();
            }
            lo1 lo1VarA = xx2.a(listL, Boolean.valueOf(tVar.e));
            reentrantLock.unlock();
            List<nm0> list = (List) lo1VarA.a();
            if (((Boolean) lo1VarA.b()).booleanValue()) {
                this.b.delete();
                return;
            }
            File file2 = new File(this.c);
            if (this.b.renameTo(file2)) {
                boolean z = u.a;
                StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Template download succeeded: ");
                sbA.append(this.d);
                com.vungle.ads.internal.util.t.a("TemplateDownloadManager", sbA.toString());
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((nm0) it.next()).invoke(l32.a(l32.b(file2)));
                }
                return;
            }
            this.b.delete();
            if (file2.exists()) {
                boolean z2 = u.a;
                StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("Template download succeeded: ");
                sbA2.append(this.d);
                com.vungle.ads.internal.util.t.a("TemplateDownloadManager", sbA2.toString());
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    ((nm0) it2.next()).invoke(l32.a(l32.b(file2)));
                }
                return;
            }
            boolean z3 = u.a;
            StringBuilder sbA3 = com.iab.omid.library.vungle.internal.l.a("Template download failed to promote: ");
            sbA3.append(this.d);
            com.vungle.ads.internal.util.t.b("TemplateDownloadManager", sbA3.toString());
            String str2 = this.d;
            for (nm0 nm0Var : list) {
                l32.a aVar = l32.b;
                nm0Var.invoke(l32.a(l32.b(n32.a(new Exception(com.iab.omid.library.vungle.d.a("Failed to promote template: ", str2))))));
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    @Override // com.vungle.ads.internal.downloader.e
    public final void a(c cVar, l lVar) {
        lVar.getClass();
        ReentrantLock reentrantLock = this.a.c;
        t tVar = this.a;
        String str = this.d;
        reentrantLock.lock();
        try {
            List listL = (List) tVar.i.remove(str);
            if (listL == null) {
                listL = tv.l();
            }
            lo1 lo1VarA = xx2.a(listL, Boolean.valueOf(tVar.e));
            reentrantLock.unlock();
            List<nm0> list = (List) lo1VarA.a();
            boolean zBooleanValue = ((Boolean) lo1VarA.b()).booleanValue();
            this.b.delete();
            if (zBooleanValue) {
                return;
            }
            Throwable thA = cVar.a();
            if (thA == null) {
                StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Template download failed: ");
                sbA.append(this.d);
                thA = new Exception(sbA.toString());
            }
            boolean z = u.a;
            StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("Template download failed: ");
            sbA2.append(this.d);
            sbA2.append(", error: ");
            sbA2.append(thA.getMessage());
            com.vungle.ads.internal.util.t.b("TemplateDownloadManager", sbA2.toString());
            for (nm0 nm0Var : list) {
                l32.a aVar = l32.b;
                nm0Var.invoke(l32.a(l32.b(n32.a(thA))));
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }
}
