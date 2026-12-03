package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class x72 {
    public static final x72 a = new x72();
    public static final int b = 65536;
    public static final u72 c = new u72(new byte[0], 0, 0, false, false);
    public static final int d;
    public static final AtomicReference[] e;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        d = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i = 0; i < iHighestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference();
        }
        e = atomicReferenceArr;
    }

    public static final void b(u72 u72Var) {
        u72Var.getClass();
        if (u72Var.f != null || u72Var.g != null) {
            kn.a("Failed requirement.");
            return;
        }
        if (u72Var.d) {
            return;
        }
        AtomicReference atomicReferenceA = a.a();
        u72 u72Var2 = (u72) atomicReferenceA.get();
        if (u72Var2 == c) {
            return;
        }
        int i = u72Var2 != null ? u72Var2.c : 0;
        if (i >= b) {
            return;
        }
        u72Var.f = u72Var2;
        u72Var.b = 0;
        u72Var.c = i + 8192;
        if (a94.a(atomicReferenceA, u72Var2, u72Var)) {
            return;
        }
        u72Var.f = null;
    }

    public static final u72 c() {
        AtomicReference atomicReferenceA = a.a();
        u72 u72Var = c;
        u72 u72Var2 = (u72) atomicReferenceA.getAndSet(u72Var);
        if (u72Var2 == u72Var) {
            return new u72();
        }
        if (u72Var2 == null) {
            atomicReferenceA.set(null);
            return new u72();
        }
        atomicReferenceA.set(u72Var2.f);
        u72Var2.f = null;
        u72Var2.c = 0;
        return u72Var2;
    }

    public final AtomicReference a() {
        return e[(int) (Thread.currentThread().getId() & (d - 1))];
    }
}
