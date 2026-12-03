package defpackage;

import defpackage.ff3;
import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /content/classes2.dex */
public class xh3 implements ff3.a {
    public final BlockingQueue a;
    public final ThreadPoolExecutor b;
    public final ArrayDeque c = new ArrayDeque();
    public ff3 d = null;

    public xh3() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.a = linkedBlockingQueue;
        this.b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    @Override // ff3.a
    public void a(ff3 ff3Var) {
        this.d = null;
        b();
    }

    public final void b() {
        ff3 ff3Var = (ff3) this.c.poll();
        this.d = ff3Var;
        if (ff3Var != null) {
            ff3Var.c(this.b);
        }
    }

    public void c(ff3 ff3Var) {
        ff3Var.a(this);
        this.c.add(ff3Var);
        if (this.d == null) {
            b();
        }
    }
}
