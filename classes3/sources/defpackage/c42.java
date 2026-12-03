package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class c42 extends fn1 {
    public int U;

    public c42(App app, zp2 zp2Var, zn1 zn1Var, j60 j60Var, int i) {
        super(app, zp2Var, zn1Var, j60Var, true, app.getString(xz1.Z4));
        this.U = i;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new z32(this, 0, this.U));
        arrayList.add(new z32(this, 100, this.U));
        arrayList.add(new z32(this, 200, this.U));
        arrayList.add(new z32(this, 300, this.U));
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
