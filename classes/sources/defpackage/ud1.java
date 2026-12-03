package defpackage;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.lifecycle.d;
import androidx.lifecycle.f;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class ud1 {
    public final Runnable a;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public final Map c = new HashMap();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class a {
        public final d a;
        public f b;

        public a(d dVar, f fVar) {
            this.a = dVar;
            this.b = fVar;
            dVar.a(fVar);
        }

        public void a() {
            this.a.d(this.b);
            this.b = null;
        }
    }

    public ud1(Runnable runnable) {
        this.a = runnable;
    }

    public static /* synthetic */ void a(ud1 ud1Var, d.b bVar, zd1 zd1Var, e91 e91Var, d.a aVar) {
        ud1Var.getClass();
        if (aVar == d.a.i(bVar)) {
            ud1Var.c(zd1Var);
            return;
        }
        if (aVar == d.a.ON_DESTROY) {
            ud1Var.j(zd1Var);
        } else if (aVar == d.a.e(bVar)) {
            ud1Var.b.remove(zd1Var);
            ud1Var.a.run();
        }
    }

    public static /* synthetic */ void b(ud1 ud1Var, zd1 zd1Var, e91 e91Var, d.a aVar) {
        ud1Var.getClass();
        if (aVar == d.a.ON_DESTROY) {
            ud1Var.j(zd1Var);
        }
    }

    public void c(zd1 zd1Var) {
        this.b.add(zd1Var);
        this.a.run();
    }

    public void d(final zd1 zd1Var, e91 e91Var) {
        c(zd1Var);
        d lifecycle = e91Var.getLifecycle();
        a aVar = (a) this.c.remove(zd1Var);
        if (aVar != null) {
            aVar.a();
        }
        this.c.put(zd1Var, new a(lifecycle, new f() { // from class: td1
            @Override // androidx.lifecycle.f
            public final void onStateChanged(e91 e91Var2, d.a aVar2) {
                ud1.b(this.a, zd1Var, e91Var2, aVar2);
            }
        }));
    }

    public void e(final zd1 zd1Var, e91 e91Var, final d.b bVar) {
        d lifecycle = e91Var.getLifecycle();
        a aVar = (a) this.c.remove(zd1Var);
        if (aVar != null) {
            aVar.a();
        }
        this.c.put(zd1Var, new a(lifecycle, new f() { // from class: sd1
            @Override // androidx.lifecycle.f
            public final void onStateChanged(e91 e91Var2, d.a aVar2) {
                ud1.a(this.a, bVar, zd1Var, e91Var2, aVar2);
            }
        }));
    }

    public void f(Menu menu, MenuInflater menuInflater) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((zd1) it.next()).c(menu, menuInflater);
        }
    }

    public void g(Menu menu) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((zd1) it.next()).b(menu);
        }
    }

    public boolean h(MenuItem menuItem) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            if (((zd1) it.next()).a(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void i(Menu menu) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((zd1) it.next()).d(menu);
        }
    }

    public void j(zd1 zd1Var) {
        this.b.remove(zd1Var);
        a aVar = (a) this.c.remove(zd1Var);
        if (aVar != null) {
            aVar.a();
        }
        this.a.run();
    }
}
