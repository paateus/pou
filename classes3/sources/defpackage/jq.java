package defpackage;

import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class jq extends fn1 {
    public h2 U;
    public fq V;
    public boolean W;

    public jq(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, h2 h2Var, fq fqVar, boolean z) {
        super(app, zp2Var, g33Var, j60Var, true, app.getString(xz1.q5));
        this.U = h2Var;
        this.V = fqVar;
        this.W = z;
    }

    @Override // defpackage.fn1
    public ArrayList R() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        lq lqVarW = this.U.w();
        ArrayList arrayListI = lqVarW.a.i();
        int size = arrayListI.size();
        for (int i = 0; i < size; i++) {
            j2 j2VarH = lqVarW.h((jl2) arrayListI.get(i));
            arrayList2.add(j2VarH);
            arrayList.add(new hq(this, arrayList2, j2VarH, this.V, this.W));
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
                ((hq) ((l60) obj)).f();
            }
        }
    }
}
