package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class yk2 extends m2 {
    public zk2 U;

    public yk2(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, vk2 vk2Var, zk2 zk2Var) {
        super(app, zp2Var, g33Var, j60Var, zk2Var.a, vk2Var);
        this.U = zk2Var;
    }

    @Override // defpackage.m2
    public String F() {
        return ((vk2) this.F).v().F();
    }

    @Override // defpackage.m2
    public void P(boolean z) {
        zk2 zk2Var = this.U;
        wk2 wk2Var = zk2Var.c;
        vk2 vk2Var = wk2Var.d;
        j2 j2Var = this.F;
        if (vk2Var != j2Var) {
            wk2Var.d = (vk2) j2Var;
            zp2 zp2Var = ((j60) this).b;
            zp2Var.d = true;
            zp2Var.c = true;
        }
        if (!z) {
            zk2Var.b.a();
        }
        super.P(z);
    }

    @Override // defpackage.m2
    public void S() {
        this.U.b.h0((vk2) this.F);
    }

    public void i() {
        zk2 zk2Var = this.U;
        zk2Var.b.h0(zk2Var.c.d);
        super/*j60*/.i();
    }
}
