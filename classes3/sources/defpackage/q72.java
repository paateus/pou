package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class q72 extends fn1 {
    public a23 U;
    public boolean V;

    public q72(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, a23 a23Var, boolean z) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(xz1.n5), false);
        this.U = a23Var;
        this.V = z;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new mo(this, this.U));
        arrayList.add(new lo(this, this.U));
        arrayList.add(new f02(this, this.U));
        if (this.V) {
            arrayList.add(new ww2(this));
        }
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
