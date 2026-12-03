package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class ok2 extends fn1 {
    public ok2(App app, zp2 zp2Var, g33 g33Var, j60 j60Var) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(xz1.I5));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        nk2 nk2Var = this.b.t0;
        int size = nk2Var.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(new pk2(this, (ar2) nk2Var.get(i)));
        }
        arrayList.add(new st1(this));
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void i() {
        super/*j60*/.i();
        V();
    }
}
