package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class nq extends br {
    public nq(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, h2 h2Var) {
        super(app, zp2Var, g33Var, j60Var, h2Var);
    }

    @Override // defpackage.br
    public int N() {
        return this.E.k.d();
    }

    @Override // defpackage.br
    public int O() {
        return this.F.y();
    }

    @Override // defpackage.br
    public int P() {
        return this.F.v(this.E.h.d() + 1);
    }

    @Override // defpackage.br
    public int Q() {
        return this.E.h.d();
    }

    @Override // defpackage.br
    public String R() {
        return ((j60) this).a.getString(xz1.P);
    }

    @Override // defpackage.br
    public String S() {
        return ((j60) this).a.getString(xz1.O);
    }

    @Override // defpackage.br
    public void T(int i) {
        if (i <= this.F.y()) {
            if (i > this.E.h.d()) {
                this.E.h.e();
            }
            this.E.k.g(i);
        }
    }
}
