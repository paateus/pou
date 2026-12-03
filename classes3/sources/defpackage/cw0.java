package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class cw0 extends fn1 {
    public cw0(App app, zp2 zp2Var, g33 g33Var, j60 j60Var) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(xz1.B2));
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        bw0 bw0Var = ((j60) this).e.W0;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new g42(this));
        arrayList.add(new z43(this));
        arrayList.add(new b80(this, bw0Var));
        arrayList.add(new h93(this, bw0Var));
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
