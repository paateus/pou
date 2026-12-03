package com.fyber.inneractive.sdk.flow.nativead;

import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.v;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class n implements com.fyber.inneractive.sdk.click.o {
    public final /* synthetic */ i a;
    public final /* synthetic */ String b;
    public final /* synthetic */ com.fyber.inneractive.sdk.util.g c;
    public final /* synthetic */ p d;

    public n(p pVar, i iVar, String str, com.fyber.inneractive.sdk.util.g gVar) {
        this.d = pVar;
        this.a = iVar;
        this.b = str;
        this.c = gVar;
    }

    @Override // com.fyber.inneractive.sdk.click.o
    public final void a(com.fyber.inneractive.sdk.click.b bVar) {
        if (bVar.a == com.fyber.inneractive.sdk.click.q.FAILED) {
            p pVar = this.d;
            i iVar = this.a;
            String str = this.b;
            com.fyber.inneractive.sdk.util.g gVar = this.c;
            pVar.getClass();
            IAlog.f("%s : Trying to resolve fallback Link: %s", p.b, str);
            if (v.b(str)) {
                o oVar = new o(pVar, iVar, gVar);
                k kVar = ((j) pVar.a).b;
                if (kVar != null) {
                    kVar.a(str, true, gVar, oVar);
                    return;
                }
                return;
            }
            j jVar = (j) pVar.a;
            i iVar2 = jVar.a;
            if (iVar2 == null || iVar2 == iVar) {
                IAlog.a("%s : No valid link object, origin: %s", j.d, gVar);
                return;
            }
            p pVar2 = jVar.c;
            pVar2.getClass();
            com.fyber.inneractive.sdk.util.r.a.execute(new m(pVar2, iVar2, true, gVar));
        }
    }
}
