package defpackage;

import defpackage.a20;
import defpackage.h20;
import defpackage.t10;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class h20 extends h implements t10 {
    public static final a b = new a(null);

    public h20() {
        super(t10.Qo);
    }

    public static /* synthetic */ h20 p(h20 h20Var, int i, String str, int i2, Object obj) {
        if (obj != null) {
            nk.a("Super calls with default arguments not supported in this target, function: limitedParallelism");
            return null;
        }
        if ((i2 & 2) != 0) {
            str = null;
        }
        return h20Var.o(i, str);
    }

    @Override // defpackage.t10
    public final r10 M(r10 r10Var) {
        return new u60(this, r10Var);
    }

    @Override // defpackage.t10
    public final void c0(r10 r10Var) {
        r10Var.getClass();
        ((u60) r10Var).u();
    }

    @Override // defpackage.h, a20.b, defpackage.a20
    public a20.b get(a20.c cVar) {
        return t10.a.a(this, cVar);
    }

    public abstract void j(a20 a20Var, Runnable runnable);

    public void m(a20 a20Var, Runnable runnable) {
        v60.c(this, a20Var, runnable);
    }

    @Override // defpackage.h, defpackage.a20
    public a20 minusKey(a20.c cVar) {
        return t10.a.b(this, cVar);
    }

    public boolean n(a20 a20Var) {
        return true;
    }

    public h20 o(int i, String str) {
        k91.a(i);
        return new j91(this, i, str);
    }

    public String toString() {
        return u40.a(this) + '@' + u40.b(this);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends i {
        public a() {
            super(t10.Qo, new nm0() { // from class: g20
                @Override // defpackage.nm0
                public final Object invoke(Object obj) {
                    return h20.a.c((a20.b) obj);
                }
            });
        }

        public static h20 c(a20.b bVar) {
            if (bVar instanceof h20) {
                return (h20) bVar;
            }
            return null;
        }

        public /* synthetic */ a(d50 d50Var) {
            this();
        }
    }
}
