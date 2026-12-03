package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class b70 implements Executor {
    public final h20 a;

    public b70(h20 h20Var) {
        this.a = h20Var;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        h20 h20Var = this.a;
        sb0 sb0Var = sb0.a;
        if (v60.d(h20Var, sb0Var)) {
            v60.c(this.a, sb0Var, runnable);
        } else {
            runnable.run();
        }
    }

    public String toString() {
        return this.a.toString();
    }
}
