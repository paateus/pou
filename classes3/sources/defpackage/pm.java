package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class pm extends fn1 {
    public ut1 U;

    public pm(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, ut1 ut1Var) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(xz1.E));
        this.U = ut1Var;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayListI = ((j60) this).b.N.a.i();
        int size = arrayListI.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListI.get(i);
            i++;
            j2 j2VarH = ((j60) this).b.N.h((jl2) obj);
            arrayList2.add(j2VarH);
            arrayList.add(new nm(this, arrayList2, (mm) j2VarH, this.U));
        }
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }

    public void o() {
        super/*j60*/.o();
        if (((j60) this).i) {
            ArrayList arrayList = this.F;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((nm) ((l60) obj)).f();
            }
        }
    }
}
