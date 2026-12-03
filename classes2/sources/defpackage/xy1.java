package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class xy1 extends fn1 {
    public df1 U;

    public xy1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, df1 df1Var) {
        super(app, zp2Var, g33Var, j60Var, true, "Pou vs Pou", false);
        this.U = df1Var;
    }

    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new a30(this, this.U));
        arrayList.add(new q21(this, this.U));
        arrayList.add(new yy1(this));
        return arrayList;
    }
}
