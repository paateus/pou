package ads_mobile_sdk;

import com.google.common.util.concurrent.AbstractListeningExecutorService;
import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class rz extends AbstractListeningExecutorService {
    public final Executor a;

    public rz(AbstractExecutorService abstractExecutorService) {
        abstractExecutorService.getClass();
        this.a = abstractExecutorService;
    }

    public final boolean awaitTermination(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        throw new UnsupportedOperationException();
    }

    public final void execute(Runnable runnable) {
        runnable.getClass();
        this.a.execute(runnable);
    }

    public final boolean isShutdown() {
        return false;
    }

    public final boolean isTerminated() {
        return false;
    }

    public final void shutdown() {
        throw new UnsupportedOperationException();
    }

    public final List shutdownNow() {
        throw new UnsupportedOperationException();
    }
}
