package ads_mobile_sdk;

import com.google.android.gms.ads.AdError;
import com.google.android.libraries.ads.mobile.sdk.common.MediationAdError;
import defpackage.y54;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class fo3 extends lt2 implements bn0 {
    public final /* synthetic */ defpackage.du3 a;
    public final /* synthetic */ io3 b;
    public final /* synthetic */ xp c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fo3(defpackage.du3 du3Var, io3 io3Var, xp xpVar, r10 r10Var) {
        super(2, r10Var);
        this.a = du3Var;
        this.b = io3Var;
        this.c = xpVar;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new fo3(this.a, this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        try {
            defpackage.du3 du3Var = this.a;
            if (du3Var instanceof qv1) {
                io3 io3Var = this.b;
                io3Var.l.a(io3Var.h, io3Var.f, du3Var, new do3(io3Var, atomicBoolean, this.c));
            } else if (du3Var instanceof u83) {
                io3 io3Var2 = this.b;
                io3Var2.m.a(io3Var2.h, io3Var2.f, du3Var, new do3(io3Var2, atomicBoolean, this.c));
            } else if (du3Var instanceof rc2) {
                y54 y54Var = (y54) this.b.n.get();
                io3 io3Var3 = this.b;
                y54Var.a(io3Var3.h, io3Var3.f, this.a, new do3(io3Var3, atomicBoolean, this.c));
            }
        } catch (Throwable th) {
            if (atomicBoolean.getAndSet(true)) {
                return j03.a;
            }
            xp xpVar = this.c;
            int iD = kk1.a.d().d();
            String message = th.getMessage();
            if (message == null) {
                message = th.toString();
            }
            xpVar.resumeWith(l32.b(new l01(new MediationAdError(iD, message, AdError.GOOGLE_MOBILE_ADS_DOMAIN))));
        }
        return j03.a;
    }
}
