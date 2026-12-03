package defpackage;

import defpackage.pf3;
import java.util.ArrayDeque;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /content/classes2.dex */
public class di3 implements pf3.a {
    public final BlockingQueue a;
    public final ThreadPoolExecutor b;
    public final ArrayDeque c = new ArrayDeque();
    public pf3 d = null;

    public di3() {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        this.a = linkedBlockingQueue;
        this.b = new ThreadPoolExecutor(1, 1, 1L, TimeUnit.SECONDS, linkedBlockingQueue);
    }

    @Override // pf3.a
    public void a(pf3 pf3Var) {
        this.d = null;
        b();
    }

    public final void b() {
        pf3 pf3Var = (pf3) this.c.poll();
        this.d = pf3Var;
        if (pf3Var != null) {
            pf3Var.c(this.b);
        }
    }

    public void c(pf3 pf3Var) {
        pf3Var.a(this);
        this.c.add(pf3Var);
        if (this.d == null) {
            b();
        }
    }
}
