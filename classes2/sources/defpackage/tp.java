package defpackage;

import java.util.concurrent.Future;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class tp implements up {
    public final Future a;

    public tp(Future future) {
        this.a = future;
    }

    @Override // defpackage.up
    public void f(Throwable th) {
        this.a.cancel(false);
    }

    public String toString() {
        return "CancelFutureOnCancel[" + this.a + ']';
    }
}
