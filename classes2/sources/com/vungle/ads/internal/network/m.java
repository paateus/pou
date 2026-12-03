package com.vungle.ads.internal.network;

import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import defpackage.fu;
import defpackage.gp;
import defpackage.j03;
import defpackage.l32;
import defpackage.n32;
import java.io.IOException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class m {
    public final gp a;
    public final com.vungle.ads.internal.network.converters.a b;

    static {
        new h();
    }

    public m(gp gpVar, com.vungle.ads.internal.network.converters.a aVar) {
        gpVar.getClass();
        aVar.getClass();
        this.a = gpVar;
        this.b = aVar;
    }

    public final o a(h32 h32Var) throws IOException {
        i32 i32VarA = h32Var.a();
        if (i32VarA == null) {
            return null;
        }
        h32 h32VarC = h32Var.p().b(new k(i32VarA.contentType(), i32VarA.contentLength())).c();
        int iE = h32VarC.e();
        if (iE >= 200 && iE < 300) {
            if (iE == 204 || iE == 205) {
                i32VarA.close();
                return n.a(null, h32VarC);
            }
            j jVar = new j(i32VarA);
            try {
                return n.a(this.b.a(jVar), h32VarC);
            } catch (Throwable th) {
                jVar.a();
                throw th;
            }
        }
        try {
            pn pnVar = new pn();
            i32VarA.source().e0(pnVar);
            i32.Companion.a(pnVar, i32VarA.contentType(), i32VarA.contentLength());
            o oVarA = n.a(h32VarC);
            fu.a(i32VarA, null);
            return oVarA;
        } finally {
        }
    }

    public final void a(a aVar) {
        gp gpVar;
        aVar.getClass();
        synchronized (this) {
            gpVar = this.a;
            j03 j03Var = j03.a;
        }
        gpVar.L(new l(this, aVar));
    }

    public final o a() {
        gp gpVar;
        Object objB;
        synchronized (this) {
            gpVar = this.a;
            j03 j03Var = j03.a;
        }
        try {
            l32.a aVar = l32.b;
            objB = l32.b(a(gpVar.k()));
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        Throwable thE = l32.e(objB);
        if (thE != null) {
            boolean z = u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("[execute] Failed to parse response:  ");
            sbA.append(thE.getLocalizedMessage());
            t.b("OkHttpCall", sbA.toString());
        }
        if (l32.g(objB)) {
            objB = null;
        }
        return (o) objB;
    }
}
