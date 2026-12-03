package defpackage;

import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class zy {
    public final v02 a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public zy(int i, long j, TimeUnit timeUnit) {
        this(new v02(uu2.i, i, j, timeUnit));
        timeUnit.getClass();
    }

    public final int a() {
        return this.a.d();
    }

    public final v02 b() {
        return this.a;
    }

    public zy(v02 v02Var) {
        v02Var.getClass();
        this.a = v02Var;
    }

    public zy() {
        this(5, 5L, TimeUnit.MINUTES);
    }
}
