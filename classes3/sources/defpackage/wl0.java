package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class wl0 extends fn1 {
    public y13 U;
    public a23 V;
    public boolean W;

    public wl0(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, y13 y13Var, boolean z, a23 a23Var) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(a23Var == null ? xz1.r1 : xz1.u5), false);
        this.U = y13Var;
        this.V = a23Var;
        this.W = z;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        boolean z = this.U.f;
        if (z || this.V != null) {
            a23 a23Var = this.V;
            arrayList.add(new r72(this, a23Var, z && a23Var == null));
        }
        arrayList.add(new ag0(this, this.U, this.V));
        arrayList.add(new h91(this, this.U, this.V));
        arrayList.add(new k43(this, this.U, this.V));
        if (this.W) {
            arrayList.add(new sq0(this, this.U, this.V));
        }
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
