package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class hh0 extends fn1 {
    public int U;

    public hh0(App app, zp2 zp2Var, zn1 zn1Var, j60 j60Var, int i) {
        super(app, zp2Var, zn1Var, j60Var, true, app.b2(gh0.l(i)));
        this.U = i;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayListG = ((j60) this).b.k0.g(this.U);
        int size = arrayListG.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListG.get(i);
            i++;
            arrayList.add(new ih0(this, (gh0) ((gl2) obj)));
        }
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
