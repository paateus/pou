package androidx.lifecycle;

import androidx.lifecycle.d;
import defpackage.d62;
import defpackage.e91;
import defpackage.ga1;
import defpackage.ul1;
import defpackage.wi;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class LiveData {
    public static final Object k = new Object();
    public final Object a = new Object();
    public d62 b = new d62();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final Runnable j;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class LifecycleBoundObserver extends androidx.lifecycle.LiveData.c implements f {
        public final e91 e;
        public final /* synthetic */ LiveData f;

        public void h() {
            this.e.getLifecycle().d(this);
        }

        public boolean i() {
            return this.e.getLifecycle().b().e(d.b.STARTED);
        }

        @Override // androidx.lifecycle.f
        public void onStateChanged(e91 e91Var, d.a aVar) {
            d.b bVarB = this.e.getLifecycle().b();
            if (bVarB == d.b.DESTROYED) {
                this.f.i(this.a);
                return;
            }
            d.b bVar = null;
            while (bVar != bVarB) {
                g(i());
                bVar = bVarB;
                bVarB = this.e.getLifecycle().b();
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (LiveData.this.a) {
                obj = LiveData.this.f;
                LiveData.this.f = LiveData.k;
            }
            LiveData.this.j(obj);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b extends c {
        public b(ul1 ul1Var) {
            super(ul1Var);
        }

        @Override // androidx.lifecycle.LiveData.c
        public boolean i() {
            return true;
        }
    }

    public LiveData() {
        Object obj = k;
        this.f = obj;
        this.j = new a();
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        if (wi.g().b()) {
            return;
        }
        ga1.a("Cannot invoke ", str, " on a background thread");
    }

    public void b(int i) {
        int i2 = this.c;
        this.c = i + i2;
        if (this.d) {
            return;
        }
        this.d = true;
        while (true) {
            try {
                int i3 = this.c;
                if (i2 == i3) {
                    this.d = false;
                    return;
                }
                boolean z = i2 == 0 && i3 > 0;
                boolean z2 = i2 > 0 && i3 == 0;
                if (z) {
                    f();
                } else if (z2) {
                    g();
                }
                i2 = i3;
            } catch (Throwable th) {
                this.d = false;
                throw th;
            }
        }
    }

    public final void c(c cVar) {
        if (cVar.b) {
            if (!cVar.i()) {
                cVar.g(false);
                return;
            }
            int i = cVar.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            cVar.c = i2;
            cVar.a.a(this.e);
        }
    }

    public void d(c cVar) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (cVar != null) {
                c(cVar);
                cVar = null;
            } else {
                d62.d dVarE = this.b.e();
                while (dVarE.hasNext()) {
                    c((c) ((Map.Entry) dVarE.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public void e(ul1 ul1Var) {
        a("observeForever");
        b bVar = new b(ul1Var);
        c cVar = (c) this.b.h(ul1Var, bVar);
        if (cVar instanceof LifecycleBoundObserver) {
            kn.a("Cannot add the same observer with different lifecycles");
        } else {
            if (cVar != null) {
                return;
            }
            bVar.g(true);
        }
    }

    public void h(Object obj) {
        boolean z;
        synchronized (this.a) {
            z = this.f == k;
            this.f = obj;
        }
        if (z) {
            wi.g().c(this.j);
        }
    }

    public void i(ul1 ul1Var) {
        a("removeObserver");
        c cVar = (c) this.b.i(ul1Var);
        if (cVar == null) {
            return;
        }
        cVar.h();
        cVar.g(false);
    }

    public void j(Object obj) {
        a("setValue");
        this.g++;
        this.e = obj;
        d(null);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public abstract class c {
        public final ul1 a;
        public boolean b;
        public int c = -1;

        public c(ul1 ul1Var) {
            this.a = ul1Var;
        }

        public void g(boolean z) {
            if (z == this.b) {
                return;
            }
            this.b = z;
            LiveData.this.b(z ? 1 : -1);
            if (this.b) {
                LiveData.this.d(this);
            }
        }

        public abstract boolean i();

        public void h() {
        }
    }

    public void f() {
    }

    public void g() {
    }
}
