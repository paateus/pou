package ads_mobile_sdk;

import com.google.android.gms.ads.AdError;
import com.google.android.libraries.ads.mobile.sdk.common.MediationAdError;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class do3 implements defpackage.ch3 {
    public final /* synthetic */ AtomicBoolean a;
    public final /* synthetic */ xp b;
    public final /* synthetic */ io3 c;

    public do3(io3 io3Var, AtomicBoolean atomicBoolean, xp xpVar) {
        this.a = atomicBoolean;
        this.b = xpVar;
        this.c = io3Var;
    }

    public final void a(AdError adError) {
        adError.getClass();
        if (this.a.getAndSet(true)) {
            return;
        }
        xp xpVar = this.b;
        a aVar = l32.b;
        xpVar.resumeWith(l32.b(new l01(new MediationAdError(adError.getCode(), adError.getMessage(), adError.getDomain()))));
    }

    public final void f() {
        if (this.a.getAndSet(true)) {
            return;
        }
        xp xpVar = this.b;
        a aVar = l32.b;
        xpVar.resumeWith(l32.b(new q01(j03.a)));
    }
}
