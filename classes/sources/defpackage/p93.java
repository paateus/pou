package defpackage;

import android.content.Context;
import defpackage.kz;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class p93 implements kz.a {
    public static final String d = wa1.f("WorkConstraintsTracker");
    public final o93 a;
    public final kz[] b;
    public final Object c;

    public p93(Context context, ou2 ou2Var, o93 o93Var) {
        Context applicationContext = context.getApplicationContext();
        this.a = o93Var;
        this.b = new kz[]{new xk(applicationContext, ou2Var), new zk(applicationContext, ou2Var), new yq2(applicationContext, ou2Var), new yj1(applicationContext, ou2Var), new fk1(applicationContext, ou2Var), new bk1(applicationContext, ou2Var), new ak1(applicationContext, ou2Var)};
        this.c = new Object();
    }

    @Override // kz.a
    public void a(List list) {
        synchronized (this.c) {
            try {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (c(str)) {
                        wa1.c().a(d, String.format("Constraints met for %s", str), new Throwable[0]);
                        arrayList.add(str);
                    }
                }
                o93 o93Var = this.a;
                if (o93Var != null) {
                    o93Var.f(arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // kz.a
    public void b(List list) {
        synchronized (this.c) {
            try {
                o93 o93Var = this.a;
                if (o93Var != null) {
                    o93Var.b(list);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean c(String str) {
        synchronized (this.c) {
            try {
                for (kz kzVar : this.b) {
                    if (kzVar.d(str)) {
                        wa1.c().a(d, String.format("Work %s constrained by %s", str, kzVar.getClass().getSimpleName()), new Throwable[0]);
                        return false;
                    }
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(Iterable iterable) {
        synchronized (this.c) {
            try {
                for (kz kzVar : this.b) {
                    kzVar.g(null);
                }
                for (kz kzVar2 : this.b) {
                    kzVar2.e(iterable);
                }
                for (kz kzVar3 : this.b) {
                    kzVar3.g(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e() {
        synchronized (this.c) {
            try {
                for (kz kzVar : this.b) {
                    kzVar.f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
