package ads_mobile_sdk;

import android.view.ViewTreeObserver;
import defpackage.o54;
import java.lang.ref.WeakReference;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class h61 implements o54, defpackage.wd3 {
    public final o20 a;
    public final f82 b;
    public final defpackage.kj3 c;

    public h61(o20 o20Var, f82 f82Var, defpackage.vl3 vl3Var) {
        o20Var.getClass();
        f82Var.getClass();
        vl3Var.getClass();
        this.a = o20Var;
        this.b = f82Var;
        this.c = vl3Var;
    }

    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        zn.d(this.a, (a20) null, (s20) null, new g61(r31Var, this, null), 3, (Object) null);
        ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.b.b.get();
        ViewTreeObserver.OnScrollChangedListener onScrollChangedListener = (ViewTreeObserver.OnScrollChangedListener) this.b.c.get();
        if (onScrollChangedListener == null || viewTreeObserver == null || !viewTreeObserver.isAlive()) {
            xs3.a("Failed to detach scroll changed listener.", null, 6);
        } else {
            viewTreeObserver.removeOnScrollChangedListener(onScrollChangedListener);
        }
        f82 f82Var = this.b;
        WeakReference weakReference = new WeakReference(null);
        f82Var.getClass();
        f82Var.a = weakReference;
        f82 f82Var2 = this.b;
        WeakReference weakReference2 = new WeakReference(null);
        f82Var2.getClass();
        f82Var2.b = weakReference2;
        f82 f82Var3 = this.b;
        WeakReference weakReference3 = new WeakReference(null);
        f82Var3.getClass();
        f82Var3.c = weakReference3;
        Object objA = r31Var.a(r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_HIDE_VALIDATOR_OVERLAY;
    }

    @Override // defpackage.wd3
    public final Object a(r10 r10Var) {
        Object objA;
        r31 r31Var = (r31) this.b.d.get();
        return (r31Var != null && (objA = a(r31Var, dc1.i(), r10Var)) == xz0.f()) ? objA : j03.a;
    }
}
