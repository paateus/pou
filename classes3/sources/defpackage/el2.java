package defpackage;

import java.util.ArrayList;
import me.pou.app.App;
import org.chromium.net.NetworkException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class el2 extends fn1 {
    public ut1 U;

    public el2(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, ut1 ut1Var) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(xz1.L5));
        this.U = ut1Var;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        m42 m42Var = ((j60) this).e;
        if (m42Var instanceof m42) {
            switch (m42Var.b0()) {
                case 1:
                    arrayList.add(new lj0(this));
                    arrayList.add(new z43(this));
                    arrayList.add(new bu1(this, this.U));
                    arrayList.add(new rt1(this));
                    arrayList.add(new wk(this));
                    arrayList.add(new ul(this));
                    arrayList.add(new mk(this));
                    break;
                case 2:
                    arrayList.add(new wk(this));
                    arrayList.add(new z43(this));
                    arrayList.add(new bu1(this, this.U));
                    arrayList.add(new lj0(this));
                    arrayList.add(new rt1(this));
                    arrayList.add(new ul(this));
                    arrayList.add(new mk(this));
                    break;
                case 3:
                    arrayList.add(new rt1(this));
                    arrayList.add(new z43(this));
                    arrayList.add(new bu1(this, this.U));
                    arrayList.add(new lj0(this));
                    arrayList.add(new wk(this));
                    arrayList.add(new ul(this));
                    arrayList.add(new mk(this));
                    break;
                case 4:
                    arrayList.add(new mk(this));
                    arrayList.add(new z43(this));
                    arrayList.add(new bu1(this, this.U));
                    arrayList.add(new lj0(this));
                    arrayList.add(new rt1(this));
                    arrayList.add(new wk(this));
                    arrayList.add(new ul(this));
                    break;
                case 5:
                    arrayList.add(new ul(this));
                    arrayList.add(new z43(this));
                    arrayList.add(new bu1(this, this.U));
                    arrayList.add(new lj0(this));
                    arrayList.add(new rt1(this));
                    arrayList.add(new wk(this));
                    arrayList.add(new mk(this));
                    break;
                case NetworkException.ERROR_CONNECTION_TIMED_OUT /* 6 */:
                    arrayList.add(new z43(this));
                    arrayList.add(new bu1(this, this.U));
                    arrayList.add(new lj0(this));
                    arrayList.add(new rt1(this));
                    arrayList.add(new wk(this));
                    arrayList.add(new ul(this));
                    arrayList.add(new mk(this));
                    break;
            }
            arrayList.add(new fy0(this, false));
        } else {
            zn1 zn1Var = (zn1) m42Var;
            ep1 ep1VarG0 = zn1Var.g0();
            int iI0 = zn1Var.i0();
            if (iI0 == 1) {
                arrayList.add(new dw0(this));
                arrayList.add(new bu1(this, this.U));
                arrayList.add(new ap0(this));
                arrayList.add(new vq1(this, ep1VarG0));
                arrayList.add(new ls1(this));
                arrayList.add(new dp0(this));
            } else if (iI0 == 2) {
                arrayList.add(new vq1(this, ep1VarG0));
                arrayList.add(new bu1(this, this.U));
                arrayList.add(new dw0(this));
                arrayList.add(new ap0(this));
                arrayList.add(new dp0(this));
                arrayList.add(new ls1(this));
            } else if (iI0 == 3) {
                arrayList.add(new dp0(this));
                arrayList.add(new bu1(this, this.U));
                arrayList.add(new dw0(this));
                arrayList.add(new ap0(this));
                arrayList.add(new vq1(this, ep1VarG0));
                arrayList.add(new ls1(this));
            } else if (iI0 == 4) {
                arrayList.add(new ls1(this));
                arrayList.add(new bu1(this, this.U));
                arrayList.add(new dw0(this));
                arrayList.add(new ap0(this));
                arrayList.add(new vq1(this, ep1VarG0));
                arrayList.add(new dp0(this));
            } else if (iI0 == 5) {
                arrayList.add(new ap0(this));
                arrayList.add(new bu1(this, this.U));
                arrayList.add(new dw0(this));
                arrayList.add(new vq1(this, ep1VarG0));
                arrayList.add(new ls1(this));
                arrayList.add(new dp0(this));
            }
            arrayList.add(new v62(this));
            arrayList.add(new mr1(this));
            arrayList.add(new fy0(this, true));
        }
        if (!App.B0) {
            arrayList.add(new be1(this));
        }
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
