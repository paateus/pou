package ads_mobile_sdk;

import ads_mobile_sdk.fr3;
import android.os.Process;
import com.google.common.base.Splitter;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class fr3 implements ThreadFactory {
    public final String a;
    public Integer b;
    public final AtomicInteger c;

    public fr3(String str, Integer num) {
        str.getClass();
        this.a = str;
        this.b = num;
        this.c = new AtomicInteger(1);
    }

    public static final void a(Integer num, Runnable runnable) throws SecurityException, IllegalArgumentException {
        runnable.getClass();
        Splitter splitter = f01.a;
        f01.a(new er3(num));
        Process.setThreadPriority(num.intValue());
        runnable.run();
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(final Runnable runnable) {
        runnable.getClass();
        String str = "GMA(" + this.a + ") " + this.c.getAndIncrement();
        final Integer num = this.b;
        if (num != null) {
            return new Thread(new Runnable() { // from class: jo3
                @Override // java.lang.Runnable
                public final void run() throws SecurityException, IllegalArgumentException {
                    fr3.a(num, runnable);
                }
            }, str);
        }
        Splitter splitter = f01.a;
        f01.a(dr3.a);
        return new Thread(runnable, str);
    }
}
