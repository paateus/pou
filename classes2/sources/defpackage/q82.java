package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class q82 extends r82 implements Iterator, r10, p61 {
    public int a;
    public Object b;
    public Iterator c;
    public r10 d;

    @Override // defpackage.r82
    public Object a(Object obj, r10 r10Var) {
        this.b = obj;
        this.a = 3;
        this.d = r10Var;
        Object objF = xz0.f();
        if (objF == xz0.f()) {
            t40.c(r10Var);
        }
        return objF == xz0.f() ? objF : j03.a;
    }

    public final Throwable d() {
        int i = this.a;
        if (i == 4) {
            return new NoSuchElementException();
        }
        if (i == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.a);
    }

    public final Object e() {
        if (hasNext()) {
            return next();
        }
        nl3.a();
        return null;
    }

    public final void f(r10 r10Var) {
        this.d = r10Var;
    }

    @Override // defpackage.r10
    public a20 getContext() {
        return sb0.a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() throws Throwable {
        while (true) {
            int i = this.a;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        return true;
                    }
                    if (i == 4) {
                        return false;
                    }
                    throw d();
                }
                Iterator it = this.c;
                it.getClass();
                if (it.hasNext()) {
                    this.a = 2;
                    return true;
                }
                this.c = null;
            }
            this.a = 5;
            r10 r10Var = this.d;
            r10Var.getClass();
            this.d = null;
            r10Var.resumeWith(l32.b(j03.a));
        }
    }

    @Override // java.util.Iterator
    public Object next() throws Throwable {
        int i = this.a;
        if (i == 0 || i == 1) {
            return e();
        }
        if (i == 2) {
            this.a = 1;
            Iterator it = this.c;
            it.getClass();
            return it.next();
        }
        if (i != 3) {
            throw d();
        }
        this.a = 0;
        Object obj = this.b;
        this.b = null;
        return obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // defpackage.r10
    public void resumeWith(Object obj) throws Throwable {
        n32.b(obj);
        this.a = 4;
    }
}
