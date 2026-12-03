package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class df0 extends fn1 {
    public boolean U;
    public if0 V;

    public df0(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, boolean z, if0 if0Var) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(xz1.c1));
        this.U = z;
        this.V = if0Var;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        if (this.U) {
            if0 if0Var = this.V;
            if (if0Var.e.d != null) {
                arrayList.add(new p12(this, if0Var));
            }
        }
        ArrayList arrayListH = this.V.e.a.h();
        int size = arrayListH.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListH.get(i);
            i++;
            arrayList.add(new ye0(this, (we0) ((il2) obj), this.V));
        }
        return arrayList;
    }

    public boolean a(boolean z) {
        return true;
    }
}
