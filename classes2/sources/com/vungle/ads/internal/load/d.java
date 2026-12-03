package com.vungle.ads.internal.load;

import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import defpackage.j03;
import defpackage.l32;
import defpackage.nm0;
import defpackage.t71;
import java.io.File;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class d extends t71 implements nm0 {
    public final /* synthetic */ i a;
    public final /* synthetic */ String b;
    public final /* synthetic */ com.vungle.ads.internal.downloader.e c;
    public final /* synthetic */ com.vungle.ads.internal.downloader.l d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(i iVar, String str, c cVar, com.vungle.ads.internal.downloader.l lVar) {
        super(1);
        this.a = iVar;
        this.b = str;
        this.c = cVar;
        this.d = lVar;
    }

    @Override // defpackage.nm0
    public final Object invoke(Object obj) {
        Object objJ = ((l32) obj).j();
        if (this.a.l.get()) {
            boolean z = u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Template callback ignored after cancel: ");
            sbA.append(this.b);
            t.a("BaseAdLoader", sbA.toString());
        } else {
            com.vungle.ads.internal.downloader.e eVar = this.c;
            com.vungle.ads.internal.downloader.l lVar = this.d;
            if (l32.h(objJ)) {
                eVar.a((File) objJ, lVar);
            }
            com.vungle.ads.internal.downloader.e eVar2 = this.c;
            com.vungle.ads.internal.downloader.l lVar2 = this.d;
            Throwable thE = l32.e(objJ);
            if (thE != null) {
                eVar2.a(new com.vungle.ads.internal.downloader.c(-1, thE, 1), lVar2);
            }
        }
        return j03.a;
    }
}
