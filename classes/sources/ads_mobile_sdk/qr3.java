package ads_mobile_sdk;

import android.os.SystemClock;
import defpackage.d94;
import defpackage.y44;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class qr3 {
    public final lq0 a;
    public final y44 b;
    public final d94 c;
    public final AtomicBoolean d = new AtomicBoolean(false);
    public long e = -1;
    public long f = -1;
    public Throwable g = null;

    public qr3(lq0 lq0Var, d94 d94Var, y44 y44Var) {
        this.a = lq0Var;
        this.b = y44Var;
        this.c = d94Var;
    }

    public final void a() {
        if (this.d.getAndSet(true)) {
            t72.a("Finished trace.");
            return;
        }
        this.c.getClass();
        this.f = SystemClock.uptimeMillis();
        ((st1) this.b).a(this.a.a, this.d.get() ? this.f - this.e : -1L, this.g, null);
    }

    public final void b() {
        if (this.d.get()) {
            t72.a("Finished trace.");
        } else {
            this.c.getClass();
            this.e = SystemClock.uptimeMillis();
        }
    }

    public final void a(Throwable th) {
        if (!this.d.get()) {
            this.g = th;
        } else {
            t72.a("Finished trace.");
        }
    }
}
