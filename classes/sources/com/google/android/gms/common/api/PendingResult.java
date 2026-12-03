package com.google.android.gms.common.api;

import com.google.android.gms.common.api.Result;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class PendingResult<R extends Result> {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface StatusListener {
        void a(Status status);
    }

    public void b(StatusListener statusListener) {
        throw new UnsupportedOperationException();
    }

    public abstract Result c(long j, TimeUnit timeUnit);

    public abstract void d();

    public abstract void e(ResultCallback resultCallback);
}
