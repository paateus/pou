package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class ck0 extends tv2 {
    public ck0(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, io0 io0Var) {
        super(app, zp2Var, g33Var, j60Var, "Four Pous", 6, 7, 4, 30, io0Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.tv2
    public void c0(uv2 uv2Var) {
        uv2 uv2Var2;
        if (this.d0) {
            return;
        }
        d0();
        int i = this.X - 1;
        while (true) {
            if (i < 0) {
                uv2Var2 = null;
                break;
            }
            uv2Var2 = this.m0[(this.Y * i) + uv2Var.k];
            if (uv2Var2.l == 0) {
                break;
            } else {
                i--;
            }
        }
        if (uv2Var2 == null) {
            this.g0 = false;
            this.l0.p(Boolean.FALSE);
            return;
        }
        uv2Var2.f();
        int i2 = this.U.d;
        uv2Var2.h(i2, this.W[i2], this.j0);
        boolean zB0 = b0();
        this.f0 = zB0;
        if (zB0) {
            this.a.m.d(ap2.y);
        }
        this.g0 = true;
        this.l0.p(Boolean.TRUE);
    }
}
