package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class dx1 extends pv {
    public final y82 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dx1(y61 y61Var) {
        super(y61Var, null);
        y61Var.getClass();
        this.b = new cx1(y61Var.getDescriptor());
    }

    @Override // defpackage.f
    public final Iterator d(Object obj) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    @Override // defpackage.f, defpackage.b60
    public final Object deserialize(w40 w40Var) {
        w40Var.getClass();
        return f(w40Var, null);
    }

    @Override // defpackage.pv, defpackage.y61, defpackage.l92, defpackage.b60
    public final y82 getDescriptor() {
        return this.b;
    }

    @Override // defpackage.f
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public final bx1 a() {
        return (bx1) k(r());
    }

    @Override // defpackage.f
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public final int b(bx1 bx1Var) {
        bx1Var.getClass();
        return bx1Var.d();
    }

    @Override // defpackage.f
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public final void c(bx1 bx1Var, int i) {
        bx1Var.getClass();
        bx1Var.b(i);
    }

    public abstract Object r();

    @Override // defpackage.pv
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public final void n(bx1 bx1Var, int i, Object obj) {
        bx1Var.getClass();
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    @Override // defpackage.pv, defpackage.l92
    public final void serialize(yb0 yb0Var, Object obj) {
        yb0Var.getClass();
        int iE = e(obj);
        y82 y82Var = this.b;
        yx yxVarG = yb0Var.G(y82Var, iE);
        u(yxVarG, obj, iE);
        yxVarG.b(y82Var);
    }

    @Override // defpackage.f
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public final Object l(bx1 bx1Var) {
        bx1Var.getClass();
        return bx1Var.a();
    }

    public abstract void u(yx yxVar, Object obj, int i);
}
