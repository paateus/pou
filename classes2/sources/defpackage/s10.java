package defpackage;

import defpackage.a20;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class s10 extends ok {
    private final a20 _context;
    private transient r10 intercepted;

    public s10(r10 r10Var) {
        this(r10Var, r10Var != null ? r10Var.getContext() : null);
    }

    @Override // defpackage.r10
    public a20 getContext() {
        a20 a20Var = this._context;
        a20Var.getClass();
        return a20Var;
    }

    public final r10 intercepted() {
        r10 r10VarM = this.intercepted;
        if (r10VarM == null) {
            t10 t10Var = (t10) getContext().get(t10.Qo);
            if (t10Var == null || (r10VarM = t10Var.M(this)) == null) {
                r10VarM = this;
            }
            this.intercepted = r10VarM;
        }
        return r10VarM;
    }

    @Override // defpackage.ok
    public void releaseIntercepted() {
        r10 r10Var = this.intercepted;
        if (r10Var != null && r10Var != this) {
            a20.b bVar = getContext().get(t10.Qo);
            bVar.getClass();
            ((t10) bVar).c0(r10Var);
        }
        this.intercepted = fx.a;
    }

    public s10(r10 r10Var, a20 a20Var) {
        super(r10Var);
        this._context = a20Var;
    }
}
