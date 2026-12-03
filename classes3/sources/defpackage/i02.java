package defpackage;

import android.os.SystemClock;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class i02 {
    public final int b;
    public int c;
    public final Object a = new Object();
    public long d = Long.MIN_VALUE;

    public i02(int i) {
        if (i > 0) {
            this.b = i;
        } else {
            kn.a("Expect sample rate to be > 0 sample(s) per second");
            throw null;
        }
    }

    public boolean a() {
        synchronized (this.a) {
            try {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (this.d + 1000 <= jElapsedRealtime) {
                    this.c = 1;
                    this.d = jElapsedRealtime;
                    return true;
                }
                int i = this.c;
                if (i >= this.b) {
                    return false;
                }
                this.c = i + 1;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
