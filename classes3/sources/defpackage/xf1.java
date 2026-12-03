package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class xf1 extends fn1 {
    public boolean U;
    public ut1 V;

    public xf1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, boolean z, ut1 ut1Var) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(xz1.i3));
        this.U = z;
        this.V = ut1Var;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        if (this.U && ((j60) this).b.T.b != null) {
            arrayList.add(new v12(this, this.V));
        }
        arrayList.add(new tf1(this, 100, this.V));
        arrayList.add(new tf1(this, 400, this.V));
        arrayList.add(new tf1(this, 200, this.V));
        arrayList.add(new tf1(this, 300, this.V));
        arrayList.add(new tf1(this, 500, this.V));
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
