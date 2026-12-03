package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class rl1 implements y61 {
    public final y61 a;
    public final y82 b;

    public rl1(y61 y61Var) {
        y61Var.getClass();
        this.a = y61Var;
        this.b = new z82(y61Var.getDescriptor());
    }

    @Override // defpackage.b60
    public Object deserialize(w40 w40Var) {
        w40Var.getClass();
        return w40Var.x() ? w40Var.r(this.a) : w40Var.p();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && vz0.a(g12.b(rl1.class), g12.b(obj.getClass())) && vz0.a(this.a, ((rl1) obj).a);
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public y82 getDescriptor() {
        return this.b;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.l92
    public void serialize(yb0 yb0Var, Object obj) {
        yb0Var.getClass();
        if (obj == null) {
            yb0Var.f();
        } else {
            yb0Var.s();
            yb0Var.p(this.a, obj);
        }
    }
}
