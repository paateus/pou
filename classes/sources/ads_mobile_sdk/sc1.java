package ads_mobile_sdk;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.InitializationCompleteCallback;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class sc1 implements InitializationCompleteCallback {
    public final /* synthetic */ AtomicBoolean a;
    public final /* synthetic */ xp b;

    public sc1(AtomicBoolean atomicBoolean, zp zpVar) {
        this.a = atomicBoolean;
        this.b = zpVar;
    }

    @Override // com.google.android.gms.ads.mediation.InitializationCompleteCallback
    public final void onInitializationFailed(AdError adError) {
        adError.getClass();
        if (this.a.getAndSet(true)) {
            return;
        }
        xp xpVar = this.b;
        a aVar = l32.b;
        xpVar.resumeWith(l32.b(new m01(adError.toString(), kk1.m)));
    }

    @Override // com.google.android.gms.ads.mediation.InitializationCompleteCallback
    public final void onInitializationSucceeded() {
        if (this.a.getAndSet(true)) {
            return;
        }
        xp xpVar = this.b;
        a aVar = l32.b;
        xpVar.resumeWith(l32.b(new q01(j03.a)));
    }

    @Override // com.google.android.gms.ads.mediation.InitializationCompleteCallback
    public final void onInitializationFailed(String str) {
        str.getClass();
        if (this.a.getAndSet(true)) {
            return;
        }
        xp xpVar = this.b;
        a aVar = l32.b;
        xpVar.resumeWith(l32.b(new m01(str, kk1.m)));
    }
}
