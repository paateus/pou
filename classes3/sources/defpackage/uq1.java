package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class uq1 extends fn1 {
    public fq1 U;
    public ep1 V;

    public uq1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, ep1 ep1Var) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(xz1.e4));
        this.U = zp2Var.m0.d;
        this.V = ep1Var;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        zn1 zn1Var = ((j60) this).e;
        ut1 ut1Var = zn1Var instanceof zn1 ? zn1Var.G0 : null;
        hq1 hq1Var = new hq1(this.U, false, this.V, ut1Var);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new lq1(this, this.V));
        arrayList.add(new mp1(this, hq1Var));
        arrayList.add(new dq1(this, hq1Var));
        arrayList.add(new pd0(this, new td0(this.U.x(), this.V.v, false, ut1Var)));
        arrayList.add(new ue0(this, new se0(this.U.z(), this.V.v, false, ut1Var)));
        arrayList.add(new ef0(this, new if0(this.U.A(), this.V.v, false, ut1Var)));
        arrayList.add(new qf0(this, new uf0(this.U.B(), this.V.v, false, ut1Var)));
        arrayList.add(new fe0(this, new de0(this.U.y(), this.V.v, false, ut1Var)));
        arrayList.add(new mc1(this, new qc1(this.U.E(), this.V.v, false, ut1Var)));
        arrayList.add(new tq1(this, hq1Var));
        arrayList.add(new vp1(this, hq1Var));
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
