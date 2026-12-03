package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class lh1 extends fn1 {
    public ut1 U;

    public lh1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, ut1 ut1Var) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(xz1.c1));
        this.U = ut1Var;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        if (((j60) this).b.P.d != null) {
            arrayList.add(new z12(this, this.U));
        }
        ArrayList arrayListL = ((j60) this).b.P.l();
        int size = arrayListL.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListL.get(i);
            i++;
            arrayList.add(new jh1(this, (af0) ((j2) obj), this.U));
        }
        if (((j60) this).e instanceof m42) {
            arrayList.add(new ff0(this, this.U));
        }
        return arrayList;
    }
}
