package com.fyber.inneractive.sdk.flow.promo.ignite.ui;

import com.fyber.inneractive.sdk.flow.promo.ignite.e;
import com.fyber.inneractive.sdk.flow.promo.ignite.f;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.r;
import com.fyber.inneractive.sdk.util.r0;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b {
    public final f a;
    public com.fyber.inneractive.sdk.flow.promo.a b;
    public final AtomicBoolean c = new AtomicBoolean(false);
    public volatile Runnable d = null;

    public b(f fVar, e eVar) {
        this.a = fVar;
        this.b = eVar;
    }

    public final void a() {
        if (!this.c.get()) {
            IAlog.f("IgniteStorePromoView: dismiss: not showing", new Object[0]);
            return;
        }
        this.c.set(false);
        this.d = new a(this);
        r.b.postDelayed(this.d, 150L);
    }

    public final void b() {
        final String str = "if(typeof animateModalIn === 'function') { animateModalIn(); }";
        r.b.post(new Runnable() { // from class: ue3
            @Override // java.lang.Runnable
            public final void run() {
                this.a.a(str);
            }
        });
    }

    public final /* synthetic */ void a(String str) {
        try {
            r0.a(this.a, str);
        } catch (Exception unused) {
            IAlog.a("IgniteStorePromoView: failed to inject JS", new Object[0]);
        }
    }
}
