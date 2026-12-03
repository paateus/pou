package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class f42 extends fn1 {
    public f42(App app, zp2 zp2Var, zn1 zn1Var, j60 j60Var) {
        super(app, zp2Var, zn1Var, j60Var, true, app.getString(xz1.A5));
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new d42(this, 1000));
        arrayList.add(new d42(this, 2000));
        arrayList.add(new d42(this, 3000));
        arrayList.add(new d42(this, 4000));
        arrayList.add(new d42(this, 5000));
        arrayList.add(new d42(this, 6000));
        arrayList.add(new d42(this, 7000));
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
