package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class f03 extends a72 {
    public final ThreadLocal e;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public f03(a20 a20Var, r10 r10Var) {
        h03 h03Var = h03.a;
        super(a20Var.get(h03Var) == null ? a20Var.plus(h03Var) : a20Var, r10Var);
        this.e = new ThreadLocal();
        if (r10Var.getContext().get(t10.Qo) instanceof h20) {
            return;
        }
        Object objF = lv2.f(a20Var, null);
        lv2.d(a20Var, objF);
        a1(a20Var, objF);
    }

    @Override // defpackage.a72, defpackage.g
    public void T0(Object obj) {
        Z0();
        Object objA = ix.a(obj, this.d);
        r10 r10Var = this.d;
        a20 context = r10Var.getContext();
        Object objF = lv2.f(context, null);
        f03 f03VarJ = objF != lv2.a ? e20.j(r10Var, context, objF) : null;
        try {
            this.d.resumeWith(objA);
            j03 j03Var = j03.a;
            if (f03VarJ == null || f03VarJ.Y0()) {
                lv2.d(context, objF);
            }
        } catch (Throwable th) {
            if (f03VarJ == null || f03VarJ.Y0()) {
                lv2.d(context, objF);
            }
            throw th;
        }
    }

    @Override // defpackage.a72
    public void X0() {
        Z0();
    }

    public final boolean Y0() {
        boolean z = this.threadLocalIsSet && this.e.get() == null;
        this.e.remove();
        return !z;
    }

    public final void Z0() {
        if (this.threadLocalIsSet) {
            lo1 lo1Var = (lo1) this.e.get();
            if (lo1Var != null) {
                lv2.d((a20) lo1Var.a(), lo1Var.b());
            }
            this.e.remove();
        }
    }

    public final void a1(a20 a20Var, Object obj) {
        this.threadLocalIsSet = true;
        this.e.set(xx2.a(a20Var, obj));
    }
}
