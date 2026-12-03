package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class pz2 implements y61 {
    public static final pz2 a = new pz2();
    public static final y82 b = xy0.a("kotlin.ULong", co.A(ab1.a));

    public long a(w40 w40Var) {
        w40Var.getClass();
        return lz2.c(w40Var.q(getDescriptor()).w());
    }

    public void b(yb0 yb0Var, long j) {
        yb0Var.getClass();
        yb0Var.m(getDescriptor()).A(j);
    }

    @Override // defpackage.b60
    public /* bridge */ /* synthetic */ Object deserialize(w40 w40Var) {
        return lz2.a(a(w40Var));
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public y82 getDescriptor() {
        return b;
    }

    @Override // defpackage.l92
    public /* bridge */ /* synthetic */ void serialize(yb0 yb0Var, Object obj) {
        b(yb0Var, ((lz2) obj).i());
    }
}
