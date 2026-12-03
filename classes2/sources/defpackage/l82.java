package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class l82 extends v72 {
    public final /* synthetic */ AtomicReferenceArray e;

    public l82(long j, l82 l82Var, int i) {
        super(j, l82Var, i);
        this.e = new AtomicReferenceArray(k82.f);
    }

    @Override // defpackage.v72
    public int r() {
        return k82.f;
    }

    @Override // defpackage.v72
    public void s(int i, Throwable th, a20 a20Var) {
        v().set(i, k82.e);
        t();
    }

    public String toString() {
        return "SemaphoreSegment[id=" + this.c + ", hashCode=" + hashCode() + ']';
    }

    public final /* synthetic */ AtomicReferenceArray v() {
        return this.e;
    }
}
