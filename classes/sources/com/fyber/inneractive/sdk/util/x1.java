package com.fyber.inneractive.sdk.util;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class x1 {
    public final TimeUnit a;
    public final long b;
    public final v1 c;
    public w1 e;
    public boolean d = false;
    public long f = 0;

    public x1(TimeUnit timeUnit, long j) {
        this.b = j;
        this.a = timeUnit;
        IAlog.a("Visible time counter init - time %d", Long.valueOf(j));
        this.c = new v1(this);
    }

    public final void a(long j) {
        long jUptimeMillis = (SystemClock.uptimeMillis() - j) + 50 + this.f;
        this.f = jUptimeMillis;
        if (this.e != null && jUptimeMillis > this.a.toMillis(this.b)) {
            this.e.a();
            return;
        }
        v1 v1Var = this.c;
        if (v1Var == null || this.e == null) {
            return;
        }
        v1Var.removeMessages(1932593528);
        this.c.sendEmptyMessageDelayed(1932593528, 50L);
    }

    public final void a() {
        this.d = true;
        v1 v1Var = this.c;
        if (v1Var != null) {
            v1Var.removeMessages(1932593528);
        }
    }
}
