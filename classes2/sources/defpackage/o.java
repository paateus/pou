package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class o implements Iterator, p61 {
    public int a;
    public Object b;

    public abstract void b();

    public final void d() {
        this.a = 2;
    }

    public final void e(Object obj) {
        this.b = obj;
        this.a = 1;
    }

    public final boolean f() {
        this.a = 3;
        b();
        return this.a == 1;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        int i = this.a;
        if (i == 0) {
            return f();
        }
        if (i == 1) {
            return true;
        }
        if (i == 2) {
            return false;
        }
        kn.a("hasNext called when the iterator is in the FAILED state.");
        return false;
    }

    @Override // java.util.Iterator
    public Object next() {
        int i = this.a;
        if (i == 1) {
            this.a = 0;
            return this.b;
        }
        if (i == 2 || !f()) {
            nl3.a();
            return null;
        }
        this.a = 0;
        return this.b;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
