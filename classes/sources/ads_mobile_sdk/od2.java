package ads_mobile_sdk;

import java.util.ArrayDeque;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class od2 implements defpackage.tw3 {
    public final ArrayDeque b = new ArrayDeque();
    public nd2 c = null;
    public final ThreadPoolExecutor a = new ThreadPoolExecutor(1, 1, 1, TimeUnit.SECONDS, new LinkedBlockingQueue());

    public final void a() {
        nd2 nd2Var = (nd2) this.b.poll();
        this.c = nd2Var;
        if (nd2Var != null) {
            nd2Var.a(this.a);
        }
    }

    public final void a(nd2 nd2Var) {
        nd2Var.a = this;
        this.b.add(nd2Var);
        if (this.c == null) {
            a();
        }
    }
}
