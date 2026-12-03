package com.fyber.inneractive.sdk.flow;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.activities.InneractiveInternalBrowserActivity;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.h1;
import java.util.ArrayList;
import org.json.JSONException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b0 implements com.fyber.inneractive.sdk.click.o {
    public final /* synthetic */ h1 a;
    public final /* synthetic */ com.fyber.inneractive.sdk.util.g b;
    public final /* synthetic */ com.fyber.inneractive.sdk.click.o c;
    public final /* synthetic */ d0 d;

    public b0(d0 d0Var, h1 h1Var, com.fyber.inneractive.sdk.util.g gVar, com.fyber.inneractive.sdk.click.o oVar) {
        this.d = d0Var;
        this.a = h1Var;
        this.b = gVar;
        this.c = oVar;
    }

    @Override // com.fyber.inneractive.sdk.click.o
    public final void a(com.fyber.inneractive.sdk.click.b bVar) throws JSONException {
        d0 d0Var = this.d;
        d0Var.getClass();
        IAlog.a("%s super click result: %s", IAlog.a(d0Var), bVar);
        d0 d0Var2 = this.d;
        if (d0Var2.h == null) {
            IAlog.a("%s click handler is null. Probably cancelled", IAlog.a(d0Var2));
            return;
        }
        d0Var2.h = null;
        d0Var2.i = null;
        d0Var2.G();
        d0 d0Var3 = this.d;
        h1 h1Var = this.a;
        com.fyber.inneractive.sdk.util.g gVar = this.b;
        d0Var3.getClass();
        com.fyber.inneractive.sdk.click.q qVar = bVar.a;
        if (qVar == com.fyber.inneractive.sdk.click.q.OPEN_IN_EXTERNAL_APPLICATION || qVar == com.fyber.inneractive.sdk.click.q.OPEN_GOOGLE_STORE) {
            IAlog.a("InneractiveAdRendererImpl: handleOpenResult - opened in external application", new Object[0]);
            if (!bVar.f.isEmpty()) {
                ArrayList arrayList = bVar.f;
                com.fyber.inneractive.sdk.click.j jVar = (com.fyber.inneractive.sdk.click.j) arrayList.get(arrayList.size() - 1);
                com.fyber.inneractive.sdk.click.q qVar2 = jVar.c;
                if (qVar2 == com.fyber.inneractive.sdk.click.q.OPENED_IN_EXTERNAL_BROWSER) {
                    d0Var3.a(jVar.a, qVar2);
                }
            }
            if (d0Var3.c != null) {
                d0Var3.F();
            }
        } else if (qVar == com.fyber.inneractive.sdk.click.q.OPENED_IN_INTERNAL_BROWSER) {
            IAlog.a("InneractiveAdRendererImpl: handleOpenResult - opened in internal browser", new Object[0]);
            d0Var3.d.set(true);
            InneractiveInternalBrowserActivity.setInternalBrowserListener(d0Var3);
        } else if (qVar == com.fyber.inneractive.sdk.click.q.OPENED_USING_CHROME_NAVIGATE || qVar == com.fyber.inneractive.sdk.click.q.OPENED_IN_EXTERNAL_BROWSER) {
            IAlog.a("InneractiveAdRendererImpl: handleOpenResult - opened in external browser", new Object[0]);
            d0Var3.a(bVar.d, bVar.a);
            if (d0Var3.c != null) {
                d0Var3.F();
            }
        }
        if (d0Var3.o() == com.fyber.inneractive.sdk.ignite.r.NONE || (!TextUtils.isEmpty(bVar.c) && !bVar.c.equals("IgniteGooglePlay"))) {
            d0Var3.b(bVar, h1Var, gVar);
        }
        com.fyber.inneractive.sdk.click.o oVar = this.c;
        if (oVar != null) {
            oVar.a(bVar);
        }
    }
}
