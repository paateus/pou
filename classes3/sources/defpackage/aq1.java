package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class aq1 extends fn1 {
    public hq1 U;

    public aq1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, hq1 hq1Var) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(xz1.h4));
        this.U = hq1Var;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        this.U.a = new ArrayList();
        cq1 cq1VarD = this.U.c.D();
        ArrayList arrayListI = cq1VarD.a.i();
        int size = arrayListI.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListI.get(i);
            i++;
            j2 j2VarH = cq1VarD.h((jl2) obj);
            this.U.a.add(j2VarH);
            arrayList.add(new yp1(this, (xp1) j2VarH, this.U));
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
                ((yp1) ((l60) obj)).f();
            }
        }
    }
}
