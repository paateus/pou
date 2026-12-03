package androidx.lifecycle;

import androidx.lifecycle.d;
import defpackage.d62;
import defpackage.d91;
import defpackage.e91;
import defpackage.g91;
import defpackage.i42;
import defpackage.wi;
import defpackage.xf0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class g extends d {
    public static final a j = new a(null);
    public final boolean b;
    public xf0 c;
    public d.b d;
    public final WeakReference e;
    public int f;
    public boolean g;
    public boolean h;
    public ArrayList i;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b {
        public d.b a;
        public f b;

        public b(d91 d91Var, d.b bVar) {
            bVar.getClass();
            d91Var.getClass();
            this.b = h.f(d91Var);
            this.a = bVar;
        }

        public final void a(e91 e91Var, d.a aVar) {
            aVar.getClass();
            d.b bVarF = aVar.f();
            this.a = g.j.a(this.a, bVarF);
            f fVar = this.b;
            e91Var.getClass();
            fVar.onStateChanged(e91Var, aVar);
            this.a = bVarF;
        }

        public final d.b b() {
            return this.a;
        }
    }

    public g(e91 e91Var, boolean z) {
        this.b = z;
        this.c = new xf0();
        this.d = d.b.INITIALIZED;
        this.i = new ArrayList();
        this.e = new WeakReference(e91Var);
    }

    @Override // androidx.lifecycle.d
    public void a(d91 d91Var) {
        e91 e91Var;
        d91Var.getClass();
        g("addObserver");
        d.b bVar = this.d;
        d.b bVar2 = d.b.DESTROYED;
        if (bVar != bVar2) {
            bVar2 = d.b.INITIALIZED;
        }
        b bVar3 = new b(d91Var, bVar2);
        if (((b) this.c.h(d91Var, bVar3)) == null && (e91Var = (e91) this.e.get()) != null) {
            boolean z = this.f != 0 || this.g;
            d.b bVarF = f(d91Var);
            this.f++;
            while (bVar3.b().compareTo(bVarF) < 0 && this.c.contains(d91Var)) {
                m(bVar3.b());
                d.a aVarB = d.a.Companion.b(bVar3.b());
                if (aVarB == null) {
                    i42.a("no event up from ", bVar3.b());
                    return;
                } else {
                    bVar3.a(e91Var, aVarB);
                    l();
                    bVarF = f(d91Var);
                }
            }
            if (!z) {
                o();
            }
            this.f--;
        }
    }

    @Override // androidx.lifecycle.d
    public d.b b() {
        return this.d;
    }

    @Override // androidx.lifecycle.d
    public void d(d91 d91Var) {
        d91Var.getClass();
        g("removeObserver");
        this.c.i(d91Var);
    }

    public final void e(e91 e91Var) {
        Iterator itDescendingIterator = this.c.descendingIterator();
        itDescendingIterator.getClass();
        while (itDescendingIterator.hasNext() && !this.h) {
            Map.Entry entry = (Map.Entry) itDescendingIterator.next();
            entry.getClass();
            d91 d91Var = (d91) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.b().compareTo(this.d) > 0 && !this.h && this.c.contains(d91Var)) {
                d.a aVarA = d.a.Companion.a(bVar.b());
                if (aVarA == null) {
                    i42.a("no event down from ", bVar.b());
                    return;
                } else {
                    m(aVarA.f());
                    bVar.a(e91Var, aVarA);
                    l();
                }
            }
        }
    }

    public final d.b f(d91 d91Var) {
        b bVar;
        Map.Entry entryK = this.c.k(d91Var);
        d.b bVar2 = null;
        d.b bVarB = (entryK == null || (bVar = (b) entryK.getValue()) == null) ? null : bVar.b();
        if (!this.i.isEmpty()) {
            bVar2 = (d.b) this.i.get(r0.size() - 1);
        }
        a aVar = j;
        return aVar.a(aVar.a(this.d, bVarB), bVar2);
    }

    public final void g(String str) {
        if (!this.b || wi.g().b()) {
            return;
        }
        g91.a("Method ", str, " must be called on the main thread");
    }

    public final void h(e91 e91Var) {
        d62.d dVarE = this.c.e();
        dVarE.getClass();
        while (dVarE.hasNext() && !this.h) {
            Map.Entry entry = (Map.Entry) dVarE.next();
            d91 d91Var = (d91) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.b().compareTo(this.d) < 0 && !this.h && this.c.contains(d91Var)) {
                m(bVar.b());
                d.a aVarB = d.a.Companion.b(bVar.b());
                if (aVarB == null) {
                    i42.a("no event up from ", bVar.b());
                    return;
                } else {
                    bVar.a(e91Var, aVarB);
                    l();
                }
            }
        }
    }

    public void i(d.a aVar) {
        aVar.getClass();
        g("handleLifecycleEvent");
        k(aVar.f());
    }

    public final boolean j() {
        if (this.c.size() == 0) {
            return true;
        }
        Map.Entry entryC = this.c.c();
        entryC.getClass();
        d.b bVarB = ((b) entryC.getValue()).b();
        Map.Entry entryF = this.c.f();
        entryF.getClass();
        d.b bVarB2 = ((b) entryF.getValue()).b();
        return bVarB == bVarB2 && this.d == bVarB2;
    }

    public final void k(d.b bVar) {
        d.b bVar2 = this.d;
        if (bVar2 == bVar) {
            return;
        }
        if (bVar2 == d.b.INITIALIZED && bVar == d.b.DESTROYED) {
            StringBuilder sb = new StringBuilder("no event down from ");
            sb.append(this.d);
            Object obj = this.e.get();
            sb.append(" in component ");
            sb.append(obj);
            throw new IllegalStateException(sb.toString().toString());
        }
        this.d = bVar;
        if (this.g || this.f != 0) {
            this.h = true;
            return;
        }
        this.g = true;
        o();
        this.g = false;
        if (this.d == d.b.DESTROYED) {
            this.c = new xf0();
        }
    }

    public final void l() {
        this.i.remove(r1.size() - 1);
    }

    public final void m(d.b bVar) {
        this.i.add(bVar);
    }

    public void n(d.b bVar) {
        bVar.getClass();
        g("setCurrentState");
        k(bVar);
    }

    public final void o() {
        e91 e91Var = (e91) this.e.get();
        if (e91Var == null) {
            t72.a("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        while (!j()) {
            this.h = false;
            d.b bVar = this.d;
            Map.Entry entryC = this.c.c();
            entryC.getClass();
            if (bVar.compareTo(((b) entryC.getValue()).b()) < 0) {
                e(e91Var);
            }
            Map.Entry entryF = this.c.f();
            if (!this.h && entryF != null && this.d.compareTo(((b) entryF.getValue()).b()) > 0) {
                h(e91Var);
            }
        }
        this.h = false;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public final d.b a(d.b bVar, d.b bVar2) {
            bVar.getClass();
            return (bVar2 == null || bVar2.compareTo(bVar) >= 0) ? bVar : bVar2;
        }

        public a() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public g(e91 e91Var) {
        this(e91Var, true);
        e91Var.getClass();
    }
}
