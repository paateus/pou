package org.chromium.net.impl;

import java.util.concurrent.Executor;
import org.chromium.net.InlineExecutionProhibitedException;
import org.chromium.net.NetworkException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class j {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface a {
        void run();
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b implements Executor {
        public final Executor a;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class a implements Runnable {
            public final Runnable a;
            public Thread b;
            public InlineExecutionProhibitedException c;

            public a(Runnable runnable, Thread thread) {
                this.a = runnable;
                this.b = thread;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (Thread.currentThread() == this.b) {
                    this.c = new InlineExecutionProhibitedException();
                } else {
                    this.a.run();
                }
            }
        }

        public b(Executor executor) {
            this.a = executor;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            a aVar = new a(runnable, Thread.currentThread());
            this.a.execute(aVar);
            if (aVar.c != null) {
                throw aVar.c;
            }
            aVar.b = null;
        }
    }

    public static String a(int i) {
        switch (i) {
            case 0:
                return "NOT_STARTED";
            case 1:
                return "STARTED";
            case 2:
                return "REDIRECT_RECEIVED";
            case 3:
                return "AWAITING_FOLLOW_REDIRECT";
            case 4:
                return "AWAITING_READ";
            case 5:
                return "READING";
            case NetworkException.ERROR_CONNECTION_TIMED_OUT /* 6 */:
                return "ERROR";
            case NetworkException.ERROR_CONNECTION_REFUSED /* 7 */:
                return "COMPLETE";
            case NetworkException.ERROR_CONNECTION_RESET /* 8 */:
                return "CANCELLED";
            default:
                oz3.a("Unknown state ", i);
                return null;
        }
    }
}
