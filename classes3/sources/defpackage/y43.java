package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class y43 extends fn1 {
    public y43(App app, zp2 zp2Var, g33 g33Var, j60 j60Var) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(xz1.w6));
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        int[] iArr = ((j60) this).e instanceof m42 ? new int[]{0, 100, 200, 300, 400, 700, 900, 920, 830, 800, 500} : new int[]{0, 620, 600, 640};
        ArrayList arrayList = new ArrayList();
        for (int i : iArr) {
            arrayList.add(new u43(this, i));
        }
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
