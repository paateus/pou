package ads_mobile_sdk;

import android.os.Bundle;
import com.google.android.play.core.hsdp.service.HsdpDeepLinkService;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class l61 implements HsdpDeepLinkService.HsdpDeepLinkServiceListener {
    public final /* synthetic */ xp a;
    public final /* synthetic */ AtomicBoolean b;

    public l61(AtomicBoolean atomicBoolean, zp zpVar) {
        this.a = zpVar;
        this.b = atomicBoolean;
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpDeepLinkService.HsdpDeepLinkServiceListener
    public final void onDismissed(Bundle bundle) {
        bundle.getClass();
        if (this.a.isActive() && this.b.compareAndSet(false, true)) {
            xp xpVar = this.a;
            a aVar = l32.b;
            xpVar.resumeWith(l32.b(j03.a));
        }
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpDeepLinkService.HsdpDeepLinkServiceListener
    public final void onError(Bundle bundle) {
        bundle.getClass();
        if (this.a.isActive() && this.b.compareAndSet(false, true)) {
            xp xpVar = this.a;
            a aVar = l32.b;
            xpVar.resumeWith(l32.b(n32.a(new Exception("HSDP open failed: " + bundle))));
        }
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpDeepLinkService.HsdpDeepLinkServiceListener
    public final void onShown(Bundle bundle) {
        bundle.getClass();
        if (this.a.isActive() && this.b.compareAndSet(false, true)) {
            xp xpVar = this.a;
            a aVar = l32.b;
            xpVar.resumeWith(l32.b(j03.a));
        }
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpDeepLinkService.HsdpDeepLinkServiceListener
    public final void onAffordanceEnded() {
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpDeepLinkService.HsdpDeepLinkServiceListener
    public final void onAffordanceStarted() {
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpDeepLinkService.HsdpDeepLinkServiceListener
    public final void onDeepLinkStarted() {
    }
}
