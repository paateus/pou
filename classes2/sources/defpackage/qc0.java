package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class qc0 extends h20 {
    public long c;
    public boolean d;
    public aj e;

    public static /* synthetic */ void O(qc0 qc0Var, boolean z, int i, Object obj) {
        if (obj != null) {
            nk.a("Super calls with default arguments not supported in this target, function: decrementUseCount");
            return;
        }
        if ((i & 1) != 0) {
            z = false;
        }
        qc0Var.u(z);
    }

    public static /* synthetic */ void y0(qc0 qc0Var, boolean z, int i, Object obj) {
        if (obj != null) {
            nk.a("Super calls with default arguments not supported in this target, function: incrementUseCount");
            return;
        }
        if ((i & 1) != 0) {
            z = false;
        }
        qc0Var.w0(z);
    }

    public final boolean B0() {
        aj ajVar = this.e;
        if (ajVar != null) {
            return ajVar.isEmpty();
        }
        return true;
    }

    public abstract long C0();

    public final boolean F0() {
        x60 x60Var;
        aj ajVar = this.e;
        if (ajVar == null || (x60Var = (x60) ajVar.v()) == null) {
            return false;
        }
        x60Var.run();
        return true;
    }

    public boolean I0() {
        return false;
    }

    public final long j0(boolean z) {
        return z ? 4294967296L : 1L;
    }

    @Override // defpackage.h20
    public final h20 o(int i, String str) {
        k91.a(i);
        return k91.b(this, str);
    }

    public final void p0(x60 x60Var) {
        aj ajVar = this.e;
        if (ajVar == null) {
            ajVar = new aj();
            this.e = ajVar;
        }
        ajVar.addLast(x60Var);
    }

    public long q0() {
        aj ajVar = this.e;
        return (ajVar == null || ajVar.isEmpty()) ? Long.MAX_VALUE : 0L;
    }

    public abstract void shutdown();

    public final void u(boolean z) {
        long jJ0 = this.c - j0(z);
        this.c = jJ0;
        if (jJ0 <= 0 && this.d) {
            shutdown();
        }
    }

    public final void w0(boolean z) {
        this.c += j0(z);
        if (z) {
            return;
        }
        this.d = true;
    }

    public final boolean z0() {
        return this.c >= j0(true);
    }
}
