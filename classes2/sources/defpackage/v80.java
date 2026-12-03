package defpackage;

import defpackage.ex1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class v80 implements y61 {
    public static final v80 a = new v80();
    public static final y82 b = new gx1("kotlin.time.Duration", ex1.i.a);

    public long a(w40 w40Var) {
        w40Var.getClass();
        return s80.b.d(w40Var.t());
    }

    public void b(yb0 yb0Var, long j) {
        yb0Var.getClass();
        yb0Var.E(s80.S(j));
    }

    @Override // defpackage.b60
    public /* bridge */ /* synthetic */ Object deserialize(w40 w40Var) {
        return s80.k(a(w40Var));
    }

    @Override // defpackage.y61, defpackage.l92, defpackage.b60
    public y82 getDescriptor() {
        return b;
    }

    @Override // defpackage.l92
    public /* bridge */ /* synthetic */ void serialize(yb0 yb0Var, Object obj) {
        b(yb0Var, ((s80) obj).W());
    }
}
