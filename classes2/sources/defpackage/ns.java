package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ns extends v72 {
    public final un e;
    public final /* synthetic */ AtomicReferenceArray f;

    public ns(long j, ns nsVar, un unVar, int i) {
        super(j, nsVar, i);
        this.e = unVar;
        this.f = new AtomicReferenceArray(vn.b * 2);
    }

    public final Object A(int i) {
        return z().get(i * 2);
    }

    public final Object B(int i) {
        return z().get((i * 2) + 1);
    }

    public final void C(int i, boolean z) {
        if (z) {
            y().p1((this.c * vn.b) + i);
        }
        t();
    }

    public final Object D(int i) {
        Object objA = A(i);
        w(i);
        return objA;
    }

    public final void E(int i, Object obj) {
        z().set(i * 2, obj);
    }

    public final void F(int i, Object obj) {
        z().set((i * 2) + 1, obj);
    }

    public final void G(int i, Object obj) {
        E(i, obj);
    }

    @Override // defpackage.v72
    public int r() {
        return vn.b;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x004d, code lost:
    
        w(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0050, code lost:
    
        if (r0 == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0052, code lost:
    
        r3 = y().b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0058, code lost:
    
        if (r3 == null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x005a, code lost:
    
        defpackage.vm1.a(r3, r5, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x005d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:?, code lost:
    
        return;
     */
    @Override // defpackage.v72
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void s(int i, Throwable th, a20 a20Var) {
        nm0 nm0Var;
        int i2 = vn.b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        Object objA = A(i);
        while (true) {
            Object objB = B(i);
            if ((objB instanceof p43) || (objB instanceof q43)) {
                if (v(i, objB, z ? vn.j : vn.k)) {
                    w(i);
                    C(i, !z);
                    if (!z || (nm0Var = y().b) == null) {
                        return;
                    }
                    vm1.a(nm0Var, objA, a20Var);
                    return;
                }
            } else {
                if (objB == vn.j || objB == vn.k) {
                    break;
                }
                if (objB != vn.g && objB != vn.f) {
                    if (objB == vn.i || objB == vn.d || objB == vn.z()) {
                        return;
                    }
                    n21.a("unexpected state: ", objB);
                    return;
                }
            }
        }
    }

    public final boolean v(int i, Object obj, Object obj2) {
        return ms.a(z(), (i * 2) + 1, obj, obj2);
    }

    public final void w(int i) {
        E(i, null);
    }

    public final Object x(int i, Object obj) {
        return z().getAndSet((i * 2) + 1, obj);
    }

    public final un y() {
        un unVar = this.e;
        unVar.getClass();
        return unVar;
    }

    public final /* synthetic */ AtomicReferenceArray z() {
        return this.f;
    }
}
