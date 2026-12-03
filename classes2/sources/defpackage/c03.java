package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class c03 extends h20 {
    public static final c03 c = new c03();

    @Override // defpackage.h20
    public void j(a20 a20Var, Runnable runnable) {
        tb3 tb3Var = (tb3) a20Var.get(tb3.c);
        if (tb3Var != null) {
            tb3Var.b = true;
        } else {
            nk.a("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
    }

    @Override // defpackage.h20
    public boolean n(a20 a20Var) {
        return false;
    }

    @Override // defpackage.h20
    public h20 o(int i, String str) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // defpackage.h20
    public String toString() {
        return "Dispatchers.Unconfined";
    }
}
