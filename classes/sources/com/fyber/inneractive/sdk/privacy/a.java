package com.fyber.inneractive.sdk.privacy;

import com.fyber.inneractive.sdk.config.h;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a implements Runnable {
    public final /* synthetic */ c a;

    public a(c cVar) {
        this.a = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (c.g) {
            try {
                c cVar = this.a;
                boolean z = cVar.c;
                AtomicReference atomicReference = cVar.b;
                if (!z) {
                    atomicReference.set(null);
                    return;
                }
                String str = (String) atomicReference.getAndSet(null);
                if (str != null) {
                    h hVar = (h) this.a.a;
                    hVar.getClass();
                    IAlog.a("%sIAB app default preference updated (%s) \u2014 refreshing cached GDPR/GPP state", "ConfigDataProtectionProvider: ", str);
                    hVar.h();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
