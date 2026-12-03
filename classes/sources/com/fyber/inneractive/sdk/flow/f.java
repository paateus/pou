package com.fyber.inneractive.sdk.flow;

import android.os.Handler;
import com.fyber.inneractive.sdk.util.IAlog;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class f {
    public Handler a;
    public final com.fyber.inneractive.sdk.interfaces.b b;
    public final d c = new d(this);
    public final e d = new e(this);

    public f(com.fyber.inneractive.sdk.interfaces.b bVar) {
        this.b = bVar;
    }

    public final void a() {
        IAlog.a("%s : ContentLoadTimeoutHandler destroying timeout handler", IAlog.a(this));
        if (this.a != null) {
            IAlog.a("%s : ContentLoadTimeoutHandler stopping timeout handler", IAlog.a(this));
            Handler handler = this.a;
            if (handler != null) {
                handler.removeCallbacks(this.d);
            }
            this.a.getLooper().quitSafely();
            this.a = null;
        }
    }
}
