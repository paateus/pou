package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ro0 extends fn1 {
    public do0 U;

    public ro0(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, do0 do0Var) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(xz1.B5));
        this.U = do0Var;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        to0 to0VarW = this.U.w();
        ArrayList arrayListI = to0VarW.a.i();
        int size = arrayListI.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListI.get(i);
            i++;
            po0 po0Var = (po0) to0VarW.h((jl2) obj);
            arrayList.add(new qo0(this, po0Var, to0VarW.d == po0Var));
        }
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
