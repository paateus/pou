package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class pq2 extends m2 {
    public vq2 U;

    public pq2(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, nq2 nq2Var, vq2 vq2Var) {
        super(app, zp2Var, g33Var, j60Var, vq2Var.a, nq2Var);
        this.U = vq2Var;
    }

    @Override // defpackage.m2
    public String F() {
        return ((nq2) this.F).v().t();
    }

    @Override // defpackage.m2
    public void P(boolean z) {
        if (!R()) {
            uq2 uq2Var = this.U.c;
            nq2 nq2Var = uq2Var.d;
            j2 j2Var = this.F;
            if (nq2Var != j2Var) {
                uq2Var.d = (nq2) j2Var;
                zp2 zp2Var = ((j60) this).b;
                zp2Var.d = true;
                zp2Var.c = true;
            }
        }
        if (!z) {
            this.U.b.a();
        }
        super.P(z);
    }

    @Override // defpackage.m2
    public boolean R() {
        return ((j60) this).b.j < 1.0f;
    }

    @Override // defpackage.m2
    public void S() {
        this.U.b.j0((nq2) this.F);
    }

    public void i() {
        vq2 vq2Var = this.U;
        vq2Var.b.j0(vq2Var.c.d);
        super/*j60*/.i();
    }
}
