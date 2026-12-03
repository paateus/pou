package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class te0 extends fn1 {
    public boolean U;
    public se0 V;

    public te0(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, boolean z, se0 se0Var) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(xz1.b1));
        this.U = z;
        this.V = se0Var;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        if (this.U) {
            se0 se0Var = this.V;
            if (se0Var.e.d != null) {
                arrayList.add(new o12(this, se0Var));
            }
        }
        ArrayList arrayListH = this.V.e.a.h();
        int size = arrayListH.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListH.get(i);
            i++;
            arrayList.add(new le0(this, (je0) ((il2) obj), this.V));
        }
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
