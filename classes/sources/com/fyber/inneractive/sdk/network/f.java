package com.fyber.inneractive.sdk.network;

import android.app.Application;
import android.os.HandlerThread;
import java.util.concurrent.LinkedBlockingQueue;
import org.json.JSONArray;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class f implements com.fyber.inneractive.sdk.util.f1 {
    public com.fyber.inneractive.sdk.util.e1 d;
    public int e;
    public final LinkedBlockingQueue a = new LinkedBlockingQueue();
    public JSONArray b = new JSONArray();
    public boolean f = false;
    public boolean g = false;
    public final HandlerThread c = new HandlerThread("EventCollectorHandlerThread", 0);

    public final void a(Application application) {
        if (!this.g) {
            this.g = true;
            this.c.start();
            com.fyber.inneractive.sdk.util.e1 e1Var = new com.fyber.inneractive.sdk.util.e1(this.c.getLooper(), this);
            this.d = e1Var;
            this.f = true;
            this.e = 30;
            if (e1Var.hasMessages(12312329)) {
                this.d.removeMessages(12312329);
            }
            long j = this.e * 1000;
            com.fyber.inneractive.sdk.util.e1 e1Var2 = this.d;
            if (e1Var2 != null) {
                e1Var2.post(new c(this, 12312329, j));
            }
        }
        application.registerActivityLifecycleCallbacks(new d(this));
    }
}
