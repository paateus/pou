package com.vungle.ads.internal.network;

import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import defpackage.gp;
import java.io.IOException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class l implements lp {
    public final /* synthetic */ m a;
    public final /* synthetic */ a b;

    public l(m mVar, a aVar) {
        this.a = mVar;
        this.b = aVar;
    }

    public final void onFailure(gp gpVar, IOException iOException) throws Throwable {
        gpVar.getClass();
        iOException.getClass();
        try {
            this.b.a(iOException);
        } catch (Throwable th) {
            h.a(th);
            boolean z = u.a;
            t.a("OkHttpCall", "Cannot pass failure to callback", th);
        }
    }

    public final void onResponse(gp gpVar, h32 h32Var) throws Throwable {
        gpVar.getClass();
        h32Var.getClass();
        try {
            try {
                this.b.a(this.a.a(h32Var));
            } catch (Throwable th) {
                h.a(th);
                boolean z = u.a;
                t.a("OkHttpCall", "Cannot pass response to callback", th);
            }
        } catch (Throwable th2) {
            boolean z2 = u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("[enqueue] Failed to parse response: ");
            sbA.append(th2.getLocalizedMessage());
            t.b("OkHttpCall", sbA.toString());
            h.a(th2);
            try {
                this.b.a(th2);
            } catch (Throwable th3) {
                h.a(th3);
                boolean z3 = u.a;
                t.a("OkHttpCall", "Cannot pass failure to callback", th3);
            }
        }
    }
}
