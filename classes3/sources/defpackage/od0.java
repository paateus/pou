package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class od0 extends fn1 {
    public td0 U;

    public od0(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, td0 td0Var) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(xz1.Z0));
        this.U = td0Var;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        this.U.a = new ArrayList();
        ArrayList arrayListI = this.U.e.a.i();
        int size = arrayListI.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListI.get(i);
            i++;
            j2 j2VarH = this.U.e.h((jl2) obj);
            this.U.a.add(j2VarH);
            arrayList.add(new md0(this, (ld0) j2VarH, this.U));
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
                ((md0) ((l60) obj)).f();
            }
        }
    }
}
