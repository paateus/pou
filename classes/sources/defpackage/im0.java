package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class im0 {
    public final Executor a;
    public final lm0 b;
    public final Object c;
    public int d;
    public boolean e;
    public boolean f;
    public final List g;
    public final Runnable h;

    public im0(Executor executor, lm0 lm0Var) {
        executor.getClass();
        lm0Var.getClass();
        this.a = executor;
        this.b = lm0Var;
        this.c = new Object();
        this.g = new ArrayList();
        this.h = new Runnable() { // from class: hm0
            @Override // java.lang.Runnable
            public final void run() {
                im0.a(this.a);
            }
        };
    }

    public static void a(im0 im0Var) {
        im0Var.getClass();
        synchronized (im0Var.c) {
            try {
                im0Var.e = false;
                if (im0Var.d == 0 && !im0Var.f) {
                    im0Var.b.invoke();
                    im0Var.b();
                }
                j03 j03Var = j03.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.c) {
            try {
                this.f = true;
                Iterator it = this.g.iterator();
                while (it.hasNext()) {
                    ((lm0) it.next()).invoke();
                }
                this.g.clear();
                j03 j03Var = j03.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c() {
        boolean z;
        synchronized (this.c) {
            z = this.f;
        }
        return z;
    }
}
