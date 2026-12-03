package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class fd0 {
    public static final Executor a(h20 h20Var) {
        Executor executorU;
        dd0 dd0Var = h20Var instanceof dd0 ? (dd0) h20Var : null;
        return (dd0Var == null || (executorU = dd0Var.u()) == null) ? new b70(h20Var) : executorU;
    }

    public static final dd0 b(ExecutorService executorService) {
        return new ed0(executorService);
    }
}
