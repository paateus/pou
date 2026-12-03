package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class kz2 implements y61 {
    public static final kz2 a = new kz2();
    public static final y82 b = xy0.a("kotlin.UInt", co.z(mz0.a));

    public int a(w40 w40Var) {
        w40Var.getClass();
        return gz2.c(w40Var.q(getDescriptor()).m());
    }

    public void b(yb0 yb0Var, int i) {
        yb0Var.getClass();
        yb0Var.m(getDescriptor()).w(i);
    }

    @Override // defpackage.b60
    public /* bridge */ /* synthetic */ Object deserialize(w40 w40Var) {
        return gz2.a(a(w40Var));
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public y82 getDescriptor() {
        return b;
    }

    @Override // defpackage.l92
    public /* bridge */ /* synthetic */ void serialize(yb0 yb0Var, Object obj) {
        b(yb0Var, ((gz2) obj).i());
    }
}
