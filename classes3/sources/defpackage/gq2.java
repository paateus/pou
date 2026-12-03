package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class gq2 extends fn1 {
    public gq2(App app, zp2 zp2Var, g33 g33Var, j60 j60Var) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(xz1.V5), false);
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new gm0(this));
        arrayList.add(new su0(this));
        arrayList.add(new km0(this));
        arrayList.add(new cc0(this));
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
