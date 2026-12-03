package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ni0 extends fn1 {
    public ni0(App app, zp2 zp2Var, zn1 zn1Var, j60 j60Var) {
        super(app, zp2Var, zn1Var, j60Var, true, app.getString(xz1.t5));
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 5; i++) {
            arrayList.add(new qi0(this, i));
        }
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
