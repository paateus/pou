package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class kr extends fn1 {
    public h2 U;
    public fq V;

    public kr(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, h2 h2Var, fq fqVar) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(xz1.s5));
        this.U = h2Var;
        this.V = fqVar;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        ez2 ez2Var = new ez2(cr.t());
        ArrayList arrayListH = this.U.x().a.h();
        int size = arrayListH.size();
        for (int i = 0; i < size; i++) {
            arrayList.add(new fr(this, ez2Var, (dr) ((il2) arrayListH.get(i)), this.U, this.V));
        }
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
