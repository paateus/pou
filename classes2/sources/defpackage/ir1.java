package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class ir1 extends fn1 {
    public ir1(App app, zp2 zp2Var, zn1 zn1Var, j60 j60Var) {
        super(app, zp2Var, zn1Var, j60Var, true, app.getString(xz1.k4));
    }

    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new gr1(this, 1));
        arrayList.add(new gr1(this, 9));
        if (!App.D0) {
            arrayList.add(new gr1(this, 2));
            arrayList.add(new gr1(this, 3));
            arrayList.add(new gr1(this, 4));
        }
        arrayList.add(new gr1(this, 5));
        arrayList.add(new gr1(this, 7));
        arrayList.add(new gr1(this, 8));
        if (!App.B0) {
            arrayList.add(new gr1(this, 6));
        }
        return arrayList;
    }
}
