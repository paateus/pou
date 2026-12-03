package defpackage;

import ads_mobile_sdk.ex0;
import ads_mobile_sdk.rz;
import ads_mobile_sdk.yr;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class f54 {
    public static rz a(AbstractExecutorService abstractExecutorService) {
        abstractExecutorService.getClass();
        return new rz(abstractExecutorService);
    }

    public static void b(ThreadPoolExecutor threadPoolExecutor, int i, ex0 ex0Var) {
        threadPoolExecutor.getClass();
        ex0Var.getClass();
        a aVar = s80.b;
        threadPoolExecutor.setKeepAliveTime(s80.y(((s80) ex0Var.a("gad:thread_keep_alive_time", hc4.a(10, w80.e, "gad:thread_keep_alive_time", "key"), yr.j)).W()), TimeUnit.MILLISECONDS);
        if (i > threadPoolExecutor.getMaximumPoolSize()) {
            threadPoolExecutor.setMaximumPoolSize(i);
            threadPoolExecutor.setCorePoolSize(i);
        } else {
            threadPoolExecutor.setCorePoolSize(i);
            threadPoolExecutor.setMaximumPoolSize(i);
        }
    }
}
