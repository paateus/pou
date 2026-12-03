package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class kj0 extends fn1 {
    public kj0(App app, zp2 zp2Var, g33 g33Var, j60 j60Var) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(xz1.m1));
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayListH = ((j60) this).b.F.a.h();
        int size = arrayListH.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListH.get(i);
            i++;
            arrayList.add(new cj0(this, (il2) obj));
        }
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
