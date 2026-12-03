package defpackage;

import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class u50 {
    public static final String d = wa1.f("DelayedWorkTracker");
    public final hq0 a;
    public final n52 b;
    public final Map c = new HashMap();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements Runnable {
        public final /* synthetic */ ka3 a;

        public a(ka3 ka3Var) {
            this.a = ka3Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            wa1.c().a(u50.d, String.format("Scheduling work %s", this.a.a), new Throwable[0]);
            u50.this.a.e(this.a);
        }
    }

    public u50(hq0 hq0Var, n52 n52Var) {
        this.a = hq0Var;
        this.b = n52Var;
    }

    public void a(ka3 ka3Var) {
        Runnable runnable = (Runnable) this.c.remove(ka3Var.a);
        if (runnable != null) {
            this.b.b(runnable);
        }
        a aVar = new a(ka3Var);
        this.c.put(ka3Var.a, aVar);
        this.b.a(ka3Var.a() - System.currentTimeMillis(), aVar);
    }

    public void b(String str) {
        Runnable runnable = (Runnable) this.c.remove(str);
        if (runnable != null) {
            this.b.b(runnable);
        }
    }
}
