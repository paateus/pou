package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class x91 extends fn1 {
    public boolean U;
    public ut1 V;

    public x91(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, boolean z, ut1 ut1Var) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(xz1.S2));
        this.U = z;
        this.V = ut1Var;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        if (this.U && ((j60) this).b.V.b != null) {
            arrayList.add(new t12(this, this.V));
        }
        arrayList.add(new t91(this, 100, this.V));
        arrayList.add(new t91(this, 200, this.V));
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
