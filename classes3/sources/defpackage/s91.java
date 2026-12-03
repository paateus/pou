package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class s91 extends fn1 {
    public int U;
    public ut1 V;

    public s91(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, int i, ut1 ut1Var) {
        super(app, zp2Var, g33Var, j60Var, true, app.b2(r91.k(i)));
        this.U = i;
        this.V = ut1Var;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayListG = ((j60) this).b.V.g(this.U);
        int size = arrayListG.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(new u91(this, (r91) arrayListG.get(i), this.V));
        }
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
