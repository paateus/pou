package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ik extends m2 {
    public ik(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, gk gkVar, ArrayList arrayList) {
        super(app, zp2Var, g33Var, j60Var, arrayList, gkVar);
        ((j60) this).h = false;
    }

    @Override // defpackage.m2
    public String F() {
        return ((gk) this.F).v().q();
    }

    @Override // defpackage.m2
    public void P(boolean z) {
        zp2 zp2Var = ((j60) this).b;
        kk kkVar = zp2Var.J;
        gk gkVar = kkVar.d;
        j2 j2Var = this.F;
        if (gkVar != ((gk) j2Var)) {
            kkVar.d = (gk) j2Var;
            zp2Var.c = true;
        }
        if (!z) {
            m42 m42Var = ((j60) this).e;
            if (m42Var instanceof m42) {
                m42Var.x0.a();
            } else {
                ((zn1) m42Var).G0.a();
            }
        }
        super.P(z);
    }

    @Override // defpackage.m2
    public void S() {
        m42 m42Var = ((j60) this).e;
        if (m42Var instanceof m42) {
            m42Var.j0((gk) this.F);
        } else {
            ((zn1) m42Var).w0((gk) this.F);
        }
    }

    public void i() {
        m42 m42Var = ((j60) this).e;
        if (m42Var instanceof m42) {
            m42Var.j0(((j60) this).b.J.d);
        } else {
            ((zn1) m42Var).w0(((j60) this).b.J.d);
        }
        super/*j60*/.i();
    }
}
