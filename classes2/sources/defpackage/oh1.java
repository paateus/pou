package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class oh1 extends fn1 {
    public ut1 U;

    public oh1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, ut1 ut1Var) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(xz1.d1));
        this.U = ut1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        if (this.b.Q.d != null) {
            arrayList.add(new a22(this, this.U));
        }
        ArrayList arrayListL = this.b.Q.l();
        int size = arrayListL.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListL.get(i);
            i++;
            arrayList.add(new mh1(this, (j2) obj, this.U));
        }
        if (this.e instanceof m42) {
            arrayList.add(new rf0(this, this.U));
        }
        return arrayList;
    }
}
