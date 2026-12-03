package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class pf0 extends fn1 {
    public uf0 U;
    public boolean V;

    public pf0(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, uf0 uf0Var, boolean z) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(xz1.d1));
        this.U = uf0Var;
        this.V = z;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        if (this.V) {
            uf0 uf0Var = this.U;
            if (uf0Var.e.d != null) {
                arrayList.add(new q12(this, uf0Var));
            }
        }
        this.U.a = new ArrayList();
        ArrayList arrayListI = this.U.e.a.i();
        int size = arrayListI.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListI.get(i);
            i++;
            j2 j2VarH = this.U.e.h((jl2) obj);
            this.U.a.add(j2VarH);
            arrayList.add(new nf0(this, (mf0) j2VarH, this.U));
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
                l60 l60Var = (l60) obj;
                if (l60Var instanceof nf0) {
                    ((nf0) l60Var).f();
                }
            }
        }
    }
}
