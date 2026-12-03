package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class kz implements lz {
    public final List a = new ArrayList();
    public Object b;
    public mz c;
    public a d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface a {
        void a(List list);

        void b(List list);
    }

    public kz(mz mzVar) {
        this.c = mzVar;
    }

    @Override // defpackage.lz
    public void a(Object obj) {
        this.b = obj;
        h(this.d, obj);
    }

    public abstract boolean b(ka3 ka3Var);

    public abstract boolean c(Object obj);

    public boolean d(String str) {
        Object obj = this.b;
        return obj != null && c(obj) && this.a.contains(str);
    }

    public void e(Iterable iterable) {
        this.a.clear();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            ka3 ka3Var = (ka3) it.next();
            if (b(ka3Var)) {
                this.a.add(ka3Var.a);
            }
        }
        boolean zIsEmpty = this.a.isEmpty();
        mz mzVar = this.c;
        if (zIsEmpty) {
            mzVar.c(this);
        } else {
            mzVar.a(this);
        }
        h(this.d, this.b);
    }

    public void f() {
        if (this.a.isEmpty()) {
            return;
        }
        this.a.clear();
        this.c.c(this);
    }

    public void g(a aVar) {
        if (this.d != aVar) {
            this.d = aVar;
            h(aVar, this.b);
        }
    }

    public final void h(a aVar, Object obj) {
        if (this.a.isEmpty() || aVar == null) {
            return;
        }
        if (obj == null || c(obj)) {
            aVar.b(this.a);
        } else {
            aVar.a(this.a);
        }
    }
}
