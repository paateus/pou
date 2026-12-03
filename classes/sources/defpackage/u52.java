package defpackage;

import android.webkit.SafeBrowsingResponse;
import defpackage.md;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import org.chromium.support_lib_boundary.SafeBrowsingResponseBoundaryInterface;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class u52 extends t52 {
    public SafeBrowsingResponse a;
    public SafeBrowsingResponseBoundaryInterface b;

    public u52(InvocationHandler invocationHandler) {
        this.b = (SafeBrowsingResponseBoundaryInterface) dn.a(SafeBrowsingResponseBoundaryInterface.class, invocationHandler);
    }

    @Override // defpackage.t52
    public void a(boolean z) {
        md.f fVar = i63.z;
        if (fVar.b()) {
            ud.c(c(), z);
        } else {
            if (!fVar.c()) {
                throw i63.a();
            }
            b().showInterstitial(z);
        }
    }

    public final SafeBrowsingResponseBoundaryInterface b() {
        if (this.b == null) {
            this.b = (SafeBrowsingResponseBoundaryInterface) dn.a(SafeBrowsingResponseBoundaryInterface.class, j63.c().b(this.a));
        }
        return this.b;
    }

    public final SafeBrowsingResponse c() {
        if (this.a == null) {
            this.a = j63.c().a(Proxy.getInvocationHandler(this.b));
        }
        return this.a;
    }

    public u52(SafeBrowsingResponse safeBrowsingResponse) {
        this.a = safeBrowsingResponse;
    }
}
