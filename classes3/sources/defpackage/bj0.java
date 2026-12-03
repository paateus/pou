package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class bj0 extends fn1 {
    public aj0 U;

    public bj0(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, aj0 aj0Var) {
        super(app, zp2Var, g33Var, j60Var, true, aj0Var.f());
        this.U = aj0Var;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayListB = this.U.b();
        int size = arrayListB.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListB.get(i);
            i++;
            arrayList.add(new jj0(this, ((j60) this).b.F.h((jl2) obj)));
        }
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
