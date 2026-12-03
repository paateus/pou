package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class a72 extends g implements r20 {
    public final r10 d;

    public a72(a20 a20Var, r10 r10Var) {
        super(a20Var, true, true);
        this.d = r10Var;
    }

    @Override // defpackage.o21
    public void E(Object obj) {
        v60.b(wz0.c(this.d), ix.a(obj, this.d));
    }

    @Override // defpackage.g
    public void T0(Object obj) {
        r10 r10Var = this.d;
        r10Var.resumeWith(ix.a(obj, r10Var));
    }

    @Override // defpackage.r20
    public final r20 getCallerFrame() {
        r10 r10Var = this.d;
        if (r10Var instanceof r20) {
            return (r20) r10Var;
        }
        return null;
    }

    @Override // defpackage.o21
    public final boolean q0() {
        return true;
    }

    public void X0() {
    }
}
