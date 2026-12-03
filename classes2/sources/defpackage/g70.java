package defpackage;

import java.util.concurrent.Future;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class g70 implements h70 {
    public final Future a;

    public g70(Future future) {
        this.a = future;
    }

    @Override // defpackage.h70
    public void e() {
        this.a.cancel(false);
    }

    public String toString() {
        return "DisposableFutureHandle[" + this.a + ']';
    }
}
